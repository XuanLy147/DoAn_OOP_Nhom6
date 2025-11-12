package main.main;

import java.util.Scanner;
import main.model.ChiTietSP;
import main.service.QuanLySanPham;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        QuanLySanPham ql = new QuanLySanPham();
        ql.doctuFile();

        int choice;
        do {
            System.out.println("\n====== MENU QUẢN LÝ SẢN PHẨM ======");
            System.out.println("1. Thêm sản phẩm");
            System.out.println("2. Sửa sản phẩm");
            System.out.println("3. Xóa sản phẩm");
            System.out.println("4. Tìm sản phẩm theo mã");
            System.out.println("5. Xuất danh sách sản phẩm");
            System.out.println("6. Thống kê");
            System.out.println("7. Ghi dữ liệu vào file");
            System.out.println("8. Đọc dữ liệu từ file");
            System.out.println("0. Thoát");
            System.out.print("=> Nhập lựa chọn: ");

            choice = Integer.parseInt(sc.nextLine());
            switch (choice) {
                case 1 -> {
                    System.out.println("=== Thêm sản phẩm mới ===");
                    System.out.print("Nhập mã SP: ");
                    String ma = sc.nextLine();
                    System.out.print("Tên SP: ");
                    String ten = sc.nextLine();
                    System.out.print("Loại SP: ");
                    String loai = sc.nextLine();
                    System.out.print("Giá bán: ");
                    double gia = Double.parseDouble(sc.nextLine());
                    System.out.print("Năm xuất bản: ");
                    int nam = Integer.parseInt(sc.nextLine());
                    System.out.print("Nhà xuất bản: ");
                    String nxb = sc.nextLine();

                    ChiTietSP sp = new ChiTietSP(ma, ten, loai, gia, nam, nxb);
                    ql.them(sp);
                }

                case 2 -> {
                    System.out.println("=== Sửa sản phẩm ===");
                    System.out.print("Nhập mã SP cần sửa: ");
                    String maSua = sc.nextLine();
                    ChiTietSP spOld = ql.tim(maSua);
                    if (spOld != null) {
                        System.out.print("Tên mới: ");
                        String ten = sc.nextLine();
                        System.out.print("Loại mới: ");
                        String loai = sc.nextLine();
                        System.out.print("Giá mới: ");
                        double gia = Double.parseDouble(sc.nextLine());
                        System.out.print("Năm XB mới: ");
                        int nam = Integer.parseInt(sc.nextLine());
                        System.out.print("NXB mới: ");
                        String nxb = sc.nextLine();

                        ChiTietSP spNew = new ChiTietSP(maSua, ten, loai, gia, nam, nxb);
                        ql.sua(spNew);
                    } else {
                        System.out.println("Không tìm thấy sản phẩm có mã " + maSua);
                    }
                }

                case 3 -> {
                    System.out.println("=== Xóa sản phẩm ===");
                    System.out.print("Nhập mã SP cần xóa: ");
                    String maXoa = sc.nextLine();
                    ChiTietSP spXoa = ql.tim(maXoa);
                    if (spXoa != null) {
                        ql.xoa(spXoa);
                    } else {
                        System.out.println("Không tìm thấy sản phẩm!");
                    }
                }

                case 4 -> {
                    System.out.println("=== Tìm sản phẩm ===");
                    System.out.print("Nhập mã SP cần tìm: ");
                    String maTim = sc.nextLine();
                    ChiTietSP spTim = ql.tim(maTim);
                    if (spTim != null) {
                        spTim.xuat();
                    } else {
                        System.out.println("Không tìm thấy sản phẩm!");
                    }
                }

                case 5 -> ql.xuat();
                case 6 -> ql.thongKe();
                case 7 -> ql.ghivaoFile();
                case 8 -> ql.doctuFile();

                case 0 -> {
                    System.out.println("Đang thoát chương trình...");
                    ql.ghivaoFile(); // lưu lại trước khi thoát
                }

                default -> System.out.println("Lựa chọn không hợp lệ!");
            }
        } while (choice != 0);

        sc.close();
    }
}
