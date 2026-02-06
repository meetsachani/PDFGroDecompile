package com.mbridge.msdk.foundation.same.net;

import android.text.TextUtils;
import com.mbridge.msdk.tracker.network.g;
import java.io.ByteArrayInputStream;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.List;
import java.util.concurrent.Executors;
import java.util.concurrent.LinkedBlockingQueue;
import java.util.concurrent.ThreadFactory;
import java.util.concurrent.ThreadPoolExecutor;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPInputStream;
import java.util.zip.GZIPOutputStream;

public class f {
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public static volatile AtomicInteger f5579b = new AtomicInteger(1);
    private ThreadPoolExecutor a;

    public class a implements ThreadFactory {
        public a() {
        }

        public Thread newThread(Runnable runnable) {
            Thread newThread = Executors.defaultThreadFactory().newThread(runnable);
            newThread.setName("SocketThreadPool");
            return newThread;
        }
    }

    public class b implements Runnable {
        final /* synthetic */ c a;

        public b(c cVar) {
            this.a = cVar;
        }

        public void run() {
            this.a.a();
        }
    }

    public static final class d {
        /* access modifiers changed from: private */
        public static f a = new f((a) null);
    }

    public /* synthetic */ f(a aVar) {
        this();
    }

    public static f b() {
        return d.a;
    }

