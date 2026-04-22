Phần 1: Phân tích kỹ thuật

Đặc điểm            | Native Query (SQL)                            | HQL (Hibernate Query Language)
Đối tượng tác động  | Tác động trực tiếp vào Bảng và Cột trong DB   | Tác động vào Class (Entity) và Thuộc tính Java
Cú pháp             | Phụ thuộc vào loại DB (MySQL khác PostgreSQL  | Độc lập với DB, Hibernate tự dịch ra SQL phù hợp
Tính an toàn        Dễ lỗi nếu đổi tên cột trong DB                 |An toàn hơn vì code Java chỉ nhìn thấy tên thuộc tính

2. Tại sao HQL giúp mã nguồn an toàn hơn khi cấu hình Database thay đổi?
   Vì Abstraction đóng vai trò như một lớp trung gian. Nếu đổi tên cột expiry_date trong DB thành expired_at chỉ cần cập nhật lại annotation @Column trong class Medicine.