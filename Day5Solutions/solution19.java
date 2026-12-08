
/*
Write a class called MyRegex which will contain a string pattern. You need to write a regular expression and assign it to the pattern such that it can be used to validate an IP address. Use the following definition of an IP address:
*/
import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
       Scanner sc = new Scanner(System.in);
      
       String pattern = "((\\d{1,2}|0\\d{2}|1\\d{2}|2[0-4]\\d|25[0-5])\\.){3}(\\d{1,2}|0\\d{2}|1\\d{2}|2[0-4]\\d|25[0-5])";
       
       while(sc.hasNextLine()){
         String s = sc.nextLine();
       if(s.matches(pattern)){
        System.out.println("true");
        
       }
       else{
        System.out.println("false");
       }
       }
       sc.close();
    }
}