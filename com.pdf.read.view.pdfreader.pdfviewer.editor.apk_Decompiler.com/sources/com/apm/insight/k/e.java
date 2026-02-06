package com.apm.insight.k;

import android.text.TextUtils;
import com.apm.insight.Npth;
import com.apm.insight.b.h;
import com.apm.insight.l.f;
import com.ironsource.d9;
import com.ironsource.fl;
import com.ironsource.ko;
import com.ironsource.ne;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.ByteArrayOutputStream;
import java.io.Closeable;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.net.URL;
import java.util.HashMap;
import java.util.List;
import java.util.zip.Deflater;
import java.util.zip.GZIPOutputStream;
import org.json.JSONException;
import org.json.JSONObject;

public final class e {
    public static boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private static h.a f3204b;

    public enum a {
        NONE(0),
        GZIP(1),
        DEFLATER(2);
        
        private int d;

        static {
            NONE = new a("NONE", 0, 0);
            GZIP = new a("GZIP", 1, 1);
            DEFLATER = new a("DEFLATER", 2, 2);
        }

        private a(int i) {
            this.d = i;
        }
    }

    public enum b {
        NONE(0),
        MOBILE(1),
        MOBILE_2G(2),
        MOBILE_3G(3),
        WIFI(4),
        MOBILE_4G(5),
        MOBILE_5G(6),
        WIFI_24GHZ(7),
        WIFI_5GHZ(8),
        MOBILE_3G_H(9),
        MOBILE_3G_HP(10);
        
        private int l;

        private b(int i) {
            this.l = i;
        }

        public static b[] a() {
            return (b[]) m.clone();
        }
    }

    public static boolean a() {
        return false;
    }

    public static boolean b() {
        return false;
    }

    private static String c(String str, String str2) {
        try {
            if (TextUtils.isEmpty(new URL(str).getQuery())) {
                if (!str.endsWith("?")) {
                    str = str.concat("?");
                }
            } else if (!str.endsWith(d9.i.c)) {
                str = str.concat(d9.i.c);
            }
            return str + str2;
        } catch (Throwable unused) {
            return str;
        }
    }

    public static String d() {
        return com.apm.insight.e.i().getAlogUploadUrl();
    }

    public static String e() {
        return com.apm.insight.e.i().getLaunchCrashUploadUrl();
    }

    public static String f() {
        return com.apm.insight.e.i().getExceptionUploadUrl();
    }

    public static String g() {
        return com.apm.insight.e.i().getNativeCrashUploadUrl();
    }

    private static f a(String str, byte[] bArr, a aVar, String str2) throws IOException {
        String str3;
        if (Npth.isStopUpload()) {
            return new f(201);
        }
        if (str == null) {
            return new f(201);
        }
        if (bArr == null) {
            bArr = new byte[0];
        }
        int length = bArr.length;
        if (a.GZIP == aVar && length > 128) {
            bArr = a(bArr);
            str3 = "gzip";
        } else if (a.DEFLATER != aVar || length <= 128) {
            str3 = null;
        } else {
            ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
            Deflater deflater = new Deflater();
            deflater.setInput(bArr);
            deflater.finish();
            byte[] bArr2 = new byte[8192];
            while (!deflater.finished()) {
                byteArrayOutputStream.write(bArr2, 0, deflater.deflate(bArr2));
            }
            deflater.end();
            bArr = byteArrayOutputStream.toByteArray();
            str3 = "deflate";
        }
        if (bArr == null) {
            return new f(202);
        }
        return a(str, bArr, str2, str3, ko.f4878b);
    }

    public static f b(String str, String str2) {
        return d(str, str2);
    }

    private static f d(String str, String str2) {
        try {
            if (!TextUtils.isEmpty(str2)) {
                if (!TextUtils.isEmpty(str)) {
                    return a(str, str2.getBytes(), a.GZIP, "application/json; charset=utf-8");
                }
            }
            return new f(201);
        } catch (Throwable th) {
            com.apm.insight.a.b(th);
            return new f(207, th);
        }
    }

    private static f b(String str, String str2, File... fileArr) {
        if (Npth.isStopUpload()) {
            return new f(201);
        }
        try {
            i iVar = new i(c(str, "have_dump=true"), C.UTF8_NAME, true);
            iVar.b("json", str2);
            iVar.a("file", fileArr);
            try {
                return new f(new JSONObject(iVar.a()));
            } catch (JSONException e) {
                return new f(0, e);
            }
        } catch (IOException e2) {
            e2.printStackTrace();
            return new f(207);
        }
    }

    public static String c() {
        return com.apm.insight.e.i().getJavaCrashUploadUrl();
    }

