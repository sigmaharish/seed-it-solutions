/**
 * Problem: Q0.49 - Find Cartesian Quadrant of Point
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
      int x,y;
      x=sc.nextInt();
      y=sc.nextInt();
      if(x>0&&y>0){
        System.out.println("Point lies in the First quandrant");
      }
      else if(x<0&&y<0){
        System.out.println("Point lies in the Third quandrant");
      }
      else if(x>0&&y<0){
        System.out.println("Point lies in the Fourth quandrant");
      }
      else if(x<0&&y>0){
        System.out.println("Point lies in the Second quandrant");
      }
      else if(x==0&&y==0){
        System.out.println("Point lies at the origin");
      }
    }
}
