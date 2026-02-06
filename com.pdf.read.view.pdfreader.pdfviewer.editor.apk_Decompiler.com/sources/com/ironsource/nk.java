package com.ironsource;

import android.text.TextUtils;
import android.util.Base64;
import com.ironsource.mediationsdk.logger.IronLog;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.security.KeyFactory;
import java.security.KeyPair;
import java.security.KeyPairGenerator;
import java.security.NoSuchAlgorithmException;
import java.security.PrivateKey;
import java.security.PublicKey;
import java.security.interfaces.RSAPublicKey;
import java.security.spec.InvalidKeySpecException;
import java.security.spec.X509EncodedKeySpec;
import javax.crypto.Cipher;

public class nk {
    public static final int a = 1024;

    /* renamed from: b  reason: collision with root package name */
    public static final String f5025b = "RSA/ECB/PKCS1Padding";

    public static String a(String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            return "";
        }
        try {
            return Base64.encodeToString(a(str.getBytes(C.UTF8_NAME), (PublicKey) a(str2)), 0).replaceAll(System.getProperty("line.separator"), "");
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception on string encryption error: " + e.getMessage());
            return "";
        }
    }

    public static KeyPair a() {
        try {
            KeyPairGenerator instance = KeyPairGenerator.getInstance(f5025b);
            instance.initialize(1024);
            return instance.genKeyPair();
        } catch (NoSuchAlgorithmException e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception on key generation error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    private static RSAPublicKey a(String str) throws NoSuchAlgorithmException, InvalidKeySpecException, UnsupportedEncodingException {
        return (RSAPublicKey) KeyFactory.getInstance("RSA").generatePublic(new X509EncodedKeySpec(Base64.decode(str, 0)));
    }

    public static byte[] a(byte[] bArr, PrivateKey privateKey) {
        try {
            Cipher instance = Cipher.getInstance(f5025b);
            instance.init(2, privateKey);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception on decryption error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }

    public static byte[] a(byte[] bArr, PublicKey publicKey) {
        try {
            Cipher instance = Cipher.getInstance(f5025b);
            instance.init(1, publicKey);
            return instance.doFinal(bArr);
        } catch (Exception e) {
            q9.d().a((Throwable) e);
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.error("exception on encryption error: " + e.getMessage());
            throw new RuntimeException(e);
        }
    }
}
