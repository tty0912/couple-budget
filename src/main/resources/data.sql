-- 가족 구성원 초기 데이터
INSERT INTO member (name) VALUES ('남편');
INSERT INTO member (name) VALUES ('아내');

-- 수입 카테고리
INSERT INTO category (name, type) VALUES ('급여', 'INCOME');
INSERT INTO category (name, type) VALUES ('부수입', 'INCOME');
INSERT INTO category (name, type) VALUES ('이자', 'INCOME');
INSERT INTO category (name, type) VALUES ('기타 수입', 'INCOME');

-- 지출 카테고리
INSERT INTO category (name, type) VALUES ('식비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('교통비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('주거비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('통신비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('의료비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('교육비', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('문화/여가', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('의류/미용', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('생활용품', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('경조사', 'EXPENSE');
INSERT INTO category (name, type) VALUES ('기타 지출', 'EXPENSE');

-- 테스트 거래 데이터 (2026년 2월)
-- 수입
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (4500000, '2월 급여', '2026-02-01', 'INCOME', 1, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (3800000, '2월 급여', '2026-02-01', 'INCOME', 1, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (150000, '블로그 수익', '2026-02-05', 'INCOME', 2, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (12000, '예금 이자', '2026-02-10', 'INCOME', 3, 1, NOW());

-- 지출 - 식비
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (45000, '주말 외식 (삼겹살)', '2026-02-01', 'EXPENSE', 5, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (152000, '마트 장보기', '2026-02-02', 'EXPENSE', 5, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (8500, '점심 (회사 근처)', '2026-02-03', 'EXPENSE', 5, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (32000, '배달음식 (치킨)', '2026-02-04', 'EXPENSE', 5, 2, NOW());

-- 지출 - 교통비
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (55000, '교통카드 충전', '2026-02-01', 'EXPENSE', 6, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (45000, '교통카드 충전', '2026-02-01', 'EXPENSE', 6, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (68000, '주유비', '2026-02-03', 'EXPENSE', 6, 1, NOW());

-- 지출 - 주거비
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (850000, '월세', '2026-02-01', 'EXPENSE', 7, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (125000, '관리비', '2026-02-01', 'EXPENSE', 7, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (45000, '전기요금', '2026-02-02', 'EXPENSE', 7, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (18000, '가스요금', '2026-02-02', 'EXPENSE', 7, 2, NOW());

-- 지출 - 통신비
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (65000, '휴대폰 요금', '2026-02-03', 'EXPENSE', 8, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (55000, '휴대폰 요금', '2026-02-03', 'EXPENSE', 8, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (35000, '인터넷 요금', '2026-02-03', 'EXPENSE', 8, 1, NOW());

-- 지출 - 문화/여가
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (28000, '영화 관람 (2인)', '2026-02-04', 'EXPENSE', 11, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (17900, '넷플릭스 구독', '2026-02-01', 'EXPENSE', 11, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (45000, '헬스장 회원권', '2026-02-01', 'EXPENSE', 11, 1, NOW());

-- 지출 - 의류/미용
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (15000, '미용실', '2026-02-02', 'EXPENSE', 12, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (85000, '미용실 (염색)', '2026-02-02', 'EXPENSE', 12, 2, NOW());

-- 지출 - 생활용품
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (32000, '세제/휴지 등', '2026-02-02', 'EXPENSE', 13, 2, NOW());

-- 지출 - 경조사
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (100000, '친구 결혼 축의금', '2026-02-04', 'EXPENSE', 14, 1, NOW());

-- 테스트 거래 데이터 (2026년 1월) - 이전 달 데이터
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (4500000, '1월 급여', '2026-01-01', 'INCOME', 1, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (3800000, '1월 급여', '2026-01-01', 'INCOME', 1, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (850000, '월세', '2026-01-01', 'EXPENSE', 7, 1, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (520000, '마트/식비', '2026-01-15', 'EXPENSE', 5, 2, NOW());
INSERT INTO transaction (amount, description, date, type, category_id, member_id, created_at)
VALUES (200000, '설날 용돈', '2026-01-28', 'EXPENSE', 14, 1, NOW());
