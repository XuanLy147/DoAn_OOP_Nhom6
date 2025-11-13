package main.model;

// Lớp cha tổng quát nhất cho các loại sản phẩm
public abstract class SanPham {

    protected String tenSP;
    protected String loaiSP;
    protected double giaBan;

    // Constructor
    public SanPham(String tenSP, String loaiSP, double giaBan) {
        this.tenSP = tenSP;
        this.loaiSP = loaiSP;
        this.giaBan = giaBan;
    }

    // Getter & Setter
    public String getTenSP() {
        return tenSP;
    }

    public String getLoaiSP() {
        return loaiSP;
    }

    public double getGiaBan() {
        return giaBan;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public void setLoaiSP(String loaiSP) {
        this.loaiSP = loaiSP;
    }

    public void setGiaBan(double giaBan) {
        this.giaBan = giaBan;
    }

    // Phương thức xuất cơ bản
    public void xuat() {
        System.out.printf("Tên: %s | Loại: %s | Giá: %.2f%n", tenSP, loaiSP, giaBan);
    }
}
