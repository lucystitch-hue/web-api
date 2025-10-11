//package jp.go.test.testapi.util;
//
//import java.nio.charset.StandardCharsets;
//import java.security.MessageDigest;
//import java.security.NoSuchAlgorithmException;
//
//public class HashString {
//    public static String hashString(String input) {
//        try {
//            // Create SHA-256 hashing algorithm instance
//            MessageDigest digest = MessageDigest.getInstance("SHA-256");
//
//            // Convert input string to bytes
//            byte[] encodedHash = digest.digest(input.getBytes(StandardCharsets.UTF_8));
//
//            // Convert the byte array to a hexadecimal string representation
//            StringBuilder hexString = new StringBuilder();
//            for (byte b : encodedHash) {
//                String hex = Integer.toHexString(0xff & b);
//                if (hex.length() == 1) {
//                    hexString.append('0');
//                }
//                hexString.append(hex);
//            }
//
//            return hexString.toString();
//        } catch (NoSuchAlgorithmException e) {
//            // Handle algorithm not found exception
//            e.printStackTrace();
//        }
//
//        return null;
//    }
//
//    public static void main(String[] args) {
//        String input = "2";
//        String input2 = "Hello World";
//        String hashedValue = hashString(input);
//        String hashedValue2 = hashString(input);
//        System.out.println("Hashed value: " + hashedValue);
//        System.out.println("Hashed value: " + hashedValue2);
//
//    }
//}
