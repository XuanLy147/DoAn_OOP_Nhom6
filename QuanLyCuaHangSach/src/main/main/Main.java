package main.main;

import main.util.*;

public class Main {

    public static void main(String[] args) {

        int choice;

        do {
            System.out.println("\n===== HỆ THỐNG QUẢN LÝ CỬA HÀNG SÁCH =====");
            System.out.println("1. Quản lý hoá đơn");
            System.out.println("2. Quản lý sản phẩm");
            System.out.println("3. Quản lý khách hàng");
            System.out.println("4. Quản lý kho");
            System.out.println("5. Quản lý phiếu nhập");
            System.out.println("6. Quản lý nhân viên");
            System.out.println("0. Thoát");
            System.out.print("→ Chọn chức năng: ");
            choice = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (choice) {
                case 1 ->
                    menuHoaDon();
                case 2 ->
                    menuSanPham();
                case 3 ->
                    menuKhachHang();
                case 4 ->
                    menuKho();
                case 5 ->
                    menuPhieuNhap();
                case 6 ->
                    menuNhanVien();
                case 0 ->
                    System.out.println("Đang thoát chương trình...");
                default ->
                    System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
        scanner.sc.close();
    }

    // ---------------- MENU HOÁ ĐƠN ----------------
    private static void menuHoaDon() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ HOÁ ĐƠN ---");
            System.out.println("1. Thêm hoá đơn");
            System.out.println("2. Tìm hoá đơn");
            System.out.println("3. Thống kê hoá đơn");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {
                    // HoaDon.them(); HoaDon.ghivaoFile();

                }
                case 2 -> {
                    // HoaDon.doctuFile(); HoaDon.tim();

                }
                case 3 -> {
                    // HoaDon.doctuFile(); HoaDon.xuat(); HoaDon.thongKe();

                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }
        } while (c != 0);
    }

    // ---------------- MENU SẢN PHẨM ----------------
    private static void menuSanPham() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ SẢN PHẨM ---");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xoá sản phẩm");
            System.out.println("4. Tìm sản phẩm");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {// SanPham.them(); SanPham.ghivaoFile();
                }
                case 2 -> {// SanPham.sua(); SanPham.ghivaoFile();
                }
                case 3 -> {// SanPham.xoa(); SanPham.ghivaoFile();
                }
                case 4 -> {// SanPham.doctuFile(); SanPham.tim();
                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }

    // ---------------- MENU KHÁCH HÀNG ----------------
    private static void menuKhachHang() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ KHÁCH HÀNG ---");
            System.out.println("1. Thêm khách hàng");
            System.out.println("2. Sửa khách hàng");
            System.out.println("3. Xoá khách hàng");
            System.out.println("4. Tìm khách hàng");
            System.out.println("5. Xuất khách hàng");
            System.out.println("6. Thống kê khách hàng");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {// KhachHang.them(); KhachHang.ghivaoFile();
                }
                case 2 -> {// KhachHang.sua(); KhachHang.ghivaoFile();
                }
                case 3 -> {// KhachHang.xoa(); KhachHang.ghivaoFile();
                }
                case 4 -> {// KhachHang.doctuFile(); KhachHang.tim();
                }
                case 5 -> {// KhachHang.doctuFile(); KhachHang.xuat();
                }
                case 6 -> {// KhachHang.doctuFile(); KhachHang.thongke();
                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }

    // ---------------- MENU KHO ----------------
    private static void menuKho() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ KHO ---");
            System.out.println("Hiện để trống (chưa triển khai).");
            System.out.println("0. Quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();
        } while (c != 0);
    }

    // ---------------- MENU PHIẾU NHẬP ----------------
    private static void menuPhieuNhap() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ PHIẾU NHẬP ---");
            System.out.println("1. Thêm phiếu nhập");
            System.out.println("2. Tìm phiếu nhập");
            System.out.println("3. Thống kê phiếu nhập");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {// PhieuNhap.them(); PhieuNhap.ghivaoFile();
                }
                case 2 -> {// PhieuNhap.doctuFile(); PhieuNhap.tim();
                }
                case 3 -> {// PhieuNhap.doctuFile(); PhieuNhap.xuat(); PhieuNhap.thongke();
                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }

    // ---------------- MENU NHÂN VIÊN ----------------
    private static void menuNhanVien() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ NHÂN VIÊN ---");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Sửa nhân viên");
            System.out.println("3. Xoá nhân viên");
            System.out.println("4. Tìm nhân viên");
            System.out.println("5. Xuất nhân viên");
            System.out.println("6. Thống kê nhân viên");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {// NhanVien.them(); NhanVien.ghivaoFile();
                }
                case 2 -> {// NhanVien.sua(); NhanVien.ghivaoFile();
                }
                case 3 -> {// NhanVien.xoa(); NhanVien.ghivaoFile();
                }
                case 4 -> {// NhanVien.doctuFile(); NhanVien.tim();
                }
                case 5 -> {// NhanVien.doctuFile(); NhanVien.xuat();
                }
                case 6 -> {// NhanVien.doctuFile(); NhanVien.thongke();
                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }
}
