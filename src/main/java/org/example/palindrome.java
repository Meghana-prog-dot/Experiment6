package org.example;

public class palindrome {
        public static void main(String[] args) {
            int num = 121;   // number to check
            int original = num;
            int reverse = 0;

            while (num != 0) {
                int digit = num % 10;
                reverse = reverse * 10 + digit;
                num = num / 10;
            }

            if (original == reverse) {
                System.out.println("Palindrome number");
            } else {
                System.out.println("Not a palindrome");
            }
        }
    }
