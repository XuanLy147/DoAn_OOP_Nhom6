package main.model;

import java.util.*;

public class PhieuNhap {

    private String maPN;
    private String maNV;
    private String ngayNhap;
    private ArrayList<ChiTietPhieuNhap> dsChiTiet;

    // CONSTRUCTOR
    public PhieuNhap() {
        this.dsChiTiet = new ArrayList<>();
    }

    public PhieuNhap(String mapn, String manv, String ngaynhap) {
        this.maPN = mapn;
        this.maNV = manv;
        this.ngayNhap = ngaynhap;
        this.dsChiTiet = new ArrayList<>();
    }

    // GETTER & SETTER
    public String getMaPN() {
        return this.maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }

    public String getMaNV() {
        return this.maNV;
    }

    public void setMaNV(String maNV) {
        this.maNV = maNV;
    }

    public String getNgayNhap() {
        return this.ngayNhap;
    }

    public void setNgayNhap(String ngayNhap) {
        this.ngayNhap = ngayNhap;
    }

    public ArrayList<ChiTietPhieuNhap> getDsChiTiet() {
        return this.dsChiTiet;
    }

    public void themChiTiet(ChiTietPhieuNhap ct) {
        this.dsChiTiet.add(ct);
    }

    public double tinhTongTien() {
        double tong = 0;
        for (ChiTietPhieuNhap ct : dsChiTiet) {
            if (ct.getMaPN().equals(this.maPN)) {
                tong += ct.thanhTien();
            }
        }
        return tong;
    }

    @Override
    public String toString() {
        return maPN + ";" + maNV + ";" + ngayNhap;
    }

    public static PhieuNhap fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 3) {
                return null;
            }

            String maPN = parts[0];
            String maNV = parts[1];
            String ngayNhap = parts[2];

            return new PhieuNhap(maPN, maNV, ngayNhap);
        } catch (Exception e) {
            System.out.println("Lỗi parse PhieuNhap: " + e.getMessage());
            return null;
        }
    }
}
