package cau3;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        // nhap so luong phan tu
        System.out.printf("Nhap so phan tu n: ");
        int n = sc.nextInt();
        int[] arr = new int[n];

        // nhap mang
        for (int i = 0; i < n; i++) {
            arr[i] = sc.nextInt();
        }

        boolean found = false;

        // loc va in cac phan tu > 100
        for (int i = 0; i < n; i++) {
            if (arr[i] > 100) {
                System.out.print(arr[i] + " ");
                found = true;
            }
        }

        // neu khong co phan tu hop le
        if (!found) {
            System.out.println("khong co phan tu hop le");
        }
    }
}