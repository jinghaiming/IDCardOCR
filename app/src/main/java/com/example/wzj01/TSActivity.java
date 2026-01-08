package com.example.wzj01;

import android.os.Bundle;

import androidx.activity.EdgeToEdge;
import androidx.appcompat.app.AppCompatActivity;
import androidx.core.graphics.Insets;
import androidx.core.view.ViewCompat;
import androidx.core.view.WindowInsetsCompat;

import java.nio.charset.Charset;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;

import javax.crypto.Mac;
import javax.crypto.spec.SecretKeySpec;

public class TSActivity extends AppCompatActivity {
    private final static Charset UTF8 = StandardCharsets.UTF_8;
    public static byte[] hmacSHA256(byte[] key, String msg) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec spec = new SecretKeySpec(key, mac.getAlgorithm());
        mac.init(spec);
        //byte[] hash = mac.doFinal(msg.getBytes(StandardCharsets.UTF_8));
        //StringBuilder sb = new StringBuilder();
        //for (byte b : hash) sb.append(String.format("%02x", b));
        //return sb.toString().getBytes("UTF-8");
        return mac.doFinal(msg.getBytes(UTF8));
    }

    public static String sha256(String msg) throws Exception {
        MessageDigest md = MessageDigest.getInstance("SHA-256");
        byte[] digest = md.digest(msg.getBytes(UTF8));
        StringBuilder sb = new StringBuilder();
        for (byte b : digest) sb.append(String.format("%02x", b));
        return sb.toString();
        //return DatatypeConverter.printHexBinary(digest).toLowerCase();
    }

    public static String hmacSHA256Hex(byte[] key, String msg) throws Exception {
        Mac mac = Mac.getInstance("HmacSHA256");
        SecretKeySpec spec = new SecretKeySpec(key, "HmacSHA256");
        mac.init(spec);
        byte[] hash = mac.doFinal(msg.getBytes(UTF8));

        StringBuilder sb = new StringBuilder();
        for (byte b : hash) {
            sb.append(String.format("%02x", b));
        }
        return sb.toString();
    }

}