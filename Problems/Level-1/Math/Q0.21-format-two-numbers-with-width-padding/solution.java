/**
 * Problem: Q0.21 - Format Two Numbers with Width Padding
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
      int a=sc.nextInt();
      int b=sc.nextInt();

      System.out.printf("%05d%n%5d",a,b);
    }
}
