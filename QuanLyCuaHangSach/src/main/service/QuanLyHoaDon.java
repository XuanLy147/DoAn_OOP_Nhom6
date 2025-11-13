package main.service;

import main.model.HoaDon;
import main.model.ChiTietHoaDon;
import main.service.Interface.ChucNang;
import main.util.FileHelper;

import java.util.*;

public final class QuanLyHoaDon implements ChucNang<HoaDon> {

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
        return tim(hd.getMaHD()) == null;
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
            for (ChiTietHoaDon ct : hd.getdsChiTietHD()) {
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

        if (hd.getdsChiTietHD() == null || hd.getdsChiTietHD().isEmpty()) {
            System.out.println("  (Hóa đơn này không có sản phẩm nào)");
        } else {
            for (ChiTietHoaDon ct : hd.getdsChiTietHD()) {
                System.out.println(
                        String.format("  + Mã SP: %-10s | Tên SP: %-10s |SL: %-3d | Đơn giá: %-10.0f | Thành tiền: %-10.0f",
                                ct.getMaSP(),
                                ct.getTenSP(),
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

    // private void ghiHoaDon() {
    //     List<String> linesHD = new ArrayList<>();
    //     for (HoaDon hd : dsHoaDon) {
    //         linesHD.add(hd.toString());
    //     }
    //     FileHelper.ghiFile(FILE_HD, linesHD);
    // }

    public boolean themChiTietVaoHoaDon(String maHD, ChiTietHoaDon ctMoi, QuanLyKho qlKho) {
        // Tìm hóa đơn
        HoaDon hd = tim(maHD);
        if (hd == null) {
            System.out.println("Lỗi: Không tìm thấy hóa đơn " + maHD);
            return false;
        }

        // Kiểm tra sản phẩm này đã có trong hóa đơn chưa
        for (ChiTietHoaDon ct : hd.getdsChiTietHD()) {
            if (ct.getMaSP().equals(ctMoi.getMaSP())) {
                System.out.println(
                        "Lỗi: Sản phẩm " + ctMoi.getMaSP() + " đã có trong hóa đơn.");
                return false;
            }
        }

        // Kiểm tra tồn kho
        int soLuongTon = qlKho.kiemTraTonKho(ctMoi.getMaSP());
        if (ctMoi.getSoLuong() > soLuongTon) {
            System.out.println("Lỗi: Không đủ hàng " + ctMoi.getMaSP() + " (Chỉ còn " + soLuongTon + ")");
            return false;
        }

        // Nếu ổn thì trừ kho
        qlKho.thaydoiTonKho(ctMoi.getMaSP(), -ctMoi.getSoLuong());

        // Thêm chi tiết vào ĐỐI TƯỢNG Hóa đơn
        hd.themChiTiet(ctMoi);

        // Lưu lại file chitiet_hoadon.txt (thông qua hàm ghivaoFile)
        ghivaoFile();
        System.out.println("Thêm sản phẩm " + ctMoi.getMaSP() + " vào hóa đơn " + maHD + " thành công.");
        return true;
    }

    // Cộng điểm tích lũy cho khách hàng sau khi thanh toán
    public void capNhatDiemTichLuy(String maKH, double diemThem) {
        QuanLyKhachHang qlKH = new QuanLyKhachHang();
        qlKH.doctuFile();

        // Tìm khách hàng
        main.model.KhachHang kh = qlKH.tim(maKH);
        if (kh != null) {
            kh.themDiem(diemThem);
            qlKH.ghivaoFile();
        }
    }

    @Override
    public void sua(HoaDon hdMoi) {
    }

    @Override
    public void xoa(HoaDon hd) {
    }

    @Override
    public boolean xoaHopLe(HoaDon hd) {
        return false;
    }
}
