package main.service;

import main.model.PhieuNhap;
import main.model.ChiTietPhieuNhap;
import main.service.Interface.ChucNang;
import main.util.FileHelper;

import java.util.*;

public final class QuanLyPhieuNhap implements ChucNang<PhieuNhap> {

    private final String FILE_PN = "data/phieunhap.txt";
    private final String FILE_CT_PN = "data/chitiet_phieunhap.txt";

    private List<PhieuNhap> dsPhieuNhap;

    // GETTER
    public List<PhieuNhap> getDsPhieuNhap() {
        return this.dsPhieuNhap;
    }

    public QuanLyPhieuNhap() {
        this.dsPhieuNhap = new ArrayList<>();
        doctuFile(); // Load dữ liệu khi khởi tạo
    }

    // Chức năng
    @Override
    public void them(PhieuNhap pn) {
        dsPhieuNhap.add(pn);
        ghiPhieuNhap();
    }

    @Override
    public boolean themHopLe(PhieuNhap pn) {
        return tim(pn.getMaPN()) == null;
    }

    @Override
    public void sua(PhieuNhap pn) {
    }

    @Override
    public void xoa(PhieuNhap pn) {
    }

    @Override
    public boolean xoaHopLe(PhieuNhap pn) {
        return false;
    }

    @Override
    public void thongKe() {
        int tongPhieu = dsPhieuNhap.size();
        double tongTienNhap = 0;
        for (PhieuNhap pn : dsPhieuNhap) {
            tongTienNhap += pn.tinhTongTien();
        }
        System.out.println("Tổng số phiếu nhập: " + tongPhieu);
        System.out.println("Tổng số tiền nhập hàng: " + tongTienNhap);
    }

    @Override
    public PhieuNhap tim(String maPN) {
        for (PhieuNhap pn : dsPhieuNhap) {
            if (pn.getMaPN().equals(maPN))
                return pn;
        }
        return null;
    }

    @Override
    public void doctuFile() {
        dsPhieuNhap.clear();

        List<String> linesPN = FileHelper.docFile(FILE_PN);
        for (String line : linesPN) {
            PhieuNhap pn = PhieuNhap.fromString(line);
            if (pn != null)
                dsPhieuNhap.add(pn);
        }

        List<String> linesCTPN = FileHelper.docFile(FILE_CT_PN);
        for (String line : linesCTPN) {
            ChiTietPhieuNhap ct = ChiTietPhieuNhap.fromString(line);
            if (ct != null) {
                // Lấy maPN từ chi tiết
                String maPN_cua_CT = ct.getMaPN();
                // Tìm Phiếu nhập tương ứng trong dsPhieuNhap
                PhieuNhap phieuNhapTimDuoc = tim(maPN_cua_CT);

                if (phieuNhapTimDuoc != null) {
                    // GẮN chi tiết vào đúng Phiếu nhập cha của nó
                    phieuNhapTimDuoc.themChiTiet(ct);
                }
            }
        }
    }

    @Override
    public void ghivaoFile() {
        List<String> linesPN = new ArrayList<>();
        for (PhieuNhap pn : dsPhieuNhap) {
            linesPN.add(pn.toString());
        }
        FileHelper.ghiFile(FILE_PN, linesPN);

        List<String> linesCTPN = new ArrayList<>();
        for (PhieuNhap pn : dsPhieuNhap) {
            // Lấy danh sách chi tiết CỦA RIÊNG PHIẾU NHẬP ĐÓ
            for (ChiTietPhieuNhap ct : pn.getDsChiTiet()) {
                // Thêm vào danh sách để ghi file
                linesCTPN.add(ct.toString());
            }
        }
        // Ghi TẤT CẢ chi tiết 1 lần
        FileHelper.ghiFile(FILE_CT_PN, linesCTPN);
    }

    public void inChiTietPhieuNhap(PhieuNhap pn) {
        System.out.println("\n========================================");
        System.out.println("Mã PN: " + pn.getMaPN() + " | Ngày: " + pn.getNgayNhap());
        System.out.println("Nhân viên nhập: " + pn.getMaNV());
        System.out.println("--- Chi tiết ---");

        for (ChiTietPhieuNhap ct : pn.getDsChiTiet()) {
            System.out.println(
                    String.format("  + Mã SP: %-10s | SL: %-3d | Đơn giá nhập: %-10.0f | Thành tiền: %-10.0f",
                            ct.getMaSP(),
                            ct.getSoLuong(),
                            ct.getDonGia(),
                            ct.thanhTien()));
        }
        System.out.println("---");
        System.out.println("TỔNG TIỀN NHẬP: " + String.format("%.0f VND", pn.tinhTongTien()));
    }

    public void inMotPhieuNhap(String maPN) {
        System.out.println("--- XUẤT PHIẾU NHẬP: " + maPN + " ---");
        // Dùng hàm tim() để tìm hóa đơn rồi kiểm tra kết quả
        PhieuNhap pnCanXuat = tim(maPN);
        if (pnCanXuat == null) {
            System.out.println("Lỗi: Không tìm thấy phiếu nhập có mã " + maPN);
        } else {
            inChiTietPhieuNhap(pnCanXuat);
        }
    }

    @Override
    public void xuat() {
        System.out.println("--- DANH SÁCH PHIẾU NHẬP ---");
        if (dsPhieuNhap.isEmpty()) {
            System.out.println("Chưa có phiếu nhập nào.");
            return;
        }

        for (PhieuNhap pn : dsPhieuNhap) {
            inChiTietPhieuNhap(pn);
        }
    }

    private void ghiPhieuNhap() {
        List<String> linesPN = new ArrayList<>();
        for (PhieuNhap p : dsPhieuNhap) {
            linesPN.add(p.toString());
        }
        FileHelper.ghiFile(FILE_PN, linesPN);
    }

    public boolean themChiTietVaoPhieuNhap(String maPN, ChiTietPhieuNhap ctMoi, QuanLyKho qlKho) {
        // Tìm phiếu nhập
        PhieuNhap pn = tim(maPN);
        if (pn == null) {
            System.out.println("Lỗi: Không tìm thấy phiếu nhập " + maPN);
            return false;
        }

        // Kiểm tra sản phẩm này đã có trong phiếu nhập chưa
        for (ChiTietPhieuNhap ct : pn.getDsChiTiet()) {
            if (ct.getMaSP().equals(ctMoi.getMaSP())) {
                System.out.println(
                        "Lỗi: Sản phẩm " + ctMoi.getMaSP() + " đã có trong phiếu nhập. Vui lòng dùng 'Sửa chi tiết'.");
                return false;
            }
        }

        // Nếu ổn thì cộng hàng vào kho
        qlKho.thaydoiTonKho(ctMoi.getMaSP(), ctMoi.getSoLuong());

        // Thêm chi tiết vào ĐỐI TƯỢNG Phiếu nhập
        pn.themChiTiet(ctMoi);

        // Lưu lại file chitiet_phieunhap.txt (thông qua hàm ghivaoFile)
        ghivaoFile();
        System.out.println("Thêm sản phẩm " + ctMoi.getMaSP() + " vào phiếu nhập " + maPN + " thành công.");
        return true;
    }
}