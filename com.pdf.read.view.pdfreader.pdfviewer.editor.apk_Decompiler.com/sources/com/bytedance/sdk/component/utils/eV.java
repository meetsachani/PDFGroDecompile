package com.bytedance.sdk.component.utils;

import com.inmobi.commons.core.configs.AdConfig;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.security.MessageDigest;

public class eV {
    private static final char[] Is = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    public static String Is(byte[] bArr) {
        if (bArr != null) {
            return Is(bArr, 0, bArr.length);
        }
        throw new NullPointerException("bytes is null");
    }

    public static String Is(byte[] bArr, int i, int i2) {
        if (bArr == null) {
            throw new NullPointerException("bytes is null");
        } else if (i < 0 || i + i2 > bArr.length) {
            throw new IndexOutOfBoundsException();
        } else {
            int i3 = i2 * 2;
            char[] cArr = new char[i3];
            int i4 = 0;
            for (int i5 = 0; i5 < i2; i5++) {
                byte b2 = bArr[i5 + i];
                byte b3 = b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
                int i6 = i4 + 1;
                char[] cArr2 = Is;
                cArr[i4] = cArr2[b3 >> 4];
                i4 += 2;
                cArr[i6] = cArr2[b2 & 15];
            }
            return new String(cArr, 0, i3);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:21:0x002d A[SYNTHETIC, Splitter:B:21:0x002d] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String Is(java.io.File r6) {
        /*
            r0 = 0
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch:{ all -> 0x002a }
            if (r1 != 0) goto L_0x000a
            return r0
        L_0x000a:
            java.io.FileInputStream r2 = new java.io.FileInputStream     // Catch:{ all -> 0x002a }
            r2.<init>(r6)     // Catch:{ all -> 0x002a }
            r6 = 8192(0x2000, float:1.14794E-41)
            byte[] r3 = new byte[r6]     // Catch:{ all -> 0x002b }
        L_0x0013:
            r4 = 0
            int r5 = r2.read(r3, r4, r6)     // Catch:{ all -> 0x002b }
            if (r5 <= 0) goto L_0x001e
            r1.update(r3, r4, r5)     // Catch:{ all -> 0x002b }
            goto L_0x0013
        L_0x001e:
            byte[] r6 = r1.digest()     // Catch:{ all -> 0x002b }
            java.lang.String r6 = Is((byte[]) r6)     // Catch:{ all -> 0x002b }
            r2.close()     // Catch:{ Exception -> 0x0029 }
        L_0x0029:
            return r6
        L_0x002a:
            r2 = r0
        L_0x002b:
            if (r2 == 0) goto L_0x0030
            r2.close()     // Catch:{ Exception -> 0x0030 }
        L_0x0030:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.utils.eV.Is(java.io.File):java.lang.String");
    }

    public static String Is(String str) {
        if (str != null) {
            try {
                if (str.length() != 0) {
                    MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
                    instance.update(str.getBytes(C.UTF8_NAME));
                    return Is(instance.digest());
                }
            } catch (Throwable unused) {
            }
        }
        return null;
    }
}
