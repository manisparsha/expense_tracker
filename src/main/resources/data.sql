-- Sample data for Expense Tracker application

-- Insert sample users
INSERT INTO users (username, password, email) VALUES 
('john_doe', '$2a$10$njXRmJcDzA5G6F6rJ8z.6e.Wq7p6z.6e.Wq7p6z.6e.Wq7p6z.6e.Wq', 'john@example.com'),
('jane_smith', '$2a$10$njXRmJcDzA5G6F6rJ8z.6e.Wq7p6z.6e.Wq7p6z.6e.Wq7p6z.6e.Wq', 'jane@example.com');

-- Insert sample expenses
INSERT INTO expenses (description, amount, category, date, user_id) VALUES 
('Groceries', 50.00, 'Food', '2023-06-15 10:30:00', 1),
('Gas', 40.00, 'Transportation', '2023-06-10 14:20:00', 1),
('Movie tickets', 25.00, 'Entertainment', '2023-06-05 19:00:00', 1),
('Dinner', 35.50, 'Food', '2023-06-20 20:00:00', 2),
('Uber ride', 15.75, 'Transportation', '2023-06-18 08:45:00', 2);

-- Insert sample incomes
INSERT INTO incomes (source, amount, date, user_id) VALUES 
('Salary', 3000.00, '2023-06-01 09:00:00', 1),
('Freelance work', 500.00, '2023-06-15 16:30:00', 1),
('Consulting', 1200.00, '2023-06-10 11:00:00', 2);