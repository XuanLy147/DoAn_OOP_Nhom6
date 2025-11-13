package main.model;

public class ChiTietSP {
    private String maSP;
    private String tenSP;
    private double gia;
    private int soLuong;

    public ChiTietSP(String maSP, String tenSP, double gia, int soLuong) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
        this.soLuong = soLuong;
    }

    public String getMaSP() {
        return maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public double getGia() {
        return gia;
    }

    public void setGia(double gia) {
        this.gia = gia;
    }

    public int getSoLuong() {
        return soLuong;
    }

    public void setSoLuong(int soLuong) {
        this.soLuong = soLuong;
    }

    public double getThanhTien() {
        return gia * soLuong;
    }

    @Override
    public String toString() {
        return String.format("Mã: %s | Tên: %s | Giá: %.2f | SL: %d | Thành tiền: %.2f",
                maSP, tenSP, gia, soLuong, getThanhTien());
    }
}
