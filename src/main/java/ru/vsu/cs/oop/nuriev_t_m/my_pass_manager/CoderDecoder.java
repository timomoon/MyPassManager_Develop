
package ru.vsu.cs.oop.nuriev_t_m.my_pass_manager;

public class CoderDecoder {
    private static int SHIFT = 3;

    public String encrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            result.append((char) (text.charAt(i) + SHIFT));
        }

        return result.toString();
    }

    public String decrypt(String text) {
        StringBuilder result = new StringBuilder();

        for (int i = 0; i < text.length(); i++) {
            result.append((char) (text.charAt(i) - SHIFT));
        }

        return result.toString();
    }
}
