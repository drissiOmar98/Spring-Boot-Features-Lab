package dev.omar.lab.lazyjdbc.client;

import java.time.Duration;

import org.springframework.stereotype.Component;

/** Simulates a slow remote API. No database work happens here. */
@Component
public class CreditScoreClient {

    public int score(String email) {
        try {
            Thread.sleep(Duration.ofSeconds(2));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            throw new IllegalStateException("Interrupted", e);
        }
        return 700;
    }
}
