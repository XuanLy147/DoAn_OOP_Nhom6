package main.model;

import java.time.LocalDate;

public class ChiTietKho extends Kho {

    private String maSP;
    private String tenSP;
    private int soLuong;
    private LocalDate ngayNhap;
    private String loaiSP;

    // Constructor kế thừa từ Kho
    public ChiTietKho(String maKho, String tenKho,
                      String maSP, String tenSP, int soLuong, LocalDate ngayNhap, String loaiSP) {
        super(maKho, tenKho);
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soLuong = soLuong;
        this.ngayNhap = ngayNhap;
        this.loaiSP = loaiSP;
    }

    // Getter / Setter
    public String getMaSP() { return maSP; }
    public void setMaSP(String maSP) { this.maSP = maSP; }

    public String getTenSP() { return tenSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }

    public int getSoLuong() { return soLuong; }
    public void setSoLuong(int soLuong) { this.soLuong = soLuong; }

    public LocalDate getNgayNhap() { return ngayNhap; }
    public void setNgayNhap(LocalDate ngayNhap) { this.ngayNhap = ngayNhap; }

    public String getLoaiSP() { return loaiSP; }
    public void setLoaiSP(String loaiSP) { this.loaiSP = loaiSP; }

    @Override
    public String toString() {
        return "ChiTietKho{" +
                "maKho='" + maKho + '\'' +
                ", tenKho='" + tenKho + '\'' +
                ", maSP='" + maSP + '\'' +
                ", tenSP='" + tenSP + '\'' +
                ", soLuong=" + soLuong +
                ", ngayNhap=" + ngayNhap +
                ", loaiSP='" + loaiSP + '\'' +
                '}';
    }
}
