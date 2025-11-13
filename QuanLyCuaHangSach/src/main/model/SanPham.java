package main.model;

// Lớp cha tổng quát nhất cho các loại sản phẩm
public class SanPham {

    private String loaiSP;
    private String maSP;
    private String tenSP;
    private double gia;

    public SanPham(String loaiSP, String maSP, String tenSP, double gia) {
        this.loaiSP = loaiSP;
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.gia = gia;
    }

    public String getLoaiSP() {
        return loaiSP;
    }

    public void setLoaiSP(String loaiSP) {
        this.loaiSP = loaiSP;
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

    @Override
    public String toString() {
        return this.loaiSP + ";" + this.maSP + ";" + this.tenSP + ";" + this.gia;
    }

    public static SanPham fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 4) {
                return null;
            }
            String loaiSP = parts[0];
            String maSP = parts[1];
            String tenSP = parts[2];
            double gia = Double.parseDouble(parts[3]);

            return new SanPham(loaiSP, maSP, tenSP, gia);
        } catch (Exception e) {
            System.out.println("Lỗi parse SanPham: " + e.getMessage());
            return null;
        }
    }

}
