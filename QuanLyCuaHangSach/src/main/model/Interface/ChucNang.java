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

    // xuat dữ liệu ra
    void xuat();

    // Thống kê dữ liệu
    void thongKe();

    // Thêm hợp lệ: check trước khi thêm
    boolean themHopLe(T obj);

    // Xóa hợp lệ: check trước khi xóa
    boolean xoaHopLe(T obj);

    // Đọc dữ liệu từ file
    void doctuFile();

    // Ghi dữ liệu vào file
    void ghivaoFile();

    //out put
    void output();
}
