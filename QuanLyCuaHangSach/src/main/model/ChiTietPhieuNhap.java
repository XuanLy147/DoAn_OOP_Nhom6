package main.model;

public class ChiTietPhieuNhap {
    private String maPN;
    private String maSP;
    private String tenSP;
    private int soLuong;
    private double donGia;

    // CONSTRUCTOR
    public ChiTietPhieuNhap() {
    }

    public ChiTietPhieuNhap(String mapn, String masp, String tensp, int soluong, double dongia) {
        this.maPN = mapn;
        this.maSP = masp;
        this.tenSP = tensp;
        this.soLuong = soluong;
        this.donGia = dongia;
    }

    // GETTER & SETTER
    public String getMaPN() {
        return this.maPN;
    }

    public void setMaPN(String maPN) {
        this.maPN = maPN;
    }

    public String getMaSP() {
        return this.maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return this.tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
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
        return maPN + ";" + maSP + ";" + tenSP + ";" + soLuong + ";" + donGia;
    }

    public static ChiTietPhieuNhap fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 5)
                return null;

            String maPN = parts[0];
            String maSP = parts[1];
            String tenSP = parts[2];
            int soLuong = Integer.parseInt(parts[3]);
            double donGia = Double.parseDouble(parts[4]);

            return new ChiTietPhieuNhap(maPN, maSP, tenSP, soLuong, donGia);
        } catch (Exception e) {
            System.out.println("Lỗi parse ChiTietPhieuNhap: " + e.getMessage());
            return null;
        }
    }
}