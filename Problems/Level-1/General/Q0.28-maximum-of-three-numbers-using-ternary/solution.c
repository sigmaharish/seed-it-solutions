/**
 * Problem: Q0.28 - Maximum of Three Numbers using Ternary
 * Category: General
 * Difficulty: Easy
 * Level: Level 1
 * Platform: SEED-IT Platform (https://seedit.site)
 * Date Solved: 2026-12-18
 * Language: c
 */

#include <stdio.h>

int main() {
    // Write your solution here
  int a,b,c;
  scanf("%d%d%d",&a,&b,&c);
  if(a>b&&a>c){
    printf("%d",a);
  }
  else if(b>c){
    printf("%d",b);
  }
  else{
    printf("%d",c);
  }
    return 0;
}
