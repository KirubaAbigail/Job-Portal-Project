CREATE DATABASE IF NOT EXISTS job_portal;
USE job_portal;

CREATE TABLE IF NOT EXISTS jobs (
    id INT PRIMARY KEY AUTO_INCREMENT,
    title VARCHAR(120) NOT NULL,
    company VARCHAR(120) NOT NULL,
    location VARCHAR(120) NOT NULL,
    job_type VARCHAR(40) NOT NULL,
    description TEXT,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

CREATE TABLE IF NOT EXISTS applications (
    id INT PRIMARY KEY AUTO_INCREMENT,
    job_id INT NOT NULL,
    applicant_name VARCHAR(120) NOT NULL,
    email VARCHAR(180) NOT NULL,
    applied_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
    CONSTRAINT fk_applications_job
        FOREIGN KEY (job_id) REFERENCES jobs(id)
        ON DELETE CASCADE
);

INSERT INTO jobs (title, company, location, job_type, description)
SELECT 'Java Developer Intern', 'Demo Technologies', 'Chennai', 'Internship',
       'Assist with Java application development and testing.'
WHERE NOT EXISTS (SELECT 1 FROM jobs WHERE title = 'Java Developer Intern' AND company = 'Demo Technologies');
