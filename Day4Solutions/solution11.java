/*
Problem Statement:
You are given an integer n. Convert this integer into a String.
If your code successfully converts n into a String, the code will print "Good job". Otherwise, it will print "Wrong answer".
The range of n is from -100 to 100 inclusive.
Input Format:
A single integer n.
Output Format:
- Print Good job if the conversion is successful.
- Otherwise, print Wrong answer.
*/


import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       int n = sc.nextInt();
       String s = String.valueOf(n) ;
       if(n==Integer.parseInt(s))
        System.out.println("Good job");
        else
        System.out.println("Wrong answer");
    }
}