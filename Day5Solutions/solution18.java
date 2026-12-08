/*
Two strings, a and b, are called anagrams if they contain all the same characters in the same frequencies. For this challenge, the test is not case-sensitive. For example, the anagrams of CAT are CAT, ACT, tac, TCA, aTC, and CtA.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     String s1 = sc.nextLine().toLowerCase();
     String s2 = sc.nextLine().toLowerCase();
     if(s1.length()!=s2.length()){
        System.out.println("Not Anagarams");
        
     }
     else{
        char[] a= s1.toCharArray();
        char[] b = s2.toCharArray();
        Arrays.sort(a);
        Arrays.sort(b);
        
        if(Arrays.equals(a, b)){
            System.out.println("Anagrams");
            
        }
        else{
            System.out.println("Not Anagrams");
        }
     }
     sc.close();
    }
}
