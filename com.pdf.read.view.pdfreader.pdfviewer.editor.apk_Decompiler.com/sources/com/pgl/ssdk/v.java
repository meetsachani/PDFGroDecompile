package com.pgl.ssdk;

import android.content.SharedPreferences;
import android.text.TextUtils;
import com.inmobi.ads.controllers.PublisherCallbacks;
import com.inmobi.commons.core.configs.AdConfig;
import com.ironsource.fl;
import com.ironsource.ne;
import com.mbridge.msdk.foundation.tools.SameMD5;
import com.pgl.ssdk.ces.a;
import java.io.File;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.RandomAccessFile;
import java.math.BigInteger;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import org.json.JSONException;
import org.json.JSONObject;

public class v {
    private static volatile String a = null;

    /* renamed from: b  reason: collision with root package name */
    private static volatile String f6842b = null;
    private static volatile boolean c = false;
    private static String d = null;
    private static String e = null;
    private static String f = null;
    private static int g = -1;
    private static long h = 0;
    private static long i = 0;
    private static volatile long j = -1;

    /* JADX WARNING: Removed duplicated region for block: B:35:0x0069 A[SYNTHETIC, Splitter:B:35:0x0069] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x006f A[SYNTHETIC, Splitter:B:41:0x006f] */
    /* JADX WARNING: Removed duplicated region for block: B:46:0x0075 A[Catch:{ IOException -> 0x0078 }] */
    /* JADX WARNING: Removed duplicated region for block: B:52:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:53:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(java.io.File r8, boolean r9) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ FileNotFoundException -> 0x0073, IOException -> 0x006d, all -> 0x0066 }
            java.lang.String r2 = "r"
            r1.<init>(r8, r2)     // Catch:{ FileNotFoundException -> 0x0073, IOException -> 0x006d, all -> 0x0066 }
            java.lang.String r0 = a     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            boolean r0 = android.text.TextUtils.isEmpty(r0)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            if (r0 == 0) goto L_0x0031
            com.pgl.ssdk.e r0 = a((java.io.File) r8)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            if (r0 == 0) goto L_0x0031
            byte[] r2 = r0.a()     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            java.lang.String r2 = a((byte[]) r2)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            a = r2     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            java.lang.String r0 = r0.b()     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            d = r0     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            if (r9 == 0) goto L_0x0031
            a()     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            r1.close()     // Catch:{ IOException -> 0x002e }
        L_0x002e:
            return
        L_0x002f:
            r8 = move-exception
            goto L_0x0060
        L_0x0031:
            java.lang.String r9 = e     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            boolean r9 = android.text.TextUtils.isEmpty(r9)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            if (r9 == 0) goto L_0x003f
            java.lang.String r9 = a((java.io.RandomAccessFile) r1)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            e = r9     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
        L_0x003f:
            long r2 = h     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            r4 = 0
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L_0x0050
            long r2 = r1.length()     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            r6 = 1024(0x400, double:5.06E-321)
            long r2 = r2 / r6
            h = r2     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
        L_0x0050:
            long r2 = i     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            int r9 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r9 != 0) goto L_0x005c
            long r8 = b(r8)     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
            i = r8     // Catch:{ FileNotFoundException -> 0x0064, IOException -> 0x0062, all -> 0x002f }
        L_0x005c:
            r1.close()     // Catch:{ IOException -> 0x0078 }
            return
        L_0x0060:
            r0 = r1
            goto L_0x0067
        L_0x0062:
            r0 = r1
            goto L_0x006d
        L_0x0064:
            r0 = r1
            goto L_0x0073
        L_0x0066:
            r8 = move-exception
        L_0x0067:
            if (r0 == 0) goto L_0x006c
            r0.close()     // Catch:{ IOException -> 0x006c }
        L_0x006c:
            throw r8
        L_0x006d:
            if (r0 == 0) goto L_0x0078
            r0.close()     // Catch:{ IOException -> 0x0078 }
            return
        L_0x0073:
            if (r0 == 0) goto L_0x0078
            r0.close()     // Catch:{ IOException -> 0x0078 }
        L_0x0078:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.v.a(java.io.File, boolean):void");
    }

    public static String b() {
        long j2;
        long j3;
        String str;
        String str2;
        String str3;
        int i2;
        String str4;
        if (TextUtils.isEmpty(a) || TextUtils.isEmpty(e) || g == -1) {
            SharedPreferences a2 = x0.a(z.b());
            long j4 = -1;
            if (a2 != null) {
                j4 = a2.getLong(ne.Y0, -1);
                str3 = a2.getString("sa", (String) null);
                str2 = a2.getString("sj", (String) null);
                str = a2.getString("md5", (String) null);
                j3 = a2.getLong("as", 0);
                j2 = a2.getLong("ds", 0);
                i2 = a2.getInt("cpc", -1);
                str4 = a2.getString(fl.c, (String) null);
            } else {
                str4 = null;
                str3 = null;
                str2 = null;
                str = null;
                i2 = 0;
                j3 = 0;
                j2 = 0;
            }
            String c2 = c();
            if (c2 == null) {
                return null;
            }
            File file = new File(c2);
            Object[] objArr = (Object[]) a.meta(158, z.b(), c2);
            Integer num = (Integer) objArr[0];
            String str5 = (String) objArr[1];
            long lastModified = file.lastModified();
            if (lastModified != j4 || str3 == null || i2 == -1) {
                j = lastModified;
                if (str5 != null) {
                    f = str5;
                }
                if (num != null) {
                    g = num.intValue();
                }
                a(file, false);
                a();
            } else {
                a = str3;
                d = str2;
                h = j3;
                i = j2;
                e = str;
                g = i2;
                f = str4;
            }
        }
        JSONObject jSONObject = new JSONObject();
        try {
            if (!TextUtils.isEmpty(a)) {
                jSONObject.put("sign", a);
            }
            if (!TextUtils.isEmpty(d)) {
                jSONObject.put("subject", d);
            }
            if (!TextUtils.isEmpty(e)) {
                jSONObject.put("md5", e);
            }
            if (!TextUtils.isEmpty(f)) {
                jSONObject.put("path", f);
            }
            long j5 = h;
            if (j5 != 0) {
                jSONObject.put("apkSize", j5);
            }
            long j6 = i;
            if (j6 != 0) {
                jSONObject.put("dexSize", j6);
            }
            int i3 = g;
            if (i3 != -1) {
                jSONObject.put("code", i3);
            }
            f();
            jSONObject.put("signpm", f6842b);
            if (!TextUtils.isEmpty(f6842b) && !TextUtils.isEmpty(a)) {
                if (!f6842b.equals(a)) {
                    c = true;
                }
                jSONObject.put("rebud", c);
            }
            return jSONObject.toString();
        } catch (JSONException unused) {
            return null;
        }
    }

    public static String c() {
        if (z.b() == null) {
            return null;
        }
        String packageCodePath = z.b().getPackageCodePath();
        if (TextUtils.isEmpty(packageCodePath)) {
            return null;
        }
        File file = new File(packageCodePath);
        if (!file.exists() || !file.canRead()) {
            return null;
        }
        return packageCodePath;
    }

    public static void d() {
        if (TextUtils.isEmpty(a)) {
            SharedPreferences a2 = x0.a(z.b());
            String str = null;
            long j2 = -1;
            if (a2 != null) {
                j2 = a2.getLong(ne.Y0, -1);
                str = a2.getString("sa", (String) null);
            }
            String c2 = c();
            if (!TextUtils.isEmpty(c2)) {
                File file = new File(c2);
                long lastModified = file.lastModified();
                if (lastModified != j2 || str == null) {
                    j = lastModified;
                    a(file, true);
                    a();
                } else {
                    a = str;
                }
            } else {
                return;
            }
        }
        f();
        if (!TextUtils.isEmpty(f6842b) && !TextUtils.isEmpty(a) && !f6842b.equals(a)) {
            c = true;
        }
    }

    public static String e() {
        d();
        return a;
    }

    public static String f() {
        if (!TextUtils.isEmpty(f6842b)) {
            return f6842b;
        }
        try {
            String a2 = a(z.b().getPackageManager().getPackageInfo(z.b().getPackageName(), 64).signatures[0].toByteArray());
            f6842b = a2;
            return a2;
        } catch (Throwable unused) {
            return null;
        }
    }

    public static boolean g() {
        d();
        return c;
    }

    public static void a() {
        SharedPreferences a2 = x0.a(z.b());
        if (a2 != null) {
            if (!TextUtils.isEmpty(a)) {
                a2.edit().putString("sa", a).apply();
            }
            if (!TextUtils.isEmpty(e)) {
                a2.edit().putString("md5", e).apply();
            }
            if (!TextUtils.isEmpty(d)) {
                a2.edit().putString("sj", d).apply();
            }
            if (h != 0) {
                a2.edit().putLong("as", h).apply();
            }
            if (i != 0) {
                a2.edit().putLong("ds", i).apply();
            }
            if (j != -1) {
                a2.edit().putLong(ne.Y0, j).apply();
            }
            if (g != -1) {
                a2.edit().putInt("cpc", g).apply();
            }
            if (!TextUtils.isEmpty(f)) {
                a2.edit().putString(fl.c, f).apply();
            }
        }
    }

    public static String a(byte[] bArr) {
        try {
            byte[] digest = MessageDigest.getInstance("SHA1").digest(bArr);
            StringBuilder sb = new StringBuilder();
            for (byte b2 : digest) {
                sb.append(Integer.toHexString((b2 & AdConfig.NETWORK_LOAD_LIMIT_DISABLED) | PublisherCallbacks.NORMAL_FLOW).substring(1, 3).toUpperCase());
                sb.append(":");
            }
            return sb.substring(0, sb.length() - 1);
        } catch (NoSuchAlgorithmException unused) {
            return null;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:11:0x0021 A[SYNTHETIC, Splitter:B:11:0x0021] */
    /* JADX WARNING: Removed duplicated region for block: B:17:0x0028 A[Catch:{ IOException -> 0x002b }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x0040  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0048 A[RETURN] */
    @com.pgl.ssdk.ces.out.DungeonFlag
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.pgl.ssdk.e a(java.io.File r6) {
        /*
            r0 = 0
            java.io.RandomAccessFile r1 = new java.io.RandomAccessFile     // Catch:{ a -> 0x0025, all -> 0x001e }
            java.lang.String r2 = "r"
            r1.<init>(r6, r2)     // Catch:{ a -> 0x0025, all -> 0x001e }
            long r2 = r1.length()     // Catch:{ a -> 0x0026, all -> 0x001f }
            r4 = 0
            com.pgl.ssdk.q r2 = com.pgl.ssdk.r.a((java.io.RandomAccessFile) r1, (long) r4, (long) r2)     // Catch:{ a -> 0x0026, all -> 0x001f }
            com.pgl.ssdk.c$a r3 = com.pgl.ssdk.c.a(r2)     // Catch:{ a -> 0x0026, all -> 0x001f }
            java.util.List r2 = com.pgl.ssdk.l.a(r2, r3)     // Catch:{ a -> 0x0026, all -> 0x001f }
            r1.close()     // Catch:{ IOException -> 0x002c }
            goto L_0x002c
        L_0x001e:
            r1 = r0
        L_0x001f:
            if (r1 == 0) goto L_0x002b
            r1.close()     // Catch:{ IOException -> 0x002b }
            goto L_0x002b
        L_0x0025:
            r1 = r0
        L_0x0026:
            if (r1 == 0) goto L_0x002b
            r1.close()     // Catch:{ IOException -> 0x002b }
        L_0x002b:
            r2 = r0
        L_0x002c:
            if (r2 == 0) goto L_0x0034
            boolean r1 = r2.isEmpty()
            if (r1 == 0) goto L_0x0038
        L_0x0034:
            java.util.List r2 = com.pgl.ssdk.k.a((java.io.File) r6)
        L_0x0038:
            if (r2 == 0) goto L_0x0048
            boolean r6 = r2.isEmpty()
            if (r6 != 0) goto L_0x0048
            r6 = 0
            java.lang.Object r6 = r2.get(r6)
            com.pgl.ssdk.e r6 = (com.pgl.ssdk.e) r6
            return r6
        L_0x0048:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.v.a(java.io.File):com.pgl.ssdk.e");
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0041 A[SYNTHETIC, Splitter:B:29:0x0041] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0047 A[SYNTHETIC, Splitter:B:35:0x0047] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x004d A[Catch:{ IOException -> 0x0050 }] */
    /* JADX WARNING: Removed duplicated region for block: B:44:? A[RETURN, SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:46:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static long b(java.io.File r7) {
        /*
            r0 = 0
            java.util.zip.ZipFile r1 = new java.util.zip.ZipFile     // Catch:{ ZipException -> 0x004b, IOException -> 0x0045, all -> 0x003e }
            r1.<init>(r7)     // Catch:{ ZipException -> 0x004b, IOException -> 0x0045, all -> 0x003e }
            r7 = 0
            r0 = r7
        L_0x0008:
            if (r7 != 0) goto L_0x000d
            java.lang.String r2 = "classes.dex"
            goto L_0x001f
        L_0x000d:
            java.util.Locale r2 = java.util.Locale.getDefault()     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            java.lang.String r3 = "classes%d.dex"
            java.lang.Integer r4 = java.lang.Integer.valueOf(r7)     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            java.lang.Object[] r4 = new java.lang.Object[]{r4}     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            java.lang.String r2 = java.lang.String.format(r2, r3, r4)     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
        L_0x001f:
            java.util.zip.ZipEntry r2 = r1.getEntry(r2)     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            if (r2 == 0) goto L_0x0031
            long r3 = (long) r0     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            long r5 = r2.getSize()     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            long r3 = r3 + r5
            int r0 = (int) r3     // Catch:{ ZipException -> 0x003c, IOException -> 0x003a, all -> 0x002f }
            int r7 = r7 + 1
            goto L_0x0008
        L_0x002f:
            r7 = move-exception
            goto L_0x0038
        L_0x0031:
            int r0 = r0 / 1000
            long r2 = (long) r0
            r1.close()     // Catch:{ IOException -> 0x0037 }
        L_0x0037:
            return r2
        L_0x0038:
            r0 = r1
            goto L_0x003f
        L_0x003a:
            r0 = r1
            goto L_0x0045
        L_0x003c:
            r0 = r1
            goto L_0x004b
        L_0x003e:
            r7 = move-exception
        L_0x003f:
            if (r0 == 0) goto L_0x0044
            r0.close()     // Catch:{ IOException -> 0x0044 }
        L_0x0044:
            throw r7
        L_0x0045:
            if (r0 == 0) goto L_0x0050
            r0.close()     // Catch:{ IOException -> 0x0050 }
            goto L_0x0050
        L_0x004b:
            if (r0 == 0) goto L_0x0050
            r0.close()     // Catch:{ IOException -> 0x0050 }
        L_0x0050:
            r0 = 0
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.v.b(java.io.File):long");
    }

    public static String a(RandomAccessFile randomAccessFile) {
        try {
            MessageDigest instance = MessageDigest.getInstance(SameMD5.TAG);
            byte[] bArr = new byte[1048576];
            while (true) {
                int read = randomAccessFile.read(bArr);
                if (read == -1) {
                    break;
                }
                instance.update(bArr, 0, read);
            }
            String bigInteger = new BigInteger(1, instance.digest()).toString(16);
            while (bigInteger.length() < 32) {
                bigInteger = "0".concat(bigInteger);
            }
            return bigInteger;
        } catch (FileNotFoundException | IOException | NoSuchAlgorithmException unused) {
            return "";
        }
    }
}
