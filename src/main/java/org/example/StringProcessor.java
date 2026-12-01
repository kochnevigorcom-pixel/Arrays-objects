package org.example;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class StringProcessor {

    public static String repeatString(String s, int n) {
        if (n < 0) {
            throw new IllegalArgumentException("Число N не может быть отрицательным");
        }
        if (s == null || n == 0) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < n; i++) {
            sb.append(s);
        }
        return sb.toString();
    }

    public static int countOccurrences(String s1, String s2) {
        if (s1 == null || s2 == null || s2.isEmpty()) {
            return 0;
        }
        int count = 0;
        int index = 0;
        while ((index = s1.indexOf(s2, index)) != -1) {
            count++;
            index += s2.length();
        }
        return count;
    }

    public static String replaceDigits(String s) {
        if (s == null) {
            return null;
        }
        return s.replace("1", "один")
                .replace("2", "два")
                .replace("3", "три");
    }

    public static void removeEverySecondChar(StringBuilder sb) {
        if (sb == null) {
            return;
        }
        for (int i = 1; i < sb.length(); i++) {
            sb.deleteCharAt(i);
        }
    }

    public static String reverseWords(String s) {
        if (s == null) {
            return null;
        }

        Pattern pattern = Pattern.compile("\\s+|\\S+");
        Matcher matcher = pattern.matcher(s);

        List<String> tokens = new ArrayList<>();
        List<Boolean> isWord = new ArrayList<>();

        while (matcher.find()) {
            String token = matcher.group();
            tokens.add(token);
            isWord.add(!token.matches("\\s+"));
        }

        List<String> words = new ArrayList<>();
        for (int i = 0; i < tokens.size(); i++) {
            if (isWord.get(i)) {
                words.add(tokens.get(i));
            }
        }

        StringBuilder result = new StringBuilder();
        int wordIndex = words.size() - 1;

        for (int i = 0; i < tokens.size(); i++) {
            if (isWord.get(i)) {
                result.append(words.get(wordIndex--));
            } else {
                result.append(tokens.get(i));
            }
        }

        return result.toString();
    }

    public static String replaceHexWithDecimal(String s) {
        if (s == null) {
            return null;
        }
        Pattern pattern = Pattern.compile("0x[0-9a-fA-F]+");
        Matcher matcher = pattern.matcher(s);
        StringBuilder sb = new StringBuilder();

        while (matcher.find()) {
            String hexStr = matcher.group();
            try {
                long decimalValue = Long.parseLong(hexStr.substring(2), 16);
                matcher.appendReplacement(sb, Long.toString(decimalValue));
            } catch (NumberFormatException e) {
                // Если число слишком большое для парсинга, оставляем как есть
            }
        }
        matcher.appendTail(sb);
        return sb.toString();
    }
}