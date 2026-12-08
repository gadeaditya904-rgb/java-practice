/*
A palindrome is a word, phrase, number, or other sequence of characters which reads the same backward or forward.

Given a string A, print Yes if it is a palindrome, print No otherwise.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
       String s = sc.nextLine();
       String rev="";
       for(int i =s.length()-1;i>=0;i--){
        rev = rev+s.charAt(i);
       }
       if(s.equals(rev)){
        System.out.println("Yes");
       }
       else{
        System.out.println("No");
       }
       sc.close();
    }
}