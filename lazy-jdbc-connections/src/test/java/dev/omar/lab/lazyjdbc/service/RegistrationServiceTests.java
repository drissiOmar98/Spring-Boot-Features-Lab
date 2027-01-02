package dev.omar.lab.lazyjdbc.service;

import static org.assertj.core.api.Assertions.assertThat;
import static org.mockito.ArgumentMatchers.anyString;
import static org.mockito.Mockito.when;

import java.sql.SQLException;
import java.util.concurrent.atomic.AtomicInteger;

import javax.sql.DataSource;

import com.zaxxer.hikari.HikariDataSource;
import dev.omar.lab.lazyjdbc.client.CreditScoreClient;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;
import org.springframework.boot.testcontainers.service.connection.ServiceConnection;
import org.springframework.test.context.bean.override.mockito.MockitoBean;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;
import org.testcontainers.postgresql.PostgreSQLContainer;

/** Counts busy connections during the remote call, which is more reliable than timing. */
@SpringBootTest
@Testcontainers
class RegistrationServiceTests {

    @Container
    @ServiceConnection
    static PostgreSQLContainer postgres = new PostgreSQLContainer("postgres:18");

    @Autowired RegistrationService service;
    @Autowired DataSource dataSource;
    @MockitoBean CreditScoreClient client;

    final AtomicInteger busy = new AtomicInteger(-1);

    @BeforeEach
    void recordBusyConnections() throws SQLException {
        var pool = dataSource.unwrap(HikariDataSource.class);
        when(client.score(anyString())).thenAnswer(call -> {
            busy.set(pool.getHikariPoolMXBean().getActiveConnections());
            return 700;
        });
    }

    @Test
    void noConnectionIsHeldDuringTheRemoteCall() {
        service.register("Sara", "sara@example.com");
        assertThat(busy).hasValue(0);
    }

    @Test
    void anEarlierQueryKeepsTheConnection() {
        service.registerAfterQuery("Ali", "ali@example.com");
        assertThat(busy).hasValue(1);
    }
}
