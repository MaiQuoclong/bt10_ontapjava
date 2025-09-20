package com.mycompany.bt10_ontapjava;

import java.util.Scanner;

public class BienLai extends KhachHang {
    private int chiSoCu;
    private int chiSoMoi;
    private double soTienPhaiTra;

    // Constructor mặc định
    public BienLai() {
        super();
    }

    // Constructor đầy đủ
    public BienLai(String hoTenChuHo, String soNha, String maCongTo, int chiSoCu, int chiSoMoi) {
        super(hoTenChuHo, soNha, maCongTo);
        this.chiSoCu = chiSoCu;
        this.chiSoMoi = chiSoMoi;
        tinhTien();
    }

    public void nhap() {
        super.nhap();
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap chi so cu: ");
        chiSoCu = sc.nextInt();
        System.out.print("Nhap chi so moi: ");
        chiSoMoi = sc.nextInt();
        tinhTien();
    }

    private void tinhTien() {
        soTienPhaiTra = (chiSoMoi - chiSoCu) * 750;
    }

    public void hienThi() {
        super.hienThi();
        System.out.println(", Chi so cu: " + chiSoCu +
                           ", Chi so moi: " + chiSoMoi +
                           ", So tien phai tra: " + soTienPhaiTra);
    }
}
