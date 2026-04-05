public class B1_SS01_IT210 {

    /*
    Đoạn code lỗi
    public RechargeService() {
    this.gateway = new InternalPaymentGateway();
    Giải thích:
    Việc khởi tạo InternalPaymentGateway trực tiếp trong RechargeService làm class phụ thuộc chặt vào một implementation cụ thể, vi phạm nguyên lý IoC vì không để container quản lý dependency. Điều này làm giảm tính linh hoạt, khó mở rộng và khó kiểm thử của ứng dụng.
    }
     */
}
