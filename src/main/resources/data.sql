
INSERT INTO category (category_name) VALUES ('Fiction');
INSERT INTO category (category_name) VALUES ('Science');


INSERT INTO author (author_name, author_dob, author_nationality)
VALUES ('J.K. Rowling', '1965-07-31', 'British');
INSERT INTO author (author_name, author_dob, author_nationality)
VALUES ('Stephen Hawking', '1942-01-08', 'British');


INSERT INTO book (book_title, published_year, book_copies, category_id)
VALUES ('Harry Potter', '2000', 10, 1);
INSERT INTO book (book_title, published_year, book_copies, category_id)
VALUES ('A Brief History of Time', '1988', 5, 2);


INSERT INTO book_author (book_id, author_id) VALUES (1, 1);
INSERT INTO book_author (book_id, author_id) VALUES (2, 2);


INSERT INTO student (student_id, student_name, contact_number, email, address, books_count)
VALUES (1, 'Alice', 9876543210, 'alice@example.com', 'New York', 0);
INSERT INTO student (student_id, student_name, contact_number, email, address, books_count)
VALUES (2, 'Bob', 9123456780, 'bob@example.com', 'Los Angeles', 0);


INSERT INTO loan (loan_date, return_date, student_id, book_id)
VALUES (CURRENT_DATE, NULL, 1, 1);
INSERT INTO loan (loan_date, return_date, student_id, book_id)
VALUES (CURRENT_DATE, NULL, 2, 2);
