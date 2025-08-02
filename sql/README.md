# SQL 스크립트 가이드

이 폴더에는 Cache 프로젝트의 데이터베이스 초기화 및 더미 데이터 생성을 위한 SQL 스크립트들이 있습니다.

## 파일 목록

### 1. create_member_table.sql
- **목적**: Members 테이블 생성
- **사용법**: 테이블이 존재하지 않는 경우에만 생성
- **특징**: 
  - 자동 증가 ID
  - username, email에 UNIQUE 제약 조건
  - 생성/수정 시간 자동 관리
  - 검색 성능을 위한 인덱스 추가

### 2. insert_member_dummy_data.sql
- **목적**: 10개의 회원 더미 데이터 생성
- **포함 데이터**: 
  - 한글/영문 이름이 혼합된 10명의 회원
  - 유니크한 username과 email
  - 현재 시간으로 설정된 생성/수정 시간

## 사용 방법

### Docker Compose를 사용하는 경우

1. **MySQL 컨테이너 실행**
   ```bash
   docker-compose up mysql
   ```

2. **MySQL 컨테이너에 접속**
   ```bash
   docker-compose exec mysql mysql -u itcms -p cache_db
   # 패스워드: itcms1234
   ```

3. **SQL 스크립트 실행**
   ```sql
   -- 테이블 생성
   source /path/to/sql/create_member_table.sql;
   
   -- 더미 데이터 삽입
   source /path/to/sql/insert_member_dummy_data.sql;
   ```

### 로컬 MySQL을 사용하는 경우

```bash
# MySQL 로그인
mysql -u itcms -p cache_db

# SQL 파일 실행
mysql> source /Users/sangwoo/Desktop/github/sideproject/cache/sql/create_member_table.sql;
mysql> source /Users/sangwoo/Desktop/github/sideproject/cache/sql/insert_member_dummy_data.sql;
```

### 명령줄에서 직접 실행

```bash
# 테이블 생성
mysql -u itcms -p cache_db < sql/create_member_table.sql

# 더미 데이터 삽입
mysql -u itcms -p cache_db < sql/insert_member_dummy_data.sql
```

## 더미 데이터 목록

| ID | Username | Email | Name |
|----|----------|-------|------|
| 1 | john_doe | john.doe@example.com | 홍길동 |
| 2 | jane_smith | jane.smith@example.com | 김영희 |
| 3 | mike_johnson | mike.johnson@example.com | 박철수 |
| 4 | sarah_wilson | sarah.wilson@example.com | 이미경 |
| 5 | david_brown | david.brown@example.com | 최민수 |
| 6 | lisa_davis | lisa.davis@example.com | 정수연 |
| 7 | tom_garcia | tom.garcia@example.com | 강동현 |
| 8 | amy_martinez | amy.martinez@example.com | 윤서현 |
| 9 | chris_lee | chris.lee@example.com | 서준혁 |
| 10 | emma_taylor | emma.taylor@example.com | 한지민 |

## API 테스트

더미 데이터를 삽입한 후 다음 API로 테스트할 수 있습니다:

```bash
# 회원 조회 테스트
curl http://localhost:8085/api/members/1
curl http://localhost:8085/api/members/2
# ... 1~10까지 테스트 가능

# 존재하지 않는 회원 테스트
curl http://localhost:8085/api/members/999
```

## Swagger UI에서 테스트

1. Swagger UI 접속: http://localhost:8085/swagger-ui/index.html
2. `/api/members/{id}` 엔드포인트 선택
3. ID 파라미터에 1~10 사이의 값 입력하여 테스트

## 주의사항

- `insert_member_dummy_data.sql`은 중복 실행 시 UNIQUE 제약 조건 위반 에러가 발생할 수 있습니다
- 기존 데이터를 삭제하고 다시 삽입하려면 파일 상단의 DELETE 문 주석을 해제하세요
- Spring Boot의 `hibernate.ddl-auto=update` 설정으로 인해 테이블은 자동으로 생성되므로, `create_member_table.sql`은 선택적으로 사용하세요