Phần 1 – Phân tích logic

Với cấu hình hiện tại:

http
.authorizeHttpRequests(authorize -> authorize
.requestMatchers("/").permitAll() // Cho phép truy cập trang chủ
.anyRequest().authenticated() // Mọi request khác đều yêu cầu xác thực
)
requestMatchers("/") → cho phép truy cập công khai trang chủ.
anyRequest().authenticated() → tất cả request khác phải chỉ cần đăng nhập là được, không phân biệt vai trò.

Do đó:

Khi bạn đăng nhập bằng tài khoản user (có role USER), Spring Security thấy /admin/orders không nằm trong danh sách permitAll().
Nó chỉ kiểm tra authenticated(), mà tài khoản user đã đăng nhập → thỏa mãn điều kiện → được phép truy cập.
Nguyên nhân gốc rễ: thiếu quy tắc kiểm tra vai trò ADMIN cho /admin/**.

Kết luận: anyRequest().authenticated() chỉ kiểm tra đăng nhập, không kiểm tra quyền, nên user bình thường vẫn có thể vào /admin/orders.