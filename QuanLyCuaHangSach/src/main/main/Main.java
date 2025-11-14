package main.main;

import main.model.*;
import main.service.*;
import main.util.*;
import java.time.format.DateTimeFormatter;

public class Main {
    private static QuanLyHoaDon qlhd = new QuanLyHoaDon();
    private static QuanLyPhieuNhap qlpn = new QuanLyPhieuNhap();
    private static QuanLyChiTietKho qlctKho = new QuanLyChiTietKho();
    private static QuanLySanPham qlsp = new QuanLySanPham();
    private static QuanLyKhachHang qlkh = new QuanLyKhachHang();
    private static QuanLyNhanVien qlnv = new QuanLyNhanVien();

    private static final DateTimeFormatter dtf = DateTimeFormatter.ofPattern("dd/MM/yyyy");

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
            System.out.print("Chọn chức năng: ");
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
            System.out.println("2. Thêm chi tiết vào hóa đơn mới");
            System.out.println("3. Tìm và xem chi tiết hoá đơn");
            System.out.println("4. Xem toàn bộ hóa đơn");
            System.out.println("5. Thống kê hoá đơn");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {
                    System.out.println("--- Thêm Hóa Đơn Mới ---");
                    System.out.print("Nhập mã hóa đơn: ");
                    String maHD = scanner.sc.nextLine();

                    if (qlhd.tim(maHD) != null) {
                        System.out.println("Lỗi: Mã hóa đơn " + maHD + " đã tồn tại!");
                        return;
                    }

                    System.out.print("Nhập mã nhân viên: ");
                    String maNV = scanner.sc.nextLine();
                    System.out.print("Nhập mã khách hàng: ");
                    String maKH = scanner.sc.nextLine();
                    String ngayLap = java.time.LocalDate.now().format(dtf).toString();

                    HoaDon hdMoi = new HoaDon(maHD, ngayLap, maNV, maKH);
                    qlhd.them(hdMoi);
                    System.out.println(
                            "Đã thêm hóa đơn " + maHD + " (chưa có sản phẩm). Vui lòng chọn '2' để thêm sản phẩm.");
                }
                case 2 -> {
                    System.out.println("--- Thêm Chi Tiết Sản Phẩm Vào Hóa Đơn ---");
                    System.out.print("Nhập mã hóa đơn cần thêm sản phẩm vào: ");
                    String maHD = scanner.sc.nextLine();

                    if (qlhd.tim(maHD) == null) {
                        System.out.println("Lỗi: Không tìm thấy hóa đơn " + maHD);
                        return;
                    }

                    System.out.print("Nhập mã sản phẩm: ");
                    String maSP = scanner.sc.nextLine();
                    SanPham sp = qlsp.tim(maSP);
                    String tenSP = sp.getTenSP();
                    double donGia = sp.getGia();

                    System.out.print("Nhập số lượng: ");
                    int soLuong = scanner.sc.nextInt();
                    scanner.sc.nextLine();

                    ChiTietHoaDon ctMoi = new ChiTietHoaDon(maHD, maSP, tenSP, soLuong, donGia);
                    qlhd.themChiTietVaoHoaDon(maHD, ctMoi, qlctKho);
                }
                case 3 -> {
                    System.out.println("--- Tìm Hóa Đơn ---");
                    System.out.print("Nhập mã hóa đơn cần tìm: ");
                    String maHD = scanner.sc.nextLine();
                    qlhd.inMotHoaDon(maHD);
                }
                case 4 -> {
                    qlhd.xuat();
                }
                case 5 -> {
                    System.out.println("--- Thống Kê Số Hóa Đơn Và Tổng Doanh Thu ---");
                    qlhd.thongKe();
                }
                case 0 -> {
                    qlhd.ghivaoFile();
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                }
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
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai san pham: ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia san pham: ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    qlsp.them(sp);
                }
                case 2 -> {
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai san pham: ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia san pham: ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    qlsp.sua(sp);
                }
                case 3 -> {
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap loai san pham: ");
                    String loaisp = scanner.sc.nextLine();
                    System.out.println("nhap gia san pham: ");
                    double gia = scanner.sc.nextDouble();
                    SanPham sp = new SanPham(loaisp, masp, tensp, gia);
                    int tonKho = qlctKho.kiemTraTonKho(masp);
                    if (tonKho > 0) {
                        System.out.println("Lỗi: Không thể xóa SP " + masp + " vì vẫn còn tồn kho (" + tonKho + ").");
                        System.out.println("Vui lòng xử lý (thanh lý/xả) tồn kho trước khi xóa.");
                        break;
                    }
                    qlsp.xoa(sp);
                }
                case 4 -> {
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println(qlsp.tim(masp).toString());
                }
                case 0 -> {
                    qlsp.ghivaoFile();
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                }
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
                }
                case 2 -> {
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
                }
                case 3 -> {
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
                }
                case 4 -> {
                    System.out.println("nhap ma khach hang ");
                    String makh = scanner.sc.nextLine();
                    System.out.println(qlkh.tim(makh));
                }
                case 5 -> {
                    qlkh.xuat();
                }
                case 6 -> {
                    System.out.println("--- Thống kê tổng số khách hàng ---");
                    qlkh.thongKe();
                }
                case 0 -> {
                    qlkh.ghivaoFile();
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                }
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
            System.out.println("1. Thêm chi tiết kho");
            System.out.println("2. Sửa chi tiết kho");
            System.out.println("3. Xoá chi tiết kho");
            System.out.println("4. Tìm chi tiết kho");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();
            switch (c) {
                case 1 -> {
                    System.out.println("nhap ma kho: ");
                    String makho = scanner.sc.nextLine();
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap so luong: ");
                    int soluong = scanner.sc.nextInt();
                    ChiTietKho ctk = new ChiTietKho(makho, masp, tensp, soluong);
                    qlctKho.them(ctk);
                }
                case 2 -> {
                    System.out.println("nhap ma kho: ");
                    String makho = scanner.sc.nextLine();
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap so luong: ");
                    int soluong = scanner.sc.nextInt();
                    ChiTietKho ctk = new ChiTietKho(makho, masp, tensp, soluong);
                    qlctKho.sua(ctk);
                }
                case 3 -> {
                    System.out.println("nhap ma kho: ");
                    String makho = scanner.sc.nextLine();
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    System.out.println("nhap ten san pham: ");
                    String tensp = scanner.sc.nextLine();
                    System.out.println("nhap so luong: ");
                    int soluong = scanner.sc.nextInt();
                    ChiTietKho ctk = new ChiTietKho(makho, masp, tensp, soluong);
                    qlctKho.xoa(ctk);
                }
                case 4 -> {
                    System.out.println("nhap ma san pham: ");
                    String masp = scanner.sc.nextLine();
                    qlctKho.tim(masp);
                }
                case 5 -> {
                    System.out.println("--- Toàn bộ tồn kho ---");
                    qlctKho.xuat(); // (Giả sử bro có hàm xuat())
                }
                case 0 -> {
                    qlctKho.ghivaoFile(); // Quan trọng: Lưu file kho khi thoát
                    System.out.println("Đã lưu dữ liệu Kho và quay lại menu chính.");
                }
                default -> System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }

    // ---------------- MENU PHIẾU NHẬP ----------------
    private static void menuPhieuNhap() {
        int c;
        do {
            System.out.println("\n--- MENU QUẢN LÝ PHIẾU NHẬP ---");
            System.out.println("1. Thêm phiếu nhập mới");
            System.out.println("2. Thêm chi tiết vào phiếu nhập mới");
            System.out.println("3. Tìm và xem chi tiết phiếu nhập");
            System.out.println("4. Xem toàn bộ phiếu nhập");
            System.out.println("5. Thống kê phiếu nhập");
            System.out.println("0. Lưu và quay về");
            System.out.print("Chọn: ");
            c = scanner.sc.nextInt();
            scanner.sc.nextLine();

            switch (c) {
                case 1 -> {
                    System.out.println("--- Thêm Phiếu Nhập Mới ---");
                    System.out.print("Nhập mã phiếu nhập: ");
                    String maPN = scanner.sc.nextLine();

                    if (qlpn.tim(maPN) != null) {
                        System.out.println("Lỗi: Mã phiếu nhập " + maPN + " đã tồn tại!");
                        return;
                    }

                    System.out.print("Nhập mã Nhân viên: ");
                    String maNV = scanner.sc.nextLine();
                    String ngayLap = java.time.LocalDate.now().format(dtf).toString();

                    PhieuNhap pnMoi = new PhieuNhap(maPN, maNV, ngayLap);
                    qlpn.them(pnMoi);
                    System.out.println("Đã thêm phiếu nhập " + maPN + ". Vui lòng chọn '2' để thêm sản phẩm.");

                }
                case 2 -> {
                    System.out.println("--- Thêm Chi Tiết Vào Phiếu Nhập ---");
                    System.out.print("Nhập mã phiếu nhập cần thêm sản phẩm: ");
                    String maPN = scanner.sc.nextLine();

                    if (qlpn.tim(maPN) == null) {
                        System.out.println("Lỗi: Không tìm thấy phiếu nhập " + maPN);
                        return;
                    }

                    System.out.print("Nhập mã Sản phẩm: ");
                    String maSP = scanner.sc.nextLine();

                    SanPham sp = qlsp.tim(maSP);
                    String tenSP = sp.getTenSP();
                    System.out.println("Nhập giá nhập sản phẩm: ");
                    double giaNhap = scanner.sc.nextInt();

                    System.out.print("Nhập số lượng nhập: ");
                    int soLuong = scanner.sc.nextInt();
                    scanner.sc.nextLine();

                    ChiTietPhieuNhap ctMoi = new ChiTietPhieuNhap(maPN, maSP, tenSP, soLuong, giaNhap);
                    qlpn.themChiTietVaoPhieuNhap(maPN, ctMoi, qlctKho);
                }
                case 3 -> {
                    System.out.println("--- Tìm Phiếu Nhập ---");
                    System.out.print("Nhập mã phiếu nhập cần tìm: ");
                    String maPN = scanner.sc.nextLine();

                    qlpn.inMotPhieuNhap(maPN);
                }
                case 4 -> {
                    qlpn.xuat();
                }
                case 5 -> {
                    System.out.println("--- Thống Kê Tổng Số Phiếu Nhập Và Tiền Nhập Hàng ---");
                    qlpn.thongKe();
                }
                case 0 -> {
                    qlpn.ghivaoFile();
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                }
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
                }
                case 2 -> {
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
                }
                case 3 -> {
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
                }
                case 4 -> {
                    System.out.println("nhap tieu chi tim");
                    String tieuchi = scanner.sc.nextLine();
                    System.out.println(qlnv.tim(tieuchi).toString());
                }
                case 5 -> {
                    qlnv.xuat();
                }
                case 6 -> {
                    System.out.println("--- Thống kê số lượng nhân viên ---");
                    qlnv.thongKe();
                }
                case 0 -> {
                    qlnv.ghivaoFile();
                    System.out.println("Đã lưu dữ liệu và quay lại menu chính.");
                }
                default ->
                    System.out.println("Chọn sai, vui lòng chọn lại!");
            }

        } while (c != 0);
    }
}
