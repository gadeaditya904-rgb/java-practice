/*

Write a Java program that:
1. Takes the number of test cases.
2. Reads each Regex pattern.
3. Uses Pattern.compile() to check the pattern.
4. Uses try-catch to handle invalid patterns.
5. Prints Valid or Invalid.
*/

import java.io.*;
import java.util.*;
import java.util.regex.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       sc.nextLine();
       for(int i = 0 ; i<n;i++)
       {
          String pattern = sc.nextLine();
            
        try{
          Pattern.compile(pattern);
          System.out.println("Valid");
        }catch(PatternSyntaxException  e){
            System.out.println("Invalid");
        }
       }
    }
}