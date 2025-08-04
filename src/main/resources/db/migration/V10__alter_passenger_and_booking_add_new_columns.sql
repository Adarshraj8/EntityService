-- ========== Alter 'passenger' table ==========
ALTER TABLE passenger
    ADD COLUMN active_booking_id BIGINT,
    ADD COLUMN rating DOUBLE,
    ADD COLUMN last_known_location_id BIGINT,
    ADD COLUMN home_id BIGINT,
    
    ADD CONSTRAINT fk_passenger_active_booking FOREIGN KEY (active_booking_id) REFERENCES booking(id),
    ADD CONSTRAINT fk_passenger_last_location FOREIGN KEY (last_known_location_id) REFERENCES exact_location(id),
    ADD CONSTRAINT fk_passenger_home FOREIGN KEY (home_id) REFERENCES exact_location(id);

-- ========== Alter 'booking' table ==========
ALTER TABLE booking
    ADD COLUMN start_location_id BIGINT,
    ADD COLUMN end_location_id BIGINT,
    
    ADD CONSTRAINT fk_booking_start_location FOREIGN KEY (start_location_id) REFERENCES exact_location(id),
    ADD CONSTRAINT fk_booking_end_location FOREIGN KEY (end_location_id) REFERENCES exact_location(id);

-- Optional index
CREATE INDEX idx_booking_driver_id ON booking(driver_id);

-- ========== Alter 'driver' table ==========
ALTER TABLE driver
    ADD COLUMN is_available BOOLEAN DEFAULT FALSE;
