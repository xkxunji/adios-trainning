package com.neu.tourism.controller;

import com.neu.tourism.utils.AESUtil;
import com.neu.tourism.utils.R;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import javax.crypto.SecretKey;
import java.util.Base64;

@RestController
public class CredentialController {
//    @Resource
//    private AESUtil aesUtil;
    @GetMapping("/aes/{originalData}")
    public R parseAES(@PathVariable String originalData){
        try {

            SecretKey originalKey = AESUtil.generateKey();
            System.out.println("Original key: " + String.valueOf(originalKey));
//            String encrypted1 = AESUtil.encrypt(originalData, originalKey);
            String keyStr = Base64.getEncoder().encodeToString(originalKey.getEncoded());
            System.out.println("Key string: " + keyStr);
            // ... store keyStr in your database or elsewhere ...

            // Later, when you need to recover the key:
            SecretKey recoveredKey = AESUtil.stringToSecretKey(keyStr);
            System.out.println("Recovered key: " + String.valueOf(recoveredKey));
            // Use recoveredKey for encryption or decryption
            String plaintext = originalData;
            String encrypted = AESUtil.encrypt(plaintext, recoveredKey);
            String decrypted = AESUtil.decrypt(encrypted, recoveredKey);

            System.out.println("Original: " + plaintext);
            System.out.println("Encrypted: " + encrypted);
            System.out.println("Decrypted: " + decrypted);
            return R.success("AES解析成功",decrypted);
        } catch (Exception e) {

            e.printStackTrace();
            return R.error("AES解析失败");

        }

//    System.out.println("原始数据: " + originalData);
//    SecretKey key = AESUtil.generateKey();
//    String keyStr = String.valueOf(key);
//    System.out.println("AES密钥: " + keyStr);
//    String encryptedData = AESUtil.encrypt(originalData, key);
//    System.out.println("加密后数据:"+encryptedData);
//    String decryptedData = AESUtil.decrypt(encryptedData, key);
//    System.out.println("解密后数据:"+decryptedData);
//
//        return R.success("AES解析成功",encryptedData);
    }
}
