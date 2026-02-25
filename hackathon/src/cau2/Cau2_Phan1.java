package cau2;

import java.util.Scanner;

public class Cau2_Phan1 {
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

        // gan tong ban dau
        int maxSum = arr[0] + arr[1];
        int first = arr[0];
        int second = arr[1];

        // duyet tim cap lien ke co tong lon nhat
        for (int i = 0; i < n - 1; i++) {
            int sum = arr[i] + arr[i + 1];

            if (sum > maxSum) {
                maxSum = sum;
                first = arr[i];
                second = arr[i + 1];
            }
        }

        System.out.println("cap so lien ke co tong lon nhat: "
                + first + " va " + second + " (tong: " + maxSum + ")");
    }
}
