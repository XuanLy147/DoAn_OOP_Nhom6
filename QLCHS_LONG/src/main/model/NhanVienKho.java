package main.model;

public class NhanVienKho extends NhanVien {

    double heSoNangNhoc;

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
        return luongCoBan * heSoNangNhoc;
    }

    @Override
    public String toString() {
        // Thứ tự phải khớp với code đọc file: Mã | Tên | Ngày Sinh | Hệ số
        return getMaNV() + "|" + getTenNV() + "|" + getNgaySinh() + "|" + heSoNangNhoc;
    }

    public static NhanVienKho fromString(String line) {
        try {
            String[] parts = line.split("|");
            if (parts.length != 4) {
                return null;
            }

            String manv = parts[0];
            String tennv = parts[1];
            String ngaysinh = parts[2];
            double hesonangnhoc = Double.parseDouble(parts[3]);

            return new NhanVienKho(manv, tennv, ngaysinh, hesonangnhoc);
        } catch (Exception e) {
            System.out.println("Lỗi parse NV kho: " + e.getMessage());
            return null;
        }
    }
}
