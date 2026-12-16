/**
 * Problem: Q0.9 - Print Integer with Explicit Sign
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-16
 * Language: c
 */

#include <stdio.h>

int main() {
    // Write your solution here
  int a;
  scanf("%d",&a);
  if(a<0){
    printf("%d",a); 
  }
  else{
    printf("+%d",a);
  }
    return 0;
}
