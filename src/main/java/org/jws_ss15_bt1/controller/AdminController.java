package org.jws_ss15_bt1.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdminController {

    @GetMapping("/")
    public String trangChu() {
        return "Chào mừng đến với SmartRetail Hub";
    }

    @GetMapping("/public/products")
    public String danhSachSanPham() {
        return "Danh sách sản phẩm công khai";
    }

    @GetMapping("/admin/orders")
    public String quanLyDonHang() {
        return "Danh sách đơn hàng - chỉ ADMIN được truy cập";
    }

    @GetMapping("/user/profile")
    public String thongTinNguoiDung() {
        return "Trang thông tin cá nhân";
    }
}