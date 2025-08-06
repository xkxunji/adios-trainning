package com.neu.tourism.utils;

import javax.crypto.Cipher;
import javax.crypto.KeyGenerator;
import javax.crypto.SecretKey;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.util.Arrays;
import java.util.Base64;

public class AESUtil {

    // 生成密钥
    public static SecretKey generateKey() throws Exception {
        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
        keyGenerator.init(128); // 可以选择128, 192, 256位
        return keyGenerator.generateKey();
    }

    // 加密
    public static String encrypt(String data, SecretKey key) throws Exception {
        //        Cipher cipher = Cipher.getInstance("AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.ENCRYPT_MODE, key);
//        byte[] encryptedData = cipher.doFinal(data.getBytes());
        byte[] encryptedData = cipher.doFinal(data.getBytes(StandardCharsets.UTF_8));
        return Base64.getEncoder().encodeToString(encryptedData);
    }

    // 解密
    public static String decrypt(String encryptedData, SecretKey key) throws Exception {
//        Cipher cipher = Cipher.getInstance("AES");
        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");

        cipher.init(Cipher.DECRYPT_MODE, key);
        byte[] decodedData = Base64.getDecoder().decode(encryptedData);

        byte[] decryptedData = cipher.doFinal(decodedData);
        return new String(decryptedData, StandardCharsets.UTF_8);
    }
//    获取输入字符串并使用 UTF-8 编码将其转换为字节。
//    使用 SHA-1 哈希生成一致的密钥大小。
//    哈希的前 16 个字节（128 位）用于创建 SecretKeySpec
//    public static SecretKey getKeyFromString(String keyString) throws Exception {
//        byte[] key = keyString.getBytes(StandardCharsets.UTF_8);
//        MessageDigest sha = MessageDigest.getInstance("SHA-1");
//        key = sha.digest(key);
//        //******************2的16次方=128位，要和密钥长度一致********************
//        key = Arrays.copyOf(key, 16);
//        return new SecretKeySpec(key, "AES");
//    }
    public static SecretKey stringToSecretKey(String keyStr) throws Exception {
        byte[] decodedKey = Base64.getDecoder().decode(keyStr);
        return new SecretKeySpec(decodedKey, "AES");
    }
    public static SecretKey getKeyFromString(String keyString) throws Exception {
        try {
            return stringToSecretKey(keyString);
        } catch (IllegalArgumentException e) {
            // If it's not Base64 encoded, use the previous fallback method
            byte[] keyBytes = keyString.getBytes(StandardCharsets.UTF_8);
            keyBytes = Arrays.copyOf(keyBytes, 16);
            return new SecretKeySpec(keyBytes, "AES");
        }
    }



}


//package com.neu.tourism.utils;
//import javax.crypto.Cipher;
//import javax.crypto.KeyGenerator;
//import javax.crypto.SecretKey;
//import javax.crypto.spec.SecretKeySpec;
//import java.nio.charset.StandardCharsets;
//import java.util.Arrays;
//import java.util.Base64;
//
//public class AESUtil {
//
//    // 生成密钥
//    public static SecretKey generateKey() throws Exception {
//        KeyGenerator keyGenerator = KeyGenerator.getInstance("AES");
//        keyGenerator.init(128); // 可以选择128, 192, 256位
//        return keyGenerator.generateKey();
//    }
//
//    // 加密
//    public static String encrypt(String data, SecretKey key) throws Exception {
////        Cipher cipher = Cipher.getInstance("AES");
//        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
//        cipher.init(Cipher.ENCRYPT_MODE, key);
//        byte[] encryptedData = cipher.doFinal(data.getBytes());
//        return Base64.getEncoder().encodeToString(encryptedData);
//    }
//
//    // 解密
//    public static String decrypt(String encryptedData, SecretKey key) throws Exception {
////        Cipher cipher = Cipher.getInstance("AES");
//        Cipher cipher = Cipher.getInstance("AES/ECB/PKCS5Padding");
//        cipher.init(Cipher.DECRYPT_MODE, key);
//        byte[] decodedData = Base64.getDecoder().decode(encryptedData);
//        byte[] decryptedData = cipher.doFinal(decodedData);
//        return new String(decryptedData);
//    }
//
//    public static SecretKey getKeyFromString(String keyString) throws Exception {
//        byte[] keyBytes;
//        try {
//            keyBytes = Base64.getDecoder().decode(keyString);
//        } catch (IllegalArgumentException e) {
//            // 如果不是 Base64 编码，直接使用字符串的 UTF-8 字节
//            keyBytes = keyString.getBytes(StandardCharsets.UTF_8);
//        }
//        // 确保密钥长度为 16 字节（128 位）
//        keyBytes = Arrays.copyOf(keyBytes, 16);
//        return new SecretKeySpec(keyBytes, "AES");
//
//    }
//
//    public static void main(String[] args) {
//        try {
//            // 生成密钥
//            SecretKey key = generateKey();
//
//            // 原始数据
//            String originalData = "Hello, AES Encryption!";
//
//            // 加密
//            String encryptedData = encrypt(originalData, key);
//            System.out.println("Encrypted Data: " + encryptedData);
//
//            // 解密
//            String decryptedData = decrypt(encryptedData, key);
//            System.out.println("Decrypted Data: " + decryptedData);
//
//        } catch (Exception e) {
//            e.printStackTrace();
//        }
//    }
//}