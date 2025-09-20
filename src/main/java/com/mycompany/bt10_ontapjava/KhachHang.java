package com.mycompany.bt10_ontapjava;

import java.util.Scanner;

public class KhachHang {
    private String hoTenChuHo;
    private String soNha;
    private String maCongTo;

    // Constructor mặc định
    public KhachHang() {}

    // Constructor đầy đủ
    public KhachHang(String hoTenChuHo, String soNha, String maCongTo) {
        this.hoTenChuHo = hoTenChuHo;
        this.soNha = soNha;
        this.maCongTo = maCongTo;
    }

    public void nhap() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap ho ten chu ho: ");
        hoTenChuHo = sc.nextLine();
        System.out.print("Nhap so nha: ");
        soNha = sc.nextLine();
        System.out.print("Nhap ma cong to: ");
        maCongTo = sc.nextLine();
    }

    public void hienThi() {
        System.out.print("Ho ten chu ho: " + hoTenChuHo +
                         ", So nha: " + soNha +
                         ", Ma cong to: " + maCongTo);
    }
}
