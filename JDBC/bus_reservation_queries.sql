CREATE DATABASE busresv;

USE busresv;

CREATE TABLE bus (
	id INT PRIMARY KEY,
	ac BOOLEAN,
	capacity int
);

INSERT INTO bus VALUES (1,1,2);
INSERT INTO bus VALUES (2,1,54);
INSERT INTO bus VALUES (3,0,52);

SELECT * FROM bus;

CREATE TABLE booking (
    booking_id INT AUTO_INCREMENT PRIMARY KEY,
    passenger_name VARCHAR(50),
    bus_no INT,
    travel_date DATE,
    num_of_passengers INT,
    FOREIGN KEY (bus_no) REFERENCES bus(id)
);

INSERT INTO booking (passenger_name, bus_no, travel_date, num_of_passengers)
VALUES 
('Alice Johnson', 1, '2025-08-15', 2),
('Bob Williams', 2, '2025-08-16', 1),
('Charlie Davis', 3, '2025-08-17', 3),
('Diana Smith', 1, '2025-08-18', 1),
('Edward Brown', 2, '2025-08-19', 4);

SELECT * FROM booking;


