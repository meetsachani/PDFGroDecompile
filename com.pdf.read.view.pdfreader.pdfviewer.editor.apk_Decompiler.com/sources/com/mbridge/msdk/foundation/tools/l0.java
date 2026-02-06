package com.mbridge.msdk.foundation.tools;

import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;

public class l0 {
    protected static char[] a = {'0', '1', '2', '3', '4', '5', '6', '7', '8', '9', 'a', 'b', 'c', 'd', 'e', 'f'};

    /* renamed from: b  reason: collision with root package name */
    protected static MessageDigest f5639b = null;
    private static String c = "SameFileMD5";

    static {
        try {
            f5639b = MessageDigest.getInstance(SameMD5.TAG);
        } catch (NoSuchAlgorithmException e) {
            System.err.println(l0.class.getName().concat("初始化失败，MessageDigest不支持MD5Util."));
            e.printStackTrace();
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:26:0x004e A[SYNTHETIC, Splitter:B:26:0x004e] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String a(java.io.File r5) throws java.io.IOException {
        /*
            java.lang.String r0 = ""
            if (r5 == 0) goto L_0x006f
            boolean r1 = r5.exists()
            if (r1 != 0) goto L_0x000b
            goto L_0x006f
        L_0x000b:
            java.lang.String r1 = "MD5"
            java.security.MessageDigest r1 = java.security.MessageDigest.getInstance(r1)     // Catch:{ all -> 0x0041 }
            java.io.RandomAccessFile r2 = new java.io.RandomAccessFile     // Catch:{ all -> 0x0041 }
            java.lang.String r3 = "r"
            r2.<init>(r5, r3)     // Catch:{ all -> 0x0041 }
            r5 = 10485760(0xa00000, float:1.469368E-38)
            byte[] r5 = new byte[r5]     // Catch:{ all -> 0x0028 }
        L_0x001c:
            int r3 = r2.read(r5)     // Catch:{ all -> 0x0028 }
            r4 = -1
            if (r3 == r4) goto L_0x002a
            r4 = 0
            r1.update(r5, r4, r3)     // Catch:{ all -> 0x0028 }
            goto L_0x001c
        L_0x0028:
            r5 = move-exception
            goto L_0x0043
        L_0x002a:
            byte[] r5 = r1.digest()     // Catch:{ all -> 0x0028 }
            java.lang.String r5 = a((byte[]) r5)     // Catch:{ all -> 0x0028 }
            r2.close()     // Catch:{ IOException -> 0x0036 }
            goto L_0x0040
        L_0x0036:
            r0 = move-exception
            java.lang.String r1 = c
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x0040:
            return r5
        L_0x0041:
            r5 = move-exception
            r2 = 0
        L_0x0043:
            java.lang.String r1 = c     // Catch:{ all -> 0x005d }
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x005d }
            com.mbridge.msdk.foundation.tools.o0.b(r1, r5)     // Catch:{ all -> 0x005d }
            if (r2 == 0) goto L_0x005c
            r2.close()     // Catch:{ IOException -> 0x0052 }
            goto L_0x005c
        L_0x0052:
            r5 = move-exception
            java.lang.String r1 = c
            java.lang.String r5 = r5.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r5)
        L_0x005c:
            return r0
        L_0x005d:
            r5 = move-exception
            if (r2 == 0) goto L_0x006e
            r2.close()     // Catch:{ IOException -> 0x0064 }
            goto L_0x006e
        L_0x0064:
            r0 = move-exception
            java.lang.String r1 = c
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r1, r0)
        L_0x006e:
            throw r5
        L_0x006f:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.tools.l0.a(java.io.File):java.lang.String");
    }

    private static String a(byte[] bArr) {
        return a(bArr, 0, bArr.length);
    }

    private static String a(byte[] bArr, int i, int i2) {
        StringBuffer stringBuffer = new StringBuffer(i2 * 2);
        int i3 = i2 + i;
        while (i < i3) {
            a(bArr[i], stringBuffer);
            i++;
        }
        return stringBuffer.toString();
    }

    private static void a(byte b2, StringBuffer stringBuffer) {
        char[] cArr = a;
        char c2 = cArr[(b2 & 240) >> 4];
        char c3 = cArr[b2 & 15];
        stringBuffer.append(c2);
        stringBuffer.append(c3);
    }
}
