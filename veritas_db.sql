create database Veritas_db;
use Veritas_db;
CREATE TABLE users (
    user_id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(100),
    username VARCHAR(100),
    email VARCHAR(100),
    password VARCHAR(100),
    role VARCHAR(50)
);
CREATE TABLE claims (
    claim_id INT AUTO_INCREMENT PRIMARY KEY,
    user_id INT,
    claim_title VARCHAR(200),
    claim_description TEXT,
    status VARCHAR(50),
    FOREIGN KEY (user_id) REFERENCES users(user_id)
);
CREATE TABLE evidence (
    evidence_id INT AUTO_INCREMENT PRIMARY KEY,
    claim_id INT,
    evidence_title VARCHAR(200),
    evidence_description TEXT,
    source VARCHAR(200),
    evidence_type VARCHAR(50),
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id)
);
CREATE TABLE investigations (
    investigation_id INT AUTO_INCREMENT PRIMARY KEY,
    claim_id INT,
    investigator_id INT,
    investigation_date DATE,
    investigation_status VARCHAR(50),
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id),
    FOREIGN KEY (investigator_id) REFERENCES users(user_id)
);
CREATE TABLE reports (
    report_id INT AUTO_INCREMENT PRIMARY KEY,
    claim_id INT,
    total_evidence INT,
    supporting INT,
    contradicting INT,
    neutral INT,
    final_assessment VARCHAR(100),
    evidence_gaps TEXT,
    FOREIGN KEY (claim_id) REFERENCES claims(claim_id)
);
SHOW TABLES;
DESC users;
DESC claims;
DESC evidence;
DESC investigations;
DESC reports;
INSERT INTO users (name, username, email, password, role)
VALUES
('Test User', 'user1', 'user1@gmail.com', 'user123', 'USER'),
('Test Investigator', 'investigator1', 'investigator1@gmail.com', 'inv123', 'INVESTIGATOR');
SELECT * FROM claims;
SELECT user_id, name, username, password, role
FROM users;
SELECT * FROM reports;
SELECT evidence_id, claim_id, evidence_title,
       evidence_description, source, evidence_type
FROM evidence
WHERE claim_id = 1;
USE veritas_db;

SELECT * FROM claims;
select * from users;