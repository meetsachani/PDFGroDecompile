package com.mbridge.msdk.foundation.same.report;

import com.mbridge.msdk.tracker.network.toolbox.a;
import java.io.ByteArrayOutputStream;
import java.io.IOException;
import java.io.OutputStream;
import java.net.Socket;
import java.nio.ByteBuffer;
import java.util.concurrent.atomic.AtomicInteger;
import java.util.zip.GZIPOutputStream;

public class m extends a {

    /* renamed from: b  reason: collision with root package name */
    private static final AtomicInteger f5605b = new AtomicInteger(1);
    private final byte a;

    public m(byte b2) {
        this.a = b2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v2, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v3, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v4, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v5, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v6, resolved type: java.io.OutputStream} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v6, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v1, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r13v7, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v2, resolved type: java.net.Socket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r10v3, resolved type: java.net.Socket} */
    /* JADX WARNING: type inference failed for: r0v0, types: [java.io.OutputStream] */
    /* JADX WARNING: type inference failed for: r0v1 */
    /* JADX WARNING: type inference failed for: r0v3 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x007a A[Catch:{ all -> 0x0064 }] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00bc A[Catch:{ all -> 0x00ea }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00be A[Catch:{ all -> 0x00ea }] */
    /* JADX WARNING: Removed duplicated region for block: B:42:0x00cf A[ADDED_TO_REGION, Catch:{ all -> 0x00ea }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f4 A[SYNTHETIC, Splitter:B:50:0x00f4] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x010b A[SYNTHETIC, Splitter:B:54:0x010b] */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.mbridge.msdk.tracker.network.toolbox.g a(com.mbridge.msdk.tracker.network.t<?> r12, java.util.Map<java.lang.String, java.lang.String> r13) throws java.io.IOException {
        /*
            r11 = this;
            boolean r13 = com.mbridge.msdk.tracker.a.a
            if (r13 == 0) goto L_0x0027
            java.lang.StringBuilder r13 = new java.lang.StringBuilder
            java.lang.String r0 = "SocketStack executeRequest "
            r13.<init>(r0)
            java.lang.String r0 = r12.t()
            r13.append(r0)
            java.lang.String r0 = ":"
            r13.append(r0)
            int r0 = r12.k()
            r13.append(r0)
            java.lang.String r13 = r13.toString()
            java.lang.String r0 = "TrackManager_Volley"
            android.util.Log.d(r0, r13)
        L_0x0027:
            r13 = 0
            java.net.Socket r0 = new java.net.Socket     // Catch:{ all -> 0x0153 }
            java.lang.String r1 = r12.t()     // Catch:{ all -> 0x0153 }
            int r2 = r12.k()     // Catch:{ all -> 0x0153 }
            r0.<init>(r1, r2)     // Catch:{ all -> 0x0153 }
            int r1 = r12.q()     // Catch:{ all -> 0x014c }
            r0.setSoTimeout(r1)     // Catch:{ all -> 0x014c }
            java.io.OutputStream r1 = r0.getOutputStream()     // Catch:{ all -> 0x014c }
            if (r1 == 0) goto L_0x0144
            r2 = 8
            byte[] r3 = new byte[r2]     // Catch:{ all -> 0x013f }
            java.nio.ByteBuffer r3 = java.nio.ByteBuffer.wrap(r3)     // Catch:{ all -> 0x013f }
            java.nio.ByteOrder r4 = java.nio.ByteOrder.BIG_ENDIAN     // Catch:{ all -> 0x0064 }
            r3.order(r4)     // Catch:{ all -> 0x0064 }
            byte r5 = r11.a     // Catch:{ all -> 0x0064 }
            r3.put(r5)     // Catch:{ all -> 0x0064 }
            byte[] r12 = r12.b()     // Catch:{ all -> 0x0064 }
            r5 = 1
            if (r12 == 0) goto L_0x006a
            int r6 = r12.length     // Catch:{ all -> 0x0064 }
            if (r6 != 0) goto L_0x005f
            goto L_0x006a
        L_0x005f:
            r6 = 3
            r3.put(r6)     // Catch:{ all -> 0x0064 }
            goto L_0x006d
        L_0x0064:
            r12 = move-exception
            r10 = r1
            r1 = r13
        L_0x0067:
            r13 = r10
            goto L_0x014f
        L_0x006a:
            r3.put(r5)     // Catch:{ all -> 0x0064 }
        L_0x006d:
            java.util.concurrent.atomic.AtomicInteger r6 = f5605b     // Catch:{ all -> 0x0064 }
            int r6 = r6.getAndIncrement()     // Catch:{ all -> 0x0064 }
            short r6 = (short) r6     // Catch:{ all -> 0x0064 }
            r3.putShort(r6)     // Catch:{ all -> 0x0064 }
            r6 = 0
            if (r12 == 0) goto L_0x0095
            int r7 = r12.length     // Catch:{ all -> 0x0064 }
            if (r7 != 0) goto L_0x007e
            goto L_0x0095
        L_0x007e:
            byte[] r12 = r11.a((byte[]) r12)     // Catch:{ all -> 0x0064 }
            if (r12 != 0) goto L_0x0086
            r7 = r6
            goto L_0x0087
        L_0x0086:
            int r7 = r12.length     // Catch:{ all -> 0x0064 }
        L_0x0087:
            r3.putInt(r7)     // Catch:{ all -> 0x0064 }
            byte[] r7 = r3.array()     // Catch:{ all -> 0x0064 }
            r1.write(r7)     // Catch:{ all -> 0x0064 }
            r1.write(r12)     // Catch:{ all -> 0x0064 }
            goto L_0x009f
        L_0x0095:
            r3.putInt(r6)     // Catch:{ all -> 0x0064 }
            byte[] r12 = r3.array()     // Catch:{ all -> 0x0064 }
            r1.write(r12)     // Catch:{ all -> 0x0064 }
        L_0x009f:
            r1.flush()     // Catch:{ all -> 0x0064 }
            java.io.InputStream r12 = r0.getInputStream()     // Catch:{ all -> 0x0064 }
            byte[] r7 = new byte[r2]     // Catch:{ all -> 0x0064 }
            r12.read(r7, r6, r2)     // Catch:{ all -> 0x0064 }
            java.nio.ByteBuffer r12 = java.nio.ByteBuffer.wrap(r7)     // Catch:{ all -> 0x0064 }
            r12.order(r4)     // Catch:{ all -> 0x00ea }
            r2 = 4
            int r2 = r12.getInt(r2)     // Catch:{ all -> 0x00ea }
            byte r4 = r7[r5]     // Catch:{ all -> 0x00ea }
            r7 = 2
            if (r4 != r7) goto L_0x00be
            r4 = r5
            goto L_0x00bf
        L_0x00be:
            r4 = r6
        L_0x00bf:
            byte[] r7 = new byte[r2]     // Catch:{ all -> 0x00ea }
            java.io.DataInputStream r8 = new java.io.DataInputStream     // Catch:{ all -> 0x00ea }
            java.io.InputStream r9 = r0.getInputStream()     // Catch:{ all -> 0x00ea }
            r8.<init>(r9)     // Catch:{ all -> 0x00ea }
            r8.readFully(r7)     // Catch:{ all -> 0x00ea }
            if (r4 == 0) goto L_0x00f0
            if (r2 != 0) goto L_0x00f0
            com.mbridge.msdk.tracker.network.toolbox.g r4 = new com.mbridge.msdk.tracker.network.toolbox.g     // Catch:{ all -> 0x00ea }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x00ea }
            r5.<init>()     // Catch:{ all -> 0x00ea }
            r6 = 204(0xcc, float:2.86E-43)
            r4.<init>(r6, r5, r2, r13)     // Catch:{ all -> 0x00ea }
            a((java.io.OutputStream) r1)
            a((java.net.Socket) r0)
            r11.a((java.nio.ByteBuffer) r3)
            r11.a((java.nio.ByteBuffer) r12)
            return r4
        L_0x00ea:
            r13 = move-exception
            r10 = r1
            r1 = r12
            r12 = r13
            goto L_0x0067
        L_0x00f0:
            r4 = 500(0x1f4, float:7.0E-43)
            if (r2 >= r5) goto L_0x010b
            com.mbridge.msdk.tracker.network.toolbox.g r2 = new com.mbridge.msdk.tracker.network.toolbox.g     // Catch:{ all -> 0x00ea }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x00ea }
            r5.<init>()     // Catch:{ all -> 0x00ea }
            r2.<init>(r4, r5, r6, r13)     // Catch:{ all -> 0x00ea }
            a((java.io.OutputStream) r1)
            a((java.net.Socket) r0)
            r11.a((java.nio.ByteBuffer) r3)
            r11.a((java.nio.ByteBuffer) r12)
            return r2
        L_0x010b:
            byte r7 = r7[r6]     // Catch:{ all -> 0x00ea }
            if (r7 != r5) goto L_0x0128
            com.mbridge.msdk.tracker.network.toolbox.g r4 = new com.mbridge.msdk.tracker.network.toolbox.g     // Catch:{ all -> 0x00ea }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x00ea }
            r5.<init>()     // Catch:{ all -> 0x00ea }
            r6 = 200(0xc8, float:2.8E-43)
            r4.<init>(r6, r5, r2, r13)     // Catch:{ all -> 0x00ea }
            a((java.io.OutputStream) r1)
            a((java.net.Socket) r0)
            r11.a((java.nio.ByteBuffer) r3)
            r11.a((java.nio.ByteBuffer) r12)
            return r4
        L_0x0128:
            com.mbridge.msdk.tracker.network.toolbox.g r2 = new com.mbridge.msdk.tracker.network.toolbox.g     // Catch:{ all -> 0x00ea }
            java.util.ArrayList r5 = new java.util.ArrayList     // Catch:{ all -> 0x00ea }
            r5.<init>()     // Catch:{ all -> 0x00ea }
            r2.<init>(r4, r5, r6, r13)     // Catch:{ all -> 0x00ea }
            a((java.io.OutputStream) r1)
            a((java.net.Socket) r0)
            r11.a((java.nio.ByteBuffer) r3)
            r11.a((java.nio.ByteBuffer) r12)
            return r2
        L_0x013f:
            r12 = move-exception
            r3 = r13
            r13 = r1
            r1 = r3
            goto L_0x014f
        L_0x0144:
            java.io.IOException r12 = new java.io.IOException     // Catch:{ all -> 0x013f }
            java.lang.String r2 = "create outputStream exception"
            r12.<init>(r2)     // Catch:{ all -> 0x013f }
            throw r12     // Catch:{ all -> 0x013f }
        L_0x014c:
            r12 = move-exception
            r1 = r13
            r3 = r1
        L_0x014f:
            r10 = r0
            r0 = r13
            r13 = r10
            goto L_0x0157
        L_0x0153:
            r12 = move-exception
            r0 = r13
            r1 = r0
            r3 = r1
        L_0x0157:
            java.io.IOException r2 = new java.io.IOException     // Catch:{ all -> 0x015d }
            r2.<init>(r12)     // Catch:{ all -> 0x015d }
            throw r2     // Catch:{ all -> 0x015d }
        L_0x015d:
            r12 = move-exception
            a((java.io.OutputStream) r0)
            a((java.net.Socket) r13)
            r11.a((java.nio.ByteBuffer) r3)
            r11.a((java.nio.ByteBuffer) r1)
            throw r12
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.foundation.same.report.m.a(com.mbridge.msdk.tracker.network.t, java.util.Map):com.mbridge.msdk.tracker.network.toolbox.g");
    }

    public byte[] a(byte[] bArr) throws IOException {
        if (bArr == null || bArr.length == 0) {
            return null;
        }
        ByteArrayOutputStream byteArrayOutputStream = new ByteArrayOutputStream();
        GZIPOutputStream gZIPOutputStream = new GZIPOutputStream(byteArrayOutputStream);
        gZIPOutputStream.write(bArr);
        gZIPOutputStream.close();
        return byteArrayOutputStream.toByteArray();
    }

    private static void a(OutputStream outputStream) {
        if (outputStream != null) {
            try {
                outputStream.close();
            } catch (Exception unused) {
            }
        }
    }

    private static void a(Socket socket) {
        if (socket != null) {
            try {
                socket.close();
            } catch (Exception unused) {
            }
        }
    }

    private void a(ByteBuffer byteBuffer) {
        if (byteBuffer != null) {
            try {
                byteBuffer.clear();
            } catch (Exception unused) {
            }
        }
    }
}
