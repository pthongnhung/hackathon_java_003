package cau1;

import java.util.Scanner;

public class Cau1_Phan1 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String input = sc.nextLine();
        int letters = 0;
        int digits = 0;
        int specials = 0;
        // duyet tung ky tu
        for (int i = 0; i < input.length(); i++) {
            char ch = input.charAt(i);

            if (Character.isLetter(ch)) {
                letters++;
            } else if (Character.isDigit(ch)) {
                digits++;
            } else {
                specials++;
            }
        }
        // in so luong lon nhat
        int max = Math.max(letters, Math.max(digits, specials));
        System.out.println(max);
    }
}