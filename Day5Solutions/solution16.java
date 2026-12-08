/*
Problem statement
You are given a string s and an integer k.
Your task is to find:
The lexicographically smallest substring.
The lexicographically largest substring.
Both substrings must contain exactly k characters.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     String s = sc.next();
     int k = sc.nextInt();
     
     String smallest = s.substring(0,k);
     String largest = s.substring(0,k);
     
     for(int i =1 ;i<=s.length()-k;i++){
        String sub = s.substring(i,i+k);
        if(sub.compareTo(smallest)<0){
            smallest = sub;
        }
        if(sub.compareTo(largest)>0){
            largest = sub;
            
        }
     }
     System.out.println(smallest);
     System.out.println(largest);
     
     sc.close();
    }
}