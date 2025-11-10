-- Member sample data
INSERT INTO member (name, status) VALUES
('John Doe', 'ACTIVE'),
('Jane Smith', 'ACTIVE'),
('Mike Johnson', 'ACTIVE'),
('Sarah Williams', 'ACTIVE'),
('Tom Brown', 'INACTIVE');

-- Board sample data
INSERT INTO board (title, content, author_id, status) VALUES
('First Post', 'Hello everyone. This is my first post.', 1, 'ACTIVE'),
('Spring Boot Question', 'What should I be careful about when integrating MyBatis?', 2, 'ACTIVE'),
('Restaurant Recommendation', 'Does anyone know good restaurants near Gangnam station?', 3, 'ACTIVE'),
('Book Recommendation', 'Please recommend good books for learning Java.', 1, 'ACTIVE'),
('Deleted Post', 'This post has been deleted.', 4, 'DELETED');

-- Comment sample data (includes replies)
INSERT INTO comment (board_id, author_id, content, parent_id, status) VALUES
(1, 2, 'First comment!', NULL, 'ACTIVE'),
(1, 3, 'Nice to meet you!', NULL, 'ACTIVE'),
(1, 1, 'Thanks for your comment!', 1, 'ACTIVE'), -- reply
(2, 1, 'Check your application.properties settings.', NULL, 'ACTIVE'),
(2, 3, 'Please verify the mapper XML path.', NULL, 'ACTIVE'),
(3, 2, 'I recommend the restaurant near Gangnam station.', NULL, 'ACTIVE'),
(3, 4, 'I love that place too!', 6, 'ACTIVE'), -- reply
(4, 2, 'I recommend Effective Java.', NULL, 'ACTIVE');

-- Board Like sample data
INSERT INTO board_like (board_id, member_id, like_type) VALUES
(1, 2, 'LIKE'),
(1, 3, 'LIKE'),
(2, 1, 'LIKE'),
(2, 3, 'LIKE'),
(2, 4, 'DISLIKE'),
(3, 1, 'LIKE'),
(3, 2, 'LIKE'),
(4, 2, 'LIKE'),
(4, 3, 'LIKE'),
(4, 4, 'LIKE');

-- Comment Like sample data
INSERT INTO comment_like (comment_id, member_id, like_type) VALUES
(1, 1, 'LIKE'),
(1, 3, 'LIKE'),
(2, 1, 'LIKE'),
(4, 2, 'LIKE'),
(4, 3, 'LIKE'),
(5, 1, 'LIKE'),
(6, 1, 'LIKE'),
(6, 3, 'LIKE'),
(8, 1, 'LIKE'),
(8, 3, 'LIKE'),
(8, 4, 'LIKE');