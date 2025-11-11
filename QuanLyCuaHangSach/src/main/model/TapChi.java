package main.model;

public class TapChi extends SanPham {
    private String tenBao;
    private String tenNXB;

    public TapChi() {}

    public TapChi(String ma, String ten, double giaBan, int namXB, String tenBao, String tenNXB) {
        super(ma, ten, giaBan, namXB);
        this.tenBao = tenBao;
        this.tenNXB = tenNXB;
    }

    public String getTenBao() { return tenBao; }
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
        System.out.println(getMaSP() + " " + getTenSP() + " " + tenBao + " " + tenNXB); 
    }
    @Override
    public boolean themHopLe() { return true; }
    @Override
    public boolean xoaHopLe() { return true; }
    @Override
    public Object tim(String key) { 
        return (getTenSP().contains(key) || tenBao.contains(key)) ? this : null; 
    }
}
