package oOOO0O0O.o0oo0ooo;

/* renamed from: oOOO0O0O.o0oo0ooo.OooOo0  reason: case insensitive filesystem */
public final class C6657OooOo0 {
    private static final Object staticLock = new Object();
    private static volatile C6657OooOo0 version;
    private final String iText = "iText®";
    private String iTextVersion = "iText® 5.5.13.4 ©2000-2024 iText Group NV";
    private String key = null;
    private final String release = "5.5.13.4";

    public static boolean DxDJysLV5r() {
        return HISPj7KHQ7().iTextVersion.indexOf(" (AGPL-version)") > 0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:11:0x000f, code lost:
        r0 = new oOOO0O0O.o0oo0ooo.C6657OooOo0();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
        r1 = java.lang.Class.forName("com.itextpdf.licensekey.LicenseKey");
        r1 = (java.lang.String[]) r1.getMethod("getLicenseeInfoForVersion", new java.lang.Class[]{java.lang.String.class}).invoke(r1.newInstance(), new java.lang.Object[]{"5.5.13.4"});
        r3 = r1[3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0039, code lost:
        if (r3 == null) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0043, code lost:
        if (r3.trim().length() <= 0) goto L_0x004a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0045, code lost:
        r0.key = r1[3];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x004a, code lost:
        r0.key = "Trial version ";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0051, code lost:
        if (r1[5] != null) goto L_0x0069;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0053, code lost:
        r0.key += "unauthorised";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0069, code lost:
        r0.key += r1[5];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x007e, code lost:
        r3 = r1[4];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0081, code lost:
        if (r3 == null) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x008b, code lost:
        if (r3.trim().length() <= 0) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x008d, code lost:
        r0.iTextVersion = r1[4];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x0093, code lost:
        r3 = r1[2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0096, code lost:
        if (r3 == null) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x00a0, code lost:
        if (r3.trim().length() <= 0) goto L_0x0102;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x00a2, code lost:
        r0.iTextVersion += " (" + r1[2];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00c8, code lost:
        if (r0.key.toLowerCase().startsWith("trial") != false) goto L_0x00e1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00ca, code lost:
        r0.iTextVersion += "; licensed version)";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00e1, code lost:
        r0.iTextVersion += "; " + r0.key + ")";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0102, code lost:
        r3 = r1[0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0105, code lost:
        if (r3 == null) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x010f, code lost:
        if (r3.trim().length() <= 0) goto L_0x016f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0111, code lost:
        r0.iTextVersion += " (" + r1[0];
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0137, code lost:
        if (r0.key.toLowerCase().startsWith("trial") != false) goto L_0x014f;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0139, code lost:
        r0.iTextVersion += "; licensed version)";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x014f, code lost:
        r0.iTextVersion += "; " + r0.key + ")";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0174, code lost:
        throw new java.lang.Exception();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0181, code lost:
        if (java.lang.Class.forName("com.itextpdf.license.LicenseKey").getField("PRODUCT_NAME") != null) goto L_0x0184;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x018b, code lost:
        throw new java.lang.RuntimeException("iText License Library 1.0.* has been deprecated. Please, update to the latest version.");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:52:0x018c, code lost:
        r0.iTextVersion = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(new java.lang.StringBuilder(), r0.iTextVersion, " (AGPL-version)");
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static oOOO0O0O.o0oo0ooo.C6657OooOo0 HISPj7KHQ7() {
        /*
            java.lang.Object r0 = staticLock
            monitor-enter(r0)
            oOOO0O0O.o0oo0ooo.OooOo0 r1 = version     // Catch:{ all -> 0x000b }
            if (r1 == 0) goto L_0x000e
            oOOO0O0O.o0oo0ooo.OooOo0 r1 = version     // Catch:{ all -> 0x000b }
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            return r1
        L_0x000b:
            r1 = move-exception
            goto L_0x01a7
        L_0x000e:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            oOOO0O0O.o0oo0ooo.OooOo0 r0 = new oOOO0O0O.o0oo0ooo.OooOo0
            r0.<init>()
            java.lang.String r1 = "com.itextpdf.licensekey.LicenseKey"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x0175 }
            java.lang.Class<java.lang.String> r2 = java.lang.String.class
            java.lang.Class[] r2 = new java.lang.Class[]{r2}     // Catch:{ Exception -> 0x0175 }
            java.lang.String r3 = "getLicenseeInfoForVersion"
            java.lang.reflect.Method r2 = r1.getMethod(r3, r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r3 = "5.5.13.4"
            java.lang.Object[] r3 = new java.lang.Object[]{r3}     // Catch:{ Exception -> 0x0175 }
            java.lang.Object r1 = r1.newInstance()     // Catch:{ Exception -> 0x0175 }
            java.lang.Object r1 = r2.invoke(r1, r3)     // Catch:{ Exception -> 0x0175 }
            java.lang.String[] r1 = (java.lang.String[]) r1     // Catch:{ Exception -> 0x0175 }
            r2 = 3
            r3 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            if (r3 == 0) goto L_0x004a
            java.lang.String r3 = r3.trim()     // Catch:{ Exception -> 0x0175 }
            int r3 = r3.length()     // Catch:{ Exception -> 0x0175 }
            if (r3 <= 0) goto L_0x004a
            r2 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            r0.key = r2     // Catch:{ Exception -> 0x0175 }
            goto L_0x007e
        L_0x004a:
            java.lang.String r2 = "Trial version "
            r0.key = r2     // Catch:{ Exception -> 0x0175 }
            r2 = 5
            r3 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            if (r3 != 0) goto L_0x0069
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r2.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r3 = r0.key     // Catch:{ Exception -> 0x0175 }
            r2.append(r3)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r3 = "unauthorised"
            r2.append(r3)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r2.toString()     // Catch:{ Exception -> 0x0175 }
            r0.key = r2     // Catch:{ Exception -> 0x0175 }
            goto L_0x007e
        L_0x0069:
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r3.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r4 = r0.key     // Catch:{ Exception -> 0x0175 }
            r3.append(r4)     // Catch:{ Exception -> 0x0175 }
            r2 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            r3.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r3.toString()     // Catch:{ Exception -> 0x0175 }
            r0.key = r2     // Catch:{ Exception -> 0x0175 }
        L_0x007e:
            r2 = 4
            r3 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            if (r3 == 0) goto L_0x0093
            java.lang.String r3 = r3.trim()     // Catch:{ Exception -> 0x0175 }
            int r3 = r3.length()     // Catch:{ Exception -> 0x0175 }
            if (r3 <= 0) goto L_0x0093
            r1 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            goto L_0x019b
        L_0x0093:
            r2 = 2
            r3 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            if (r3 == 0) goto L_0x0102
            java.lang.String r3 = r3.trim()     // Catch:{ Exception -> 0x0175 }
            int r3 = r3.length()     // Catch:{ Exception -> 0x0175 }
            if (r3 <= 0) goto L_0x0102
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r3.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r4 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r3.append(r4)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r4 = " ("
            r3.append(r4)     // Catch:{ Exception -> 0x0175 }
            r1 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            r3.append(r1)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r0.key     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toLowerCase()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "trial"
            boolean r1 = r1.startsWith(r2)     // Catch:{ Exception -> 0x0175 }
            if (r1 != 0) goto L_0x00e1
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r1.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "; licensed version)"
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            goto L_0x019b
        L_0x00e1:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r1.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "; "
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.key     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            goto L_0x019b
        L_0x0102:
            r2 = 0
            r3 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            if (r3 == 0) goto L_0x016f
            java.lang.String r3 = r3.trim()     // Catch:{ Exception -> 0x0175 }
            int r3 = r3.length()     // Catch:{ Exception -> 0x0175 }
            if (r3 <= 0) goto L_0x016f
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r3.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r4 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r3.append(r4)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r4 = " ("
            r3.append(r4)     // Catch:{ Exception -> 0x0175 }
            r1 = r1[r2]     // Catch:{ Exception -> 0x0175 }
            r3.append(r1)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r3.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r0.key     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toLowerCase()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "trial"
            boolean r1 = r1.startsWith(r2)     // Catch:{ Exception -> 0x0175 }
            if (r1 != 0) goto L_0x014f
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r1.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "; licensed version)"
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            goto L_0x019b
        L_0x014f:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0175 }
            r1.<init>()     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.iTextVersion     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = "; "
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = r0.key     // Catch:{ Exception -> 0x0175 }
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r2 = ")"
            r1.append(r2)     // Catch:{ Exception -> 0x0175 }
            java.lang.String r1 = r1.toString()     // Catch:{ Exception -> 0x0175 }
            r0.iTextVersion = r1     // Catch:{ Exception -> 0x0175 }
            goto L_0x019b
        L_0x016f:
            java.lang.Exception r1 = new java.lang.Exception     // Catch:{ Exception -> 0x0175 }
            r1.<init>()     // Catch:{ Exception -> 0x0175 }
            throw r1     // Catch:{ Exception -> 0x0175 }
        L_0x0175:
            java.lang.String r1 = "com.itextpdf.license.LicenseKey"
            java.lang.Class r1 = java.lang.Class.forName(r1)     // Catch:{ Exception -> 0x018c }
            java.lang.String r2 = "PRODUCT_NAME"
            java.lang.reflect.Field r1 = r1.getField(r2)     // Catch:{ Exception -> 0x018c }
            if (r1 != 0) goto L_0x0184
            goto L_0x018c
        L_0x0184:
            java.lang.RuntimeException r0 = new java.lang.RuntimeException
            java.lang.String r1 = "iText License Library 1.0.* has been deprecated. Please, update to the latest version."
            r0.<init>(r1)
            throw r0
        L_0x018c:
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            r1.<init>()
            java.lang.String r2 = r0.iTextVersion
            java.lang.String r3 = " (AGPL-version)"
            java.lang.String r1 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oO(r1, r2, r3)
            r0.iTextVersion = r1
        L_0x019b:
            java.lang.Object r1 = staticLock
            monitor-enter(r1)
            version = r0     // Catch:{ all -> 0x01a4 }
            oOOO0O0O.o0oo0ooo.OooOo0 r0 = version     // Catch:{ all -> 0x01a4 }
            monitor-exit(r1)     // Catch:{ all -> 0x01a4 }
            return r0
        L_0x01a4:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x01a4 }
            throw r0
        L_0x01a7:
            monitor-exit(r0)     // Catch:{ all -> 0x000b }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oo0ooo.C6657OooOo0.HISPj7KHQ7():oOOO0O0O.o0oo0ooo.OooOo0");
    }

    public final String Wja3o2vx62() {
        return this.key;
    }

    public final String eyd3OXAZgV() {
        return this.iTextVersion;
    }
}
