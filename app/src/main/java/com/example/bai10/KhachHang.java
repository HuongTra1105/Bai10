package com.example.bai10;
public class KhachHang {
    protected String tenChuHo123;
    protected int soNha123;
    protected String maCongTo123;

    public KhachHang() {}
    public KhachHang(String tenChuHo123, int soNha123, String maCongTo123) {
        this.tenChuHo123 = tenChuHo123;
        this.soNha123 = soNha123;
        this.maCongTo123 = maCongTo123;
    }
    public String getTenChuHo123() {
        return tenChuHo123;
    }
    public int getSoNha123() {
        return soNha123;
    }
    public String getMaCongTo123() {
        return maCongTo123;
    }
}
