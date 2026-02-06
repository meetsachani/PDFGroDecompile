package com.mbridge.msdk.click;

import android.net.Uri;
import android.text.TextUtils;
import com.facebook.share.internal.ShareConstants;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.mbridge.msdk.click.entity.a;
import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.tools.k0;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.setting.g;
import com.mbridge.msdk.setting.h;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class n {
    private static final AtomicInteger d = new AtomicInteger(1);
    private g a;

    /* renamed from: b  reason: collision with root package name */
    private String f5442b;
    private int c = 9377;

    public n() {
        g DxDJysLV5r = C5436HISPj7KHQ7.DxDJysLV5r(h.b());
        this.a = DxDJysLV5r;
        if (DxDJysLV5r == null) {
            this.a = h.b().a();
        }
    }

    private JSONObject b(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        JSONObject jSONObject = new JSONObject();
        try {
            Uri parse = Uri.parse(str);
            if (parse != null) {
                String host = parse.getHost();
                String path = parse.getPath();
                String encodedQuery = parse.getEncodedQuery();
                this.f5442b = host;
                jSONObject.put(ShareConstants.MEDIA_URI, "https://" + host + path);
                jSONObject.put("data", encodedQuery);
            }
        } catch (Throwable th) {
            o0.b("SocketSpider", th.getMessage());
        }
        try {
            JSONObject jSONObject2 = new JSONObject();
            if (!z && !z2) {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, k0.i());
            }
            if (campaignEx != null) {
                if (z && campaignEx.getcUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, k0.i());
                }
                if (z2 && campaignEx.getImpUA() == 1) {
                    jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, k0.i());
                }
            } else {
                jSONObject2.put(Command.HTTP_HEADER_USER_AGENT, k0.i());
            }
            jSONObject2.put("Accept-Encoding", "gzip");
            if (this.a.I0() && !TextUtils.isEmpty(str)) {
                jSONObject2.put("referer", str);
            }
            jSONObject.put("header", jSONObject2);
        } catch (Throwable th2) {
            o0.b("SocketSpider", th2.getMessage());
        }
        return jSONObject;
    }

    public a a(String str, CampaignEx campaignEx, boolean z, boolean z2) {
        a aVar = new a();
        aVar.g = str;
        if (TextUtils.isEmpty(str)) {
            aVar.h = "request url can not null.";
            return aVar;
        }
        String replace = str.replace(MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR, "%20");
        JSONObject b2 = b(replace, campaignEx, z, z2);
        if (b2.length() == 0) {
            aVar.h = "request content generation failed.";
            return aVar;
        } else if (TextUtils.isEmpty(b2.optString(ShareConstants.MEDIA_URI))) {
            aVar.h = "request url parse error.";
            return aVar;
        } else {
            if (campaignEx != null) {
                int trackingTcpPort = campaignEx.getTrackingTcpPort();
                if (trackingTcpPort == 0) {
                    trackingTcpPort = 9377;
                }
                this.c = trackingTcpPort;
            }
            if (!TextUtils.isEmpty(this.f5442b)) {
                return a(replace, b2.toString());
            }
            aVar.h = "request url parse error.";
            return aVar;
        }
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v0, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v1, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v2, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v3, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v4, resolved type: java.io.OutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v5, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v6, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r8v7, resolved type: java.net.Socket} */
    /* JADX WARNING: type inference failed for: r2v1, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r2v2 */
    /* JADX WARNING: type inference failed for: r2v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:79:0x01c4 A[SYNTHETIC, Splitter:B:79:0x01c4] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.mbridge.msdk.click.entity.a a(java.lang.String r17, java.lang.String r18) {
        /*
            r16 = this;
            r1 = r16
            r0 = r17
            java.lang.String r2 = " length : "
            java.lang.String r3 = "SocketSpider"
            java.lang.String r4 = "Socket exception: "
            java.lang.String r5 = "Socket Response : header : "
            java.lang.String r6 = "Socket Request : header : "
            com.mbridge.msdk.click.entity.a r7 = new com.mbridge.msdk.click.entity.a
            r7.<init>()
            r8 = 0
            java.net.Socket r9 = new java.net.Socket     // Catch:{ all -> 0x01a7 }
            java.lang.String r10 = r1.f5442b     // Catch:{ all -> 0x01a7 }
            int r11 = r1.c     // Catch:{ all -> 0x01a7 }
            r9.<init>(r10, r11)     // Catch:{ all -> 0x01a7 }
            r10 = 15000(0x3a98, float:2.102E-41)
            r9.setSoTimeout(r10)     // Catch:{ all -> 0x0058 }
            java.io.OutputStream r8 = r9.getOutputStream()     // Catch:{ all -> 0x0058 }
            r10 = 8
            byte[] r11 = new byte[r10]     // Catch:{ all -> 0x0058 }
            java.nio.ByteBuffer r11 = java.nio.ByteBuffer.wrap(r11)     // Catch:{ all -> 0x0058 }
            java.nio.ByteOrder r12 = java.nio.ByteOrder.BIG_ENDIAN     // Catch:{ all -> 0x0058 }
            r11.order(r12)     // Catch:{ all -> 0x0058 }
            r13 = 2
            r11.put(r13)     // Catch:{ all -> 0x0058 }
            r14 = 3
            r11.put(r14)     // Catch:{ all -> 0x0058 }
            java.util.concurrent.atomic.AtomicInteger r15 = d     // Catch:{ all -> 0x0058 }
            int r15 = r15.getAndIncrement()     // Catch:{ all -> 0x0058 }
            short r15 = (short) r15     // Catch:{ all -> 0x0058 }
            r11.putShort(r15)     // Catch:{ all -> 0x0058 }
            boolean r15 = android.text.TextUtils.isEmpty(r18)     // Catch:{ all -> 0x0058 }
            r13 = 0
            if (r15 == 0) goto L_0x005b
            r11.putInt(r13)     // Catch:{ all -> 0x0058 }
            byte[] r15 = r11.array()     // Catch:{ all -> 0x0058 }
            r8.write(r15)     // Catch:{ all -> 0x0058 }
            r14 = r13
            goto L_0x006f
        L_0x0058:
            r0 = move-exception
            goto L_0x01a4
        L_0x005b:
            r15 = r18
            byte[] r15 = r1.a((java.lang.String) r15)     // Catch:{ all -> 0x0058 }
            int r14 = r15.length     // Catch:{ all -> 0x0058 }
            r11.putInt(r14)     // Catch:{ all -> 0x0058 }
            byte[] r13 = r11.array()     // Catch:{ all -> 0x0058 }
            r8.write(r13)     // Catch:{ all -> 0x0058 }
            r8.write(r15)     // Catch:{ all -> 0x0058 }
        L_0x006f:
            r8.flush()     // Catch:{ all -> 0x0058 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r13.<init>(r6)     // Catch:{ all -> 0x0058 }
            byte[] r6 = r11.array()     // Catch:{ all -> 0x0058 }
            java.lang.String r6 = java.util.Arrays.toString(r6)     // Catch:{ all -> 0x0058 }
            r13.append(r6)     // Catch:{ all -> 0x0058 }
            r13.append(r2)     // Catch:{ all -> 0x0058 }
            r13.append(r14)     // Catch:{ all -> 0x0058 }
            java.lang.String r6 = r13.toString()     // Catch:{ all -> 0x0058 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r6)     // Catch:{ all -> 0x0058 }
            java.io.InputStream r6 = r9.getInputStream()     // Catch:{ all -> 0x0058 }
            byte[] r11 = new byte[r10]     // Catch:{ all -> 0x0058 }
            r13 = 0
            r6.read(r11, r13, r10)     // Catch:{ all -> 0x0058 }
            java.nio.ByteBuffer r13 = java.nio.ByteBuffer.wrap(r11)     // Catch:{ all -> 0x0058 }
            r13.order(r12)     // Catch:{ all -> 0x0058 }
            r12 = 4
            int r12 = r13.getInt(r12)     // Catch:{ all -> 0x0058 }
            r13 = 1
            byte r14 = r11[r13]     // Catch:{ all -> 0x0058 }
            r15 = 3
            if (r14 != r15) goto L_0x00ae
            r15 = r13
            r13 = 2
            goto L_0x00b0
        L_0x00ae:
            r13 = 2
            r15 = 0
        L_0x00b0:
            if (r14 != r13) goto L_0x00b4
            r13 = 1
            goto L_0x00b5
        L_0x00b4:
            r13 = 0
        L_0x00b5:
            java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0058 }
            r14.<init>(r5)     // Catch:{ all -> 0x0058 }
            java.lang.String r5 = java.util.Arrays.toString(r11)     // Catch:{ all -> 0x0058 }
            r14.append(r5)     // Catch:{ all -> 0x0058 }
            r14.append(r2)     // Catch:{ all -> 0x0058 }
            r14.append(r12)     // Catch:{ all -> 0x0058 }
            java.lang.String r2 = " isGzip : "
            r14.append(r2)     // Catch:{ all -> 0x0058 }
            r14.append(r15)     // Catch:{ all -> 0x0058 }
            java.lang.String r2 = r14.toString()     // Catch:{ all -> 0x0058 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2)     // Catch:{ all -> 0x0058 }
            byte[] r2 = new byte[r12]     // Catch:{ all -> 0x0058 }
            java.io.DataInputStream r5 = new java.io.DataInputStream     // Catch:{ all -> 0x0058 }
            java.io.InputStream r11 = r9.getInputStream()     // Catch:{ all -> 0x0058 }
            r5.<init>(r11)     // Catch:{ all -> 0x0058 }
            r5.readFully(r2)     // Catch:{ all -> 0x0058 }
            if (r15 != 0) goto L_0x00f9
            r5 = 2
            if (r12 <= r5) goto L_0x00f9
            r5 = 0
            byte r11 = r2[r5]     // Catch:{ all -> 0x0058 }
            int r5 = r11 << 8
            r10 = 1
            byte r11 = r2[r10]     // Catch:{ all -> 0x0058 }
            r10 = r11 & 255(0xff, float:3.57E-43)
            r5 = r5 | r10
            r10 = 8075(0x1f8b, float:1.1315E-41)
            if (r5 != r10) goto L_0x00f9
            r15 = 1
        L_0x00f9:
            r5 = 200(0xc8, float:2.8E-43)
            if (r13 == 0) goto L_0x0116
            if (r12 != 0) goto L_0x0116
            r7.f = r5     // Catch:{ all -> 0x0058 }
            r7.g = r0     // Catch:{ all -> 0x0058 }
            r0 = 0
            r7.e = r0     // Catch:{ all -> 0x0058 }
            r9.close()     // Catch:{ Exception -> 0x010d }
            r8.close()     // Catch:{ Exception -> 0x010d }
            goto L_0x0115
        L_0x010d:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
        L_0x0115:
            return r7
        L_0x0116:
            r10 = 1
            if (r12 >= r10) goto L_0x0130
            r7.f = r5     // Catch:{ all -> 0x0058 }
            r7.g = r0     // Catch:{ all -> 0x0058 }
            r0 = 0
            r7.e = r0     // Catch:{ all -> 0x0058 }
            r9.close()     // Catch:{ Exception -> 0x0127 }
            r8.close()     // Catch:{ Exception -> 0x0127 }
            goto L_0x012f
        L_0x0127:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
        L_0x012f:
            return r7
        L_0x0130:
            if (r15 == 0) goto L_0x0139
            java.lang.String r2 = r1.a((byte[]) r2)     // Catch:{ all -> 0x0137 }
            goto L_0x013f
        L_0x0137:
            r0 = move-exception
            goto L_0x0184
        L_0x0139:
            java.lang.String r10 = new java.lang.String     // Catch:{ all -> 0x0137 }
            r10.<init>(r2)     // Catch:{ all -> 0x0137 }
            r2 = r10
        L_0x013f:
            boolean r10 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x0137 }
            if (r10 != 0) goto L_0x0191
            r7.f = r5     // Catch:{ all -> 0x0137 }
            r7.g = r0     // Catch:{ all -> 0x0137 }
            r0 = 0
            r7.e = r0     // Catch:{ all -> 0x0137 }
            org.json.JSONObject r0 = new org.json.JSONObject     // Catch:{ all -> 0x016c }
            r0.<init>(r2)     // Catch:{ all -> 0x016c }
            java.lang.String r2 = "data"
            org.json.JSONObject r0 = r0.optJSONObject(r2)     // Catch:{ all -> 0x016c }
            if (r0 == 0) goto L_0x0174
            java.lang.String r2 = "location"
            java.lang.String r0 = r0.optString(r2)     // Catch:{ all -> 0x016c }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x016c }
            if (r2 != 0) goto L_0x0174
            r2 = 302(0x12e, float:4.23E-43)
            r7.f = r2     // Catch:{ all -> 0x016c }
            r7.a = r0     // Catch:{ all -> 0x016c }
            goto L_0x0174
        L_0x016c:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0137 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)     // Catch:{ all -> 0x0137 }
        L_0x0174:
            r9.close()     // Catch:{ Exception -> 0x017b }
            r8.close()     // Catch:{ Exception -> 0x017b }
            goto L_0x0183
        L_0x017b:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
        L_0x0183:
            return r7
        L_0x0184:
            java.lang.String r2 = r0.getMessage()     // Catch:{ all -> 0x0058 }
            com.mbridge.msdk.foundation.tools.o0.b(r3, r2)     // Catch:{ all -> 0x0058 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0058 }
            r7.h = r0     // Catch:{ all -> 0x0058 }
        L_0x0191:
            r6.close()     // Catch:{ all -> 0x0058 }
            r9.close()     // Catch:{ Exception -> 0x019b }
            r8.close()     // Catch:{ Exception -> 0x019b }
            goto L_0x01d5
        L_0x019b:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
            goto L_0x01d5
        L_0x01a4:
            r2 = r8
            r8 = r9
            goto L_0x01a9
        L_0x01a7:
            r0 = move-exception
            r2 = r8
        L_0x01a9:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x01d6 }
            r5.<init>(r4)     // Catch:{ all -> 0x01d6 }
            java.lang.String r4 = r0.getMessage()     // Catch:{ all -> 0x01d6 }
            r5.append(r4)     // Catch:{ all -> 0x01d6 }
            java.lang.String r4 = r5.toString()     // Catch:{ all -> 0x01d6 }
            com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r3, (java.lang.String) r4)     // Catch:{ all -> 0x01d6 }
            java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x01d6 }
            r7.h = r0     // Catch:{ all -> 0x01d6 }
            if (r8 == 0) goto L_0x01d5
            r8.close()     // Catch:{ Exception -> 0x01cd }
            if (r2 == 0) goto L_0x01d5
            r2.close()     // Catch:{ Exception -> 0x01cd }
            goto L_0x01d5
        L_0x01cd:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
        L_0x01d5:
            return r7
        L_0x01d6:
            r0 = move-exception
            r4 = r0
            if (r8 == 0) goto L_0x01eb
            r8.close()     // Catch:{ Exception -> 0x01e3 }
            if (r2 == 0) goto L_0x01eb
            r2.close()     // Catch:{ Exception -> 0x01e3 }
            goto L_0x01eb
        L_0x01e3:
            r0 = move-exception
            java.lang.String r0 = r0.getMessage()
            com.mbridge.msdk.foundation.tools.o0.b(r3, r0)
        L_0x01eb:
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.click.n.a(java.lang.String, java.lang.String):com.mbridge.msdk.click.entity.a");
    }

    public byte[] a(String str) throws IOException {
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(str.getBytes());
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    public String a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        ByteArrayInputStream byteArrayInputStream = new ByteArrayInputStream(bArr);
        GZIPInputStream gZIPInputStream = new GZIPInputStream(byteArrayInputStream);
        byte[] bArr2 = new byte[1024];
        while (true) {
            int read = gZIPInputStream.read(bArr2, 0, 1024);
            if (read > 0) {
                byteArrayOutputStream.write(bArr2, 0, read);
            } else {
                gZIPInputStream.close();
                byteArrayInputStream.close();
                byteArrayOutputStream.flush();
                byteArrayOutputStream.close();
                return byteArrayOutputStream.toString();
            }
        }
    }
}
