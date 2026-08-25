package learn.securitycrypto;

import javax.crypto.Cipher;
import javax.crypto.KDF;
import javax.crypto.SecretKey;
import javax.crypto.spec.GCMParameterSpec;
import javax.crypto.spec.HKDFParameterSpec;
import javax.crypto.spec.SecretKeySpec;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.SecureRandom;
import java.util.Base64;
import java.util.HexFormat;

/**
 * Project 16 — Security and Cryptography (incl. Java 25 KDF API)
 *
 * Concepts covered:
 *   - Message digests (hashing)
 *   - SecureRandom
 *   - Symmetric encryption with AES-GCM
 *   - Base64 encoding
 *   - Key Derivation Function API (JEP 510) — HKDF via javax.crypto.KDF
 *
 * Educational only — not a production security guide.
 *
 * Run:  mvn -pl 16-security-crypto exec:java
 */
public class SecurityCryptoDemo {

    public static void main(String[] args) throws Exception {
        section("1. Message digest (SHA-256)");
        String password = "correct horse battery staple";
        byte[] digest = MessageDigest.getInstance("SHA-256")
                .digest(password.getBytes(StandardCharsets.UTF_8));
        System.out.println("sha-256 = " + HexFormat.of().formatHex(digest));

        section("2. SecureRandom");
        byte[] nonce = new byte[12];
        SecureRandom.getInstanceStrong().nextBytes(nonce);
        System.out.println("nonce   = " + HexFormat.of().formatHex(nonce));

        section("3. AES-GCM encrypt / decrypt");
        SecretKey key = new SecretKeySpec(randomBytes(16), "AES"); // 128-bit key
        byte[] iv = randomBytes(12);
        byte[] cipherText = encryptAesGcm(key, iv, "Hello Java 25".getBytes(StandardCharsets.UTF_8));
        byte[] plain = decryptAesGcm(key, iv, cipherText);
        System.out.println("cipher  = " + Base64.getEncoder().encodeToString(cipherText));
        System.out.println("plain   = " + new String(plain, StandardCharsets.UTF_8));

        section("4. Key Derivation Function API (JEP 510)");
        // Derive a key from input keying material using HKDF-SHA256
        KDF hkdf = KDF.getInstance("HKDF-SHA256");
        byte[] ikm = "input-keying-material".getBytes(StandardCharsets.UTF_8);
        byte[] salt = randomBytes(16);
        byte[] info = "java25-learning".getBytes(StandardCharsets.UTF_8);

        var params = HKDFParameterSpec.ofExtract()
                .addIKM(ikm)
                .addSalt(salt)
                .thenExpand(info, 16); // derive 16 bytes for AES-128

        SecretKey derived = hkdf.deriveKey("AES", params);
        System.out.println("derived AES key bytes = "
                + HexFormat.of().formatHex(derived.getEncoded()));
        System.out.println("KDF algorithm = " + hkdf.getAlgorithm());
    }

    static byte[] encryptAesGcm(SecretKey key, byte[] iv, byte[] plain) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.ENCRYPT_MODE, key, new GCMParameterSpec(128, iv));
        return cipher.doFinal(plain);
    }

    static byte[] decryptAesGcm(SecretKey key, byte[] iv, byte[] cipherText) throws Exception {
        Cipher cipher = Cipher.getInstance("AES/GCM/NoPadding");
        cipher.init(Cipher.DECRYPT_MODE, key, new GCMParameterSpec(128, iv));
        return cipher.doFinal(cipherText);
    }

    static byte[] randomBytes(int n) {
        byte[] bytes = new byte[n];
        new SecureRandom().nextBytes(bytes);
        return bytes;
    }

    static void section(String title) {
        System.out.println();
        System.out.println("=== " + title + " ===");
    }
}
