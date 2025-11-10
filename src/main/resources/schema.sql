CREATE TABLE IF NOT EXISTS member (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  -- username VARCHAR(50) NOT NULL UNIQUE,
  -- password VARCHAR(100) NOT NULL,
  -- email VARCHAR(100) NOT NULL UNIQUE,
  name VARCHAR(50) NOT NULL,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  status VARCHAR(20) DEFAULT 'ACTIVE'
  -- INDEX idx_username (username),
  -- INDEX idx_email (email)
);

CREATE TABLE IF NOT EXISTS board (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  title VARCHAR(200) NOT NULL,
  content TEXT NOT NULL,
  author_id BIGINT NOT NULL,
  -- view_count BIGINT DEFAULT 0,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  status VARCHAR(20) DEFAULT 'ACTIVE'
  -- FOREIGN KEY (author_id) REFERENCES member(id) ON DELETE CASCADE,
  -- INDEX idx_author_id (author_id),
  -- INDEX idx_status (status),
  -- INDEX idx_created_at (created_at)
);

CREATE TABLE IF NOT EXISTS comment (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  board_id BIGINT NOT NULL,
  author_id BIGINT NOT NULL,
  content TEXT NOT NULL,
  parent_id BIGINT,
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP,
  updated_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP ON UPDATE CURRENT_TIMESTAMP,
  status VARCHAR(20) DEFAULT 'ACTIVE'
  -- FOREIGN KEY (board_id) REFERENCES board(id) ON DELETE CASCADE,
  -- FOREIGN KEY (author_id) REFERENCES member(id) ON DELETE CASCADE,
  -- FOREIGN KEY (parent_id) REFERENCES comment(id) ON DELETE CASCADE,
  -- INDEX idx_board_id (board_id),
  -- INDEX idx_author_id (author_id),
  -- INDEX idx_parent_id (parent_id),
  -- INDEX idx_created_at (created_at)
);

CREATE TABLE IF NOT EXISTS board_like (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  board_id BIGINT NOT NULL,
  member_id BIGINT NOT NULL,
  like_type VARCHAR(10) NOT NULL CHECK (like_type IN ('LIKE', 'DISLIKE')),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  -- FOREIGN KEY (board_id) REFERENCES board(id) ON DELETE CASCADE,
  -- FOREIGN KEY (member_id) REFERENCES member(id) ON DELETE CASCADE,
  -- UNIQUE KEY uk_board_member (board_id, member_id),
  -- INDEX idx_board_id (board_id),
  -- INDEX idx_member_id (member_id)
);

CREATE TABLE IF NOT EXISTS comment_like (
  id BIGINT AUTO_INCREMENT PRIMARY KEY,
  comment_id BIGINT NOT NULL,
  member_id BIGINT NOT NULL,
  like_type VARCHAR(10) NOT NULL CHECK (like_type IN ('LIKE', 'DISLIKE')),
  created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
  -- FOREIGN KEY (comment_id) REFERENCES comment(id) ON DELETE CASCADE,
  -- FOREIGN KEY (member_id) REFERENCES member(id) ON DELETE CASCADE,
  -- UNIQUE KEY uk_comment_member (comment_id, member_id),
  -- INDEX idx_comment_id (comment_id),
  -- INDEX idx_member_id (member_id)
);

