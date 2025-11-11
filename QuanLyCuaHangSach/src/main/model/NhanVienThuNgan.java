package main.model;

public class NhanVienThuNgan extends NhanVien {

    String vaiTro="Thu Ngân";
    int soNgayNghi;
    static double luongCoBan=7000000;
    public int getSoNgayNghi() {
        return soNgayNghi;
    }
    public void setSoNgayNghi(int soNgayNghi) {
        this.soNgayNghi = soNgayNghi;
    }
    public NhanVienThuNgan(String manv, String tennv, String ngaysinh, int soNgayNghi) {
        super(manv, tennv, ngaysinh);
        this.soNgayNghi = soNgayNghi;
    }       
    @Override
    public double tinhLuong() {
        return luongCoBan - (soNgayNghi * 200000);
    }
    
}