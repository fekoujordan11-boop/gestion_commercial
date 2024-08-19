package com.jas.erp.commande.utils;


import org.springframework.stereotype.Component;

@Component
public class ConvertNumber {

    private final String[] units = {"zéro", "un", "deux", "trois", "quatre", "cinq", "six", "sept", "huit", "neuf","dix", "onze", "douze", "treize", "quatorze", "quinze", "seize", "dix-sept", "dix-huit", "dix-neuf"};

    private final String[] tens = {"", "", "vingt", "trente", "quarante", "cinquante", "soixante", "soixante-dix", "quatre-vingt", "quatre-vingt-dix"};

    public String convert(double montant) {
        int montantEntier = (int) montant;
        int cents = (int) ((montant - montantEntier) * 100);
        StringBuilder sb = new StringBuilder();
        sb.append(convertNumber(montantEntier));
        sb.append(" FCFA ");
        if (cents > 0) {
            sb.append("et ");
            sb.append(convertNumber(cents));
            sb.append(" centimes");
        }
        return sb.toString();
    }

    private String convertNumber(int number) {
        if (number < 20) {
            return units[number];
        }
        if (number < 100) {
            int unit = number % 10;
            int ten = number / 10;
            String result = tens[ten];
            if (unit > 0) {
                if (ten == 7 || ten == 9) {
                    unit += 10;
                    result = tens[ten - 1];
                }
                result += "-" + units[unit];
            }
            return result;
        }
        if (number < 1000) {
            int hundred = number / 100;
            int rest = number % 100;
            String result = "";
            if (hundred > 1) {
                result = units[hundred] + " cent";
            } else {
                result = "cent";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000) {
            int thousand = number / 1000;
            int rest = number % 1000;
            String result = "";
            if (thousand > 1) {
                result = convertNumber(thousand) + " mille";
            } else {
                result = "mille";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        if (number < 1000000000) {
            int million = number / 1000000;
            int rest = number % 1000000;
            String result = "";
            if (million > 1) {
                result = convertNumber(million) + " million";
            } else {
                result = "million";
            }
            if (rest > 0) {
                result += " " + convertNumber(rest);
            }
            return result;
        }
        throw new IllegalArgumentException("Le montant est trop grand !");
    }
}
