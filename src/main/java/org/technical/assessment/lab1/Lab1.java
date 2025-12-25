package org.technical.assessment.lab1;

public class Lab1 {

    public static String encode(String input) {
        if (input == null || input.isEmpty()) return "";
        StringBuilder sb = new StringBuilder();
        int lengthOfInputString = input.length();
        int count = 1;
        for (int i = 1; i < lengthOfInputString; i++) {
            if (input.charAt(i) == input.charAt(i - 1)) {
                count++;
            } else {
                if (count > 1) sb.append(count);
                sb.append(input.charAt(i - 1));
                count = 1;
            }
        }
        if (count > 1) {
            sb.append(count);
        }
        sb.append(input.charAt(lengthOfInputString - 1));
        return sb.toString();
    }
}
