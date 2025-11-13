package main.model;

public class ChiTietKho extends Kho {

    private String maSP;
    private String tenSP;
    private int soluong;

    // Constructor kế thừa từ Kho
    public ChiTietKho(String maKho, String tenKho, String maSP, String tenSP, int soluong) {
        super(maKho, tenKho);
        this.maSP = maSP;
        this.tenSP = tenSP;
        this.soluong = soluong;
    }

    // Getter / Setter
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

    public int getSoLuong() {
        return soluong;
    }

    public void setSoLuong(int soluong) {
        this.soluong = soluong;
    }

    @Override
    public String toString() {
        // Thứ tự phải khớp với code đọc file: maSP | tenSP | soluong
        return this.maSP + ";" + this.tenSP + ";" + this.soluong;
    }

    public static ChiTietKho fromString(String line) {
        try {
            String[] parts = line.split(";");
            if (parts.length != 5) {
                return null;
            }
            String maKho = parts[0];
            String tenKho = parts[1];
            String maSP = parts[2];
            String tenSP = parts[3];
            int soluong = Integer.parseInt(parts[4]);

            return new ChiTietKho(maKho, tenKho, maSP, tenSP, soluong);
        } catch (Exception e) {
            System.out.println("Lỗi parse ChiTietKho: " + e.getMessage());
            return null;
        }
    }
}
