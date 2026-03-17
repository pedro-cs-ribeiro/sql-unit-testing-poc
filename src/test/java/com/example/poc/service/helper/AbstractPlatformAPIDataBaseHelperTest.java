package com.example.poc.service.helper;

import com.example.poc.domain.service.NUAgentSearchResponse;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;

import java.sql.Timestamp;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

/**
 * Shared test logic for PlatformAPIDataBaseHelper.
 * Both the H2 and Testcontainers test classes extend this,
 * so every query is validated against both databases.
 */
abstract class AbstractPlatformAPIDataBaseHelperTest {

    @Autowired
    protected PlatformAPIDataBaseHelper repository;

    // ---- getCustomerAndBrokerAgentByPolicy ----

    @Test
    void shouldReturnCustomerAndBrokerForExistingPolicy() {
        List<Object[]> results = repository.getCustomerAndBrokerAgentByPolicy("POL001");

        assertThat(results).hasSize(2);
        // Each row: customer_id, given_name_one, last_name, agent_code, broker_code
        assertThat(results.get(0)[0].toString()).isIn("CUST001", "CUST002");
    }

    @Test
    void shouldReturnEmptyForNonExistingPolicy() {
        List<Object[]> results = repository.getCustomerAndBrokerAgentByPolicy("UNKNOWN");
        assertThat(results).isEmpty();
    }

    // ---- getCustomerDetailsByCustomerId ----

    @Test
    void shouldReturnCustomerDetailsByIds() {
        List<NUAgentSearchResponse> results =
                repository.getCustomerDetailsByCustomerId(new String[]{"CUST001", "CUST003"});

        assertThat(results).hasSize(2);
        assertThat(results).extracting(NUAgentSearchResponse::getCustomerId)
                .containsExactlyInAnyOrder("CUST001", "CUST003");
    }

    @Test
    void shouldReturnEmptyForNonExistingCustomerIds() {
        List<NUAgentSearchResponse> results =
                repository.getCustomerDetailsByCustomerId(new String[]{"NONEXIST"});
        assertThat(results).isEmpty();
    }

    // ---- getCustomerDetails (multi-param search) ----

    @Test
    void shouldReturnCustomerDetailsByNameDobAndAgent() {
        Timestamp dob = Timestamp.valueOf("1985-03-15 00:00:00");
        List<NUAgentSearchResponse> results =
                repository.getCustomerDetails("John", "Smith", dob, new String[]{"AGT01"});

        assertThat(results).hasSize(2);
        assertThat(results).extracting(NUAgentSearchResponse::getGivenNameOne)
                .containsOnly("John");
    }

    @Test
    void shouldReturnEmptyWhenAgentCodeDoesNotMatch() {
        Timestamp dob = Timestamp.valueOf("1985-03-15 00:00:00");
        List<NUAgentSearchResponse> results =
                repository.getCustomerDetails("John", "Smith", dob, new String[]{"AGT99"});

        assertThat(results).isEmpty();
    }

    // ---- getCustomerDetailsByName ----

    @Test
    void shouldSearchCustomerDetailsByName() {
        List<Object[]> results = repository.getCustomerDetailsByName("John", "Smith");

        assertThat(results).hasSize(2);
        // Each row: customer_id, given_name_one, last_name
        assertThat(results.get(0)[1].toString()).isEqualTo("John");
    }

    @Test
    void shouldReturnEmptyForNonExistingName() {
        List<Object[]> results = repository.getCustomerDetailsByName("Nobody", "Here");
        assertThat(results).isEmpty();
    }
}
