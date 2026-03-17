package com.example.poc.domain.service;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import jakarta.persistence.Table;

import java.sql.Timestamp;

@Entity
@Table(name = "nu_agent_search")
public class NUAgentSearchResponse {

    @Id
    @Column(name = "customer_id")
    private String customerId;

    @Column(name = "given_name_one")
    private String givenNameOne;

    @Column(name = "last_name")
    private String lastName;

    @Column(name = "date_of_birth")
    private Timestamp dateOfBirth;

    @Column(name = "policy_id")
    private String policyId;

    @Column(name = "agent_code")
    private String agentCode;

    @Column(name = "broker_code")
    private String brokerCode;

    public NUAgentSearchResponse() {
    }

    public NUAgentSearchResponse(String customerId, String givenNameOne, String lastName,
                                  Timestamp dateOfBirth, String policyId, String agentCode, String brokerCode) {
        this.customerId = customerId;
        this.givenNameOne = givenNameOne;
        this.lastName = lastName;
        this.dateOfBirth = dateOfBirth;
        this.policyId = policyId;
        this.agentCode = agentCode;
        this.brokerCode = brokerCode;
    }

    public String getCustomerId() { return customerId; }
    public void setCustomerId(String customerId) { this.customerId = customerId; }

    public String getGivenNameOne() { return givenNameOne; }
    public void setGivenNameOne(String givenNameOne) { this.givenNameOne = givenNameOne; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public Timestamp getDateOfBirth() { return dateOfBirth; }
    public void setDateOfBirth(Timestamp dateOfBirth) { this.dateOfBirth = dateOfBirth; }

    public String getPolicyId() { return policyId; }
    public void setPolicyId(String policyId) { this.policyId = policyId; }

    public String getAgentCode() { return agentCode; }
    public void setAgentCode(String agentCode) { this.agentCode = agentCode; }

    public String getBrokerCode() { return brokerCode; }
    public void setBrokerCode(String brokerCode) { this.brokerCode = brokerCode; }
}
