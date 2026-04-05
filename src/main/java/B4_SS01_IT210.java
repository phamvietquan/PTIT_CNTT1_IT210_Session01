public class B4_SS01_IT210 {
    /*
            1. Phân tích yêu cầu
                Hệ thống Cyber Center cần gửi thông báo trừ tiền thành công cho khách hàng thông qua hai kênh:
                Email
                SMS
                Tuy nhiên, dịch vụ SMS có thể gặp sự cố (mất kết nối), nên hệ thống cần đảm bảo:
                Không bị crash Có khả năng xử lý lỗi và fallback
            2. Các giải pháp Dependency Injection
                Giải pháp 1: Constructor Injection
                Tiêm dependency thông qua constructor
                Các dependency được khai báo rõ ràng và có thể sử dụng từ khi object được tạo
                Giải pháp 2: Field Injection
                Tiêm dependency trực tiếp vào biến thông qua annotation @Autowired
                Không cần constructor
            3. Bảng so sánh
                Tiêu chí	Constructor Injection	Field Injection
                Tuân thủ IoC	    Tốt	                Trung bình
                Rõ dependency	    Rõ ràng	            Bị ẩn
                Tính bất biến	Có (dùng final)	        Không
                Dễ kiểm thử	    Dễ (mock được)	        Khó
                Nguy cơ null	    Không	                Có
                Bảo trì	Tốt	Kém
            4. Xử lý lỗi (bẫy dữ liệu)
                Khi dịch vụ SMS bị lỗi, hệ thống cần fallback:
                Thử gửi SMS
                Nếu lỗi → chuyển sang gửi Email
                Điều này giúp đảm bảo hệ thống vẫn hoạt động ổn định.

            5. Lựa chọn giải pháp
                Chọn: Constructor Injection
                Lý do:
                Đảm bảo dependency luôn tồn tại (không null)
                Dễ test và mock
                Rõ ràng kiến trúc hệ thống
                Phù hợp với hệ thống có service bên ngoài (SMS dễ lỗi)
     */
}
