package main.model;

public class NhanVienThuNgan extends NhanVien {

    private int soNgayNghi;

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

    @Override
    public String toString() {
        // Thứ tự phải khớp với code đọc file: Mã | Tên | Ngày Sinh | Số ngày nghỉ
        return getMaNV() + ";" + getTenNV() + ";" + getNgaySinh() + ";" + soNgayNghi;
    }

    public static NhanVienThuNgan fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 4) {
                return null;
            }

            String manv = parts[0];
            String tennv = parts[1];
            String ngaysinh = parts[2];
            int songaynghi = Integer.parseInt(parts[3]);

            return new NhanVienThuNgan(manv, tennv, ngaysinh, songaynghi);
        } catch (Exception e) {
            System.out.println("Lỗi parse NV thu ngan: " + e.getMessage());
            return null;
        }
    }
}
