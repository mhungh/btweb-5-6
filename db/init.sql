-- Reset the Users table so it contains exactly 10 sample users.
-- Usage:  psql -U postgres -d howtojdbc -f db/init.sql

DROP TABLE IF EXISTS Users;

CREATE TABLE IF NOT EXISTS Users (
    Email      VARCHAR(255) PRIMARY KEY,
    First_Name VARCHAR(100) NOT NULL,
    Last_Name  VARCHAR(100) NOT NULL
);

INSERT INTO Users (Email, First_Name, Last_Name) VALUES
    ('minhanh.nguyen@example.com', 'Minh Anh',   'Nguyen'),
    ('baotran94@example.org',      'Gia Bao',    'Tran'),
    ('thuha.le@example.net',       'Thu Ha',     'Le'),
    ('huy.pham07@example.com',     'Quoc Huy',   'Pham'),
    ('ngocvo.bich@example.org',    'Bich Ngoc',  'Vo'),
    ('dthinh.hoang@example.net',   'Duc Thinh',  'Hoang'),
    ('linhdang2001@example.com',   'Khanh Linh', 'Dang'),
    ('namb.hoai@example.org',      'Hoai Nam',   'Bui'),
    ('tam.thanh.do@example.net',   'Thanh Tam',  'Do'),
    ('uyen.ngo88@example.com',     'Phuong Uyen','Ngo')
ON CONFLICT (Email) DO NOTHING;
