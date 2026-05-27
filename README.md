Phần 1 – Phân tích logic
Client nhận về chuỗi [Movie@3a1b2c3d, ...] thay vì JSON hợp lệ, nguyên nhân gốc rễ nằm ở 2 lỗi chính trong đoạn code hiện tại:

Kiểu trả về của hàm và việc gọi toString(): Phương thức getMovies() đang được khai báo trả về kiểu String và dòng return đang gọi movies.toString().

Cơ chế của Java: Khi gọi .toString() trên một List, Java sẽ gọi hàm toString() của từng phần tử bên trong. Vì class Movie không được ghi đè (override) phương thức toString(), nó sẽ kế thừa phương thức mặc định của class Object. Phương thức này sinh ra chuỗi gồm Tên Class + @ + Mã Hashcode (ví dụ: Movie@3a1b2c3d).

Kết luận: Thay vì để Spring Boot sử dụng thư viện mặc định (như Jackson) để tự động serialize (chuyển đổi) List Object thành định dạng JSON, code hiện tại lại ép nó thành một chuỗi văn bản thông thường bằng Java core. Do đó, frontend không thể parse được dữ liệu.