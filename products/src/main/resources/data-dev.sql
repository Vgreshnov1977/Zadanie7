DROP TABLE IF EXISTS products;
DROP TABLE IF EXISTS users;
CREATE TABLE users(id BIGSERIAL PRIMARY KEY, username VARCHAR(255) UNIQUE);
CREATE TABLE products(id BIGSERIAL PRIMARY KEY,
                        acc VARCHAR(20) UNIQUE,
                        balance FLOAT,
                        type_product VARCHAR(4),
                        user_id BIGINT REFERENCES users(ID) ON DELETE CASCADE);
INSERT INTO users (username) VALUES('Семенов');
INSERT INTO products (acc, balance, type_product, user_id)
                        VALUES('1111', 123.12, 'CARD', (SELECT id FROM users WHERE username = 'Семенов'));