/**
 * Problem: Q0.56 - Sum of Factorials from 1 to N
 * Category: Math
 * Difficulty: Beginner
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-20
 * Language: java
 */

import java.util.Scanner;
import java.math.BigInteger;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here

      int n = sc.nextInt();
      BigInteger fact=BigInteger.ONE;
      BigInteger sum=BigInteger.ZERO;

      for(int i=1;i<=n;i++){
        fact=
       fact. multiply(BigInteger.valueOf(i));
        sum=sum.add(fact);
      }
      System.out.println(sum);
        
    }
}
