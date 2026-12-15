-- mytasksdb
-- not user as this is imported directly from XML
--CREATE TABLE IF NOT EXISTS tbluser(
--   id INT PRIMARY KEY,
--   firstname VARCHAR(60),
--   lastname VARCHAR(60),
--   fonction VARCHAR(60)
--);

CREATE TABLE IF NOT EXISTS tbltask(
   id INT PRIMARY KEY AUTO_INCREMENT,
   title VARCHAR(120),
   codetype VARCHAR(20),
   complete BOOLEAN,
   duedate DATE
);
        
     
INSERT INTO tbltask VALUES('Design pack regulations', 'css', 'false', '2026-12-22'),
('Test inertial tank sys', 'cet', 'false', '2026-12-29');
