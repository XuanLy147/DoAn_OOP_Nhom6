package main.service;

import main.model.HoaDon;
import main.model.ChiTietHoaDon;
import main.model.Interface.ChucNang;
import main.util.FileHelper;
import main.service.QuanLyKho;

import java.util.*;

public class QuanLyHoaDon implements ChucNang<HoaDon> {

    private final String FILE_HD = "data/hoadon.txt";
    private final String FILE_CT_HD = "data/chitiet_hoadon.txt";

    private List<HoaDon> dsHoaDon;

    // GETTER
    public List<HoaDon> getDsHoaDon() {
        return this.dsHoaDon;
    }

    public QuanLyHoaDon() {
        this.dsHoaDon = new ArrayList<>();
        doctuFile(); // Load dữ liệu khi khởi tạo
    }

    // Chức năng
    @Override
    public void them(HoaDon hd) {
        dsHoaDon.add(hd);
        ghivaoFile();
    }

    @Override
    public boolean themHopLe(HoaDon hd) {
        if (tim(hd.getMaHD()) != null) {
            return false;
        }
        them(hd);
        return true;
    }

    @Override
    public void xoa(HoaDon hd) {
        dsHoaDon.removeIf(h -> h.getMaHD().equals(hd.getMaHD()));
        ghivaoFile();
    }

    @Override
    public boolean xoaHopLe(HoaDon hd) {
        if (tim(hd.getMaHD()) == null) {
            return false;
        }
        xoa(hd);
        return true;
    }

    @Override
    public void sua(HoaDon hd) {
        for (int i = 0; i < dsHoaDon.size(); i++) {
            if (dsHoaDon.get(i).getMaHD().equals(hd.getMaHD())) {
                ArrayList<ChiTietHoaDon> ChiTietCu = dsHoaDon.get(i).getDsChiTiet();
                dsHoaDon.set(i, hd);
                for (ChiTietHoaDon ct : ChiTietCu) {
                    dsHoaDon.get(i).themChiTiet(ct);
                }

                ghiHoaDon();
                break;
            }
        }
    }

    @Override
    public void thongKe() {
        int tongHoaDon = dsHoaDon.size();
        double tongTienThu = 0;

        for (HoaDon hd : dsHoaDon) {
            tongTienThu += hd.tinhTongTien();
        }
        System.out.println("Tổng số hóa đơn: " + tongHoaDon);
        System.out.println("Tổng số tiền thu: " + tongTienThu);
    }

    @Override
    public HoaDon tim(String maHD) {
        for (HoaDon hd : dsHoaDon) {
            if (hd.getMaHD().equals(maHD)) {
                return hd;
            }
        }
        return null;
    }

    @Override
    public void doctuFile() {

        dsHoaDon.clear();
        List<String> linesHD = FileHelper.docFile(FILE_HD);
        for (String line : linesHD) {
            HoaDon hd = HoaDon.fromString(line);
            if (hd != null) {
                dsHoaDon.add(hd);
            }
        }

        List<String> linesCTHD = FileHelper.docFile(FILE_CT_HD);
        for (String line : linesCTHD) {
            ChiTietHoaDon ct = ChiTietHoaDon.fromString(line);
            if (ct != null) {
                // Lấy maHD từ chi tiết
                String maHD_cua_CT = ct.getMaHD();

                // Tìm Hóa đơn tương ứng trong dsHoaDon
                HoaDon hoaDonTimDuoc = tim(maHD_cua_CT);

                if (hoaDonTimDuoc != null) {
                    hoaDonTimDuoc.themChiTiet(ct);
                }
            }
        }
    }

    @Override
    public void ghivaoFile() {
        List<String> linesHD = new ArrayList<>();
        for (HoaDon hd : dsHoaDon) {
            linesHD.add(hd.toString());
        }
        FileHelper.ghiFile(FILE_HD, linesHD);

        List<String> linesCTHD = new ArrayList<>();
        for (HoaDon hd : dsHoaDon) {
            // Lấy danh sách chi tiết CỦA RIÊNG HÓA ĐƠN ĐÓ
            for (ChiTietHoaDon ct : hd.getDsChiTiet()) {
                linesCTHD.add(ct.toString());
            }
        }
        FileHelper.ghiFile(FILE_CT_HD, linesCTHD);
    }

