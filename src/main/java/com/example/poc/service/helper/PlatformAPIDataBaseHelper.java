package com.example.poc.service.helper;

import com.example.poc.domain.service.NUAgentSearchResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.sql.Timestamp;
import java.util.List;

import static com.example.poc.constants.LegacyConstants.*;

@Repository
public interface PlatformAPIDataBaseHelper extends JpaRepository<NUAgentSearchResponse, String> {

    @Query(value = SQL_GET_CUSTOMER_AND_BROKER_AGENT, nativeQuery = true)
    List<Object[]> getCustomerAndBrokerAgentByPolicy(@Param(POLICY_ID) String policyID);

    @Query(value = SQL_GET_CUSTOMER_DETAILS_BY_CUSTOMER_ID, nativeQuery = true)
    List<NUAgentSearchResponse> getCustomerDetailsByCustomerId(@Param(CUSTOMER_IDS) String[] customerIds);

    @Query(value = SQL_GET_CUSTOMER_DETAILS, nativeQuery = true)
    List<NUAgentSearchResponse> getCustomerDetails(
            @Param("givenNameOne") String givenNameOne,
            @Param("lastName") String lastName,
            @Param("dateOfBirth") Timestamp dateOfBirth,
            @Param("agentCodes") String[] agentCodes);

    @Query(value = SQL_SEARCH_CUSTOMER_DETAILS, nativeQuery = true)
    List<Object[]> getCustomerDetailsByName(
            @Param("firstName") String firstName,
            @Param("lastName") String lastName);
}
