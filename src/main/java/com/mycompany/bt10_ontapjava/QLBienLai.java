package com.mycompany.bt10_ontapjava;

import java.util.ArrayList;
import java.util.Scanner;

public class QLBienLai {
    private ArrayList<BienLai> ds = new ArrayList<>();

    public void nhapDS() {
        Scanner sc = new Scanner(System.in);
        System.out.print("Nhap so ho su dung dien: ");
        int n = sc.nextInt();
        sc.nextLine();
        for (int i = 0; i < n; i++) {
            System.out.println("\nNhap thong tin ho thu " + (i + 1) + ":");
            BienLai bl = new BienLai();
            bl.nhap();
            ds.add(bl);
        }
    }

    public void hienThiDS() {
        System.out.println("\n--- Danh sach bien lai ---");
        for (BienLai bl : ds) {
            bl.hienThi();
        }
    }
}
