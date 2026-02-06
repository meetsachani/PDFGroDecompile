package com.bytedance.sdk.component.vDE.Is.Is.Is;

import android.text.TextUtils;
import com.bytedance.sdk.component.Eq.Is.Is;
import com.bytedance.sdk.component.vDE.Is.Bm;
import com.bytedance.sdk.component.vDE.Is.Da;
import com.bytedance.sdk.component.vDE.Is.EM;
import com.bytedance.sdk.component.vDE.Is.Eq;
import com.bytedance.sdk.component.vDE.Is.PLq;
import com.bytedance.sdk.component.vDE.Is.eAq;
import com.bytedance.sdk.component.vDE.Is.vZ;
import com.ironsource.dc;
import com.ironsource.ko;
import java.io.IOException;
import java.lang.reflect.Field;
import java.net.HttpURLConnection;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;

public class vDE implements com.bytedance.sdk.component.vDE.Is.vDE {
    private static List<Object> EM;
    private AtomicBoolean Eq = new AtomicBoolean(false);
    eAq Is;
    EM vDE;

    static {
        try {
            EM = new ArrayList();
            Class<?> cls = Class.forName("com.android.okhttp.Protocol");
            Enum valueOf = Enum.valueOf(cls, "HTTP_1_1");
            if (valueOf != null) {
                EM.add(valueOf);
            }
            Enum valueOf2 = Enum.valueOf(cls, "HTTP_2");
            if (valueOf2 != null) {
                EM.add(valueOf2);
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public vDE(eAq eaq, EM em) {
        this.Is = eaq;
        this.vDE = em;
    }

    private boolean eV() {
        if (this.Is.EM() == null) {
            return false;
        }
        return this.Is.EM().containsKey(dc.K);
    }

    /* renamed from: EM */
    public com.bytedance.sdk.component.vDE.Is.vDE clone() {
        return new vDE(this.Is, this.vDE);
    }

    public void Eq() {
        this.Eq.set(true);
    }

    public eAq Is() {
        return this.Is;
    }

    public Bm vDE() throws IOException {
        List<Da> list;
        Is is;
        eAq eaq = this.Is;
        if (!(eaq == null || (is = eaq.vDE) == null)) {
            if (is.Bm() == 0) {
                this.Is.vDE.sWS();
            }
            this.Is.vDE.Is();
        }
        this.vDE.Eq().remove(this);
        this.vDE.EM().add(this);
        EM em = this.vDE;
        if (em instanceof rJU) {
            if (this.vDE.EM().size() + em.Eq().size() > this.vDE.Is() || this.Eq.get()) {
                this.vDE.EM().remove(this);
                return new Da(Da.Is, "Maximum number of requests exceeded", this.Is);
            }
        }
        try {
            PLq pLq = this.Is.Is;
            if (pLq == null || (list = pLq.Is) == null || list.size() <= 0) {
                return Is(this.Is);
            }
            ArrayList arrayList = new ArrayList(this.Is.Is.Is);
            arrayList.add(new Da() {
                public Bm Is(Da.Is is) throws IOException {
                    return vDE.this.Is(is.Is());
                }
            });
            return ((Da) arrayList.get(0)).Is(new Eq(arrayList, this.Is));
        } catch (Throwable th) {
            throw new IOException(th.getMessage());
        }
    }

    private boolean Is(vZ vZVar) {
        eAq eaq;
        byte[] bArr;
        if (vZVar == null || (eaq = this.Is) == null || !ko.f4878b.equalsIgnoreCase(eaq.Eq()) || vZVar.rJU != vZ.Is.BYTE_ARRAY_TYPE || (bArr = vZVar.eV) == null || bArr.length <= 0) {
            return false;
        }
        return true;
    }

    public Bm Is(eAq eaq) throws IOException {
        return Is(eaq, com.bytedance.sdk.component.bTR.Is.eV());
    }

    /* JADX WARNING: Unknown top exception splitter block from list: {B:80:0x0188=Splitter:B:80:0x0188, B:91:0x01aa=Splitter:B:91:0x01aa} */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.bytedance.sdk.component.vDE.Is.Bm Is(com.bytedance.sdk.component.vDE.Is.eAq r9, boolean r10) throws java.io.IOException {
        /*
            r8 = this;
            int r0 = com.bytedance.sdk.component.vDE.Is.Is.Is.Da.Is
            r1 = 0
            java.net.URL r2 = new java.net.URL     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            com.bytedance.sdk.component.vDE.Is.bTR r3 = r9.vDE()     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            java.net.URL r3 = r3.Is()     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            java.lang.String r3 = r3.toString()     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            r2.<init>(r3)     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            java.net.URLConnection r2 = r2.openConnection()     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            java.net.HttpURLConnection r2 = (java.net.HttpURLConnection) r2     // Catch:{ IOException -> 0x0183, Exception -> 0x0181 }
            if (r10 == 0) goto L_0x004e
            java.lang.String r1 = "setting"
            java.lang.String r3 = r9.rJU()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r1 = r1.equals(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 != 0) goto L_0x004e
            java.lang.String r1 = "gecko"
            java.lang.String r3 = r9.rJU()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r1 = r1.equals(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 != 0) goto L_0x004e
            java.lang.String r1 = "load_ug_t"
            java.lang.String r3 = r9.rJU()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r1 = r1.equals(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 != 0) goto L_0x004e
            Is((java.net.HttpURLConnection) r2)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            goto L_0x004e
        L_0x0044:
            r9 = move-exception
            goto L_0x01b5
        L_0x0047:
            r10 = move-exception
            r1 = r2
            goto L_0x0188
        L_0x004b:
            r1 = move-exception
            goto L_0x0196
        L_0x004e:
            java.util.Map r1 = r9.EM()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x00aa
            java.util.Map r1 = r9.EM()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            int r1 = r1.size()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 <= 0) goto L_0x00aa
            java.util.Map r1 = r9.EM()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.Set r1 = r1.entrySet()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.Iterator r1 = r1.iterator()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x006a:
            boolean r3 = r1.hasNext()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r3 == 0) goto L_0x00aa
            java.lang.Object r3 = r1.next()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.Map$Entry r3 = (java.util.Map.Entry) r3     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.Object r4 = r3.getKey()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.Object r3 = r3.getValue()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.List r3 = (java.util.List) r3     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.Iterator r3 = r3.iterator()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x0086:
            boolean r5 = r3.hasNext()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r5 == 0) goto L_0x006a
            java.lang.Object r5 = r3.next()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r6 = "_disable_retry"
            boolean r6 = r6.equals(r4)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r6 == 0) goto L_0x00a6
            java.lang.String r6 = "1"
            boolean r6 = r6.equals(r5)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r6 == 0) goto L_0x00a6
            vDE((java.net.HttpURLConnection) r2)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            goto L_0x0086
        L_0x00a6:
            r2.addRequestProperty(r4, r5)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            goto L_0x0086
        L_0x00aa:
            com.bytedance.sdk.component.vDE.Is.PLq r1 = r9.Is     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x00ce
            java.util.concurrent.TimeUnit r3 = r1.Eq     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r3 == 0) goto L_0x00bc
            long r4 = r1.vDE     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            long r3 = r3.toMillis(r4)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            int r1 = (int) r3     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r2.setConnectTimeout(r1)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x00bc:
            com.bytedance.sdk.component.vDE.Is.PLq r1 = r9.Is     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.util.concurrent.TimeUnit r3 = r1.Eq     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r3 == 0) goto L_0x00ce
            java.util.concurrent.TimeUnit r3 = r1.eV     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            long r4 = r1.EM     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            long r3 = r3.toMillis(r4)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            int r1 = (int) r3     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r2.setReadTimeout(r1)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x00ce:
            com.bytedance.sdk.component.vDE.Is.vZ r1 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 != 0) goto L_0x00da
            java.lang.String r1 = "GET"
            r2.setRequestMethod(r1)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            goto L_0x013f
        L_0x00da:
            boolean r1 = r8.eV()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 != 0) goto L_0x00f7
            com.bytedance.sdk.component.vDE.Is.vZ r1 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.vDE.Is.VH r1 = r1.Eq     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x00f7
            java.lang.String r1 = "Content-Type"
            com.bytedance.sdk.component.vDE.Is.vZ r3 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.vDE.Is.VH r3 = r3.Eq     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r3 = r3.Is()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r2.addRequestProperty(r1, r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x00f7:
            java.lang.String r1 = r9.Eq()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r2.setRequestMethod(r1)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r1 = "POST"
            java.lang.String r3 = r9.Eq()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r1 = r1.equalsIgnoreCase(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x013f
            java.io.OutputStream r1 = r2.getOutputStream()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.vDE.Is.vZ r3 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r3 = r8.Is((com.bytedance.sdk.component.vDE.Is.vZ) r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r3 == 0) goto L_0x0122
            com.bytedance.sdk.component.vDE.Is.vZ r3 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            byte[] r3 = r3.eV     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r1.write(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            goto L_0x0139
        L_0x0122:
            com.bytedance.sdk.component.vDE.Is.vZ r3 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r3 = r8.vDE((com.bytedance.sdk.component.vDE.Is.vZ) r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r3 == 0) goto L_0x0139
            com.bytedance.sdk.component.vDE.Is.vZ r3 = r9.Da()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            java.lang.String r3 = r3.EM     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            byte[] r3 = r3.getBytes()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r1.write(r3)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x0139:
            r1.flush()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r1.close()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x013f:
            com.bytedance.sdk.component.Eq.Is.Is r1 = r9.vDE     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x0146
            r1.vDE()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x0146:
            r2.connect()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.Eq.Is.Is r1 = r9.vDE     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x0150
            r1.Eq()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x0150:
            int r0 = r2.getResponseCode()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.Eq.Is.Is r1 = r9.vDE     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x015b
            r1.eV()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
        L_0x015b:
            java.util.concurrent.atomic.AtomicBoolean r1 = r8.Eq     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            boolean r1 = r1.get()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            if (r1 == 0) goto L_0x0172
            r2.disconnect()     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.vDE.Is.EM r10 = r8.vDE
            java.util.List r10 = r10.EM()
            r10.remove(r8)
            java.lang.String r10 = "internal error"
            goto L_0x01af
        L_0x0172:
            com.bytedance.sdk.component.vDE.Is.Is.Is.Da r1 = new com.bytedance.sdk.component.vDE.Is.Is.Is.Da     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            r1.<init>(r2, r9)     // Catch:{ IOException -> 0x004b, Exception -> 0x0047 }
            com.bytedance.sdk.component.vDE.Is.EM r9 = r8.vDE
            java.util.List r9 = r9.EM()
            r9.remove(r8)
            return r1
        L_0x0181:
            r10 = move-exception
            goto L_0x0188
        L_0x0183:
            r2 = move-exception
            r7 = r2
            r2 = r1
            r1 = r7
            goto L_0x0196
        L_0x0188:
            java.lang.String r10 = Is((java.net.HttpURLConnection) r1, (java.lang.Exception) r10)     // Catch:{ all -> 0x0044 }
        L_0x018c:
            com.bytedance.sdk.component.vDE.Is.EM r1 = r8.vDE
            java.util.List r1 = r1.EM()
            r1.remove(r8)
            goto L_0x01af
        L_0x0196:
            r3 = -1
            if (r0 != r3) goto L_0x01aa
            if (r10 == 0) goto L_0x01aa
            r10 = 0
            com.bytedance.sdk.component.vDE.Is.Bm r9 = r8.Is((com.bytedance.sdk.component.vDE.Is.eAq) r9, (boolean) r10)     // Catch:{ all -> 0x0044 }
            com.bytedance.sdk.component.vDE.Is.EM r10 = r8.vDE
            java.util.List r10 = r10.EM()
            r10.remove(r8)
            return r9
        L_0x01aa:
            java.lang.String r10 = Is((java.net.HttpURLConnection) r2, (java.lang.Exception) r1)     // Catch:{ all -> 0x0044 }
            goto L_0x018c
        L_0x01af:
            com.bytedance.sdk.component.vDE.Is.Is.Is.Da r1 = new com.bytedance.sdk.component.vDE.Is.Is.Is.Da
            r1.<init>(r0, r10, r9)
            return r1
        L_0x01b5:
            com.bytedance.sdk.component.vDE.Is.EM r10 = r8.vDE
            java.util.List r10 = r10.EM()
            r10.remove(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.bytedance.sdk.component.vDE.Is.Is.Is.vDE.Is(com.bytedance.sdk.component.vDE.Is.eAq, boolean):com.bytedance.sdk.component.vDE.Is.Bm");
    }

    private boolean vDE(vZ vZVar) {
        eAq eaq;
        if (vZVar == null || (eaq = this.Is) == null || !ko.f4878b.equalsIgnoreCase(eaq.Eq()) || vZVar.rJU != vZ.Is.STRING_TYPE || TextUtils.isEmpty(vZVar.EM)) {
            return false;
        }
        return true;
    }

    private static void vDE(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            obj2.getClass().getDeclaredMethod("setRetryOnConnectionFailure", new Class[]{Boolean.TYPE}).invoke(obj2, new Object[]{Boolean.FALSE});
        } catch (Exception unused) {
        }
    }

    private static String Is(HttpURLConnection httpURLConnection, Exception exc) {
        try {
            return httpURLConnection.getErrorStream().toString();
        } catch (Throwable unused) {
            return exc.getMessage();
        }
    }

    private static void Is(HttpURLConnection httpURLConnection) {
        try {
            Field declaredField = httpURLConnection.getClass().getDeclaredField("delegate");
            declaredField.setAccessible(true);
            Object obj = declaredField.get(httpURLConnection);
            Field declaredField2 = obj.getClass().getDeclaredField("client");
            declaredField2.setAccessible(true);
            Object obj2 = declaredField2.get(obj);
            if (EM.size() == 2) {
                obj2.getClass().getDeclaredMethod("setProtocols", new Class[]{List.class}).invoke(obj2, new Object[]{EM});
            }
        } catch (Throwable th) {
            th.getMessage();
        }
    }

    public void Is(final Eq eq) {
        Is is;
        eAq eaq = this.Is;
        if (!(eaq == null || (is = eaq.vDE) == null)) {
            is.sWS();
        }
        this.vDE.vDE().submit(new com.bytedance.sdk.component.Da.Eq.vDE(this.Is.bTR(), this.Is.rJU()) {
            public void run() {
                try {
                    Bm vDE2 = vDE.this.vDE();
                    if (vDE2 == null) {
                        eq.Is((com.bytedance.sdk.component.vDE.Is.vDE) vDE.this, new IOException("response is null"));
                    } else {
                        eq.Is((com.bytedance.sdk.component.vDE.Is.vDE) vDE.this, vDE2);
                    }
                } catch (IOException e) {
                    eq.Is((com.bytedance.sdk.component.vDE.Is.vDE) vDE.this, e);
                }
            }
        });
    }
}
