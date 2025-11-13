package main.model;

public abstract class Kho {

    protected String maKho;
    protected String tenKho;

    // Constructor
    public Kho(String maKho, String tenKho) {
        this.maKho = maKho;
        this.tenKho = tenKho;
    }

    // Getter / Setter
    public String getMaKho() {
        return maKho;
    }

    public void setMaKho(String maKho) {
        this.maKho = maKho;
    }

    public String getTenKho() {
        return tenKho;
    }

    public void setTenKho(String tenKho) {
        this.tenKho = tenKho;
    }

    @Override
    public String toString() {
        return "Kho{"
                + "maKho='" + maKho + '\''
                + ", tenKho='" + tenKho + '\''
                + '}';
    }
}
