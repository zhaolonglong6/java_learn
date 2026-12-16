package com.zll;

import java.util.Scanner;

public class Test {
    static void main() {
       for (int i = 1; i < 5; i++) {
           for (int j = 0; j <= 5-i; j++) {
               System.out.print(" ");
           }
           for (int j = 1; j <= i; j++){
               System.out.print("8");
           }
           System.out.println();
       }

       for (int i = 1; i < 5; i++) {
           for (int j = 1; j <= i; j++) {
               System.out.print(" ");
           }
           for (int j = 0; j <= 5-i; j++){
               System.out.print("8");
           }
           System.out.println();
       }

    }
}
