/*
The first line contains an integer, q, denoting the number of queries.
Each line i of the q subsequent lines contains three space-separated integers describing the respective a, b, and c values for that query.
*/

import java.io.*;
import java.util.*;

public class Solution {

    public static void main(String[] args) {
     Scanner sc = new Scanner(System.in);
     int q = sc.nextInt();
     for(int i=0;i<q;i++)
     {
        int a = sc.nextInt();
        int b = sc.nextInt();
        int n = sc.nextInt();
        
        int sum = a;
        int power = 1;
        for(int j=0;j<n;j++)
        {
            sum = sum + (power*b);
            System.out.print(sum + " ");
            power = power *2;
        }
        System.out.println();
     }
     sc.close();
    }
}