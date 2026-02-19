package br.com.alan.processordesignpatterns.utils;

import java.text.NumberFormat;
import java.util.Locale;

public final class MoneyUtils {

    private static final NumberFormat BRL =
            NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    private MoneyUtils() {}

    public static String brl(double value) {
        return BRL.format(value);
    }
}
