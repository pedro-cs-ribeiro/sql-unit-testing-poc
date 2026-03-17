DELETE FROM nu_agent_search;

INSERT INTO nu_agent_search (customer_id, given_name_one, last_name, date_of_birth, policy_id, agent_code, broker_code)
VALUES ('CUST001', 'John', 'Smith', '1985-03-15 00:00:00', 'POL001', 'AGT01', 'BRK01');

INSERT INTO nu_agent_search (customer_id, given_name_one, last_name, date_of_birth, policy_id, agent_code, broker_code)
VALUES ('CUST002', 'Jane', 'Doe', '1990-07-22 00:00:00', 'POL001', 'AGT02', 'BRK01');

INSERT INTO nu_agent_search (customer_id, given_name_one, last_name, date_of_birth, policy_id, agent_code, broker_code)
VALUES ('CUST003', 'John', 'Smith', '1985-03-15 00:00:00', 'POL002', 'AGT01', 'BRK02');

INSERT INTO nu_agent_search (customer_id, given_name_one, last_name, date_of_birth, policy_id, agent_code, broker_code)
VALUES ('CUST004', 'Alice', 'Johnson', '1978-11-30 00:00:00', 'POL003', 'AGT03', 'BRK01');