    private void inChiTietHoaDon(HoaDon hd) {
        System.out.println("\n========================================");
        System.out.println("Mã HD: " + hd.getMaHD() + " | Ngày: " + hd.getNgayLapHD());
        System.out.println("Nhân viên: " + hd.getMaNV() + " | Khách hàng: " + hd.getMaKH());
        System.out.println("--- Chi tiết ---");

        if (hd.getDsChiTiet() == null || hd.getDsChiTiet().isEmpty()) {
            System.out.println("  (Hóa đơn này không có sản phẩm nào)");
        } else {
            for (ChiTietHoaDon ct : hd.getDsChiTiet()) {
                System.out.println(
                        String.format("  + Mã SP: %-10s | SL: %-3d | Đơn giá: %-10.0f | Thành tiền: %-10.0f",
                                ct.getMaSP(),
                                ct.getSoLuong(),
                                ct.getDonGia(),
                                ct.thanhTien()));
            }
        }
        System.out.println("---");
        System.out.println("TỔNG TIỀN: " + String.format("%.0f VND", hd.tinhTongTien()));
    }

    public void inMotHoaDon(String maHD) {
        System.out.println("--- XUẤT HÓA ĐƠN: " + maHD + " ---");
        // Dùng hàm tim() để tìm hóa đơn rồi kiểm tra kết quả
        HoaDon hdCanXuat = tim(maHD);
        if (hdCanXuat == null) {
            System.out.println("Lỗi: Không tìm thấy hóa đơn có mã " + maHD);
        } else {
            inChiTietHoaDon(hdCanXuat);
        }
    }

    @Override
    public void xuat() {
        System.out.println("--- DANH SÁCH HÓA ĐƠN ---");
        if (dsHoaDon.isEmpty()) {
            System.out.println("Chưa có hóa đơn nào.");
            return;
        }

        for (HoaDon hd : dsHoaDon) {
            inChiTietHoaDon(hd);
        }
    }

    private void ghiHoaDon() {
        List<String> linesHD = new ArrayList<>();
        for (HoaDon hd : dsHoaDon) {
            linesHD.add(hd.toString());
        }
        FileHelper.ghiFile(FILE_HD, linesHD);
    }

    public boolean themChiTietVaoHoaDon(String maHD, ChiTietHoaDon ctMoi, QuanLyKho qlKho) {
        // Tìm hóa đơn
        HoaDon hd = tim(maHD);
        if (hd == null) {
            System.out.println("Lỗi: Không tìm thấy hóa đơn " + maHD);
            return false;
        }

        // Kiểm tra sản phẩm này đã có trong hóa đơn chưa
        for (ChiTietHoaDon ct : hd.getDsChiTiet()) {
            if (ct.getMaSP().equals(ctMoi.getMaSP())) {
                System.out.println(
                        "Lỗi: Sản phẩm " + ctMoi.getMaSP() + " đã có trong hóa đơn. Vui lòng dùng 'Sửa chi tiết'.");
                return false;
            }
        }

        // Kiểm tra tồn kho
        int soLuongTon = qlKho.soLuongTon(ctMoi.getMaSP());
        if (ctMoi.getSoLuong() > soLuongTon) {
            System.out.println("Lỗi: Không đủ hàng " + ctMoi.getMaSP() + " (Chỉ còn " + soLuongTon + ")");
            return false;
        }

        // Nếu ổn thì trừ kho
        qlKho.giamSoLuong(ctMoi.getMaSP(), ctMoi.getSoLuong());

        // Thêm chi tiết vào ĐỐI TƯỢNG Hóa đơn
        hd.themChiTiet(ctMoi);

        // Lưu lại file chitiet_hoadon.txt (thông qua hàm ghivaoFile)
        ghivaoFile();
        System.out.println("Thêm sản phẩm " + ctMoi.getMaSP() + " vào hóa đơn " + maHD + " thành công.");
        return true;
    }

