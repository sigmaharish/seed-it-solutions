/**
 * Problem: Q0.45 - Check Vowel or Consonant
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
      char ch=sc.next().charAt(0);
      if((ch=='i'||ch=='I')||(ch=='a'||ch=='A')||(ch=='e'||ch=='E')||(ch=='o'||ch=='O')||(ch=='u'||ch=='U')){
        System.out.println("Vowel");
      }
      else{
        System.out.println("Consonant");
      }
    }
}
