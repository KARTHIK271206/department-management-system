CREATE TABLE IF NOT EXISTS departments (
  code TEXT PRIMARY KEY,
  name TEXT NOT NULL,
  hod TEXT NOT NULL,
  faculty INTEGER NOT NULL DEFAULT 0 CHECK (faculty >= 0),
  students INTEGER NOT NULL DEFAULT 0 CHECK (students >= 0),
  block TEXT NOT NULL,
  established INTEGER NOT NULL
);

INSERT OR IGNORE INTO departments (code, name, hod, faculty, students, block, established) VALUES
('CSE', 'Computer Science & Engineering', 'Dr. A. Rao', 42, 540, 'Main Block', 1998),
('ISE', 'Information Science & Engineering', 'Dr. B. Nair', 36, 480, 'Main Block', 2001),
('ECE', 'Electronics & Communication', 'Dr. C. Iyer', 40, 500, 'Tech Block', 1996),
('MECH', 'Mechanical Engineering', 'Dr. D. Shetty', 34, 420, 'Workshop Block', 1992);