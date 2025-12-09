CREATE TABLE  Product (
    id SERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    price NUMERIC(10,2) NOT NULL,
    creation_datetime TIMESTAMP DEFAULT CURRENT_TIMESTAMP
    );
CREATE TABLE Product_category (
    id INT PRIMARY KEY,
    name VARCHAR NOT NULL,
    product_id INT NOT NULL,
    FOREIGN KEY (product_id) REFERENCES Product(id)
);