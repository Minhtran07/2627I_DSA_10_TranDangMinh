package week7;
import java.io.*;
import java.util.*;

public class Bai1 {

    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String A = sc.next();

        // Đảo ngược chuỗi A bằng StringBuilder
        String reversed = new StringBuilder(A).reverse().toString();

        // So sánh chuỗi gốc và chuỗi đảo ngược
        if (A.equals(reversed)) {
            System.out.println("Yes");
        } else {
            System.out.println("No");
        }

        sc.close();
    }
}