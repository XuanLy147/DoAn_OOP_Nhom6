package main.model;

public abstract class SanPham implements ChucNang {
    private String maSP;
    private String tenSP;
    private double giaBan;
    private int namXuatBan;

    public SanPham() {}

    public SanPham(String maSP, String tenSP, double giaBan, int namXuatBan) {
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.giaBan = giaBan;
        this.namXuatBan = namXuatBan;
    }

    // Getter
    public String getMaSP() { return maSP; }
    public String getTenSP() { return tenSP; }
    public double getGiaBan() { return giaBan; }
    public int getNamXuatBan() { return namXuatBan; }

    // Setter
    public void setMaSP(String maSP) { this.maSP = maSP; }
    public void setTenSP(String tenSP) { this.tenSP = tenSP; }
    public void setGiaBan(double giaBan) { this.giaBan = giaBan; }
    public void setNamXuatBan(int namXuatBan) { this.namXuatBan = namXuatBan; }
}
