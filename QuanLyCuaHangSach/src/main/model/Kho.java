package main.model;

import java.util.*;

public class Kho {

    protected String maKho;
    private String loaiKho;
    private ArrayList<ChiTietKho> dsChiTietSP;

    // Constructor
    public Kho() {
        this.dsChiTietSP = new ArrayList<>();
    }

    // Constructor
    public Kho(String maKho, String loaiKho) {
        this.maKho = maKho;
        this.loaiKho = loaiKho;
        this.dsChiTietSP = new ArrayList<>();
    }

    // Getter / Setter
    public String getMaKho() {
        return maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public String getloaiKho() {
        return loaiKho;
    }

    public void setloaiKho(String loaiKho) {
        this.loaiKho = loaiKho;
    }

    public ArrayList<ChiTietKho> getdsChiTietSP() {
        return dsChiTietSP;
    }

    public void themChiTiet(ChiTietKho ct) {
        this.dsChiTietSP.add(ct);
    }

    @Override
    public String toString() {
        // Thứ tự phải khớp với code đọc file: maKho | loaiKho
        return this.maKho + ";" + this.loaiKho;
    }

    public static Kho fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 2) {
                return null;
            }

            String maKho = parts[0];
            String loaiKho = parts[1];

            return new Kho(maKho, loaiKho);
        } catch (Exception e) {
            System.out.println("Lỗi parse Kho: " + e.getMessage());
            return null;
        }
    }
}
