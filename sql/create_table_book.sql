CREATE TABLE books (
    id INT AUTO_INCREMENT PRIMARY KEY,
    title VARCHAR(255) NOT NULL,
    author VARCHAR(255) NOT NULL,
    category VARCHAR(100) NOT NULL,
    price DECIMAL(10, 2) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);

-- Thêm dữ liệu mẫu
INSERT INTO books (title, author, category, price) VALUES
('Java Programming', 'John Doe', 'Programming', 29.99),
('Spring Boot Guide', 'Jane Smith', 'Programming', 39.99),
('Database Design', 'Bob Johnson', 'Database', 34.99),
('Python Fundamentals', 'Sarah Williams', 'Programming', 24.99),
('SQL Mastery', 'Michael Brown', 'Database', 32.50),
('Clean Code', 'Robert Martin', 'Programming', 44.99),
('Microservices Architecture', 'Sam Taylor', 'Architecture', 49.99),
('DevOps Handbook', 'Gene Kim', 'Operations', 37.50),
('Machine Learning Basics', 'Lisa Chen', 'Data Science', 54.99),
('Web Development with React', 'David Miller', 'Web Development', 36.75);
