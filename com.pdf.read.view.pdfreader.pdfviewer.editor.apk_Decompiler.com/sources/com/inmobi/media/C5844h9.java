package com.inmobi.media;

import java.io.BufferedOutputStream;
import java.io.Closeable;
import java.io.InputStream;
import java.io.OutputStream;
import java.net.HttpURLConnection;
import java.net.URL;
import java.net.URLConnection;
import java.util.HashMap;
import java.util.Map;
import java.util.zip.GZIPOutputStream;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.eyd3OXAZgV;
import org.json.JSONException;
import org.json.JSONObject;

/* renamed from: com.inmobi.media.h9  reason: case insensitive filesystem */
public abstract class C5844h9 {
    public static final /* synthetic */ int a = 0;

    /* JADX WARNING: type inference failed for: r4v1, types: [oOOO0O0O.oO0oOOoO.SJowARcXwM, oOOO0O0O.oO0oOOoO.R7N8DF4OVS] */
    /* JADX WARNING: type inference failed for: r3v7, types: [com.inmobi.media.c4] */
    /* JADX WARNING: Code restructure failed: missing block: B:78:0x017a, code lost:
        if (oOOO0O0O.oO0oO0.OooOO0.o00000(r1, r3) != false) goto L_0x017c;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:44:0x00f6 A[SYNTHETIC, Splitter:B:44:0x00f6] */
    /* JADX WARNING: Removed duplicated region for block: B:56:0x0122 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0123  */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:34:0x008e=Splitter:B:34:0x008e, B:40:0x00de=Splitter:B:40:0x00de} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.inmobi.media.C5981qb a(com.inmobi.media.C5921mb r9, kotlin.jvm.functions.Function2 r10) {
        /*
            java.lang.String r0 = "request"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r0)
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "REQUEST START, Attempt:"
            r0.<init>(r1)
            int r1 = r9.m
            r2 = 1
            int r1 = r1 + r2
            r0.append(r1)
            java.lang.String r1 = ", Time:"
            r0.append(r1)
            long r3 = java.lang.System.currentTimeMillis()
            r0.append(r3)
            java.lang.String r0 = r0.toString()
            java.lang.String r1 = "msg"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r9.toString()
            r0 = 0
            com.inmobi.media.c4 r1 = com.inmobi.media.C5964p9.a((boolean) r0)
            r3 = 0
            if (r1 == 0) goto L_0x0043
            com.inmobi.media.qb r0 = new com.inmobi.media.qb
            r0.<init>()
            com.inmobi.media.i9 r4 = new com.inmobi.media.i9
            java.lang.String r5 = "Network not reachable currently. Please try again."
            r4.<init>(r1, r5)
            r0.a = r4
            goto L_0x010a
        L_0x0043:
            java.util.HashMap r1 = r9.d     // Catch:{ SocketTimeoutException -> 0x008b, IOException -> 0x0088, OutOfMemoryError -> 0x0085, Exception -> 0x0082, Error -> 0x007f, all -> 0x007c }
            java.lang.String r4 = r9.a     // Catch:{ SocketTimeoutException -> 0x008b, IOException -> 0x0088, OutOfMemoryError -> 0x0085, Exception -> 0x0082, Error -> 0x007f, all -> 0x007c }
            java.lang.String r1 = com.inmobi.media.C5874j9.a(r4, r1)     // Catch:{ SocketTimeoutException -> 0x008b, IOException -> 0x0088, OutOfMemoryError -> 0x0085, Exception -> 0x0082, Error -> 0x007f, all -> 0x007c }
            java.net.HttpURLConnection r1 = a((com.inmobi.media.C5921mb) r9, (java.lang.String) r1)     // Catch:{ SocketTimeoutException -> 0x008b, IOException -> 0x0088, OutOfMemoryError -> 0x0085, Exception -> 0x0082, Error -> 0x007f, all -> 0x007c }
            boolean r4 = r9.g     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            r1.setInstanceFollowRedirects(r4)     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            com.inmobi.media.jb r4 = r9.f4535b     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            com.inmobi.media.jb r5 = com.inmobi.media.C5876jb.POST     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            if (r4 != r5) goto L_0x0073
            java.lang.String r4 = r9.e     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            boolean r5 = com.inmobi.media.C5874j9.a((com.inmobi.media.C5921mb) r9)     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            a(r4, r1, r5)     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            goto L_0x0073
        L_0x0064:
            r9 = move-exception
            r3 = r1
            goto L_0x01ae
        L_0x0068:
            r4 = move-exception
            goto L_0x008e
        L_0x006a:
            r4 = move-exception
            goto L_0x00a1
        L_0x006c:
            r4 = move-exception
            goto L_0x00b4
        L_0x006e:
            r0 = move-exception
            goto L_0x00c7
        L_0x0070:
            r4 = move-exception
            goto L_0x00de
        L_0x0073:
            com.inmobi.media.qb r4 = a((com.inmobi.media.C5921mb) r9, (java.net.HttpURLConnection) r1)     // Catch:{ SocketTimeoutException -> 0x0070, IOException -> 0x006e, OutOfMemoryError -> 0x006c, Exception -> 0x006a, Error -> 0x0068 }
            com.inmobi.media.C5964p9.a((java.net.HttpURLConnection) r1)
            goto L_0x00f4
        L_0x007c:
            r9 = move-exception
            goto L_0x01ae
        L_0x007f:
            r4 = move-exception
            r1 = r3
            goto L_0x008e
        L_0x0082:
            r4 = move-exception
            r1 = r3
            goto L_0x00a1
        L_0x0085:
            r4 = move-exception
            r1 = r3
            goto L_0x00b4
        L_0x0088:
            r0 = move-exception
            r1 = r3
            goto L_0x00c7
        L_0x008b:
            r4 = move-exception
            r1 = r3
            goto L_0x00de
        L_0x008e:
            com.inmobi.media.qb r5 = new com.inmobi.media.qb     // Catch:{ all -> 0x0064 }
            r5.<init>()     // Catch:{ all -> 0x0064 }
            com.inmobi.media.i9 r6 = new com.inmobi.media.i9     // Catch:{ all -> 0x0064 }
            com.inmobi.media.c4 r7 = com.inmobi.media.C5764c4.e     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch:{ all -> 0x0064 }
            r6.<init>(r7, r4)     // Catch:{ all -> 0x0064 }
            r5.a = r6     // Catch:{ all -> 0x0064 }
            goto L_0x00f0
        L_0x00a1:
            com.inmobi.media.qb r5 = new com.inmobi.media.qb     // Catch:{ all -> 0x0064 }
            r5.<init>()     // Catch:{ all -> 0x0064 }
            com.inmobi.media.i9 r6 = new com.inmobi.media.i9     // Catch:{ all -> 0x0064 }
            com.inmobi.media.c4 r7 = com.inmobi.media.C5764c4.e     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch:{ all -> 0x0064 }
            r6.<init>(r7, r4)     // Catch:{ all -> 0x0064 }
            r5.a = r6     // Catch:{ all -> 0x0064 }
            goto L_0x00f0
        L_0x00b4:
            com.inmobi.media.qb r5 = new com.inmobi.media.qb     // Catch:{ all -> 0x0064 }
            r5.<init>()     // Catch:{ all -> 0x0064 }
            com.inmobi.media.i9 r6 = new com.inmobi.media.i9     // Catch:{ all -> 0x0064 }
            com.inmobi.media.c4 r7 = com.inmobi.media.C5764c4.g     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch:{ all -> 0x0064 }
            r6.<init>(r7, r4)     // Catch:{ all -> 0x0064 }
            r5.a = r6     // Catch:{ all -> 0x0064 }
            goto L_0x00f0
        L_0x00c7:
            com.inmobi.media.qb r4 = new com.inmobi.media.qb     // Catch:{ all -> 0x0064 }
            r4.<init>()     // Catch:{ all -> 0x0064 }
            com.inmobi.media.i9 r5 = new com.inmobi.media.i9     // Catch:{ all -> 0x0064 }
            com.inmobi.media.c4 r6 = com.inmobi.media.C5764c4.f     // Catch:{ all -> 0x0064 }
            java.lang.String r0 = r0.getLocalizedMessage()     // Catch:{ all -> 0x0064 }
            r5.<init>(r6, r0)     // Catch:{ all -> 0x0064 }
            r4.a = r5     // Catch:{ all -> 0x0064 }
            com.inmobi.media.C5964p9.a((java.net.HttpURLConnection) r1)
            r0 = r2
            goto L_0x00f4
        L_0x00de:
            com.inmobi.media.qb r5 = new com.inmobi.media.qb     // Catch:{ all -> 0x0064 }
            r5.<init>()     // Catch:{ all -> 0x0064 }
            com.inmobi.media.i9 r6 = new com.inmobi.media.i9     // Catch:{ all -> 0x0064 }
            com.inmobi.media.c4 r7 = com.inmobi.media.C5764c4.z     // Catch:{ all -> 0x0064 }
            java.lang.String r4 = r4.getLocalizedMessage()     // Catch:{ all -> 0x0064 }
            r6.<init>(r7, r4)     // Catch:{ all -> 0x0064 }
            r5.a = r6     // Catch:{ all -> 0x0064 }
        L_0x00f0:
            com.inmobi.media.C5964p9.a((java.net.HttpURLConnection) r1)
            r4 = r5
        L_0x00f4:
            if (r0 == 0) goto L_0x0109
            boolean r0 = com.inmobi.media.C5964p9.a     // Catch:{ Exception -> 0x0109 }
            if (r0 == 0) goto L_0x0109
            com.inmobi.media.c4 r0 = com.inmobi.media.C5964p9.a((boolean) r2)     // Catch:{ Exception -> 0x0109 }
            if (r0 == 0) goto L_0x0109
            com.inmobi.media.i9 r1 = new com.inmobi.media.i9     // Catch:{ Exception -> 0x0109 }
            java.lang.String r5 = "Network request failed because of internet. Please try again"
            r1.<init>(r0, r5)     // Catch:{ Exception -> 0x0109 }
            r4.a = r1     // Catch:{ Exception -> 0x0109 }
        L_0x0109:
            r0 = r4
        L_0x010a:
            java.lang.String r1 = "response"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r1)
            r9.toString()
            r0.toString()
            java.lang.Integer r1 = r0.d
            if (r1 != 0) goto L_0x011a
            goto L_0x0123
        L_0x011a:
            int r1 = r1.intValue()
            r4 = 200(0xc8, float:2.8E-43)
            if (r1 != r4) goto L_0x0123
            return r0
        L_0x0123:
            java.lang.Integer r1 = r0.d
            if (r1 != 0) goto L_0x0128
            goto L_0x0131
        L_0x0128:
            int r4 = r1.intValue()
            r5 = 401(0x191, float:5.62E-43)
            if (r4 != r5) goto L_0x0131
            goto L_0x017c
        L_0x0131:
            if (r1 != 0) goto L_0x0134
            goto L_0x013d
        L_0x0134:
            int r4 = r1.intValue()
            r5 = 403(0x193, float:5.65E-43)
            if (r4 != r5) goto L_0x013d
            goto L_0x017c
        L_0x013d:
            oOOO0O0O.oO0oOOoO.SJowARcXwM r4 = new oOOO0O0O.oO0oOOoO.SJowARcXwM
            r5 = 500(0x1f4, float:7.0E-43)
            r6 = 599(0x257, float:8.4E-43)
            r4.<init>(r5, r6, r2)
            if (r1 == 0) goto L_0x0153
            int r1 = r1.intValue()
            boolean r1 = r4.SJowARcXwM(r1)
            if (r1 == 0) goto L_0x0153
            goto L_0x017c
        L_0x0153:
            com.inmobi.media.i9 r1 = r0.a
            if (r1 == 0) goto L_0x015a
            com.inmobi.media.c4 r1 = r1.a
            goto L_0x015b
        L_0x015a:
            r1 = r3
        L_0x015b:
            com.inmobi.media.c4 r4 = com.inmobi.media.C5764c4.z
            if (r1 != r4) goto L_0x0160
            goto L_0x017c
        L_0x0160:
            com.inmobi.media.c4 r1 = com.inmobi.media.C5764c4.f
            com.inmobi.media.c4 r4 = com.inmobi.media.C5764c4.x
            com.inmobi.media.c4 r5 = com.inmobi.media.C5764c4.y
            com.inmobi.media.c4 r6 = com.inmobi.media.C5764c4.v
            com.inmobi.media.c4[] r1 = new com.inmobi.media.C5764c4[]{r1, r4, r5, r6}
            java.util.List r1 = oOOO0O0O.oO0oO0.OooOO0O.o00Ooo(r1)
            com.inmobi.media.i9 r4 = r0.a
            if (r4 == 0) goto L_0x0176
            com.inmobi.media.c4 r3 = r4.a
        L_0x0176:
            boolean r1 = oOOO0O0O.oO0oO0.OooOO0.o00000(r1, r3)
            if (r1 == 0) goto L_0x01ad
        L_0x017c:
            int r1 = r9.m
            com.inmobi.media.lb r3 = r9.h
            if (r3 != 0) goto L_0x0183
            goto L_0x0187
        L_0x0183:
            int r4 = r3.a
            if (r1 < r4) goto L_0x0188
        L_0x0187:
            return r0
        L_0x0188:
            if (r10 == 0) goto L_0x019d
            int r3 = r3.f4528b
            double r3 = (double) r3
            r5 = 4607182418800017408(0x3ff0000000000000, double:1.0)
            double r7 = (double) r1
            double r5 = java.lang.Math.pow(r5, r7)
            double r5 = r5 * r3
            long r3 = (long) r5
            java.lang.Long r1 = java.lang.Long.valueOf(r3)
            r10.invoke(r9, r1)
        L_0x019d:
            int r10 = r9.m
            int r10 = r10 + r2
            r9.m = r10
            com.inmobi.media.i9 r9 = new com.inmobi.media.i9
            com.inmobi.media.c4 r10 = com.inmobi.media.C5764c4.m
            java.lang.String r1 = "Retry Attempted"
            r9.<init>(r10, r1)
            r0.a = r9
        L_0x01ad:
            return r0
        L_0x01ae:
            com.inmobi.media.C5964p9.a((java.net.HttpURLConnection) r3)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5844h9.a(com.inmobi.media.mb, kotlin.jvm.functions.Function2):com.inmobi.media.qb");
    }

    public static HttpURLConnection a(C5921mb mbVar, String str) {
        URLConnection openConnection = new URL(str).openConnection();
        C8255OooO0o0.OooOO0O(openConnection, "null cannot be cast to non-null type java.net.HttpURLConnection");
        HttpURLConnection httpURLConnection = (HttpURLConnection) openConnection;
        httpURLConnection.setConnectTimeout(mbVar.i);
        httpURLConnection.setReadTimeout(mbVar.j);
        httpURLConnection.setUseCaches(false);
        HashMap hashMap = mbVar.c;
        if (hashMap != null) {
            for (Map.Entry entry : hashMap.entrySet()) {
                httpURLConnection.setRequestProperty((String) entry.getKey(), (String) entry.getValue());
            }
        }
        httpURLConnection.setRequestMethod(mbVar.f4535b.name());
        if (C5876jb.GET != mbVar.f4535b) {
            httpURLConnection.setDoOutput(true);
            httpURLConnection.setDoInput(true);
        }
        return httpURLConnection;
    }

    public static void a(String str, HttpURLConnection httpURLConnection, boolean z) {
        OutputStream bufferedOutputStream;
        if (z) {
            try {
                bufferedOutputStream = new GZIPOutputStream(httpURLConnection.getOutputStream(), 4096);
            } catch (Throwable th) {
                C5964p9.a((Closeable) null);
                throw th;
            }
        } else {
            bufferedOutputStream = new BufferedOutputStream(httpURLConnection.getOutputStream());
        }
        OutputStream outputStream = bufferedOutputStream;
        byte[] bytes = str.getBytes(eyd3OXAZgV.HISPj7KHQ7);
        C8255OooO0o0.OooOO0o(bytes, "this as java.lang.String).getBytes(charset)");
        outputStream.write(bytes);
        outputStream.flush();
        C5964p9.a((Closeable) outputStream);
    }

    public static C5981qb a(C5921mb mbVar, HttpURLConnection httpURLConnection) {
        C5764c4 c4Var;
        String str;
        C5981qb qbVar = new C5981qb();
        int responseCode = httpURLConnection.getResponseCode();
        qbVar.d = Integer.valueOf(responseCode);
        qbVar.f4559b = httpURLConnection.getHeaderFields();
        qbVar.e = httpURLConnection.getContentLength();
        if (mbVar.k) {
            return qbVar;
        }
        if (responseCode == 200) {
            InputStream inputStream = httpURLConnection.getInputStream();
            C8255OooO0o0.OooOO0o(inputStream, "getInputStream(...)");
            a(qbVar, inputStream);
        } else {
            C5764c4.f4471b.getClass();
            if (400 <= responseCode && 500 > responseCode) {
                c4Var = C5764c4.i;
            } else if (200 >= responseCode || 300 <= responseCode) {
                c4Var = (C5764c4) C5764c4.c.get(responseCode);
                if (c4Var == null) {
                    c4Var = C5764c4.e;
                }
            } else {
                c4Var = C5764c4.k;
            }
            if (c4Var == C5764c4.i) {
                InputStream errorStream = httpURLConnection.getErrorStream();
                C8255OooO0o0.OooOO0o(errorStream, "getErrorStream(...)");
                a(qbVar, errorStream);
                try {
                    JSONObject jSONObject = new JSONObject(C5874j9.a(qbVar.c));
                    if (jSONObject.has("errorMessage")) {
                        str = jSONObject.getString("errorMessage");
                        qbVar.a = new C5859i9(c4Var, str);
                    }
                } catch (JSONException unused) {
                }
                str = null;
                qbVar.a = new C5859i9(c4Var, str);
            } else {
                qbVar.a = new C5859i9(c4Var, C2371HISPj7KHQ7.cWbN6pumKk(responseCode, "HTTP:"));
            }
        }
        return qbVar;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r5v10, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.inmobi.media.C5981qb r4, java.io.InputStream r5) {
        /*
            byte[] r0 = com.inmobi.media.C5964p9.a((java.io.InputStream) r5)
            com.inmobi.media.C5964p9.a((java.io.Closeable) r5)
            if (r0 == 0) goto L_0x004e
            int r5 = r0.length
            r1 = 0
            r2 = 1
            if (r5 != 0) goto L_0x0010
            r5 = r2
            goto L_0x0011
        L_0x0010:
            r5 = r1
        L_0x0011:
            r5 = r5 ^ r2
            if (r5 != r2) goto L_0x004e
            java.lang.String r5 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r5)
            java.util.Map r5 = r4.f4559b
            r2 = 0
            if (r5 == 0) goto L_0x0027
            java.lang.String r3 = "Content-Encoding"
            java.lang.Object r5 = r5.get(r3)
            java.util.List r5 = (java.util.List) r5
            goto L_0x0028
        L_0x0027:
            r5 = r2
        L_0x0028:
            if (r5 == 0) goto L_0x0031
            java.lang.Object r5 = r5.get(r1)
            r2 = r5
            java.lang.String r2 = (java.lang.String) r2
        L_0x0031:
            java.lang.String r5 = "gzip"
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r2, r5)
            if (r5 == 0) goto L_0x004a
            byte[] r0 = com.inmobi.media.C5964p9.a((byte[]) r0)
            if (r0 != 0) goto L_0x004a
            com.inmobi.media.i9 r5 = new com.inmobi.media.i9
            com.inmobi.media.c4 r1 = com.inmobi.media.C5764c4.h
            java.lang.String r2 = "Failed to uncompress gzip response"
            r5.<init>(r1, r2)
            r4.a = r5
        L_0x004a:
            if (r0 == 0) goto L_0x004e
            r4.c = r0
        L_0x004e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.C5844h9.a(com.inmobi.media.qb, java.io.InputStream):void");
    }
}