    private static byte[] a(byte[] bArr) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream(8192);
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        try {
            gZIPOutputStream.write(bArr);
            gZIPOutputStream.close();
            return byteArrayOutputStream.toByteArray();
        } catch (Throwable th) {
            gZIPOutputStream.close();
            throw th;
        }
    }

    public static void a(h.a aVar) {
        f3204b = aVar;
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v1, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r1v2 */
    /* JADX WARNING: type inference failed for: r1v3 */
    /* JADX WARNING: type inference failed for: r1v4, types: [java.io.Closeable] */
    /* JADX WARNING: type inference failed for: r1v5 */
    /* JADX WARNING: Can't wrap try/catch for region: R(7:1|2|(2:4|5)|6|7|8|(9:9|10|(1:12)|(1:16)|(1:18)|19|(6:23|24|25|26|27|28)|35|(9:37|38|39|(6:41|42|43|44|45|46)(1:54)|55|56|57|58|60)(6:61|62|63|64|65|67))) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:6:0x000b */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:12:0x001e A[Catch:{ all -> 0x0056, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x002a A[Catch:{ all -> 0x0056, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:18:0x0031 A[Catch:{ all -> 0x0056, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0066 A[Catch:{ all -> 0x0056, all -> 0x0022 }] */
    /* JADX WARNING: Removed duplicated region for block: B:61:0x009e A[SYNTHETIC, Splitter:B:61:0x009e] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x00c2 A[SYNTHETIC, Splitter:B:73:0x00c2] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static com.apm.insight.l.f a(java.lang.String r4, byte[] r5, java.lang.String r6, java.lang.String r7, java.lang.String r8) {
        /*
            java.lang.String r0 = "gzip"
            r1 = 0
            com.apm.insight.b.h$a r2 = f3204b     // Catch:{ all -> 0x00b4 }
            if (r2 == 0) goto L_0x000b
            java.lang.String r4 = r2.c()     // Catch:{ all -> 0x000b }
        L_0x000b:
            java.net.URL r2 = new java.net.URL     // Catch:{ all -> 0x00b4 }
            r2.<init>(r4)     // Catch:{ all -> 0x00b4 }
            java.net.URLConnection r4 = r2.openConnection()     // Catch:{ all -> 0x00b4 }
            java.net.HttpURLConnection r4 = (java.net.HttpURLConnection) r4     // Catch:{ all -> 0x00b4 }
            r2 = 1
            r4.setDoOutput(r2)     // Catch:{ all -> 0x0022 }
            com.apm.insight.CustomRequestHeader r2 = com.apm.insight.MonitorCrash.mCustomRequestHeader     // Catch:{ all -> 0x0022 }
            if (r2 == 0) goto L_0x0028
            r2.addRequestHeader(r4)     // Catch:{ all -> 0x0022 }
            goto L_0x0028
        L_0x0022:
            r5 = move-exception
            r3 = r1
            r1 = r4
            r4 = r3
            goto L_0x00b6
        L_0x0028:
            if (r6 == 0) goto L_0x002f
            java.lang.String r2 = "Content-Type"
            r4.setRequestProperty(r2, r6)     // Catch:{ all -> 0x0022 }
        L_0x002f:
            if (r7 == 0) goto L_0x0036
            java.lang.String r6 = "Content-Encoding"
            r4.setRequestProperty(r6, r7)     // Catch:{ all -> 0x0022 }
        L_0x0036:
            java.lang.String r6 = "Accept-Encoding"
            r4.setRequestProperty(r6, r0)     // Catch:{ all -> 0x0022 }
            r4.setRequestMethod(r8)     // Catch:{ all -> 0x0022 }
            if (r5 == 0) goto L_0x005e
            int r6 = r5.length     // Catch:{ all -> 0x0022 }
            if (r6 <= 0) goto L_0x005e
            java.io.DataOutputStream r6 = new java.io.DataOutputStream     // Catch:{ all -> 0x0058 }
            java.io.OutputStream r7 = r4.getOutputStream()     // Catch:{ all -> 0x0058 }
            r6.<init>(r7)     // Catch:{ all -> 0x0058 }
            r6.write(r5)     // Catch:{ all -> 0x0056 }
            r6.flush()     // Catch:{ all -> 0x0056 }
            com.apm.insight.a.a((java.io.Closeable) r6)     // Catch:{ all -> 0x0022 }
            goto L_0x005e
        L_0x0056:
            r5 = move-exception
            goto L_0x005a
        L_0x0058:
            r5 = move-exception
            r6 = r1
        L_0x005a:
            com.apm.insight.a.a((java.io.Closeable) r6)     // Catch:{ all -> 0x0022 }
            throw r5     // Catch:{ all -> 0x0022 }
        L_0x005e:
            int r5 = r4.getResponseCode()     // Catch:{ all -> 0x0022 }
            r6 = 200(0xc8, float:2.8E-43)
            if (r5 != r6) goto L_0x009e
            java.io.InputStream r5 = r4.getInputStream()     // Catch:{ all -> 0x0022 }
            java.lang.String r6 = r4.getContentEncoding()     // Catch:{ all -> 0x0081 }
            boolean r6 = r0.equalsIgnoreCase(r6)     // Catch:{ all -> 0x0081 }
            if (r6 == 0) goto L_0x008e
            java.util.zip.GZIPInputStream r6 = new java.util.zip.GZIPInputStream     // Catch:{ all -> 0x0089 }
            r6.<init>(r5)     // Catch:{ all -> 0x0089 }
            byte[] r7 = a((java.io.InputStream) r6)     // Catch:{ all -> 0x0086 }
            com.apm.insight.a.a((java.io.Closeable) r6)     // Catch:{ all -> 0x0081 }
            goto L_0x0092
        L_0x0081:
            r6 = move-exception
            r1 = r4
            r4 = r5
            r5 = r6
            goto L_0x00b6
        L_0x0086:
            r7 = move-exception
            r1 = r6
            goto L_0x008a
        L_0x0089:
            r7 = move-exception
        L_0x008a:
            com.apm.insight.a.a((java.io.Closeable) r1)     // Catch:{ all -> 0x0081 }
            throw r7     // Catch:{ all -> 0x0081 }
        L_0x008e:
            byte[] r7 = a((java.io.InputStream) r5)     // Catch:{ all -> 0x0081 }
        L_0x0092:
            com.apm.insight.l.f r6 = new com.apm.insight.l.f     // Catch:{ all -> 0x0081 }
            r6.<init>((byte[]) r7)     // Catch:{ all -> 0x0081 }
            r4.disconnect()     // Catch:{ Exception -> 0x009a }
        L_0x009a:
            com.apm.insight.a.a((java.io.Closeable) r5)
            return r6
        L_0x009e:
            com.apm.insight.l.f r6 = new com.apm.insight.l.f     // Catch:{ all -> 0x0022 }
            java.lang.String r7 = "http response code "
            java.lang.String r5 = java.lang.String.valueOf(r5)     // Catch:{ all -> 0x0022 }
            java.lang.String r5 = r7.concat(r5)     // Catch:{ all -> 0x0022 }
            r6.<init>((java.lang.String) r5)     // Catch:{ all -> 0x0022 }
            r4.disconnect()     // Catch:{ Exception -> 0x00b0 }
        L_0x00b0:
            com.apm.insight.a.a((java.io.Closeable) r1)
            return r6
        L_0x00b4:
            r5 = move-exception
            r4 = r1
        L_0x00b6:
            com.apm.insight.a.a((java.lang.Throwable) r5)     // Catch:{ all -> 0x00c9 }
            com.apm.insight.l.f r6 = new com.apm.insight.l.f     // Catch:{ all -> 0x00c9 }
            r7 = 207(0xcf, float:2.9E-43)
            r6.<init>(r7, r5)     // Catch:{ all -> 0x00c9 }
            if (r1 == 0) goto L_0x00c5
            r1.disconnect()     // Catch:{ Exception -> 0x00c5 }
        L_0x00c5:
            com.apm.insight.a.a((java.io.Closeable) r4)
            return r6
        L_0x00c9:
            r5 = move-exception
            if (r1 == 0) goto L_0x00cf
            r1.disconnect()     // Catch:{ Exception -> 0x00cf }
        L_0x00cf:
            com.apm.insight.a.a((java.io.Closeable) r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.apm.insight.k.e.a(java.lang.String, byte[], java.lang.String, java.lang.String, java.lang.String):com.apm.insight.l.f");
    }

    public static f a(String str, String str2) {
        return d(str, str2);
    }

    public static f a(String str, String str2, File... fileArr) {
        return b(str, str2, fileArr);
    }

    public static boolean a(String str, String str2, String str3, String str4, List<String> list) {
        if (Npth.isStopUpload()) {
            return false;
        }
        try {
            i iVar = new i(str, C.UTF8_NAME, false);
            iVar.a(fl.f4760b, str2);
            iVar.a("device_id", str3);
            iVar.a(ne.E, d9.d);
            iVar.a("process_name", str4);
            for (String file : list) {
                File file2 = new File(file);
                if (file2.exists()) {
                    HashMap hashMap = new HashMap();
                    hashMap.put("logtype", "alog");
                    hashMap.put("scene", "Crash");
                    iVar.a(file2.getName(), file2, hashMap);
                }
            }
            try {
                if (new JSONObject(iVar.a()).optInt("errno", -1) == 200) {
                    return true;
                }
                return false;
            } catch (JSONException unused) {
            }
        } catch (IOException e) {
            e.printStackTrace();
            return false;
        }
    }

    private static byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[8192];
        while (true) {
            int read = inputStream.read(bArr);
            if (-1 != read) {
                byteArrayOutputStream.write(bArr, 0, read);
            } else {
                inputStream.close();
                try {
                    return byteArrayOutputStream.toByteArray();
                } finally {
                    com.apm.insight.a.a((Closeable) byteArrayOutputStream);
                }
            }
        }
    }

    public static byte[] a(String str, byte[] bArr) {
        try {
            TextUtils.isDigitsOnly(str);
            return a(str, bArr, a.GZIP, "application/json; charset=utf-8").b();
        } catch (IOException e) {
            e.printStackTrace();
            return null;
        }
    }
}
