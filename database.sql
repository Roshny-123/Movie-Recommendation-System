-- Movie Recommendation System
-- Run this script while connected to your Oracle schema.

CREATE TABLE movies (
    movie_id NUMBER PRIMARY KEY,
    title VARCHAR2(100),
    genre VARCHAR2(50),
    language VARCHAR2(30),
    rating NUMBER(3,1)
);

-- Add your movie records using INSERT statements.
-- Example:
-- INSERT INTO movies (movie_id, title, genre, language, rating)
-- VALUES (1, 'Example Movie', 'Thriller', 'English', 8.2);
--
-- COMMIT;
