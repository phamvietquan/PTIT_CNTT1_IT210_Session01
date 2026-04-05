public class B3_SS01_IT210 {
    /*
    Input
        username (String): tên người dùng
        foodName (String): tên món (vd: "Mì xào bò")
        quantity (int): số lượng
    Output
    Thành công:
        Thông báo: "Đặt món thành công"
        Trừ tiền user
        Trừ kho
    Thất bại:
        "Hết hàng" (kho = 0)
        "Không đủ tiền" (balance < giá)
        "Lỗi hệ thống" (exception)

     Luồng xử lý
        - Nhận yêu cầu từ user (username, foodName, quantity)
        - Lấy giá món → tính tổng tiền
        - Kiểm tra tồn kho
            Nếu ≤ 0 → trả về "Hết hàng"
        - Kiểm tra số dư tài khoản
            Nếu < giá → trả về "Không đủ tiền"
        - Nếu hợp lệ:
            Trừ kho
            Trừ tiền
        - Trả về "Đặt món thành công"
    */
}
