-- Runs once on first MySQL container start (docker-entrypoint-initdb.d).
CREATE TABLE IF NOT EXISTS items (
    id INT AUTO_INCREMENT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
INSERT INTO items (name) VALUES ('first-row'), ('second-row');