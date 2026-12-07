/*
Write a Java program that:
1. Takes a sentence as input.
2. Separates individual words (tokens).
3. Ignores spaces and punctuation marks.
4. Counts the total number of tokens.
5. Prints the total count.
6. Prints each token on a separate line.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
      Scanner sc = new Scanner(System.in);
      String s = sc.nextLine().trim();
      if(s.isEmpty()){
        System.out.println(0);
      }
      else{
        String[] words = s.split( "[^A-Za-z]+");
        System.out.println(words.length);
        for(String word :words){
            System.out.println(word);
        }
      }
      sc.close();
        
    }
}