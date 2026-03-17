package com.example.poc.constants;

public class LegacyConstants {

    public static final String POLICY_ID = "policyId";
    public static final String CUSTOMER_IDS = "customerIds";

    // Native SQL queries — simplified versions for the POC
    public static final String SQL_GET_CUSTOMER_AND_BROKER_AGENT =
            "SELECT n.customer_id, n.given_name_one, n.last_name, n.agent_code, n.broker_code " +
            "FROM nu_agent_search n WHERE n.policy_id = :policyId";

    public static final String SQL_GET_CUSTOMER_DETAILS_BY_CUSTOMER_ID =
            "SELECT * FROM nu_agent_search n WHERE n.customer_id IN (:customerIds)";

    public static final String SQL_GET_CUSTOMER_DETAILS =
            "SELECT * FROM nu_agent_search n " +
            "WHERE n.given_name_one = :givenNameOne " +
            "AND n.last_name = :lastName " +
            "AND n.date_of_birth = :dateOfBirth " +
            "AND n.agent_code IN (:agentCodes)";

    public static final String SQL_SEARCH_CUSTOMER_DETAILS =
            "SELECT n.customer_id, n.given_name_one, n.last_name " +
            "FROM nu_agent_search n " +
            "WHERE n.given_name_one = :firstName AND n.last_name = :lastName";

    private LegacyConstants() {
    }
}
