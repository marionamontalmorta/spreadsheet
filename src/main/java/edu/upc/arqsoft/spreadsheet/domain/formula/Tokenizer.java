package edu.upc.arqsoft.spreadsheet.domain.formula;

import java.util.ArrayList;
import java.util.List;

public class Tokenizer {

    public List<String> tokenize(String text) {
        List<String> tokens = new ArrayList<>();
        int i = 0;
        while (i < text.length()) {
            char c = text.charAt(i);
            if (c == ' ') {
                i++;
            } else if (Character.isDigit(c) || c == '.') {
                String number = "";
                while (i < text.length() && (Character.isDigit(text.charAt(i)) || text.charAt(i) == '.')) {
                    number = number + text.charAt(i);
                    i++;
                }
                tokens.add(number);
            } else if (Character.isLetter(c)) {
                String word = "";
                while (i < text.length() && (Character.isLetter(text.charAt(i)) || Character.isDigit(text.charAt(i)))) {
                    word = word + Character.toUpperCase(text.charAt(i));
                    i++;
                }
                tokens.add(word);
            } else if ("+-*/();:".indexOf(c) >= 0) {
                tokens.add(String.valueOf(c));
                i++;
            } else {
                throw new IllegalArgumentException("Unexpected character: " + c);
            }
        }
        return tokens;
    }
}