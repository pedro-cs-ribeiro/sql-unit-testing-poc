package com.example.poc.service.helper;

import org.springframework.boot.test.autoconfigure.orm.jpa.DataJpaTest;
import org.springframework.test.context.ActiveProfiles;

/**
 * Runs all repository tests against H2 in PostgreSQL compatibility mode.
 *
 * Fast startup, no Docker required — ideal for local development and CI.
 *
 * Run with: mvn test -Ptest-h2
 * Or directly in IDE by activating the "h2" Spring profile.
 */
@DataJpaTest
@ActiveProfiles("h2")
class H2PlatformAPIDataBaseHelperTest extends AbstractPlatformAPIDataBaseHelperTest {
    // All tests are inherited from the abstract base class.
    // H2-specific tests can be added here if needed.
}
