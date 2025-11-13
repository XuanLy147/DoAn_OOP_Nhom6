package main.model;

public abstract class NhanVien {
    private String maNV;
    private String tenNV;
    private String ngaySinh;

    public static final double luongCoBan = 7000000;

    public String getMaNV() {
        return maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getTenNV() {
        return tenNV;
    }

    public void setTenNV(String tenNV) {
        this.tenNV = tenNV;
    }

    public String getNgaySinh() {
        return ngaySinh;
    }

    public void setNgaySinh(String ngaySinh) {
        this.ngaySinh = ngaySinh;
    }

    public NhanVien(String maNV, String tenNV, String ngaySinh) {
        this.maNV = maNV;
        this.tenNV = tenNV;
        this.ngaySinh = ngaySinh;
    }
    public abstract double tinhLuong();
}
