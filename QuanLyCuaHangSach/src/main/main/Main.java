package main.main;

import java.time.LocalDate;
import java.util.Scanner;

public class Main {
    private static final Scanner sc = new Scanner(System.in);
    private static final QuanLyKho qlKho = new QuanLyKho();
    private static final QuanLySanPham qlSP = new QuanLySanPham();
    private static final QuanLyNhanVien qlNV = new QuanLyNhanVien();
    private static final QuanLyKhachHang qlKH = new QuanLyKhachHang();
    private static final QuanLyHoaDon qlHD = new QuanLyHoaDon();

    public static void main(String[] args) {
        int choice;
        do {
            System.out.println("\n========== HỆ THỐNG QUẢN LÝ CỬA HÀNG SÁCH ==========");
            System.out.println("1. Quản lý sản phẩm");
            System.out.println("2. Quản lý kho");
            System.out.println("3. Quản lý nhân viên");
            System.out.println("4. Quản lý khách hàng");
            System.out.println("5. Quản lý hóa đơn");
            System.out.println("0. Thoát chương trình");
            System.out.print("Chọn chức năng: ");
            choice = Integer.parseInt(sc.nextLine());

            switch (choice) {
                case 1 -> menuSanPham();
                case 2 -> menuKho();
                case 3 -> menuNhanVien();
                case 4 -> menuKhachHang();
                case 5 -> menuHoaDon();
                case 0 -> System.out.println("Thoát chương trình. Tạm biệt!");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);
    }

    // MENU SẢN PHẨM
    private static void menuSanPham() {
        int ch;
        do {
            System.out.println("\n----- QUẢN LÝ SẢN PHẨM -----");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Tìm sản phẩm");
            System.out.println("5. Xuất danh sách sản phẩm");
            System.out.println("6. Ghi dữ liệu ra file");
            System.out.println("7. Đọc dữ liệu từ file");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> qlSP.themSanPham();
                case 2 -> qlSP.suaSanPham();
                case 3 -> qlSP.xoaSanPham();
                case 4 -> qlSP.timSanPham();
                case 5 -> qlSP.xuatDanhSach();
                case 6 -> qlSP.ghivaoFile();
                case 7 -> qlSP.doctuFile();
                case 0 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (ch != 0);
    }

    // MENU KHO
    private static void menuKho() {
        int ch;
        do {
            System.out.println("\n----- QUẢN LÝ KHO -----");
            System.out.println("1. Thêm sản phẩm vào kho");
            System.out.println("2. Sửa thông tin sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Tìm sản phẩm theo mã");
            System.out.println("5. Xuất danh sách kho");
            System.out.println("6. Thống kê dữ liệu");
            System.out.println("7. Ghi dữ liệu vào file");
            System.out.println("8. Đọc dữ liệu từ file");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            ch = Integer.parseInt(sc.nextLine());

            switch (ch) {
                case 1 -> {
                    System.out.print("Nhập mã kho: ");
                    String maKho = sc.nextLine();
                    System.out.print("Tên kho: ");
                    String tenKho = sc.nextLine();
                    String diaChi = sc.nextLine();
                    System.out.print("Mã sản phẩm: ");
                    String maSP = sc.nextLine();
                    System.out.print("Tên sản phẩm: ");
                    String tenSP = sc.nextLine();
                    System.out.print("Loại sản phẩm: ");
                    String loaiSP = sc.nextLine();
                    System.out.print("Số lượng: ");
                    int soLuong = Integer.parseInt(sc.nextLine());
                    ChiTietKho ctk = new ChiTietKho(maKho, tenKho, diaChi, maSP, tenSP, soLuong, LocalDate.now(), loaiSP);
                    qlKho.them(ctk);
                }
                case 2 -> {
                    System.out.print("Nhập mã sản phẩm cần sửa: ");
                    String maSP = sc.nextLine();
                    ChiTietKho sp = qlKho.tim(maSP);
                    if (sp != null) {
                        System.out.print("Tên mới: ");
                        sp.setTenSP(sc.nextLine());
                        System.out.print("Loại mới: ");
                        sp.setLoaiSP(sc.nextLine());
                        System.out.print("Số lượng mới: ");
                        sp.setSoLuong(Integer.parseInt(sc.nextLine()));
                        qlKho.sua(sp);
                    } else System.out.println("Không tìm thấy sản phẩm!");
                }
                case 3 -> {
                    System.out.print("Nhập mã sản phẩm cần xóa: ");
                    String maSP = sc.nextLine();
                    ChiTietKho sp = qlKho.tim(maSP);
                    if (sp != null) qlKho.xoa(sp);
                    else System.out.println("Không tìm thấy sản phẩm!");
                }
                case 4 -> {
                    System.out.print("Nhập mã sản phẩm cần tìm: ");
                    String maSP = sc.nextLine();
                    ChiTietKho sp = qlKho.tim(maSP);
                    System.out.println(sp != null ? sp : "Không tìm thấy!");
                }
                case 5 -> qlKho.xuat();
                case 6 -> qlKho.thongKe();
                case 7 -> qlKho.ghivaoFile();
                case 8 -> qlKho.doctuFile();
                case 0 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (ch != 0);
    }

    // MENU NHÂN VIÊN
    private static void menuNhanVien() {
        int ch;
        do {
            System.out.println("\n----- QUẢN LÝ NHÂN VIÊN -----");
            System.out.println("1. Thêm nhân viên");
            System.out.println("2. Sửa thông tin");
            System.out.println("3. Xóa nhân viên");
            System.out.println("4. Xem danh sách");
            System.out.println("5. Ghi/Đọc file");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> qlNV.themNhanVien();
                case 2 -> qlNV.suaNhanVien();
                case 3 -> qlNV.xoaNhanVien();
                case 4 -> qlNV.xuatDanhSach();
                case 5 -> {
                    qlNV.ghivaoFile();
                    qlNV.doctuFile();
                }
                case 0 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (ch != 0);
    }

    // MENU KHÁCH HÀNG
    private static void menuKhachHang() {
        int ch;
        do {
            System.out.println("\n----- QUẢN LÝ KHÁCH HÀNG -----");
            System.out.println("1. Thêm khách hàng");
            System.out.println("2. Xóa khách hàng");
            System.out.println("3. Tìm khách hàng");
            System.out.println("4. Xuất danh sách");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> qlKH.themKhachHang();
                case 2 -> qlKH.xoaKhachHang();
                case 3 -> qlKH.timKhachHang();
                case 4 -> qlKH.xuatDanhSach();
                case 0 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (ch != 0);
    }

    // MENU HÓA ĐƠN
    private static void menuHoaDon() {
        int ch;
        do {
            System.out.println("\n----- QUẢN LÝ HÓA ĐƠN -----");
            System.out.println("1. Lập hóa đơn mới");
            System.out.println("2. Tìm hóa đơn");
            System.out.println("3. Xuất danh sách hóa đơn");
            System.out.println("4. Thống kê doanh thu");
            System.out.println("0. Quay lại");
            System.out.print("Chọn: ");
            ch = Integer.parseInt(sc.nextLine());
            switch (ch) {
                case 1 -> qlHD.lapHoaDon();
                case 2 -> qlHD.timHoaDon();
                case 3 -> qlHD.xuatDanhSach();
                case 4 -> qlHD.thongKeDoanhThu();
                case 0 -> System.out.println("Quay lại menu chính.");
                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (ch != 0);
    }
}
