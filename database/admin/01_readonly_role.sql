-- Least-privilege reporting account template
CREATE USER IF NOT EXISTS 'naviable_readonly'@'localhost' IDENTIFIED BY 'ChangeMeStrongPass!';
GRANT SELECT ON accessible_navigation.* TO 'naviable_readonly'@'localhost';
FLUSH PRIVILEGES;
