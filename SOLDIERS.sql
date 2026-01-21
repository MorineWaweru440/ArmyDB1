use army_db;
create table soldiers(
soldier_id INT PRIMARY KEY AUTO_INCREMENT,
name VARCHAR(50),
rank VARCHAR(50),
unit_id INT,FOREIGN KER(unit_id) REFERENCES units(unit_id)
);