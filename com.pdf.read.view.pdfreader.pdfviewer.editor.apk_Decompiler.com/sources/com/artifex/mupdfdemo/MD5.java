package com.artifex.mupdfdemo;

import com.mbridge.msdk.foundation.tools.SameMD5;
import java.io.File;
import java.io.IOException;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class MD5 {
    public static String MD5Hash(String str) {
        try {
            MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
            instance.update(str.getBytes(), 0, str.length());
            return new BigInteger(1, instance.digest()).toString(16);
        } catch (NoSuchAlgorithmException e) {
            e.printStackTrace();
            return "";
        }
    }

    /* JADX WARNING: No exception handlers in catch block: Catch:{  } */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String calculateMD5(java.io.File r6) {
        /*
            java.lang.String r0 = "Unable to close input stream for MD5 calculation"
            r1 = 0
            java.lang.String r2 = "MD5"
            java.security.MessageDigest r2 = java.security.MessageDigest.getInstance(r2)     // Catch:{  }
            java.io.FileInputStream r3 = new java.io.FileInputStream     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
            r3.<init>(r6)     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
            r6 = 8192(0x2000, float:1.14794E-41)
            byte[] r6 = new byte[r6]     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
        L_0x0012:
            int r4 = r3.read(r6)     // Catch:{ IOException -> 0x001f }
            if (r4 <= 0) goto L_0x0021
            r5 = 0
            r2.update(r6, r5, r4)     // Catch:{ IOException -> 0x001f }
            goto L_0x0012
        L_0x001d:
            r6 = move-exception
            goto L_0x0056
        L_0x001f:
            r6 = move-exception
            goto L_0x004e
        L_0x0021:
            byte[] r6 = r2.digest()     // Catch:{ IOException -> 0x001f }
            java.math.BigInteger r2 = new java.math.BigInteger     // Catch:{ IOException -> 0x001f }
            r4 = 1
            r2.<init>(r4, r6)     // Catch:{ IOException -> 0x001f }
            r6 = 16
            java.lang.String r6 = r2.toString(r6)     // Catch:{ IOException -> 0x001f }
            java.lang.String r2 = "%32s"
            java.lang.Object[] r6 = new java.lang.Object[]{r6}     // Catch:{ IOException -> 0x001f }
            java.lang.String r6 = java.lang.String.format(r2, r6)     // Catch:{ IOException -> 0x001f }
            r2 = 32
            r4 = 48
            java.lang.String r6 = r6.replace(r2, r4)     // Catch:{ IOException -> 0x001f }
            r3.close()     // Catch:{ IOException -> 0x0047 }
            return r6
        L_0x0047:
            r6 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ IOException -> 0x001f }
            r2.<init>(r0, r6)     // Catch:{ IOException -> 0x001f }
            throw r2     // Catch:{ IOException -> 0x001f }
        L_0x004e:
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ all -> 0x001d }
            java.lang.String r4 = "Unable to process file for MD5"
            r2.<init>(r4, r6)     // Catch:{ all -> 0x001d }
            throw r2     // Catch:{ all -> 0x001d }
        L_0x0056:
            r3.close()     // Catch:{ IOException -> 0x005a }
            throw r6     // Catch:{ IOException -> 0x005a }
        L_0x005a:
            r6 = move-exception
            java.lang.RuntimeException r2 = new java.lang.RuntimeException     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
            r2.<init>(r0, r6)     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
            throw r2     // Catch:{ NoSuchAlgorithmException -> 0x0061 }
        L_0x0061:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.artifex.mupdfdemo.MD5.calculateMD5(java.io.File):java.lang.String");
    }

    public static boolean checkMD5(String str, File file) throws IOException {
        String calculateMD5;
        if (str == null || str.isEmpty() || file == null || (calculateMD5 = calculateMD5(file)) == null) {
            return false;
        }
        return calculateMD5.equalsIgnoreCase(str);
    }
}
