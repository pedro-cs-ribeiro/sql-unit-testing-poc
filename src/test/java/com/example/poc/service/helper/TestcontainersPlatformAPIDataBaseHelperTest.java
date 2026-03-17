package com.example.poc.service.helper;

import org.springframework.boot.test.autoconfigure.jdbc.AutoConfigureTestDatabase;
import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;
import org.springframework.test.context.DynamicPropertyRegistry;
import org.springframework.test.context.DynamicPropertySource;
import org.testcontainers.containers.PostgreSQLContainer;
import org.testcontainers.junit.jupiter.Container;
import org.testcontainers.junit.jupiter.Testcontainers;

/**
 * Runs all repository tests against a real PostgreSQL instance via Testcontainers.
 *
 * Requires Docker to be running. Provides the highest fidelity — the exact same
 * database engine as production.
 *
 * Run with: mvn test -Ptest-tc
 * Or directly in IDE by activating the "testcontainers" Spring profile.
 */
@DataJpaTest
@Testcontainers
@ActiveProfiles("testcontainers")
@AutoConfigureTestDatabase(replace = AutoConfigureTestDatabase.Replace.NONE)
class TestcontainersPlatformAPIDataBaseHelperTest extends AbstractPlatformAPIDataBaseHelperTest {

    @Container
    static PostgreSQLContainer<?> postgres = new PostgreSQLContainer<>("postgres:16-alpine")
            .withDatabaseName("poc_test")
            .withUsername("test")
            .withPassword("test");

    @DynamicPropertySource
    static void configureProperties(DynamicPropertyRegistry registry) {
        registry.add("spring.datasource.url", postgres::getJdbcUrl);
        registry.add("spring.datasource.username", postgres::getUsername);
        registry.add("spring.datasource.password", postgres::getPassword);
        registry.add("spring.datasource.driver-class-name", () -> "org.postgresql.Driver");
    }

    // All tests are inherited from the abstract base class.
    // Testcontainers-specific tests (e.g. PostgreSQL-only features) can be added here.
}
