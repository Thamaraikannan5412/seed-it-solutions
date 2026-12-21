/**
 * Problem: Q0.17 - Octal or Hexadecimal to Decimal
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-21
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String n=sc.nextLine();
      int decimal=Integer.decode(n);
      System.out.println(decimal);
    }
}
