package com.ironsource;

import android.net.Uri;
import android.util.Pair;
import java.io.DataOutputStream;
import java.io.IOException;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.net.URL;
import java.util.ArrayList;
import java.util.List;

public class zg {
    private static final String a = "POST";

    /* renamed from: b  reason: collision with root package name */
    private static final String f5380b = "GET";
    private static final String c = "ISHttpService";

    public static class a {
        private static final int h = 15000;
        private static final int i = 15000;
        private static final String j = "UTF-8";
        final String a;

        /* renamed from: b  reason: collision with root package name */
        final String f5381b;
        final String c;
        final int d;
        final int e;
        final String f;
        ArrayList<Pair<String, String>> g;

        /* renamed from: com.ironsource.zg$a$a  reason: collision with other inner class name */
        public static class C0153a {
            List<Pair<String, String>> a = new ArrayList();

            /* renamed from: b  reason: collision with root package name */
            String f5382b;
            String c = "POST";
            String d;
            int e = 15000;
            int f = 15000;
            String g = "UTF-8";

            public C0153a a(int i) {
                this.e = i;
                return this;
            }

            public C0153a b(int i) {
                this.f = i;
                return this;
            }

            public C0153a c(String str) {
                this.f5382b = str;
                return this;
            }

            public C0153a d(String str) {
                this.c = str;
                return this;
            }

            public C0153a a(Pair<String, String> pair) {
                this.a.add(pair);
                return this;
            }

            public C0153a b(String str) {
                this.g = str;
                return this;
            }

            public C0153a a(String str) {
                this.d = str;
                return this;
            }

            public C0153a a(List<Pair<String, String>> list) {
                this.a.addAll(list);
                return this;
            }

            public a a() {
                return new a(this);
            }
        }

        public a(C0153a aVar) {
            this.a = aVar.f5382b;
            this.f5381b = aVar.c;
            this.c = aVar.d;
            this.g = new ArrayList<>(aVar.a);
            this.d = aVar.e;
            this.e = aVar.f;
            this.f = aVar.g;
        }

        public boolean a() {
            return "POST".equals(this.f5381b);
        }
    }

    public static ir a(String str, String str2, List<Pair<String, String>> list) throws Exception {
        Uri build = Uri.parse(str).buildUpon().encodedQuery(str2).build();
        a.C0153a aVar = new a.C0153a();
        aVar.c(build.toString()).a(str2).d("GET").a(list);
        return b(aVar.a());
    }

