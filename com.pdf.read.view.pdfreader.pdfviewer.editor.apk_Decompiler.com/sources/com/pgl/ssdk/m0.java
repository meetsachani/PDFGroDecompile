package com.pgl.ssdk;

import android.content.Context;
import android.text.TextUtils;
import android.util.Pair;
import com.ironsource.dc;
import com.ironsource.ko;
import com.ironsource.ne;
import com.pgl.ssdk.ces.b;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.net.HttpURLConnection;
import java.net.ProtocolException;
import java.util.Locale;
import org.json.JSONObject;

public abstract class m0 {
    public static String a;

    /* renamed from: b  reason: collision with root package name */
    private HttpURLConnection f6836b = null;
    private Context c;
    private int d;
    private int e;
    private byte[] f;
    private int g = -1;
    private byte[] h = null;
    private int i = 10000;
    /* access modifiers changed from: private */
    public int j = 0;
    /* access modifiers changed from: private */
    public int k = 2;
    private boolean l = true;
    private Runnable m = new a();

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            if (!m0.this.c() && m0.this.j < m0.this.k) {
                m0.c(m0.this);
                r0.a(this);
            }
        }
    }

    public m0(Context context) {
        this.c = context;
    }

    public static /* synthetic */ int c(m0 m0Var) {
        int i2 = m0Var.j;
        m0Var.j = i2 + 1;
        return i2;
    }

    public abstract String a();

    public abstract void a(int i2, byte[] bArr);

    public static synchronized void a(String str) {
        synchronized (m0.class) {
            if (!TextUtils.isEmpty(str) && !str.equals(a)) {
                a = str;
            }
        }
    }

    private void b() {
        Object obj;
        if (this.f6836b != null) {
            JSONObject jSONObject = new JSONObject();
            try {
                if (!TextUtils.isEmpty(a)) {
                    jSONObject.put("ipv6", a);
                }
                if (!TextUtils.isEmpty(b.f())) {
                    jSONObject.put(ne.T0, b.f());
                }
                jSONObject.put(TtmlNode.TAG_REGION, n0.a());
                Pair<Integer, String> a2 = q0.a(jSONObject.toString());
                if (a2 != null && (obj = a2.first) != null && a2.second != null) {
                    this.f6836b.addRequestProperty("cypher", String.valueOf(obj));
                    this.f6836b.addRequestProperty("transfer-param", (String) a2.second);
                }
            } catch (Exception unused) {
            }
        }
    }

    /* access modifiers changed from: private */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x00af, code lost:
        if (r0 != null) goto L_0x00b6;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x00b3, code lost:
        if (r0 == null) goto L_0x00b9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        r0.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x00b9, code lost:
        a(r5.g, r5.h);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x00c0, code lost:
        r0 = r5.f6836b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x00c2, code lost:
        if (r0 == null) goto L_0x00c9;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x00c4, code lost:
        r0.disconnect();
        r5.f6836b = null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00c9, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean c() {
        /*
            r5 = this;
            java.lang.String r0 = "https://"
            r1 = 0
            r2 = 0
            android.content.Context r3 = r5.c     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = com.pgl.ssdk.n0.a((android.content.Context) r3)     // Catch:{ all -> 0x00ca }
            boolean r4 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x00ca }
            if (r4 == 0) goto L_0x001f
            android.content.Context r0 = r5.c     // Catch:{ all -> 0x00ca }
            com.pgl.ssdk.n0.b((android.content.Context) r0)     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = r5.f6836b
            if (r0 == 0) goto L_0x001e
            r0.disconnect()
            r5.f6836b = r2
        L_0x001e:
            return r1
        L_0x001f:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x00ca }
            r4.<init>()     // Catch:{ all -> 0x00ca }
            r4.append(r3)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = r5.a()     // Catch:{ all -> 0x00ca }
            r4.append(r3)     // Catch:{ all -> 0x00ca }
            java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x00ca }
            boolean r4 = r3.startsWith(r0)     // Catch:{ all -> 0x00ca }
            if (r4 != 0) goto L_0x0044
            java.lang.String r4 = "http://"
            boolean r4 = r3.startsWith(r4)     // Catch:{ all -> 0x00ca }
            if (r4 != 0) goto L_0x0044
            java.lang.String r3 = r0.concat(r3)     // Catch:{ all -> 0x00ca }
        L_0x0044:
            java.net.URL r0 = new java.net.URL     // Catch:{ all -> 0x00ca }
            r0.<init>(r3)     // Catch:{ all -> 0x00ca }
            boolean r3 = r5.l     // Catch:{ all -> 0x00ca }
            if (r3 == 0) goto L_0x0058
            java.net.Proxy r3 = java.net.Proxy.NO_PROXY     // Catch:{ all -> 0x00ca }
            java.net.URLConnection r0 = r0.openConnection(r3)     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch:{ all -> 0x00ca }
            r5.f6836b = r0     // Catch:{ all -> 0x00ca }
            goto L_0x0060
        L_0x0058:
            java.net.URLConnection r0 = r0.openConnection()     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = (java.net.HttpURLConnection) r0     // Catch:{ all -> 0x00ca }
            r5.f6836b = r0     // Catch:{ all -> 0x00ca }
        L_0x0060:
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00ca }
            int r3 = r5.i     // Catch:{ all -> 0x00ca }
            r0.setConnectTimeout(r3)     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00ca }
            int r3 = r5.i     // Catch:{ all -> 0x00ca }
            r0.setReadTimeout(r3)     // Catch:{ all -> 0x00ca }
            int r0 = r5.d     // Catch:{ all -> 0x00ca }
            r5.a((int) r0)     // Catch:{ all -> 0x00ca }
            int r0 = r5.e     // Catch:{ all -> 0x00ca }
            r5.b((int) r0)     // Catch:{ all -> 0x00ca }
            byte[] r0 = r5.f     // Catch:{ all -> 0x00ca }
            r3 = 1
            if (r0 == 0) goto L_0x0096
            int r0 = r0.length     // Catch:{ all -> 0x00ca }
            if (r0 <= 0) goto L_0x0096
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00ca }
            r0.setDoOutput(r3)     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00ca }
            java.io.OutputStream r0 = r0.getOutputStream()     // Catch:{ all -> 0x00ca }
            byte[] r4 = r5.f     // Catch:{ all -> 0x00ca }
            r0.write(r4)     // Catch:{ all -> 0x00ca }
            r0.flush()     // Catch:{ all -> 0x00ca }
            r0.close()     // Catch:{ all -> 0x00ca }
        L_0x0096:
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00ca }
            r0.connect()     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00b2 }
            int r0 = r0.getResponseCode()     // Catch:{ all -> 0x00b2 }
            r5.g = r0     // Catch:{ all -> 0x00b2 }
            java.net.HttpURLConnection r0 = r5.f6836b     // Catch:{ all -> 0x00b2 }
            java.io.InputStream r0 = r0.getInputStream()     // Catch:{ all -> 0x00b2 }
            byte[] r4 = r5.a((java.io.InputStream) r0)     // Catch:{ all -> 0x00b3 }
            r5.h = r4     // Catch:{ all -> 0x00b3 }
            if (r0 == 0) goto L_0x00b9
            goto L_0x00b6
        L_0x00b2:
            r0 = r2
        L_0x00b3:
            if (r0 != 0) goto L_0x00b6
            goto L_0x00b9
        L_0x00b6:
            r0.close()     // Catch:{ all -> 0x00ca }
        L_0x00b9:
            int r0 = r5.g     // Catch:{ all -> 0x00ca }
            byte[] r4 = r5.h     // Catch:{ all -> 0x00ca }
            r5.a(r0, r4)     // Catch:{ all -> 0x00ca }
            java.net.HttpURLConnection r0 = r5.f6836b
            if (r0 == 0) goto L_0x00c9
            r0.disconnect()
            r5.f6836b = r2
        L_0x00c9:
            return r3
        L_0x00ca:
            java.net.HttpURLConnection r0 = r5.f6836b
            if (r0 == 0) goto L_0x00d3
            r0.disconnect()
            r5.f6836b = r2
        L_0x00d3:
            android.content.Context r0 = r5.c
            com.pgl.ssdk.n0.b((android.content.Context) r0)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.pgl.ssdk.m0.c():boolean");
    }

    private void a(int i2) throws ProtocolException {
        this.f6836b.setRequestMethod(i2 != 1 ? i2 != 3 ? i2 != 4 ? i2 != 5 ? i2 != 6 ? ko.a : "TRACE" : "HEAD" : "DELETE" : "PUT" : ko.f4878b);
    }

    private byte[] a(InputStream inputStream) throws IOException {
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        byte[] bArr = new byte[1024];
        while (true) {
            int read = inputStream.read(bArr, 0, 1024);
            if (read <= 0) {
                return byteArrayOutputStream.toByteArray();
            }
            byteArrayOutputStream.write(bArr, 0, read);
        }
    }

    public void a(int i2, int i3, byte[] bArr) {
        b(i2, i3, bArr);
        r0.a(this.m);
    }

    private void b(int i2) {
        String str = i2 != 1 ? i2 != 2 ? "" : "application/octet-stream" : "application/json; charset=utf-8";
        if (!str.isEmpty()) {
            this.f6836b.addRequestProperty(dc.K, str);
        }
        String b2 = n0.b();
        if (b2 != null) {
            this.f6836b.addRequestProperty("x-pangle-target-idc", b2);
        }
        b();
        try {
            String language = Locale.getDefault().getLanguage();
            if (language.equalsIgnoreCase("zh")) {
                HttpURLConnection httpURLConnection = this.f6836b;
                httpURLConnection.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9");
                return;
            }
            HttpURLConnection httpURLConnection2 = this.f6836b;
            httpURLConnection2.addRequestProperty("Accept-Language", Locale.getDefault().toString() + "," + language + ";q=0.9,en-US;q=0.6,en;q=0.4");
        } catch (Throwable unused) {
        }
    }

    private void b(int i2, int i3, byte[] bArr) {
        this.d = i2;
        this.e = i3;
        this.f = bArr;
    }
}
