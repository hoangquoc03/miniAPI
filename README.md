# API Project

REST API được xây dựng bằng Java, Spring Boot, Spring Data JPA và PostgreSQL.

## 1. Công nghệ sử dụng

- Java 21
- Spring Boot 3.4.1
- Gradle
- Spring Data JPA
- PostgreSQL 16
- Hibernate

## 2. Yêu cầu môi trường

Cài đặt các công cụ sau:

- JDK 21
- PostgreSQL 16 trở lên
- IntelliJ IDEA (khuyến nghị)

Kiểm tra Java:

```powershell
java -version
```

## 3. Cấu hình database

Mở file:

`src/main/resources/application.properties`

Cấu hình kết nối PostgreSQL:

```properties
spring.datasource.url=jdbc:postgresql://localhost:5432/recruitment_db
spring.datasource.username=YOUR_DB_USERNAME
spring.datasource.password=YOUR_DB_PASSWORD

spring.datasource.driver-class-name=org.postgresql.Driver

spring.jpa.hibernate.ddl-auto=update
spring.jpa.show-sql=true
spring.jpa.properties.hibernate.format_sql=true

server.port=8081
```

Lưu ý:
- Thay username và password bằng tài khoản PostgreSQL thực tế.
- Thay port và database name nếu cấu hình PostgreSQL của bạn khác.
- Không đưa mật khẩu database thật lên GitHub.

## 4. Chạy project

Mở Terminal tại thư mục gốc project.

Trên Windows:

```powershell
.\gradlew.bat clean
.\gradlew.bat bootRun
```

Nếu chạy thành công, ứng dụng sẽ hoạt động tại:

`http://localhost:8081`

## 5. Tạo bảng database

Hiện tại project sử dụng Hibernate để tự cập nhật cấu trúc bảng thông qua:

```properties
spring.jpa.hibernate.ddl-auto=update
```

Khi tạo Entity mới, Hibernate có thể tự tạo bảng tương ứng khi ứng dụng khởi động.

### Nếu muốn tạo bảng bằng SQL

Tạo file:

`src/main/resources/schema.sql`

Ví dụ minh họa:

```sql
CREATE TABLE IF NOT EXISTS example_table (
    id BIGSERIAL PRIMARY KEY,
    name VARCHAR(255) NOT NULL,
    created_at TIMESTAMP DEFAULT CURRENT_TIMESTAMP
);
```

Đây là bảng mẫu; cần thay bằng các bảng và cột thực tế của project.

Nếu sử dụng `schema.sql` để quản lý việc tạo bảng, cấu hình:

```properties
spring.sql.init.mode=always
spring.jpa.hibernate.ddl-auto=validate
```

Không nên đồng thời để Hibernate tự cập nhật schema và dùng SQL script để quản lý cùng một cấu trúc bảng.

**Lưu ý:** Project hiện không sử dụng Flyway Migration.

## 6. Ví dụ request API

Có thể sử dụng Postman hoặc curl để kiểm thử API.

Ví dụ cấu trúc request POST:

```http
POST http://localhost:8081/api/example
Content-Type: application/json
```

Request body:

```json
{
  "name": "Example",
  "description": "Test API request"
}
```

Ví dụ response:

```json
{
  "id": 1,
  "name": "Example",
  "description": "Test API request"
}
```

Đây là ví dụ minh họa. Cần thay endpoint, request body và response theo Controller và DTO thực tế của project.

## 7. Cấu trúc project

```text
API/
├── src/
│   ├── main/
│   │   ├── java/
│   │   │   └── org/example/api/
│   │   │       └── ApiApplication.java
│   │   └── resources/
│   │       ├── application.properties
│   │       └── schema.sql
│   └── test/
├── build.gradle
├── settings.gradle
├── gradlew
├── gradlew.bat
└── README.md
```

## 8. Kiểm tra trạng thái ứng dụng

Sau khi chạy project, kiểm tra log Terminal.

Nếu thấy thông báo:

```text
Tomcat started on port 8081
Started ApiApplication
```

Có nghĩa là Spring Boot đã khởi động thành công.
