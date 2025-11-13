package main.model;

public class ChiTietHoaDon {

    private String maHD;
    private String maSP;
    private int soLuong;
    private double donGia;

    // CONSTRUCTOR
    public ChiTietHoaDon(String maHD, String maSP, int soLuong, double donGia) {
        this.maHD = maHD;
        this.maSP = maSP;
        this.soLuong = soLuong;
        this.donGia = donGia;
    }

    // GETTER & SETTER
    public String getMaHD() {
        return this.maHD;
    }

    public void setMaHD(String maHD) {
        this.maHD = maHD;
    }

    public String getMaSP() {
        return this.maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public int getSoLuong() {
        return this.soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getDonGia() {
        return this.donGia;
    }

    public void setDonGia(double donGia) {
        this.donGia = donGia;
    }

    public double thanhTien() {
        return this.soLuong * this.donGia;
    }

    @Override
    public String toString() {
        return this.maHD + ";" + this.maSP + ";" + this.soLuong + ";" + this.donGia;
    }

    public static ChiTietHoaDon fromString(String line) {
        try {
            String[] parts = line.split(";");
            String maHD = parts[0];
            String maSP = parts[1];
            int soLuong = Integer.parseInt(parts[2]);
            double donGia = Double.parseDouble(parts[3]);

            return new ChiTietHoaDon(maHD, maSP, soLuong, donGia);
        } catch (Exception e) {
            System.out.println("Lỗi parse ChiTietHoaDon: " + e.getMessage());
            return null;
        }
    }

}
