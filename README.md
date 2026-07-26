# CampusLink

대학생들이 스터디와 프로젝트 팀원을 모집할 수 있는 커뮤니티 서비스입니다

## 주요 기능

- 회원가입 및 로그인
- JWT 기반 인증
- 게시글 CRUD
- 게시글 검색 및 페이징
- 댓글 CRUD
- 작성자만 게시글과 댓글 수정·삭제 가능

## 기술 스택

- Java 17
- Spring Boot
- Spring Data JPA
- Spring Security
- JWT
- MySQL
- Gradle

## API

### Auth
- POST /members
- POST /login

### Posts
- POST /posts
- GET /posts
- GET /posts/{id}
- PATCH /posts/{id}
- DELETE /posts/{id}
- PATCH /posts/{id}/close
- GET /posts/search

### Comments
- POST /comments
- GET / commments/{id}
- PATCH /comments/{id}
- DELETE /comments/{id}
