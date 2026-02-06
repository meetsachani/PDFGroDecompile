package oOOO0O0O.oO00ooOO;

/* renamed from: oOOO0O0O.oO00ooOO.Wja3o2vx62  reason: case insensitive filesystem */
public abstract class C7547Wja3o2vx62 {
    private static final String MD5 = "MD5";
    private static final String SHA1 = "SHA-1";
    private static final String SHA256 = "SHA-256";
    private static final String SHA384 = "SHA-384";
    private static final String SHA512 = "SHA-512";

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033 A[LOOP:0: B:11:0x0031->B:12:0x0033, LOOP_END] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static java.lang.String HISPj7KHQ7(java.lang.String r6) {
        /*
            boolean r0 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r6)
            if (r0 == 0) goto L_0x0052
            java.lang.String r0 = "SHA-1"
            boolean r1 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r0)
            r2 = 0
            if (r1 == 0) goto L_0x0026
            boolean r1 = oOOO0O0O.oO00ooOO.C7545DxDJysLV5r.HISPj7KHQ7(r6)
            if (r1 != 0) goto L_0x0016
            goto L_0x0026
        L_0x0016:
            java.security.MessageDigest r0 = java.security.MessageDigest.getInstance(r0)     // Catch:{ NoSuchAlgorithmException -> 0x0026 }
            byte[] r6 = r6.getBytes()     // Catch:{ NoSuchAlgorithmException -> 0x0026 }
            r0.update(r6)     // Catch:{ NoSuchAlgorithmException -> 0x0026 }
            byte[] r6 = r0.digest()     // Catch:{ NoSuchAlgorithmException -> 0x0026 }
            goto L_0x0028
        L_0x0026:
            byte[] r6 = new byte[r2]
        L_0x0028:
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            int r1 = r6.length
            int r1 = r1 * 2
            r0.<init>(r1)
            int r1 = r6.length
        L_0x0031:
            if (r2 >= r1) goto L_0x004d
            byte r3 = r6[r2]
            java.util.Locale r4 = java.util.Locale.US
            r3 = r3 & 255(0xff, float:3.57E-43)
            java.lang.Integer r3 = java.lang.Integer.valueOf(r3)
            java.lang.Object[] r3 = new java.lang.Object[]{r3}
            java.lang.String r5 = "%02x"
            java.lang.String r3 = java.lang.String.format(r4, r5, r3)
            r0.append(r3)
            int r2 = r2 + 1
            goto L_0x0031
        L_0x004d:
            java.lang.String r6 = r0.toString()
            return r6
        L_0x0052:
            java.lang.String r6 = ""
            return r6
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooOO.C7547Wja3o2vx62.HISPj7KHQ7(java.lang.String):java.lang.String");
    }
}
