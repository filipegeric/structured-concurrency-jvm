-- Drop the table if it exists
DROP TABLE IF EXISTS hotels;

-- Create the hotels table
CREATE TABLE hotels (
    id INT PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    address VARCHAR(255) NOT NULL,
    rating DOUBLE NOT NULL,
    city VARCHAR(100) NOT NULL
);


-- Create the reviews table
CREATE TABLE reviews
(
    id       INT PRIMARY KEY,
    author   VARCHAR(255) NOT NULL,
    comment   TEXT         NOT NULL,
    hotel_id INT          NOT NULL,
    FOREIGN KEY (hotel_id) REFERENCES hotels (id)
);

