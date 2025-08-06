package com.neu.tourism.utils;

public class RandomNumberGenerator {
    public static String generateRandomNumber() {
        StringBuilder sb = new StringBuilder();
        for (int i = 0; i < 8; i++) {
            sb.append((int) (Math.random() * 10));
        }
        return sb.toString();
    }

}
