package com.gateway.services;

import org.springframework.stereotype.Service;
import java.util.regex.Pattern;

@Service
public class ValidationService {
    // Regex matches: alphanumeric, dots, underscores, hyphens before @, alphanumeric after @
    private static final Pattern VPA_PATTERN = Pattern.compile("^[a-zA-Z0-9._-]+@[a-zA-Z0-9]+$");

    public boolean validateVPA(String vpa) {
        return vpa != null && VPA_PATTERN.matcher(vpa).matches();
    }

    public boolean validateLuhn(String cardNumber) {
        if (cardNumber == null) return false;
        String n = cardNumber.replaceAll("\\s+", "");
        if (n.length() < 13 || n.length() > 19) return false;

        int sum = 0;
        boolean alternate = false;
        for (int i = n.length() - 1; i >= 0; i--) {
            int d = Character.getNumericValue(n.charAt(i));
            if (alternate) {
                d *= 2;
                if (d > 9) d -= 9;
            }
            sum += d;
            alternate = !alternate;
        }
        return (sum % 10 == 0);
    }

    public String detectNetwork(String cardNumber) {
        if (cardNumber == null) return "unknown";
        String n = cardNumber.replaceAll("\\s+", "");
        if (n.startsWith("4")) return "visa";
        if (n.matches("^(51|52|53|54|55).*")) return "mastercard";
        if (n.startsWith("34") || n.startsWith("37")) return "amex";
        if (n.matches("^(60|65|81|82|83|84|85|86|87|88|89).*")) return "rupay";
        return "unknown";
    }
}