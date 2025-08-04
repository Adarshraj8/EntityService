CREATE TABLE color (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL UNIQUE,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL
);


CREATE TABLE car (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    plate_number VARCHAR(255),
    color_id BIGINT,
    brand VARCHAR(255),
    model VARCHAR(255),
    car_type ENUM('XL', 'SEDAN', 'HATCHBACK', 'COMPACT_SUV', 'SUV'),
    driver_id BIGINT,
    create_at DATETIME NOT NULL,
    updated_at DATETIME NOT NULL,

    CONSTRAINT fk_car_color FOREIGN KEY (color_id) REFERENCES color(id),
    CONSTRAINT fk_car_driver FOREIGN KEY (driver_id) REFERENCES driver(id)
);
