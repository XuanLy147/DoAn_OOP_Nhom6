package main.service;

import main.model.PhieuNhap;
import main.model.ChiTietPhieuNhap;
import main.model.HoaDon;
import main.model.Interface.ChucNang;
import main.util.FileHelper;
import main.service.QuanLyKho;

import java.util.*;

public class QuanLyPhieuNhap implements ChucNang<PhieuNhap> {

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
        if (tim(pn.getMaPN()) != null) {
            return false;
        }
        them(pn);
        return true;
    }

    @Override
    public void sua(PhieuNhap pn) {
        for (int i = 0; i < dsPhieuNhap.size(); i++) {
            if (dsPhieuNhap.get(i).getMaPN().equals(pn.getMaPN())) {
                ArrayList<ChiTietPhieuNhap> chiTietCu = dsPhieuNhap.get(i).getDsChiTiet();
                dsPhieuNhap.set(i, pn);
                for (ChiTietPhieuNhap ct : chiTietCu) // Gắn lại chi tiết cũ
                {
                    dsPhieuNhap.get(i).themChiTiet(ct);
                }

                ghiPhieuNhap();
                break;
            }
        }
    }

    @Override
    public void xoa(PhieuNhap pn) {
        dsPhieuNhap.removeIf(p -> p.getMaPN().equals(pn.getMaPN()));
        ghivaoFile();
    }

    @Override
    public boolean xoaHopLe(PhieuNhap pn) {
        if (tim(pn.getMaPN()) == null) {
            return false;
        }
        xoa(pn);
        return true;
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
            if (pn.getMaPN().equals(maPN)) {
                return pn;
            }
        }
        return null;
    }

    @Override
    public void doctuFile() {
        dsPhieuNhap.clear();

        List<String> linesPN = FileHelper.docFile(FILE_PN);
        for (String line : linesPN) {
            PhieuNhap pn = PhieuNhap.fromString(line);
            if (pn != null) {
                dsPhieuNhap.add(pn);
            }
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
        qlKho.tangSoLuong(ctMoi.getMaSP(), ctMoi.getSoLuong());

        // Thêm chi tiết vào ĐỐI TƯỢNG Phiếu nhập
        pn.themChiTiet(ctMoi);

        // Lưu lại file chitiet_phieunhap.txt (thông qua hàm ghivaoFile)
        ghivaoFile();
        System.out.println("Thêm sản phẩm " + ctMoi.getMaSP() + " vào phiếu nhập " + maPN + " thành công.");
        return true;
    }

    public boolean suaChiTietPhieuNhap(String maPN, String maSP, int soLuongMoi, QuanLyKho qlKho) {
        // Nếu số lượng mới <= 0, thì coi như là xóa
        if (soLuongMoi <= 0) {
            return xoaChiTietPhieuNhap(maPN, maSP, qlKho);
        }

        // Tìm phiếu nhập
        PhieuNhap pn = tim(maPN);
        if (pn == null) {
            System.out.println("Lỗi: Không tìm thấy phiếu nhập " + maPN);
            return false;
        }

        // Tìm chi tiết sản phẩm trong phiếu nhập đó
        ChiTietPhieuNhap ctCanSua = null;
        for (ChiTietPhieuNhap ct : pn.getDsChiTiet()) {
            if (ct.getMaSP().equals(maSP)) {
                ctCanSua = ct;
                break;
            }
        }

        if (ctCanSua == null) {
            System.out.println("Lỗi: Không tìm thấy sản phẩm " + maSP + " trong phiếu nhập " + maPN);
            return false;
        }

        // Tính toán chênh lệch số lượng để điều chỉnh kho
        int soLuongCu = ctCanSua.getSoLuong();
        int chenhLech = soLuongMoi - soLuongCu;

        if (chenhLech > 0) {
            // NHẬP THÊM
            // Cộng thêm hàng vào kho
            qlKho.tangSoLuong(maSP, chenhLech);

        } else if (chenhLech < 0) {
            // HỦY NHẬP BỚT
            // (chenhLech là số âm, nên -chenhLech là số dương)
            int soLuongGiam = -chenhLech;

            // Kiểm tra kho xem có đủ hàng để "hủy" không (tránh âm kho)
            int soLuongTon = qlKho.soLuongTon(maSP);
            if (soLuongGiam > soLuongTon) {
                System.out.println("Lỗi: Không thể giảm " + soLuongGiam + " sản phẩm " + maSP);
                System.out.println("   (Trong kho chỉ còn " + soLuongTon + ")");
                return false;
            }
            // Trừ hàng khỏi kho
            qlKho.giamSoLuong(maSP, soLuongGiam);
        }

        // Cập nhật số lượng mới vào ĐỐI TƯỢNG
        ctCanSua.setSoLuong(soLuongMoi);

        // Lưu lại file
        ghivaoFile();
        System.out.println("Cập nhật sản phẩm " + maSP + " (phiếu nhập " + maPN + ") thành số lượng " + soLuongMoi
                + " thành công.");
        return true;
    }

    public boolean xoaChiTietPhieuNhap(String maPN, String maSP, QuanLyKho qlKho) {
        // Tìm phiếu nhập
        PhieuNhap pn = tim(maPN);
        if (pn == null) {
            System.out.println("Lỗi: Không tìm thấy phiếu nhập " + maPN);
            return false;
        }

        // Tìm chi tiết sản phẩm trong phiếu nhập đó
        ChiTietPhieuNhap ctCanXoa = null;
        for (ChiTietPhieuNhap ct : pn.getDsChiTiet()) {
            if (ct.getMaSP().equals(maSP)) {
                ctCanXoa = ct;
                break;
            }
        }

        if (ctCanXoa == null) {
            System.out.println("Lỗi: Không tìm thấy sản phẩm " + maSP + " trong phiếu nhập " + maPN);
            return false;
        }

        // Lấy số lượng của sản phẩm sắp xóa để TRỪ khỏi kho
        int soLuongHuy = ctCanXoa.getSoLuong();

        // Kiểm tra kho xem có đủ hàng để hủy không (tránh âm kho)
        int soLuongTon = qlKho.soLuongTon(maSP);
        if (soLuongHuy > soLuongTon) {
            System.out.println("Lỗi: Không thể hủy nhập " + soLuongHuy + " sản phẩm " + maSP);
            System.out.println("   (Trong kho chỉ còn " + soLuongTon + ")");
            return false;
        }

        // Trừ hàng khỏi kho
        qlKho.giamSoLuong(maSP, soLuongHuy);

        // Xóa chi tiết ra khỏi ĐỐI TƯỢNG Phiếu nhập
        pn.getDsChiTiet().remove(ctCanXoa);

        //  Lưu lại file
        ghivaoFile();
        System.out.println("Xóa sản phẩm " + maSP + " khỏi phiếu nhập " + maPN + " thành công.");
        return true;
    }
}
