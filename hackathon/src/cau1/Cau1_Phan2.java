package cau1;

import java.util.Scanner;

public class Cau1_Phan2 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        String fullName = sc.nextLine();

        // xoa khoang trang thua va chuyen ve chu thuong va tach cac tu
        fullName = fullName.trim().replaceAll("\\s+", " ").toLowerCase();
        String[] parts = fullName.split(" ");

        String lastName = parts[parts.length - 1];

        StringBuilder email = new StringBuilder(lastName);

        // them chu cai dau cua ho va ten dem
        for (int i = 0; i < parts.length - 1; i++) {
            email.append(parts[i].charAt(0));
        }

        // them duoi email
        email.append("@rikkei.edu.com");
        System.out.println(email.toString());
    }
}
