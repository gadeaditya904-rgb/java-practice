/*
The first line contains an integer,T , denoting the number of test cases.
Each test case,T , is comprised of a single line with an integer,n , which can be arbitrarily large or small.

For each input variable n and appropriate primitive datatype , you must determine if the given primitives are capable of storing it. If yes, then print:

n can be fitted in:
* dataType
*/


import java.util.*;
import java.math.*;

public class Solution {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int t = sc.nextInt();

        for (int i = 0; i < t; i++) {
            BigInteger num = sc.nextBigInteger();

            BigInteger min = BigInteger.valueOf(Long.MIN_VALUE);
            BigInteger max = BigInteger.valueOf(Long.MAX_VALUE);

            if (num.compareTo(min) < 0 || num.compareTo(max) > 0) {
                System.out.println(num + " can't be fitted anywhere.");
            } else {
                System.out.println(num + " can be fitted in:");

                if (num.compareTo(BigInteger.valueOf(Byte.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Byte.MAX_VALUE)) <= 0)
                    System.out.println("* byte");

                if (num.compareTo(BigInteger.valueOf(Short.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Short.MAX_VALUE)) <= 0)
                    System.out.println("* short");

                if (num.compareTo(BigInteger.valueOf(Integer.MIN_VALUE)) >= 0 &&
                    num.compareTo(BigInteger.valueOf(Integer.MAX_VALUE)) <= 0)
                    System.out.println("* int");

                System.out.println("* long");
            }
        }

        sc.close();
    }
}
