package ru.rotorino.shmal.hw43;
public class PasswordValidator {
    public boolean isValid(String password) {
        if (password == null) throw new IllegalArgumentException("Password must not be null");
        if (password.length() < 8) return false;
        boolean upper = false, digit = false;
        for (char c : password.toCharArray()) { if (Character.isUpperCase(c)) upper = true; if (Character.isDigit(c)) digit = true; }
        return upper && digit;
    }
}
