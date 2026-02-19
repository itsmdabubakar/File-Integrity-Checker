package com.example.fileintegritychecker;
import java.io.File;
import java.io.FileInputStream;
import java.security.MessageDigest;

public class HashUtils {

    // Calculate the hash of a file using a specific algorithm (MD5, SHA-1, SHA-256)
    public static String getFileHash(File file, String algorithm) {
        try {
            // Create the digest (the math engine)
            MessageDigest digest = MessageDigest.getInstance(algorithm);

            // Read the file in chunks (better for memory than reading all at once)
            FileInputStream fis = new FileInputStream(file);
            byte[] byteArray = new byte[1024];
            int bytesCount;

            while ((bytesCount = fis.read(byteArray)) != -1) {
                digest.update(byteArray, 0, bytesCount);
            }
            fis.close();

            // Convert the raw bytes to a readable Hex String
            byte[] bytes = digest.digest();
            StringBuilder sb = new StringBuilder();
            for (byte b : bytes) {
                sb.append(String.format("%02x", b));
            }
            return sb.toString();

        } catch (Exception e) {
            e.printStackTrace();
            return "Error calculating hash";
        }
    }
}
