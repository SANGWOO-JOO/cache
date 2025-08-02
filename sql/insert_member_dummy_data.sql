-- 회원 더미 데이터 삽입 SQL
-- Members 테이블에 10개의 샘플 데이터를 추가합니다.

-- 기존 데이터 삭제 (선택사항)
-- DELETE FROM members;

-- 회원 더미 데이터 삽입
INSERT INTO members (username, email, name, created_at, updated_at) VALUES
('john_doe', 'john.doe@example.com', '홍길동', NOW(), NOW()),
('jane_smith', 'jane.smith@example.com', '김영희', NOW(), NOW()),
('mike_johnson', 'mike.johnson@example.com', '박철수', NOW(), NOW()),
('sarah_wilson', 'sarah.wilson@example.com', '이미경', NOW(), NOW()),
('david_brown', 'david.brown@example.com', '최민수', NOW(), NOW()),
('lisa_davis', 'lisa.davis@example.com', '정수연', NOW(), NOW()),
('tom_garcia', 'tom.garcia@example.com', '강동현', NOW(), NOW()),
('amy_martinez', 'amy.martinez@example.com', '윤서현', NOW(), NOW()),
('chris_lee', 'chris.lee@example.com', '서준혁', NOW(), NOW()),
('emma_taylor', 'emma.taylor@example.com', '한지민', NOW(), NOW());

-- 삽입된 데이터 확인
SELECT * FROM members ORDER BY id;

-- 데이터 개수 확인
SELECT COUNT(*) as total_members FROM members;