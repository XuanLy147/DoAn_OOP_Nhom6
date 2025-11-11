package main.model;

public class Sach extends SanPham {
    private String tenTG;
    private String theLoai;
    private String tenNXB;

    public Sach() {}

    public Sach(String ma, String ten, double giaBan, int namXB, String tenTG, String theLoai, String tenNXB) {
        super(ma, ten, giaBan, namXB);
        this.tenTG = tenTG;
        this.theLoai = theLoai;
        this.tenNXB = tenNXB;
    }

    public String getTenTG() { return tenTG; }
    public String getTheLoai() { return theLoai; }
    public String getTenNXB() { return tenNXB; }

    @Override
    public boolean them() { return true; }
    @Override
    public boolean xoa() { return true; }
    @Override
    public boolean doctuFile(String filePath) { return true; }
    @Override
    public boolean ghivaoFile(String filePath) { return true; }
    @Override
    public void output() { 
        System.out.println(getMaSP() + " " + getTenSP() + " " + tenTG + " " + theLoai + " " + tenNXB); 
    }
    @Override
    public boolean themHopLe() { return true; }
    @Override
    public boolean xoaHopLe() { return true; }
    @Override
    public Object tim(String key) { 
        return (getTenSP().contains(key) || tenTG.contains(key)) ? this : null; 
    }
}