    public boolean suaChiTietHoaDon(String maHD, String maSP, int soLuongMoi, QuanLyKho qlKho) {
        // Nếu số lượng mới <= 0, thì coi như là xóa
        if (soLuongMoi <= 0) {
            return xoaChiTietHoaDon(maHD, maSP, qlKho);
        }

        // Tìm hóa đơn
        HoaDon hd = tim(maHD);
        if (hd == null) {
            System.out.println("Lỗi: Không tìm thấy hóa đơn " + maHD);
            return false;
        }

        // Tìm chi tiết sản phẩm trong hóa đơn đó
        ChiTietHoaDon ctCanSua = null;
        for (ChiTietHoaDon ct : hd.getDsChiTiet()) {
            if (ct.getMaSP().equals(maSP)) {
                ctCanSua = ct;
                break;
            }
        }

        if (ctCanSua == null) {
            System.out.println("Lỗi: Không tìm thấy sản phẩm " + maSP + " trong hóa đơn " + maHD);
            return false;
        }

        // Tính toán chênh lệch số lượng để điều chỉnh kho
        int soLuongCu = ctCanSua.getSoLuong();
        int chenhLech = soLuongMoi - soLuongCu;

        if (chenhLech > 0) {
            // MUA THÊM
            // Kiểm tra kho xem có đủ hàng cho phần chênh lệch không
            int soLuongTon = qlKho.soLuongTon(maSP);
            if (chenhLech > soLuongTon) {
                System.out.println("Lỗi: Không đủ hàng " + maSP + " (Chỉ còn " + soLuongTon + " để thêm)");
                return false;
            }
            // Trừ kho phần chênh lệch
            qlKho.giamSoLuong(maSP, chenhLech);

        } else if (chenhLech < 0) {
            // TRẢ LẠI
            // Trả lại hàng vào kho
            // (chenhLech là số âm, nên -chenhLech là số dương)
            qlKho.tangSoLuong(maSP, -chenhLech);
        }

        // Cập nhật số lượng mới vào ĐỐI TƯỢNG
        ctCanSua.setSoLuong(soLuongMoi);
        // Lưu lại file
        ghivaoFile();
        System.out.println("Cập nhật sản phẩm " + maSP + " thành số lượng " + soLuongMoi + " thành công.");
        return true;
    }

    public boolean xoaChiTietHoaDon(String maHD, String maSP, QuanLyKho qlKho) {
        // Tìm hóa đơn
        HoaDon hd = tim(maHD);
        if (hd == null) {
            System.out.println("Lỗi: Không tìm thấy hóa đơn " + maHD);
            return false;
        }

        // Tìm chi tiết sản phẩm trong hóa đơn đó
        ChiTietHoaDon ctCanXoa = null;
        for (ChiTietHoaDon ct : hd.getDsChiTiet()) {
            if (ct.getMaSP().equals(maSP)) {
                ctCanXoa = ct;
                break;
            }
        }

        if (ctCanXoa == null) {
            System.out.println("Lỗi: Không tìm thấy sản phẩm " + maSP + " trong hóa đơn " + maHD);
            return false;
        }

        // Lấy số lượng của sản phẩm sắp xóa để trả lại kho
        int soLuongTraLai = ctCanXoa.getSoLuong();

        // Trả hàng về kho
        qlKho.tangSoLuong(maSP, soLuongTraLai);

        // Xóa chi tiết ra khỏi ĐỐI TƯỢNG Hóa đơn
        hd.getDsChiTiet().remove(ctCanXoa);

        // Lưu lại file
        ghivaoFile();
        System.out.println("Xóa sản phẩm " + maSP + " khỏi hóa đơn " + maHD + " thành công.");
        return true;
    }
}
