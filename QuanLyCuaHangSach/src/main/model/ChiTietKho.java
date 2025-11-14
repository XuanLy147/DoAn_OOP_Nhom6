package main.model;

public class ChiTietKho {

    private String maKho;
    private String maSP;
    private String tenSP;
    private int soluong;

    // Constructor
    public ChiTietKho(String maKho, String maSP, String tenSP, int soluong) {
        this.maKho = maKho;
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soluong = soluong;
    }

    // Getter / Setter
    public String getMaKho() {
        return this.maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public String getMaSP() {
        return this.maSP;
    }

    public void setMaSP(String maSP) {
        this.maSP = maSP;
    }

    public String getTenSP() {
        return this.tenSP;
    }

    public void setTenSP(String tenSP) {
        this.tenSP = tenSP;
    }

    public int getSoLuong() {
        return this.soluong;
    }

    public void setSoLuong(int soluong) {
        this.soluong = soluong;
    }

    @Override
    public String toString() {
        // Thứ tự phải khớp với code đọc file: maKho | maSP | tenSP | soluong
        return this.maKho + ";" + this.maSP + ";" + this.tenSP + ";" + this.soluong;
    }

    public static ChiTietKho fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 4) {
                return null;
            }
            String maKho = parts[0];
            String maSP = parts[1];
            String tenSP = parts[2];
            int soluong = Integer.parseInt(parts[3]);

            return new ChiTietKho(maKho, maSP, tenSP, soluong);
        } catch (Exception e) {
            System.out.println("Lỗi parse ChiTietKho: " + e.getMessage());
            return null;
        }
    }
}
