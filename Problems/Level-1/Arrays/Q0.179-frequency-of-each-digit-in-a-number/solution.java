/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
 * Category: Arrays
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-25
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      String n= sc.nextLine();
      int[]count=new int[10];

      for (int i=0;i<n.length();i++){
        char ch=n.charAt(i);
        count[ch - '0']++;
      }
      for(int i=0;i<=9;i++){
        System.out.println(i+" : "+count[i]);
      }
    }
}
