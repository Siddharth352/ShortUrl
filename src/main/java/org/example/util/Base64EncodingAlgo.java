package org.example.util;

public class Base64EncodingAlgo {
    public static String convertIntToBase64(int counter) {
        if (counter%3 == 0) {
            return "abc123";
        } else if (counter%3==2) {
            return "pqr456";
        } else {
            return "xyz789";
        }
    }
}
