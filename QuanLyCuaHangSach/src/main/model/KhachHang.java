package main.model;

public class KhachHang {

    private String maKH;
    private String tenKH;
    private double SDT;
    private String diaChi;
    private double diemTichluy;

    public String getDiaChi() {
        return diaChi;
    }

    public void setDiaChi(String diaChi) {
        this.diaChi = diaChi;
    }

    public double getDiemTichluy() {
        return diemTichluy;
    }

    public void setDiemTichluy(double diemTichluy) {
        this.diemTichluy = diemTichluy;
    }

    public double getSDT() {
        return SDT;
    }

    public void setSDT(double sDT) {
        SDT = sDT;
    }

    public String getMaKH() {
        return maKH;
    }

    public void setMaKH(String maKH) {
        this.maKH = maKH;
    }

    public String getTenKH() {
        return tenKH;
    }

    public void setTenKH(String tenKH) {
        this.tenKH = tenKH;
    }

    public KhachHang(String maKH, String tenKH, double sDT, String diaChi, double diemTichluy) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.SDT = sDT;
        this.diaChi = diaChi;
        this.diemTichluy = diemTichluy;
    }
        public KhachHang(String maKH) {
        this.maKH = "0";
    }


    public void themDiem(double diem) {
        this.diemTichluy += diem;
    }
}