    private f() {
        ThreadPoolExecutor threadPoolExecutor = new ThreadPoolExecutor(5, 5, 5, TimeUnit.MILLISECONDS, new LinkedBlockingQueue(), new a(), new ThreadPoolExecutor.DiscardPolicy());
        this.a = threadPoolExecutor;
        threadPoolExecutor.allowCoreThreadTimeOut(true);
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

    public void a(String str, int i, String str2, boolean z, b bVar) {
        this.a.execute(new b(new c(str, i, str2, z, bVar)));
    }

    public class c {
        private ByteBuffer a;

        /* renamed from: b  reason: collision with root package name */
        private String f5581b;
        private boolean c;
        private b d;
        private OutputStream e;
        private int f;
        private Socket g;
        private String h;

        public c(String str, int i2, String str2, boolean z, b bVar) {
            this.f5581b = str;
            this.f = i2;
            this.h = str2;
            this.c = z;
            this.d = bVar;
        }

        /* JADX WARNING: Removed duplicated region for block: B:13:0x008d A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:14:0x0093 A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:21:0x00b5 A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:22:0x00c7 A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:29:0x0134 A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:31:0x0137 A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:33:0x013b A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:34:0x013d A[Catch:{ all -> 0x0041, all -> 0x02c7 }] */
        /* JADX WARNING: Removed duplicated region for block: B:44:0x0185  */
        /* JADX WARNING: Removed duplicated region for block: B:50:0x019e  */
        /* Code decompiled incorrectly, please refer to instructions dump. */
        public void a() {
            /*
                r16 = this;
                r1 = r16
                java.lang.String r0 = " length : "
                java.lang.String r2 = "SocketManager"
                java.lang.String r3 = "Socket exception: "
                java.lang.String r4 = "Socket Response length : "
                java.lang.String r5 = "Socket Response : header : "
                java.lang.String r6 = "Socket Request : header : "
                java.lang.String r7 = "Socket connect : "
                java.net.Socket r9 = new java.net.Socket     // Catch:{ all -> 0x0041 }
                java.lang.String r10 = r1.f5581b     // Catch:{ all -> 0x0041 }
                int r11 = r1.f     // Catch:{ all -> 0x0041 }
                r9.<init>(r10, r11)     // Catch:{ all -> 0x0041 }
                r1.g = r9     // Catch:{ all -> 0x0041 }
                r10 = 15000(0x3a98, float:2.102E-41)
                r9.setSoTimeout(r10)     // Catch:{ all -> 0x0041 }
                java.lang.String r9 = r1.f5581b     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.same.net.utils.d r10 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ all -> 0x0041 }
                java.lang.String r10 = r10.j     // Catch:{ all -> 0x0041 }
                boolean r9 = r9.contains(r10)     // Catch:{ all -> 0x0041 }
                r10 = 0
                r11 = 1
                if (r9 != 0) goto L_0x0044
                java.lang.String r9 = r1.f5581b     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.same.net.utils.d r12 = com.mbridge.msdk.foundation.same.net.utils.d.h()     // Catch:{ all -> 0x0041 }
                java.lang.String r12 = r12.l     // Catch:{ all -> 0x0041 }
                boolean r9 = r9.contains(r12)     // Catch:{ all -> 0x0041 }
                if (r9 == 0) goto L_0x003f
                goto L_0x0044
            L_0x003f:
                r9 = r10
                goto L_0x0045
            L_0x0041:
                r0 = move-exception
                goto L_0x0298
            L_0x0044:
                r9 = r11
            L_0x0045:
                java.lang.StringBuilder r12 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
                r12.<init>(r7)     // Catch:{ all -> 0x0041 }
                java.lang.String r7 = r1.f5581b     // Catch:{ all -> 0x0041 }
                r12.append(r7)     // Catch:{ all -> 0x0041 }
                java.lang.String r7 = " : "
                r12.append(r7)     // Catch:{ all -> 0x0041 }
                int r7 = r1.f     // Catch:{ all -> 0x0041 }
                r12.append(r7)     // Catch:{ all -> 0x0041 }
                java.lang.String r7 = " isAnalytics : "
                r12.append(r7)     // Catch:{ all -> 0x0041 }
                r12.append(r9)     // Catch:{ all -> 0x0041 }
                java.lang.String r7 = r12.toString()     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.tools.o0.b(r2, r7)     // Catch:{ all -> 0x0041 }
                java.net.Socket r7 = r1.g     // Catch:{ all -> 0x0041 }
                java.io.OutputStream r7 = r7.getOutputStream()     // Catch:{ all -> 0x0041 }
                r1.e = r7     // Catch:{ all -> 0x0041 }
                r7 = 8
                byte[] r12 = new byte[r7]     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r12 = java.nio.ByteBuffer.wrap(r12)     // Catch:{ all -> 0x0041 }
                r1.a = r12     // Catch:{ all -> 0x0041 }
                java.nio.ByteOrder r13 = java.nio.ByteOrder.BIG_ENDIAN     // Catch:{ all -> 0x0041 }
                r12.order(r13)     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r12 = r1.a     // Catch:{ all -> 0x0041 }
                r14 = 2
                r12.put(r14)     // Catch:{ all -> 0x0041 }
                java.lang.String r12 = r1.h     // Catch:{ all -> 0x0041 }
                boolean r12 = android.text.TextUtils.isEmpty(r12)     // Catch:{ all -> 0x0041 }
                if (r12 == 0) goto L_0x0093
                java.nio.ByteBuffer r12 = r1.a     // Catch:{ all -> 0x0041 }
                r12.put(r11)     // Catch:{ all -> 0x0041 }
                goto L_0x009f
            L_0x0093:
                java.nio.ByteBuffer r12 = r1.a     // Catch:{ all -> 0x0041 }
                boolean r8 = r1.c     // Catch:{ all -> 0x0041 }
                if (r8 == 0) goto L_0x009b
                r8 = 3
                goto L_0x009c
            L_0x009b:
                r8 = r14
            L_0x009c:
                r12.put(r8)     // Catch:{ all -> 0x0041 }
            L_0x009f:
                java.nio.ByteBuffer r8 = r1.a     // Catch:{ all -> 0x0041 }
                java.util.concurrent.atomic.AtomicInteger r12 = com.mbridge.msdk.foundation.same.net.f.f5579b     // Catch:{ all -> 0x0041 }
                int r12 = r12.getAndIncrement()     // Catch:{ all -> 0x0041 }
                short r12 = (short) r12     // Catch:{ all -> 0x0041 }
                r8.putShort(r12)     // Catch:{ all -> 0x0041 }
                java.lang.String r8 = r1.h     // Catch:{ all -> 0x0041 }
                boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x0041 }
                if (r8 == 0) goto L_0x00c7
                java.nio.ByteBuffer r8 = r1.a     // Catch:{ all -> 0x0041 }
                r8.putInt(r10)     // Catch:{ all -> 0x0041 }
                java.io.OutputStream r8 = r1.e     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r12 = r1.a     // Catch:{ all -> 0x0041 }
                byte[] r12 = r12.array()     // Catch:{ all -> 0x0041 }
                r8.write(r12)     // Catch:{ all -> 0x0041 }
                r12 = r10
                goto L_0x00f0
            L_0x00c7:
                boolean r8 = r1.c     // Catch:{ all -> 0x0041 }
                if (r8 == 0) goto L_0x00d4
                com.mbridge.msdk.foundation.same.net.f r8 = com.mbridge.msdk.foundation.same.net.f.this     // Catch:{ all -> 0x0041 }
                java.lang.String r12 = r1.h     // Catch:{ all -> 0x0041 }
                byte[] r8 = r8.a((java.lang.String) r12)     // Catch:{ all -> 0x0041 }
                goto L_0x00da
            L_0x00d4:
                java.lang.String r8 = r1.h     // Catch:{ all -> 0x0041 }
                byte[] r8 = r8.getBytes()     // Catch:{ all -> 0x0041 }
            L_0x00da:
                int r12 = r8.length     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r14 = r1.a     // Catch:{ all -> 0x0041 }
                r14.putInt(r12)     // Catch:{ all -> 0x0041 }
                java.io.OutputStream r14 = r1.e     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r15 = r1.a     // Catch:{ all -> 0x0041 }
                byte[] r15 = r15.array()     // Catch:{ all -> 0x0041 }
                r14.write(r15)     // Catch:{ all -> 0x0041 }
                java.io.OutputStream r14 = r1.e     // Catch:{ all -> 0x0041 }
                r14.write(r8)     // Catch:{ all -> 0x0041 }
            L_0x00f0:
                java.io.OutputStream r8 = r1.e     // Catch:{ all -> 0x0041 }
                r8.flush()     // Catch:{ all -> 0x0041 }
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
                r8.<init>(r6)     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r6 = r1.a     // Catch:{ all -> 0x0041 }
                byte[] r6 = r6.array()     // Catch:{ all -> 0x0041 }
                java.lang.String r6 = java.util.Arrays.toString(r6)     // Catch:{ all -> 0x0041 }
                r8.append(r6)     // Catch:{ all -> 0x0041 }
                r8.append(r0)     // Catch:{ all -> 0x0041 }
                r8.append(r12)     // Catch:{ all -> 0x0041 }
                java.lang.String r6 = r8.toString()     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r2, (java.lang.String) r6)     // Catch:{ all -> 0x0041 }
                java.net.Socket r6 = r1.g     // Catch:{ all -> 0x0041 }
                java.io.InputStream r6 = r6.getInputStream()     // Catch:{ all -> 0x0041 }
                byte[] r8 = new byte[r7]     // Catch:{ all -> 0x0041 }
                r6.read(r8, r10, r7)     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r12 = java.nio.ByteBuffer.wrap(r8)     // Catch:{ all -> 0x0041 }
                r1.a = r12     // Catch:{ all -> 0x0041 }
                r12.order(r13)     // Catch:{ all -> 0x0041 }
                java.nio.ByteBuffer r12 = r1.a     // Catch:{ all -> 0x0041 }
                r13 = 4
                int r12 = r12.getInt(r13)     // Catch:{ all -> 0x0041 }
                byte r13 = r8[r11]     // Catch:{ all -> 0x0041 }
                r14 = 3
                if (r13 != r14) goto L_0x0137
                r15 = r11
            L_0x0135:
                r14 = 2
                goto L_0x0139
            L_0x0137:
                r15 = r10
                goto L_0x0135
            L_0x0139:
                if (r13 != r14) goto L_0x013d
                r13 = r11
                goto L_0x013e
            L_0x013d:
                r13 = r10
            L_0x013e:
                java.lang.StringBuilder r14 = new java.lang.StringBuilder     // Catch:{ all -> 0x0041 }
                r14.<init>(r5)     // Catch:{ all -> 0x0041 }
                java.lang.String r5 = java.util.Arrays.toString(r8)     // Catch:{ all -> 0x0041 }
                r14.append(r5)     // Catch:{ all -> 0x0041 }
                r14.append(r0)     // Catch:{ all -> 0x0041 }
                r14.append(r12)     // Catch:{ all -> 0x0041 }
                java.lang.String r0 = " isGzip : "
                r14.append(r0)     // Catch:{ all -> 0x0041 }
                r14.append(r15)     // Catch:{ all -> 0x0041 }
                java.lang.String r0 = r14.toString()     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ all -> 0x0041 }
                byte[] r0 = new byte[r12]     // Catch:{ all -> 0x0041 }
                java.io.DataInputStream r5 = new java.io.DataInputStream     // Catch:{ all -> 0x0041 }
                java.net.Socket r8 = r1.g     // Catch:{ all -> 0x0041 }
                java.io.InputStream r8 = r8.getInputStream()     // Catch:{ all -> 0x0041 }
                r5.<init>(r8)     // Catch:{ all -> 0x0041 }
                r5.readFully(r0)     // Catch:{ all -> 0x0041 }
                if (r15 != 0) goto L_0x0181
                r5 = 2
                if (r12 <= r5) goto L_0x0181
                byte r5 = r0[r10]     // Catch:{ all -> 0x0041 }
                int r5 = r5 << r7
                byte r7 = r0[r11]     // Catch:{ all -> 0x0041 }
                r7 = r7 & 255(0xff, float:3.57E-43)
                r5 = r5 | r7
                r7 = 8075(0x1f8b, float:1.1315E-41)
                if (r5 != r7) goto L_0x0181
                r15 = r11
            L_0x0181:
                com.mbridge.msdk.foundation.same.net.b r5 = r1.d     // Catch:{ all -> 0x0041 }
                if (r5 != 0) goto L_0x019e
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x019d
                r0.close()     // Catch:{ IOException -> 0x0195 }
                r3 = 0
                r1.a = r3     // Catch:{ IOException -> 0x0195 }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x0195 }
                r0.close()     // Catch:{ IOException -> 0x0195 }
                goto L_0x019d
            L_0x0195:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x019d:
                return
            L_0x019e:
                if (r13 == 0) goto L_0x01c9
                if (r12 != 0) goto L_0x01c9
                com.mbridge.msdk.foundation.same.net.toolbox.a r0 = new com.mbridge.msdk.foundation.same.net.toolbox.a     // Catch:{ all -> 0x0041 }
                r4 = 204(0xcc, float:2.86E-43)
                r6 = 0
                r0.<init>(r4, r6, r6)     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.same.net.e r0 = com.mbridge.msdk.foundation.same.net.e.a(r6, r0)     // Catch:{ all -> 0x0041 }
                r5.onSuccess(r0)     // Catch:{ all -> 0x0041 }
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x01c8
                r0.close()     // Catch:{ IOException -> 0x01c0 }
                r1.a = r6     // Catch:{ IOException -> 0x01c0 }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x01c0 }
                r0.close()     // Catch:{ IOException -> 0x01c0 }
                goto L_0x01c8
            L_0x01c0:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x01c8:
                return
            L_0x01c9:
                if (r12 >= r11) goto L_0x01e9
                java.lang.String r0 = "The response data less than 1"
                r1.a(r0)     // Catch:{ all -> 0x0041 }
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x01e8
                r0.close()     // Catch:{ IOException -> 0x01e0 }
                r3 = 0
                r1.a = r3     // Catch:{ IOException -> 0x01e0 }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x01e0 }
                r0.close()     // Catch:{ IOException -> 0x01e0 }
                goto L_0x01e8
            L_0x01e0:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x01e8:
                return
            L_0x01e9:
                r7 = 200(0xc8, float:2.8E-43)
                if (r9 == 0) goto L_0x021d
                byte r0 = r0[r10]     // Catch:{ all -> 0x0041 }
                if (r0 != r11) goto L_0x01ff
                com.mbridge.msdk.foundation.same.net.toolbox.a r0 = new com.mbridge.msdk.foundation.same.net.toolbox.a     // Catch:{ all -> 0x0041 }
                r4 = 0
                r0.<init>(r7, r4, r4)     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.same.net.e r0 = com.mbridge.msdk.foundation.same.net.e.a(r4, r0)     // Catch:{ all -> 0x0041 }
                r5.onSuccess(r0)     // Catch:{ all -> 0x0041 }
                goto L_0x0204
            L_0x01ff:
                java.lang.String r0 = "The server returns fail"
                r1.a(r0)     // Catch:{ all -> 0x0041 }
            L_0x0204:
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x021c
                r0.close()     // Catch:{ IOException -> 0x0214 }
                r3 = 0
                r1.a = r3     // Catch:{ IOException -> 0x0214 }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x0214 }
                r0.close()     // Catch:{ IOException -> 0x0214 }
                goto L_0x021c
            L_0x0214:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x021c:
                return
            L_0x021d:
                if (r15 == 0) goto L_0x0228
                com.mbridge.msdk.foundation.same.net.f r5 = com.mbridge.msdk.foundation.same.net.f.this     // Catch:{ all -> 0x0226 }
                java.lang.String r0 = r5.a((byte[]) r0)     // Catch:{ all -> 0x0226 }
                goto L_0x022e
            L_0x0226:
                r0 = move-exception
                goto L_0x0266
            L_0x0228:
                java.lang.String r5 = new java.lang.String     // Catch:{ all -> 0x0226 }
                r5.<init>(r0)     // Catch:{ all -> 0x0226 }
                r0 = r5
            L_0x022e:
                boolean r5 = android.text.TextUtils.isEmpty(r0)     // Catch:{ all -> 0x0226 }
                if (r5 != 0) goto L_0x023a
                org.json.JSONObject r5 = new org.json.JSONObject     // Catch:{ all -> 0x0226 }
                r5.<init>(r0)     // Catch:{ all -> 0x0226 }
                goto L_0x023b
            L_0x023a:
                r5 = 0
            L_0x023b:
                java.lang.StringBuilder r8 = new java.lang.StringBuilder     // Catch:{ all -> 0x0226 }
                r8.<init>(r4)     // Catch:{ all -> 0x0226 }
                r8.append(r12)     // Catch:{ all -> 0x0226 }
                java.lang.String r4 = " "
                r8.append(r4)     // Catch:{ all -> 0x0226 }
                int r0 = r0.length()     // Catch:{ all -> 0x0226 }
                r8.append(r0)     // Catch:{ all -> 0x0226 }
                java.lang.String r0 = r8.toString()     // Catch:{ all -> 0x0226 }
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ all -> 0x0226 }
                com.mbridge.msdk.foundation.same.net.b r0 = r1.d     // Catch:{ all -> 0x0226 }
                com.mbridge.msdk.foundation.same.net.toolbox.a r4 = new com.mbridge.msdk.foundation.same.net.toolbox.a     // Catch:{ all -> 0x0226 }
                r8 = 0
                r4.<init>(r7, r8, r8)     // Catch:{ all -> 0x0226 }
                com.mbridge.msdk.foundation.same.net.e r4 = com.mbridge.msdk.foundation.same.net.e.a(r5, r4)     // Catch:{ all -> 0x0226 }
                r0.onSuccess(r4)     // Catch:{ all -> 0x0226 }
                goto L_0x027c
            L_0x0266:
                java.lang.String r4 = r0.getMessage()     // Catch:{ all -> 0x0041 }
                java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x0041 }
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ all -> 0x0041 }
                boolean r0 = android.text.TextUtils.isEmpty(r4)     // Catch:{ all -> 0x0041 }
                if (r0 == 0) goto L_0x0279
                java.lang.String r4 = "The JSON data is illegal"
            L_0x0279:
                r1.a(r4)     // Catch:{ all -> 0x0041 }
            L_0x027c:
                r6.close()     // Catch:{ all -> 0x0041 }
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x02c6
                r0.close()     // Catch:{ IOException -> 0x028f }
                r3 = 0
                r1.a = r3     // Catch:{ IOException -> 0x028f }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x028f }
                r0.close()     // Catch:{ IOException -> 0x028f }
                goto L_0x02c6
            L_0x028f:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
                goto L_0x02c6
            L_0x0298:
                java.lang.String r0 = r0.getMessage()     // Catch:{ all -> 0x02c7 }
                java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ all -> 0x02c7 }
                r4.<init>(r3)     // Catch:{ all -> 0x02c7 }
                r4.append(r0)     // Catch:{ all -> 0x02c7 }
                java.lang.String r3 = r4.toString()     // Catch:{ all -> 0x02c7 }
                com.mbridge.msdk.foundation.tools.o0.a((java.lang.String) r2, (java.lang.String) r3)     // Catch:{ all -> 0x02c7 }
                r1.a(r0)     // Catch:{ all -> 0x02c7 }
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x02c6
                r0.close()     // Catch:{ IOException -> 0x02be }
                r3 = 0
                r1.a = r3     // Catch:{ IOException -> 0x02be }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x02be }
                r0.close()     // Catch:{ IOException -> 0x02be }
                goto L_0x02c6
            L_0x02be:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x02c6:
                return
            L_0x02c7:
                r0 = move-exception
                r3 = r0
                java.net.Socket r0 = r1.g
                if (r0 == 0) goto L_0x02e1
                r0.close()     // Catch:{ IOException -> 0x02d9 }
                r4 = 0
                r1.a = r4     // Catch:{ IOException -> 0x02d9 }
                java.io.OutputStream r0 = r1.e     // Catch:{ IOException -> 0x02d9 }
                r0.close()     // Catch:{ IOException -> 0x02d9 }
                goto L_0x02e1
            L_0x02d9:
                r0 = move-exception
                java.lang.String r0 = r0.getMessage()
                com.mbridge.msdk.foundation.tools.o0.b(r2, r0)
            L_0x02e1:
                throw r3
            */
            throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.net.f.c.a():void");
        }

        private void a(String str) {
            if (this.d != null) {
                if (TextUtils.isEmpty(str)) {
                    str = "Unknown exception";
                }
                this.d.onError(new com.mbridge.msdk.foundation.same.net.exception.a(13, new com.mbridge.msdk.foundation.same.net.toolbox.a(404, str.getBytes(), (List<g>) null)));
            }
        }
    }
}
