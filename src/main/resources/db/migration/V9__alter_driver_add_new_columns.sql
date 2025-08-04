-- Add missing simple columns
ALTER TABLE driver
    ADD COLUMN phone_number VARCHAR(255),
    ADD COLUMN driver_approval_status ENUM('APPROVED', 'DENIED', 'PENDING'),
    ADD COLUMN active_city VARCHAR(255),
    ADD COLUMN rating DOUBLE;

-- Add foreign key columns for relationships
ALTER TABLE driver
    ADD COLUMN car_id BIGINT UNIQUE,
    ADD COLUMN last_known_location_id BIGINT,
    ADD COLUMN home_id BIGINT;

-- Add foreign key constraints
ALTER TABLE driver
    ADD CONSTRAINT fk_driver_car FOREIGN KEY (car_id) REFERENCES car(id),
    ADD CONSTRAINT fk_driver_last_known_location FOREIGN KEY (last_known_location_id) REFERENCES exact_location(id),
    ADD CONSTRAINT fk_driver_home FOREIGN KEY (home_id) REFERENCES exact_location(id);

ALTER TABLE driver
   ADD CONSTRAINT check_rating CHECK (driver.rating>=0 AND  driver.rating<=5);