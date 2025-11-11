package main.model;

public class NhanVienKho extends NhanVien {

    String vaiTro="Thu Ngân";
    double heSoNangNhoc;
    static double luongCoBan=6000000;
    public double getHeSoNangNhoc() {
        return heSoNangNhoc;
    }
    public void setHeSoNangNhoc(double heSoNangNhoc) {
        this.heSoNangNhoc = heSoNangNhoc;
    }
    public NhanVienKho(String manv, String tennv, String ngaysinh, double heSoNangNhoc) {
        super(manv, tennv, ngaysinh);
        this.heSoNangNhoc = heSoNangNhoc;
    }       
    @Override
    public double tinhLuong() {
        return luongCoBan *heSoNangNhoc;
    }
    
}