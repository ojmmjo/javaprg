-- 기존 테이블 삭제 (순서 중요: 자식 → 부모)
DROP TABLE IF EXISTS member;
DROP TABLE IF EXISTS data;
-- 테이블 생성
CREATE TABLE member (
    id BIGINT PRIMARY KEY AUTO_INCREMENT,
    name VARCHAR(255) NOT NULL,
    username VARCHAR(100) NOT NULL UNIQUE,
    password VARCHAR(100) NOT NULL,
    email VARCHAR(50)
);
CREATE TABLE data (
    id BIGINT PRIMARY KEY,
    name VARCHAR(255),
    cpu VARCHAR(100),
    ram BIGINT,
    storage BIGINT,
    os VARCHAR(100),
    updatedAt time
);
