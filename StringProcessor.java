package com.example;

public class StringProcessor {

    /**
     * Inverte uma string. Se for nula, retorna nulo.
     */
    public String reverse(String input) {
        if (input == null) {
            return null;
        }
        return new StringBuilder(input).reverse().toString();
    }

    /**
     * Verifica se uma string é um palíndromo (ignora maiúsculas/minúsculas).
     */
    public boolean isPalindrome(String input) {
        if (input == null) {
            return false;
        }
        String cleaned = input.replaceAll("\\s+", "").toLowerCase();
        if (cleaned.isEmpty()) {
            return true;
        }
        String reversed = new StringBuilder(cleaned).reverse().toString();
        return cleaned.equals(reversed);
    }

    /**
     * Conta o número de vogais em uma string.
     */
    public int countVowels(String input) {
        if (input == null) {
            return 0;
        }
        int count = 0;
        String vowels = "aeiouAEIOU";
        for (char c : input.toCharArray()) {
            if (vowels.indexOf(c) != -1) {
                count++;
            }
        }
        return count;
    }

    /**
     * Resume uma string para um tamanho máximo, adicionando "..." se necessário.
     */
    public String truncate(String input, int maxLength) {
        if (input == null) {
            return null;
        }
        if (maxLength < 0) {
            throw new IllegalArgumentException("Max length cannot be negative");
        }
        if (input.length() <= maxLength) {
            return input;
        }
        if (maxLength < 3) {
            return input.substring(0, maxLength);
        }
        return input.substring(0, maxLength - 3) + "...";
    }
}
