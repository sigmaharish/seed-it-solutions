/**
 * Problem: Q0.179 - Frequency of Each Digit in a Number
 * Category: General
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
      int n=sc.nextInt();
      for(int i=0; i<=9 ;i++){
        int count=0;
        int temp=n;
        while(temp>0){
          if(temp%10==i){
            count++;
          }
          temp/=10;
        }
        System.out.print(i);
        System.out.print(" : ");
        System.out.print(count);
        System.out.println();
      }
    }
}
