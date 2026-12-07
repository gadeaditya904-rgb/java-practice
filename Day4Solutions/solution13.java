/*
Given a double-precision number,payment , denoting an amount of money, use the NumberFormat class' getCurrencyInstance method to convert  into the US, Indian, Chinese, and French currency formats. Then print the formatted values as follows:
*/

import java.text.*;
import java.util.*;

public class Solution {
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        double payment = sc.nextDouble();

        NumberFormat us =
            NumberFormat.getCurrencyInstance(Locale.US);

        Locale india = new Locale("en", "IN");
        NumberFormat in =
            NumberFormat.getCurrencyInstance(india);

        NumberFormat china =
            NumberFormat.getNumberInstance(Locale.US);

        china.setMinimumFractionDigits(2);
        china.setMaximumFractionDigits(2);

        DecimalFormatSymbols fs =
            new DecimalFormatSymbols(Locale.FRANCE);

        fs.setGroupingSeparator('\u00A0');
        fs.setDecimalSeparator(',');

        DecimalFormat france =
            new DecimalFormat("#,##0.00", fs);

        System.out.println("US: " + us.format(payment));

        System.out.println("India: " +
            in.format(payment).replace("\u20B9", "Rs."));

        System.out.println("China: " +
            "\uFFE5" + china.format(payment));

        System.out.println("France: " +
            france.format(payment) + " " + "\u20AC");

        sc.close();
    }
}
