CREATE DATABASE LearnerDB;

USE LearnerDB;

CREATE TABLE Learner (
    learner_id INT PRIMARY KEY,
    learner_name VARCHAR(100) NOT NULL,
    email VARCHAR(100),
    progress INT DEFAULT 0
);

INSERT INTO Learner VALUES
(101, 'Priya', 'priya@gmail.com', 60),
(102, 'Arun', 'arun@gmail.com', 75),
(103, 'Divya', 'divya@gmail.com', 90);

SELECT * FROM Learner;