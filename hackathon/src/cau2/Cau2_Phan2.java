package cau2;

import java.util.Scanner;

public class Cau2_Phan2 {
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

        // sap xep: le dung truoc giam dan, chan dung sau tang dan
        for (int i = 0; i < n - 1; i++) {
            for (int j = i + 1; j < n; j++) {

                // neu arr[i] la chan va arr[j] la le thi doi cho
                if (arr[i] % 2 == 0 && arr[j] % 2 != 0) {
                    int temp = arr[i];
                    arr[i] = arr[j];
                    arr[j] = temp;
                }

                // neu ca hai la le thi sap xep giam dan
                else if (arr[i] % 2 != 0 && arr[j] % 2 != 0) {
                    if (arr[i] < arr[j]) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }

                // neu ca hai la chan thi sap xep tang dan
                else if (arr[i] % 2 == 0 && arr[j] % 2 == 0) {
                    if (arr[i] > arr[j]) {
                        int temp = arr[i];
                        arr[i] = arr[j];
                        arr[j] = temp;
                    }
                }
            }
        }

        for (int i = 0; i < n; i++) {
            System.out.print(arr[i] + " ");
        }
    }
}