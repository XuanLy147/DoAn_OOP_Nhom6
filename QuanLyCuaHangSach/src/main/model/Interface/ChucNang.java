package main.model.Interface;

public interface ChucNang<T> {
    // Thêm 1 phần tử
    void them(T obj);

    // Sửa 1 phần tử
    void sua(T obj);

    // Xóa 1 phần tử
    void xoa(T obj);

    // Tìm kiếm theo mã
    T tim(String ma);

    // Thống kê dữ liệu
    void thongKe();

    // Đọc dữ liệu từ file
    void doctuFile();

    // Xuất ra console / GUI
    void output();

    // Thêm hợp lệ: check trước khi thêm
    boolean themHopLe(T obj);

    // Xóa hợp lệ: check trước khi xóa
    boolean xoaHopLe(T obj);

    // Ghi vào file
    void ghivaoFile();
}