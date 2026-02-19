package br.com.alan.processordesignpatterns.app;

import java.text.NumberFormat;
import java.util.Locale;

public class MoneyFormatter {
    private static final NumberFormat BRL = NumberFormat.getCurrencyInstance(new Locale("pt", "BR"));

    public static String brl(double value) {
        return BRL.format(value);
    }
}
