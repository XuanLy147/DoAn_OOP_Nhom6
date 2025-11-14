package main.main;

import main.model.HoaDon;
import main.model.KhachHang;
import main.model.NhanVienKho;
import main.model.PhieuNhap;
import main.model.SanPham;
import main.service.QuanLyHoaDon;
import main.service.QuanLyKhachHang;
import main.service.QuanLyNhanVien;
import main.service.QuanLyPhieuNhap;
import main.service.QuanLySanPham;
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
                    System.out.println("Nhap ma hoa don");
                    String mahd = scanner.sc.nextLine();
                    System.out.println("Nhap ngay lap don");
                    String ngaylaphd = scanner.sc.nextLine();
                    System.out.println("Nhap ma nhan vien lam don");
                    String manv = scanner.sc.nextLine();
                    System.out.println("Nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    HoaDon hd = new HoaDon(mahd, ngaylaphd, manv, makh);
                    QuanLyHoaDon qlhd = new QuanLyHoaDon();
                    qlhd.them(hd);
                    qlhd.ghivaoFile();
                    // HoaDon.them(); HoaDon.ghivaoFile();

                }
                case 2 -> {
                    QuanLyHoaDon qlhd = new QuanLyHoaDon();
                    qlhd.doctuFile();
                    System.out.println("Nhap ma hoa don");
                    String mahd = scanner.sc.nextLine();
                    qlhd.tim(mahd);
                    // HoaDon.doctuFile(); HoaDon.tim();

                }
                case 3 -> {
                    QuanLyHoaDon qlhd = new QuanLyHoaDon();
                    qlhd.doctuFile();
                    qlhd.xuat();
                    qlhd.thongKe();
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
                case 1 -> {
                    QuanLySanPham qlsp = new QuanLySanPham();
                    qlsp.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai khach hang ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia khach hang ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    qlsp.them(sp);
                    qlsp.ghivaoFile();
                    // SanPham.them(); SanPham.ghivaoFile();
                }
                case 2 -> {
                    QuanLySanPham qlsp = new QuanLySanPham();
                    qlsp.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai khach hang ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia khach hang ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    qlsp.sua(sp);
                    qlsp.ghivaoFile();
                    // SanPham.sua(); SanPham.ghivaoFile();
                }
                case 3 -> {
                    QuanLySanPham qlsp = new QuanLySanPham();
                    qlsp.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai khach hang ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia khach hang ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    qlsp.xoa(sp);
                    qlsp.ghivaoFile();
                    // SanPham.xoa(); SanPham.ghivaoFile();
                }
                case 4 -> {
                    QuanLySanPham qlsp = new QuanLySanPham();
                    qlsp.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String masp = scanner.sc.nextLine();
                    System.out.println(qlsp.tim(masp));

                    // SanPham.doctuFile(); SanPham.tim();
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
                case 1 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tenkh = scanner.sc.nextLine();
                    System.out.println("nhap so dien thoai khach hang ");
                    double sdt = scanner.sc.nextDouble();
                    System.out.println("nhap dia chi khach hang ");
                    String diachi = scanner.sc.nextLine();
                    System.out.println("nhap diem tich luy cua khach hang ");
                    double diemtichluy = scanner.sc.nextDouble();
                    KhachHang kh = new KhachHang(makh, tenkh, sdt, diachi, diemtichluy);
                    qlkh.them(kh);
                    qlkh.ghivaoFile();
                    // KhachHang.them(); KhachHang.ghivaoFile();
                }
                case 2 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tenkh = scanner.sc.nextLine();
                    System.out.println("nhap so dien thoai khach hang ");
                    double sdt = scanner.sc.nextDouble();
                    System.out.println("nhap dia chi khach hang ");
                    String diachi = scanner.sc.nextLine();
                    System.out.println("nhap diem tich luy cua khach hang ");
                    double diemtichluy = scanner.sc.nextDouble();
                    KhachHang kh = new KhachHang(makh, tenkh, sdt, diachi, diemtichluy);
                    qlkh.sua(kh);
                    qlkh.ghivaoFile();
                    // KhachHang.sua(); KhachHang.ghivaoFile();
                }
                case 3 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    System.out.println("nhap ten khach hang ");
                    String tenkh = scanner.sc.nextLine();
                    System.out.println("nhap so dien thoai khach hang ");
                    double sdt = scanner.sc.nextDouble();
                    System.out.println("nhap dia chi khach hang ");
                    String diachi = scanner.sc.nextLine();
                    System.out.println("nhap diem tich luy cua khach hang ");
                    double diemtichluy = scanner.sc.nextDouble();
                    KhachHang kh = new KhachHang(makh, tenkh, sdt, diachi, diemtichluy);
                    qlkh.xoa(kh);
                    qlkh.ghivaoFile();
                    // KhachHang.xoa(); KhachHang.ghivaoFile();
                }
                case 4 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    System.out.println("nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    System.out.println(qlkh.tim(makh));
                    // KhachHang.doctuFile(); KhachHang.tim();
                }
                case 5 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    qlkh.xuat();
                    // KhachHang.doctuFile(); KhachHang.xuat();
                }
                case 6 -> {
                    QuanLyKhachHang qlkh = new QuanLyKhachHang();
                    qlkh.doctuFile();
                    qlkh.thongKe();
                    // KhachHang.doctuFile(); KhachHang.thongke();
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
                case 1 -> {
                    QuanLyPhieuNhap qlpn = new QuanLyPhieuNhap();
                    qlpn.doctuFile();
                    System.out.println("nhap ma phieu nhap ");
                    String mapn = scanner.sc.nextLine();
                    System.out.println("nhap ma nhan vien lam phieu ");
                    String manv = scanner.sc.nextLine();
                    System.out.println("nhap ngay nhap ");
                    String ngaynhap = scanner.sc.nextLine();
                    PhieuNhap pn = new PhieuNhap(mapn, manv, ngaynhap);
                    qlpn.them(pn);
                    qlpn.ghivaoFile();
                    // PhieuNhap.them(); PhieuNhap.ghivaoFile();
                }
                case 2 -> {
                    QuanLyPhieuNhap qlpn = new QuanLyPhieuNhap();
                    qlpn.doctuFile();
                    System.out.println("nhap ma phieu nhap ");
                    String mapn = scanner.sc.nextLine();
                    System.out.println(qlpn.tim(mapn));
                    // PhieuNhap.doctuFile(); PhieuNhap.tim();
                }
                case 3 -> {
                    QuanLyPhieuNhap qlpn = new QuanLyPhieuNhap();
                    qlpn.doctuFile();
                    qlpn.xuat();
                    qlpn.thongKe();
                    // PhieuNhap.doctuFile(); PhieuNhap.xuat(); PhieuNhap.thongke();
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
                case 1 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    System.out.println("nhap ma nhan vien ");
                    String manv = scanner.sc.nextLine();
                    System.out.println("nhap ten nhan vien ");
                    String tennv = scanner.sc.nextLine();
                    System.out.println("nhap ngay sinh nhan vien ");
                    String ngaysinh = scanner.sc.nextLine();
                    System.out.println("muon them nhan vien kho hay thu ngan (nhap kho/thu ngan)");
                    String choice = scanner.sc.nextLine();
                    if (choice.equals("kho")) {
                        System.out.println("nhap he so nang nhoc ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvk = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.them(nvk);
                        
                    }
                    if (choice.equals("thu ngan")) {
                        System.out.println("nhap so ngay nghi ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvtn = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.them(nvtn);
                        
                    }
                    qlnv.ghivaoFile();
                    // NhanVien.them(); NhanVien.ghivaoFile();
                }
                case 2 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    System.out.println("nhap ma nhan vien ");
                    String manv = scanner.sc.nextLine();
                    System.out.println("nhap ten nhan vien ");
                    String tennv = scanner.sc.nextLine();
                    System.out.println("nhap ngay sinh nhan vien ");
                    String ngaysinh = scanner.sc.nextLine();
                    System.out.println("muon them nhan vien kho hay thu ngan (nhap kho/thu ngan)");
                    String choice = scanner.sc.nextLine();
                    if (choice.equals("kho")) {
                        System.out.println("nhap he so nang nhoc ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvk = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.sua(nvk);
                    }
                    if (choice.equals("thu ngan")) {
                        System.out.println("nhap so ngay nghi ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvtn = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.sua(nvtn);
                    }
                    qlnv.ghivaoFile();
                        // NhanVien.sua(); NhanVien.ghivaoFile();
                }
                case 3 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    System.out.println("nhap ma nhan vien ");
                    String manv = scanner.sc.nextLine();
                    System.out.println("nhap ten nhan vien ");
                    String tennv = scanner.sc.nextLine();
                    System.out.println("nhap ngay sinh nhan vien ");
                    String ngaysinh = scanner.sc.nextLine();
                    System.out.println("muon them nhan vien kho hay thu ngan (nhap kho/thu ngan)");
                    String choice = scanner.sc.nextLine();
                    if (choice.equals("kho")) {
                        System.out.println("nhap he so nang nhoc ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvk = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.xoa(nvk);
                    }
                    if (choice.equals("thu ngan")) {
                        System.out.println("nhap so ngay nghi ");
                        double hesonangnhoc = scanner.sc.nextDouble();
                        NhanVienKho nvtn = new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
                        qlnv.xoa(nvtn);
                    }
                    qlnv.ghivaoFile();
                    // NhanVien.xoa(); NhanVien.ghivaoFile();
                }
                case 4 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    System.out.println("nhap tieu chi tim");
                    String tieuchi = scanner.sc.nextLine();
                    System.out.println(qlnv.tim(tieuchi));
                    
                    // NhanVien.doctuFile(); NhanVien.tim();
                }
                case 5 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    qlnv.xuat();
                    // NhanVien.doctuFile(); NhanVien.xuat();
                }
                case 6 -> {
                    QuanLyNhanVien qlnv = new QuanLyNhanVien();
                    qlnv.doctuFile();
                    qlnv.thongKe();
                    // NhanVien.doctuFile(); NhanVien.thongke();
                }
                case 0 ->
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }
}
