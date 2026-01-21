create table missions(
mission_id INT PRIMARY KEY AUTO_INCREMENT,
mission_name VARCHAR(50),
unit_id VARCHAR(50),
start_date DATE,
end_date DATE,
unit_id INT,FOREIGN KEY(unit_id) REFERENCES units(unit_id)
);