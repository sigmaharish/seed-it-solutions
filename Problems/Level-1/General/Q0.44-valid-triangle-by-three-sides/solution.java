/**
 * Problem: Q0.44 - Valid Triangle by Three Sides
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: java
 */

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        // Write your solution here
      int a,b,c;
      a=sc.nextInt();
      b=sc.nextInt();
      c=sc.nextInt();
      if((a>0&&b>0&&c>0)&&(a+b>c&&a+c>b&&b+c>a)){
        System.out.println("Valid");
      }
      else{
        System.out.println("Not Valid");
      }
    }
}
