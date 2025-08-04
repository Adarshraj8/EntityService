-- Create OTP table
CREATE TABLE otp (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    code VARCHAR(255),
    sent_to_number VARCHAR(255)
);

-- Create ExactLocation table
CREATE TABLE exact_location (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    latitude DOUBLE,
    longitude DOUBLE
);

-- Create NamedLocation table with reference to ExactLocation
CREATE TABLE named_location (
    id BIGINT NOT NULL AUTO_INCREMENT PRIMARY KEY,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,
    exact_location_id BIGINT,
    name VARCHAR(255),
    zip_code VARCHAR(255),
    city VARCHAR(255),
    country VARCHAR(255),
    state VARCHAR(255),
    CONSTRAINT fk_named_location_exact_location
        FOREIGN KEY (exact_location_id)
        REFERENCES exact_location(id)
);

-- Update Car table: make plate_number unique and not null
ALTER TABLE car
    MODIFY plate_number VARCHAR(255) NOT NULL UNIQUE;
