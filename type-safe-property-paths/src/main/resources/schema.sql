DROP TABLE IF EXISTS person;
CREATE TABLE person (
    id                   BIGINT GENERATED ALWAYS AS IDENTITY PRIMARY KEY,
    first_name           VARCHAR(100) NOT NULL,
    last_name            VARCHAR(100) NOT NULL,
    address_street       VARCHAR(200),
    address_city         VARCHAR(100),
    address_country_name VARCHAR(100),
    address_country_code VARCHAR(2)
);
