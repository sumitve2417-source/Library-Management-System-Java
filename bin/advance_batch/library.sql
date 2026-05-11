CREATE DATABASE library;
USE library;
CREATE TABLE staff(
    staff_id INT PRIMARY KEY,
    name VARCHAR(50)
);
INSERT INTO staff VALUES
(1001, 'Admin'),
(1002, 'Librarian');

CREATE TABLE students (
  student_id INT PRIMARY KEY,
  name VARCHAR(50)
);


INSERT INTO students VALUES
(1, 'Sumit'),
(2, 'Rahul'),
(3, 'Amit'),
(4, 'Neha'),
(5, 'Priya');
select*from students;

CREATE TABLE books (
  book_id INT PRIMARY KEY,
  title VARCHAR(100),
  available BOOLEAN
);

INSERT INTO books VALUES
(101, 'Java Basics', true),
(102, 'C Programming', true),
(103, 'Python Guide', true),
(104, 'Data Structures', true),
(105, 'Algorithms', true),
(106, 'Database Systems', true),
(107, 'Operating System', true),
(108, 'Computer Networks', true),
(109, 'Software Engineering', true),
(110, 'Web Development', true);


CREATE TABLE transactions (
  trans_id INT AUTO_INCREMENT PRIMARY KEY,
  student_id INT,
  book_id INT,
  issue_date DATE,
  due_date DATE,
  return_date DATE,
  
  FOREIGN KEY (student_id) REFERENCES students(student_id),
  FOREIGN KEY (book_id) REFERENCES books(book_id)
);
select*from transactions  ;

SELECT t.trans_id, s.name, b.title, t.issue_date, t.due_date, t.return_date
FROM transactions t
JOIN students s ON t.student_id = s.student_id
JOIN books b ON t.book_id = b.book_id;