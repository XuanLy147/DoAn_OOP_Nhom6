package main.model;

import java.util.*;

public class HoaDon {

    private String maHD;
    private String ngayLapHD;
    private String maNV;
    private String maKH;
    private ArrayList<ChiTietHoaDon> dsChiTietHD;

    // CONSTRUCTOR
    public HoaDon() {
        this.dsChiTietHD = new ArrayList<>();
    }

    public HoaDon(String mahd, String ngaylaphd, String manv, String makh) {
        this.maHD = mahd;
        this.ngayLapHD = ngaylaphd;
        this.maNV = manv;
        this.maKH = makh;
        this.dsChiTietHD = new ArrayList<>();
    }

    // GETTER & SETTER
    public String getMaHD() {
        return this.maHD;
    }

    public void setMaHD(String mahd) {
        this.maHD = mahd;
    }

    public String getNgayLapHD() {
        return this.ngayLapHD;
    }

    public void setNgayLapHD(String ngaylaphd) {
        this.ngayLapHD = ngaylaphd;
    }

    public String getMaNV() {
        return this.maNV;
    }

    public void setMaNV(String manv) {
        this.maNV = manv;
    }

    public String getMaKH() {
        return this.maKH;
    }

    public void setMaKH(String makh) {
        this.maKH = makh;
    }

    public ArrayList<ChiTietHoaDon> getdsChiTietHD() {
        return this.dsChiTietHD;
    }

    public void themChiTiet(ChiTietHoaDon ct) {
        this.dsChiTietHD.add(ct);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (ChiTietHoaDon ct : this.dsChiTietHD) {
            tong += ct.thanhTien();
        }
        return tong;
    }

    @Override
    public String toString() {
        return this.maHD + ";" + this.ngayLapHD + ";" + this.maNV + ";" + this.maKH;
    }

    public static HoaDon fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 4) {
                return null;
            }

            String maHD = parts[0];
            String ngayLapHD = parts[1];
            String maNV = parts[2];
            String maKH = parts[3];

            return new HoaDon(maHD, ngayLapHD, maNV, maKH);
        } catch (Exception e) {
            System.out.println("Lỗi parse HoaDon: " + e.getMessage());
            return null;
        }
    }
}