    /* JADX WARNING: type inference failed for: r3v1 */
    /* JADX WARNING: type inference failed for: r3v2, types: [java.io.InputStream] */
    /* JADX WARNING: type inference failed for: r3v4 */
    /* JADX WARNING: type inference failed for: r3v5 */
    /* JADX WARNING: type inference failed for: r3v6, types: [java.net.HttpURLConnection, java.net.URLConnection] */
    /* JADX WARNING: type inference failed for: r3v9 */
    /* JADX WARNING: type inference failed for: r3v11 */
    /* JADX WARNING: type inference failed for: r3v12 */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x0043, code lost:
        if (r3 != null) goto L_0x0097;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0055 A[Catch:{ InterruptedIOException -> 0x00a4, SSLException -> 0x00a1, IOException -> 0x004a, all -> 0x0046, all -> 0x0066 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006d A[Catch:{ InterruptedIOException -> 0x00a4, SSLException -> 0x00a1, IOException -> 0x004a, all -> 0x0046, all -> 0x0066 }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x00c6  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00cb  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.ironsource.ir b(com.ironsource.zg.a r9) throws java.lang.Exception {
        /*
            java.lang.String r0 = "ISHttpService"
            java.lang.String r1 = "Failed post to "
            java.lang.String r2 = r9.a
            java.lang.String r3 = r9.c
            boolean r2 = a((java.lang.String) r2, (java.lang.String) r3)
            if (r2 == 0) goto L_0x00cf
            com.ironsource.ir r2 = new com.ironsource.ir
            r2.<init>()
            r3 = 0
            java.net.HttpURLConnection r4 = a(r9)     // Catch:{ InterruptedIOException -> 0x00a4, SSLException -> 0x00a1, IOException -> 0x004a, all -> 0x0046 }
            java.util.ArrayList<android.util.Pair<java.lang.String, java.lang.String>> r5 = r9.g     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            a((java.net.HttpURLConnection) r4, (java.util.List<android.util.Pair<java.lang.String, java.lang.String>>) r5)     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            a((java.net.HttpURLConnection) r4, (com.ironsource.zg.a) r9)     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            java.io.InputStream r3 = r4.getInputStream()     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            int r5 = r4.getResponseCode()     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            r2.a = r5     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            if (r3 == 0) goto L_0x0043
            byte[] r5 = com.ironsource.rw.a(r3)     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            r2.f4845b = r5     // Catch:{ InterruptedIOException -> 0x0041, SSLException -> 0x003b, IOException -> 0x0036, all -> 0x0033 }
            goto L_0x0043
        L_0x0033:
            r9 = move-exception
            goto L_0x00c4
        L_0x0036:
            r5 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x004c
        L_0x003b:
            r2 = move-exception
        L_0x003c:
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x00a6
        L_0x0041:
            r2 = move-exception
            goto L_0x003c
        L_0x0043:
            if (r3 == 0) goto L_0x009c
            goto L_0x0097
        L_0x0046:
            r9 = move-exception
            r4 = r3
            goto L_0x00c4
        L_0x004a:
            r5 = move-exception
            r4 = r3
        L_0x004c:
            com.ironsource.q9 r6 = com.ironsource.q9.d()     // Catch:{ all -> 0x0066 }
            r6.a((java.lang.Throwable) r5)     // Catch:{ all -> 0x0066 }
            if (r3 == 0) goto L_0x006b
            java.util.Map r6 = r3.getHeaderFields()     // Catch:{ all -> 0x0066 }
            boolean r6 = r6.isEmpty()     // Catch:{ all -> 0x0066 }
            if (r6 != 0) goto L_0x0060
            goto L_0x006b
        L_0x0060:
            com.ironsource.ip r9 = new com.ironsource.ip     // Catch:{ all -> 0x0066 }
            r9.<init>(r5)     // Catch:{ all -> 0x0066 }
            throw r9     // Catch:{ all -> 0x0066 }
        L_0x0066:
            r9 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x00c4
        L_0x006b:
            if (r3 == 0) goto L_0x00a0
            int r6 = r3.getResponseCode()     // Catch:{ all -> 0x0066 }
            r2.a = r6     // Catch:{ all -> 0x0066 }
            r7 = 400(0x190, float:5.6E-43)
            if (r6 < r7) goto L_0x00a0
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0066 }
            r5.<init>(r1)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = r9.a     // Catch:{ all -> 0x0066 }
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = " StatusCode: "
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            int r9 = r2.a     // Catch:{ all -> 0x0066 }
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = r5.toString()     // Catch:{ all -> 0x0066 }
            android.util.Log.d(r0, r9)     // Catch:{ all -> 0x0066 }
            if (r4 == 0) goto L_0x009b
            r8 = r4
            r4 = r3
            r3 = r8
        L_0x0097:
            r3.close()
            goto L_0x009c
        L_0x009b:
            r4 = r3
        L_0x009c:
            r4.disconnect()
            return r2
        L_0x00a0:
            throw r5     // Catch:{ all -> 0x0066 }
        L_0x00a1:
            r2 = move-exception
        L_0x00a2:
            r4 = r3
            goto L_0x00a6
        L_0x00a4:
            r2 = move-exception
            goto L_0x00a2
        L_0x00a6:
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x0066 }
            r5.<init>(r1)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = r9.a     // Catch:{ all -> 0x0066 }
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = " exception: "
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = r2.getMessage()     // Catch:{ all -> 0x0066 }
            r5.append(r9)     // Catch:{ all -> 0x0066 }
            java.lang.String r9 = r5.toString()     // Catch:{ all -> 0x0066 }
            android.util.Log.d(r0, r9)     // Catch:{ all -> 0x0066 }
            throw r2     // Catch:{ all -> 0x0066 }
        L_0x00c4:
            if (r3 == 0) goto L_0x00c9
            r3.close()
        L_0x00c9:
            if (r4 == 0) goto L_0x00ce
            r4.disconnect()
        L_0x00ce:
            throw r9
        L_0x00cf:
            java.security.InvalidParameterException r9 = new java.security.InvalidParameterException
            java.lang.String r0 = "not valid params"
            r9.<init>(r0)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.zg.b(com.ironsource.zg$a):com.ironsource.ir");
    }

    private static HttpURLConnection a(a aVar) throws IOException {
        HttpURLConnection httpURLConnection = (HttpURLConnection) new URL(aVar.a).openConnection();
        httpURLConnection.setConnectTimeout(aVar.d);
        httpURLConnection.setReadTimeout(aVar.e);
        httpURLConnection.setRequestMethod(aVar.f5381b);
        return httpURLConnection;
    }

    public static ir b(String str, String str2, List<Pair<String, String>> list) throws Exception {
        a.C0153a aVar = new a.C0153a();
        aVar.c(str).a(str2).d("POST").a(list);
        return b(aVar.a());
    }

    private static void a(HttpURLConnection httpURLConnection, a aVar) throws Exception {
        if (aVar.a()) {
            byte[] bytes = aVar.c.getBytes(aVar.f);
            httpURLConnection.setRequestProperty("Content-Length", Integer.toString(bytes.length));
            a(httpURLConnection, bytes);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, List<Pair<String, String>> list) throws ProtocolException {
        for (Pair next : list) {
            httpURLConnection.setRequestProperty((String) next.first, (String) next.second);
        }
    }

    private static void a(HttpURLConnection httpURLConnection, byte[] bArr) throws Exception {
        httpURLConnection.setDoOutput(true);
        DataOutputStream dataOutputStream = new DataOutputStream(httpURLConnection.getOutputStream());
        try {
            dataOutputStream.write(bArr);
            dataOutputStream.flush();
        } finally {
            dataOutputStream.close();
        }
    }

    private static boolean a(String str, String str2) {
        return str != null && !str.isEmpty() && str2 != null && !str2.isEmpty();
    }
}
