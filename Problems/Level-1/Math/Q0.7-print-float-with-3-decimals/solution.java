/**
 * Problem: Q0.7 - Print Float with 3 Decimals
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-20
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      double num=sc.nextDouble();
      System.out.printf("%.3f",num);
    }
  
}
