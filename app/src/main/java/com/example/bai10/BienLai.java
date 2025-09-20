package com.example.bai10;
public class BienLai extends KhachHang{
    private int chiSoMoi123;
    private int chiSoCu123;
    private double tien123;

    public BienLai(String tenChuHo123, int soNha123, String maCongTo123,
                   int chiSoMoi123, int chiSoCu123) {
        super(tenChuHo123, soNha123, maCongTo123);
        this.chiSoMoi123 = chiSoMoi123;
        this.chiSoCu123 = chiSoCu123;
        this.tien123 = (chiSoMoi123 - chiSoCu123) * 750;
    }
    public int getChiSoMoi123() {
        return chiSoMoi123;
    }
    public int getChiSoCu123() {
        return chiSoCu123;
    }
    public double getTien123() {
        return tien123;
    }
}
