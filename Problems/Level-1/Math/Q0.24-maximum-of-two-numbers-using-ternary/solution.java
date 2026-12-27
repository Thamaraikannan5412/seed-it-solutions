/**
 * Problem: Q0.24 - Maximum of Two Numbers using Ternary
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-27
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
        int a=sc.nextInt();
        int b=sc.nextInt();

      int max=(a>b)?a:b;
      System.out.println(max);
    }
}
