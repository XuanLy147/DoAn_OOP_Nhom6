package main.model;

public class ChiTietPhieuNhap {

    private String maPN;
    private String maSP;
    private int soLuong;
    private double donGia;

    // CONSTRUCTOR
    public ChiTietPhieuNhap() {
    }

    public ChiTietPhieuNhap(String mapn, String masp, int soluong, double dongia) {
        this.maPN = mapn;
        this.maSP = masp;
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
        return maPN + ";" + maSP + ";" + soLuong + ";" + donGia;
    }

    public static ChiTietPhieuNhap fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length < 4) {
                return null;
            }

            String maPN = parts[0];
            String maSP = parts[1];
            int soLuong = Integer.parseInt(parts[2]);
            double donGia = Double.parseDouble(parts[3]);

            return new ChiTietPhieuNhap(maPN, maSP, soLuong, donGia);
        } catch (Exception e) {
            System.out.println("Lỗi parse ChiTietPhieuNhap: " + e.getMessage());
            return null;
        }
    }
}
