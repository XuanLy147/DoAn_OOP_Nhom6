package main.model;

public class KhachHang {

    private String maKH;
    private String tenKH;
    private String SDT;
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

    public String getSDT() {
        return SDT;
    }

    public void setSDT(String sDT) {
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

    public KhachHang(String maKH, String tenKH, String sDT, String diaChi, double diemTichluy) {
        this.maKH = maKH;
        this.tenKH = tenKH;
        this.SDT = sDT;
        this.diaChi = diaChi;
        this.diemTichluy = diemTichluy;
    }
        public KhachHang() {
    }


    public void themDiem(double diem) {
        this.diemTichluy += diem;
    }
    public String toString() {
        // Thứ tự phải khớp với code đọc file: Mã | Tên | Ngày Sinh | Số ngày nghỉ
        return getMaKH() + ";" + getTenKH() + ";" + getSDT() + ";" + getDiaChi() + ";" + getDiemTichluy();
    }

    public static KhachHang fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 5) {
                return null;
            }

            String makh = parts[0];
            String tenkh = parts[1];
            String sdt = parts[2];
            String diachi = parts[3];
            double diemtichluy = Double.parseDouble(parts[4]);

            return new KhachHang(makh, tenkh, sdt, diachi, diemtichluy);
        } catch (Exception e) {
            System.out.println("Lỗi parse khach hang " + e.getMessage());
            return null;
        }
    }
}
