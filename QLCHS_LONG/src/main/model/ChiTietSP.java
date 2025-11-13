package main.model;

import java.util.Scanner;

// Lớp con kế thừa từ SanPham
public class ChiTietSP extends SanPham {

    private String maSP;
    private int namXuatBan;
    private String nhaXuatBan;

    private static int nextId = 1; // Tạo mã tự động

    // Constructor khi nhập mới
    public ChiTietSP(String tenSP, String loaiSP, double giaBan, int namXuatBan, String nhaXuatBan) {
        super(tenSP, loaiSP, giaBan);
        this.maSP = String.format("SP%04d", nextId++);
        this.namXuatBan = namXuatBan;
        this.nhaXuatBan = nhaXuatBan;
    }

    // Constructor khi load từ file
    public ChiTietSP(String maSP, String tenSP, String loaiSP, double giaBan, int namXuatBan, String nhaXuatBan) {
        super(tenSP, loaiSP, giaBan);
        this.maSP = maSP;
        this.namXuatBan = namXuatBan;
        this.nhaXuatBan = nhaXuatBan;
    }

    // Getter & Setter
    public String getMaSP() {
        return maSP;
    }

    public int getNamXuatBan() {
        return namXuatBan;
    }

    public String getNhaXuatBan() {
        return nhaXuatBan;
    }

    public void setNamXuatBan(int namXuatBan) {
        this.namXuatBan = namXuatBan;
    }

    public void setNhaXuatBan(String nhaXuatBan) {
        this.nhaXuatBan = nhaXuatBan;
    }

    //  Các phương thức chức năng
    // Nhập sản phẩm từ bàn phím
    public void nhap(Scanner sc) {
        System.out.print("Nhập tên SP: ");
        this.tenSP = sc.nextLine();

        System.out.print("Nhập loại SP: ");
        this.loaiSP = sc.nextLine();

        System.out.print("Nhập giá bán: ");
        this.giaBan = Double.parseDouble(sc.nextLine());

        System.out.print("Nhập năm xuất bản: ");
        this.namXuatBan = Integer.parseInt(sc.nextLine());

        System.out.print("Nhập nhà xuất bản: ");
        this.nhaXuatBan = sc.nextLine();

        this.maSP = String.format("SP%04d", nextId++);
    }

    // Xuất thông tin chi tiết
    @Override
    public void xuat() {
        System.out.printf(
                "Mã: %s | Tên: %s | Loại: %s | Giá: %.2f | Năm XB: %d | NXB: %s%n",
                maSP, tenSP, loaiSP, giaBan, namXuatBan, nhaXuatBan
        );
    }

    // Sửa thông tin
    public void sua(Scanner sc) {
        System.out.println("=== Sửa sản phẩm " + maSP + " ===");
        System.out.print("Tên mới (Enter để giữ nguyên): ");
        String newTen = sc.nextLine();
        if (!newTen.isEmpty()) {
            tenSP = newTen;
        }

        System.out.print("Loại mới (Enter để giữ nguyên): ");
        String newLoai = sc.nextLine();
        if (!newLoai.isEmpty()) {
            loaiSP = newLoai;
        }

        System.out.print("Giá mới (Enter để giữ nguyên): ");
        String newGia = sc.nextLine();
        if (!newGia.isEmpty()) {
            giaBan = Double.parseDouble(newGia);
        }

        System.out.print("Năm XB mới (Enter để giữ nguyên): ");
        String newNam = sc.nextLine();
        if (!newNam.isEmpty()) {
            namXuatBan = Integer.parseInt(newNam);
        }

        System.out.print("NXB mới (Enter để giữ nguyên): ");
        String newNXB = sc.nextLine();
        if (!newNXB.isEmpty()) {
            nhaXuatBan = newNXB;
        }

        System.out.println(" Đã cập nhật thành công!");
    }

    // Trả về chuỗi dữ liệu để ghi vào file
    public String toDataString() {
        return String.format("%s,%s,%s,%.2f,%d,%s",
                maSP, tenSP, loaiSP, giaBan, namXuatBan, nhaXuatBan);
    }

    @Override
    public String toString() {
        return String.format("Mã: %s | Tên: %s | Loại: %s | Giá: %.2f | Năm XB: %d | NXB: %s",
                maSP, tenSP, loaiSP, giaBan, namXuatBan, nhaXuatBan);
    }
}
