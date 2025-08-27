CREATE DATABASE IF NOT EXISTS ngg_users;

USE ngg_users;

CREATE TABLE IF NOT EXISTS users (
    userid INT PRIMARY KEY,
    username VARCHAR(255) NOT NULL,
    score INT DEFAULT 0
);
