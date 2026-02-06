package com.mbridge.msdk.click;

import com.mbridge.msdk.click.entity.a;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class i {
    private static final String f = "i";
    private g a;

    /* renamed from: b  reason: collision with root package name */
    private String f5440b;
    private boolean c = true;
    private final int d = 3145728;
    private a e;

    public i() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        this.a = DxDJysLV5r;
        if (DxDJysLV5r == null) {
            this.a = h.b().a();
        }
    }

    /* JADX WARNING: type inference failed for: r2v0, types: [com.mbridge.msdk.click.entity.a] */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.net.HttpURLConnection] */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:60:0x012a A[DONT_GENERATE] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.click.entity.a a(java.lang.String r5, boolean r6, boolean r7, com.mbridge.msdk.foundation.entity.CampaignEx r8) {
        /*
            r4 = this;
            java.lang.String r0 = "gzip"
            boolean r1 = android.webkit.URLUtil.isNetworkUrl(r5)
            r2 = 0
            if (r1 != 0) goto L_0x000a
            return r2
        L_0x000a:
            java.lang.String r1 = " "
            java.lang.String r3 = "%20"
            java.lang.String r5 = r5.replace(r1, r3)
            com.mbridge.msdk.click.entity.a r1 = new com.mbridge.msdk.click.entity.a
            r1.<init>()
            r4.e = r1
            java.net.URL r1 = new java.net.URL     // Catch:{ all -> 0x011d }
            r1.<init>(r5)     // Catch:{ all -> 0x011d }
            java.net.URLConnection r1 = r1.openConnection()     // Catch:{ all -> 0x011d }
            javax.net.ssl.HttpsURLConnection r1 = (javax.net.ssl.HttpsURLConnection) r1     // Catch:{ all -> 0x011d }
            com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier r2 = new com.mbridge.msdk.foundation.same.net.MBridgeHostnameVerifier     // Catch:{ all -> 0x0041 }
            r2.<init>((java.lang.String) r5)     // Catch:{ all -> 0x0041 }
            r1.setHostnameVerifier(r2)     // Catch:{ all -> 0x0041 }
            java.lang.String r2 = "GET"
            r1.setRequestMethod(r2)     // Catch:{ all -> 0x0041 }
            java.lang.String r2 = "User-Agent"
            if (r6 != 0) goto L_0x0037
            if (r7 == 0) goto L_0x0039
        L_0x0037:
            if (r8 != 0) goto L_0x0045
        L_0x0039:
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.k0.i()     // Catch:{ all -> 0x0041 }
            r1.setRequestProperty(r2, r3)     // Catch:{ all -> 0x0041 }
            goto L_0x0045
        L_0x0041:
            r5 = move-exception
            r2 = r1
            goto L_0x011e
        L_0x0045:
            r3 = 1
            if (r6 == 0) goto L_0x0057
            if (r8 == 0) goto L_0x0057
            int r6 = r8.getcUA()     // Catch:{ all -> 0x0041 }
            if (r6 != r3) goto L_0x0057
            java.lang.String r6 = com.mbridge.msdk.foundation.tools.k0.i()     // Catch:{ all -> 0x0041 }
            r1.setRequestProperty(r2, r6)     // Catch:{ all -> 0x0041 }
        L_0x0057:
            if (r7 == 0) goto L_0x0068
            if (r8 == 0) goto L_0x0068
            int r6 = r8.getImpUA()     // Catch:{ all -> 0x0041 }
            if (r6 != r3) goto L_0x0068
            java.lang.String r6 = com.mbridge.msdk.foundation.tools.k0.i()     // Catch:{ all -> 0x0041 }
            r1.setRequestProperty(r2, r6)     // Catch:{ all -> 0x0041 }
        L_0x0068:
            java.lang.String r6 = "Accept-Encoding"
            r1.setRequestProperty(r6, r0)     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.setting.g r6 = r4.a     // Catch:{ all -> 0x0041 }
            boolean r6 = r6.I0()     // Catch:{ all -> 0x0041 }
            if (r6 == 0) goto L_0x0084
            java.lang.String r6 = r4.f5440b     // Catch:{ all -> 0x0041 }
            boolean r6 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x0041 }
            if (r6 != 0) goto L_0x0084
            java.lang.String r6 = "referer"
            java.lang.String r7 = r4.f5440b     // Catch:{ all -> 0x0041 }
            r1.setRequestProperty(r6, r7)     // Catch:{ all -> 0x0041 }
        L_0x0084:
            r6 = 60000(0xea60, float:8.4078E-41)
            r1.setConnectTimeout(r6)     // Catch:{ all -> 0x0041 }
            r1.setReadTimeout(r6)     // Catch:{ all -> 0x0041 }
            r6 = 0
            r1.setInstanceFollowRedirects(r6)     // Catch:{ all -> 0x0041 }
            r1.connect()     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            java.lang.String r7 = "Location"
            java.lang.String r7 = r1.getHeaderField(r7)     // Catch:{ all -> 0x0041 }
            r6.a = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            java.lang.String r7 = "Referer"
            java.lang.String r7 = r1.getHeaderField(r7)     // Catch:{ all -> 0x0041 }
            r6.d = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            int r7 = r1.getResponseCode()     // Catch:{ all -> 0x0041 }
            r6.f = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            java.lang.String r7 = r1.getContentType()     // Catch:{ all -> 0x0041 }
            r6.f5437b = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            int r7 = r1.getContentLength()     // Catch:{ all -> 0x0041 }
            r6.e = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            java.lang.String r7 = r1.getContentEncoding()     // Catch:{ all -> 0x0041 }
            r6.c = r7     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = r6.c     // Catch:{ all -> 0x0041 }
            boolean r6 = r0.equalsIgnoreCase(r6)     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.click.entity.a r7 = r4.e     // Catch:{ all -> 0x0041 }
            int r8 = r7.f     // Catch:{ all -> 0x0041 }
            r0 = 200(0xc8, float:2.8E-43)
            if (r8 != r0) goto L_0x0115
            boolean r8 = r4.c     // Catch:{ all -> 0x0041 }
            if (r8 == 0) goto L_0x0115
            int r7 = r7.e     // Catch:{ all -> 0x0041 }
            if (r7 <= 0) goto L_0x0115
            r8 = 3145728(0x300000, float:4.408104E-39)
            if (r7 >= r8) goto L_0x0115
            boolean r7 = android.text.TextUtils.isEmpty(r5)     // Catch:{ all -> 0x0041 }
            if (r7 != 0) goto L_0x0115
            java.io.InputStream r7 = r1.getInputStream()     // Catch:{ all -> 0x010b }
            java.lang.String r6 = r4.a(r7, r6)     // Catch:{ all -> 0x010b }
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ all -> 0x010b }
            if (r7 != 0) goto L_0x0115
            byte[] r7 = r6.getBytes()     // Catch:{ all -> 0x010b }
            int r0 = r7.length     // Catch:{ all -> 0x010b }
            if (r0 <= 0) goto L_0x0115
            int r7 = r7.length     // Catch:{ all -> 0x010b }
            if (r7 >= r8) goto L_0x0115
            com.mbridge.msdk.click.entity.a r7 = r4.e     // Catch:{ all -> 0x010b }
            java.lang.String r6 = r6.trim()     // Catch:{ all -> 0x010b }
            r7.g = r6     // Catch:{ all -> 0x010b }
            goto L_0x0115
        L_0x010b:
            r6 = move-exception
            java.lang.String r7 = f     // Catch:{ all -> 0x0041 }
            java.lang.String r6 = r6.getMessage()     // Catch:{ all -> 0x0041 }
            com.mbridge.msdk.foundation.tools.o0.b(r7, r6)     // Catch:{ all -> 0x0041 }
        L_0x0115:
            r4.f5440b = r5     // Catch:{ all -> 0x0041 }
            r1.disconnect()
            com.mbridge.msdk.click.entity.a r5 = r4.e
            return r5
        L_0x011d:
            r5 = move-exception
        L_0x011e:
            com.mbridge.msdk.click.entity.a r6 = r4.e     // Catch:{ all -> 0x012e }
            java.lang.String r5 = r5.getMessage()     // Catch:{ all -> 0x012e }
            r6.h = r5     // Catch:{ all -> 0x012e }
            com.mbridge.msdk.click.entity.a r5 = r4.e     // Catch:{ all -> 0x012e }
            if (r2 == 0) goto L_0x012d
            r2.disconnect()
        L_0x012d:
            return r5
        L_0x012e:
            r5 = move-exception
            if (r2 == 0) goto L_0x0134
            r2.disconnect()
        L_0x0134:
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.i.a(java.lang.String, boolean, boolean, com.mbridge.msdk.foundation.entity.CampaignEx):com.mbridge.msdk.click.entity.a");
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0036 A[Catch:{ all -> 0x000f }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x004e A[SYNTHETIC, Splitter:B:25:0x004e] */
    /* JADX WARNING: Removed duplicated region for block: B:32:0x0063 A[SYNTHETIC, Splitter:B:32:0x0063] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private java.lang.String a(java.io.InputStream r4, boolean r5) {
        /*
            r3 = this;
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            r0.<init>()
            r1 = 0
            if (r5 == 0) goto L_0x0013
            java.util.zip.GZIPInputStream r5 = new java.util.zip.GZIPInputStream     // Catch:{ Exception -> 0x0011 }
            r5.<init>(r4)     // Catch:{ Exception -> 0x0011 }
            r4 = r5
            goto L_0x0013
        L_0x000f:
            r4 = move-exception
            goto L_0x0060
        L_0x0011:
            r4 = move-exception
            goto L_0x0032
        L_0x0013:
            java.io.BufferedReader r5 = new java.io.BufferedReader     // Catch:{ Exception -> 0x0011 }
            java.io.InputStreamReader r2 = new java.io.InputStreamReader     // Catch:{ Exception -> 0x0011 }
            r2.<init>(r4)     // Catch:{ Exception -> 0x0011 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0011 }
        L_0x001d:
            java.lang.String r4 = r5.readLine()     // Catch:{ Exception -> 0x0029, all -> 0x0027 }
            if (r4 == 0) goto L_0x002b
            r0.append(r4)     // Catch:{ Exception -> 0x0029, all -> 0x0027 }
            goto L_0x001d
        L_0x0027:
            r4 = move-exception
            goto L_0x0061
        L_0x0029:
            r4 = move-exception
            goto L_0x0031
        L_0x002b:
            r5.close()     // Catch:{ Exception -> 0x002f }
            goto L_0x005b
        L_0x002f:
            r4 = move-exception
            goto L_0x0052
        L_0x0031:
            r1 = r5
        L_0x0032:
            com.mbridge.msdk.click.entity.a r5 = r3.e     // Catch:{ all -> 0x000f }
            if (r5 != 0) goto L_0x0043
            com.mbridge.msdk.click.entity.a r5 = new com.mbridge.msdk.click.entity.a     // Catch:{ all -> 0x000f }
            r5.<init>()     // Catch:{ all -> 0x000f }
            r3.e = r5     // Catch:{ all -> 0x000f }
            java.lang.String r2 = r4.getMessage()     // Catch:{ all -> 0x000f }
            r5.h = r2     // Catch:{ all -> 0x000f }
        L_0x0043:
            java.lang.String r5 = f     // Catch:{ all -> 0x000f }
            java.lang.String r4 = r4.getMessage()     // Catch:{ all -> 0x000f }
            com.mbridge.msdk.foundation.tools.o0.b(r5, r4)     // Catch:{ all -> 0x000f }
            if (r1 == 0) goto L_0x005b
            r1.close()     // Catch:{ Exception -> 0x002f }
            goto L_0x005b
        L_0x0052:
            java.lang.String r5 = f
            java.lang.String r4 = r4.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r5, r4)
        L_0x005b:
            java.lang.String r4 = r0.toString()
            return r4
        L_0x0060:
            r5 = r1
        L_0x0061:
            if (r5 == 0) goto L_0x0071
            r5.close()     // Catch:{ Exception -> 0x0067 }
            goto L_0x0071
        L_0x0067:
            r5 = move-exception
            java.lang.String r0 = f
            java.lang.String r5 = r5.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r0, r5)
        L_0x0071:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.i.a(java.io.InputStream, boolean):java.lang.String");
    }
}
