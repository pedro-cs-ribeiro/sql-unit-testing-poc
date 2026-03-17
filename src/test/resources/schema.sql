CREATE TABLE IF NOT EXISTS nu_agent_search (
    customer_id   VARCHAR(50)  PRIMARY KEY,
    given_name_one VARCHAR(100),
    last_name     VARCHAR(100),
    date_of_birth TIMESTAMP,
    policy_id     VARCHAR(50),
    agent_code    VARCHAR(50),
    broker_code   VARCHAR(50)
);
