package main.model;

public class VanPhongPham extends SanPham {
    private String loaiSP;
    private String tenNSX;

    public VanPhongPham() {}

    public VanPhongPham(String ma, String ten, double giaBan, int namXB, String loaiSP, String tenNSX) {
        super(ma, ten, giaBan, namXB);
        this.loaiSP = loaiSP;
        this.tenNSX = tenNSX;
    }

    public String getLoaiSP() { return loaiSP; }
    public String getTenNSX() { return tenNSX; }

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
        System.out.println(getMaSP() + " " + getTenSP() + " " + loaiSP + " " + tenNSX); 
    }
    @Override
    public boolean themHopLe() { return true; }
    @Override
    public boolean xoaHopLe() { return true; }
    @Override
    public Object tim(String key) { 
        return (getTenSP().contains(key) || loaiSP.contains(key)) ? this : null; 
    }
}
