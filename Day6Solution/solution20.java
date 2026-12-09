/*
There are three lines of output:
For the first line, sum the lengths of A and B .
For the second line, write Yes if A  is lexicographically greater than B  otherwise print No instead.
For the third line, capitalize the first letter in both A and B and print them on a single line, separated by a space.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String A = sc.nextLine();
      String B = sc.nextLine();
      
      //Addition of length of two string 
      System.out.println(A.length()+B.length());
      
      //Lexicographically comparison
      if(A.compareTo(B)>0){
        System.out.println("Yes");
      }
      else{
        System.out.println("No");
      }
      
      //Capitalize first Letter
      String a = A.substring(0,1).toUpperCase()+A.substring(1);  
      /*A.substring(0, 1) : It extracts characters starting from index 0 and ending before index 1
      A.substring(1):It extracts the string starting from index 1 until the end
      */
      
      String b = B.substring(0,1).toUpperCase()+B.substring(1);
      
      System.out.println(a + " " + b);
      sc.close();
    }
}