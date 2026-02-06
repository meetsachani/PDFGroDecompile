package com.mbridge.msdk.tracker.network.toolbox;

import android.os.SystemClock;
import com.ironsource.jn;
import com.mbridge.msdk.tracker.network.a0;
import com.mbridge.msdk.tracker.network.b;
import com.mbridge.msdk.tracker.network.b0;
import com.mbridge.msdk.tracker.network.c0;
import com.mbridge.msdk.tracker.network.d;
import com.mbridge.msdk.tracker.network.g;
import com.mbridge.msdk.tracker.network.o;
import com.mbridge.msdk.tracker.network.p;
import com.mbridge.msdk.tracker.network.q;
import com.mbridge.msdk.tracker.network.r;
import com.mbridge.msdk.tracker.network.t;
import com.mbridge.msdk.tracker.network.x;
import com.mbridge.msdk.tracker.network.y;
import com.mbridge.msdk.tracker.network.z;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.io.IOException;
import java.net.MalformedURLException;
import java.net.SocketTimeoutException;
import java.util.List;

final class k {

    public static class b {
        final String a;

        /* renamed from: b  reason: collision with root package name */
        final b0 f6030b;

        private b(String str, b0 b0Var) {
            this.a = str;
            this.f6030b = b0Var;
        }
    }

    public static void a(long j, t<?> tVar, byte[] bArr, int i) {
        if (j > 3000) {
            c0.b("HTTP response for request=<%s> [lifetime=%d], [size=%s], [rc=%d], [retryCount=%s]", tVar, Long.valueOf(j), bArr != null ? Integer.valueOf(bArr.length) : "null", Integer.valueOf(i), Integer.valueOf(tVar.o().c()));
        }
    }

    public static q a(t<?> tVar, long j, List<g> list) {
        b.a d = tVar.d();
        if (d == null) {
            return new q(Sdk$SDKError.Reason.AD_EXPIRED_VALUE, (byte[]) null, true, j, list);
        }
        return new q(Sdk$SDKError.Reason.AD_EXPIRED_VALUE, d.a, true, j, f.a(list, d));
    }

    /* JADX WARNING: Removed duplicated region for block: B:19:0x0039 A[SYNTHETIC, Splitter:B:19:0x0039] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static byte[] a(java.io.InputStream r5, int r6, com.mbridge.msdk.tracker.network.toolbox.c r7, com.mbridge.msdk.tracker.network.p r8) throws java.io.IOException {
        /*
            java.lang.String r0 = "Error occurred when closing InputStream"
            com.mbridge.msdk.tracker.network.toolbox.n r1 = new com.mbridge.msdk.tracker.network.toolbox.n
            r1.<init>(r7, r6)
            a(r8)
            r6 = 1024(0x400, float:1.435E-42)
            r2 = 0
            byte[] r6 = r7.a((int) r6)     // Catch:{ all -> 0x0035 }
        L_0x0011:
            int r3 = r5.read(r6)     // Catch:{ all -> 0x001f }
            r4 = -1
            if (r3 == r4) goto L_0x0021
            r1.write(r6, r2, r3)     // Catch:{ all -> 0x001f }
            a((com.mbridge.msdk.tracker.network.p) r8, (int) r3)     // Catch:{ all -> 0x001f }
            goto L_0x0011
        L_0x001f:
            r8 = move-exception
            goto L_0x0037
        L_0x0021:
            byte[] r8 = r1.toByteArray()     // Catch:{ all -> 0x001f }
            r5.close()     // Catch:{ IOException -> 0x0029 }
            goto L_0x002e
        L_0x0029:
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.mbridge.msdk.tracker.network.c0.d(r0, r5)
        L_0x002e:
            r7.a((byte[]) r6)
            r1.close()
            return r8
        L_0x0035:
            r8 = move-exception
            r6 = 0
        L_0x0037:
            if (r5 == 0) goto L_0x0042
            r5.close()     // Catch:{ IOException -> 0x003d }
            goto L_0x0042
        L_0x003d:
            java.lang.Object[] r5 = new java.lang.Object[r2]
            com.mbridge.msdk.tracker.network.c0.d(r0, r5)
        L_0x0042:
            r7.a((byte[]) r6)
            r1.close()
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.network.toolbox.k.a(java.io.InputStream, int, com.mbridge.msdk.tracker.network.toolbox.c, com.mbridge.msdk.tracker.network.p):byte[]");
    }

    private static void a(p pVar) {
        if (pVar != null) {
            pVar.c(0);
        }
    }

    private static void a(p pVar, int i) {
        if (pVar != null) {
            pVar.c(pVar.B() + ((long) i));
        }
    }

    public static void a(t<?> tVar, b bVar) throws b0 {
        if (tVar == null) {
            throw new a0("request is null when retrying");
        } else if (bVar != null) {
            x o = tVar.o();
            if (o == null) {
                throw bVar.f6030b;
            } else if (!o.a(bVar.f6030b)) {
                throw bVar.f6030b;
            }
        } else {
            throw new a0("retry info is null when retrying");
        }
    }

    public static b a(t<?> tVar, IOException iOException, long j, g gVar, byte[] bArr) throws b0 {
        if (iOException instanceof SocketTimeoutException) {
            return new b("socket", new z());
        }
        if (iOException instanceof MalformedURLException) {
            throw new com.mbridge.msdk.tracker.network.a("Bad URL " + tVar.t());
        } else if (gVar != null) {
            int d = gVar.d();
            c0.c("Unexpected response code %d for %s", Integer.valueOf(d), tVar.t());
            if (bArr != null) {
                int i = d;
                byte[] bArr2 = bArr;
                q qVar = new q(i, bArr2, false, SystemClock.elapsedRealtime() - j, gVar.c());
                if (d < 400 || d > 499) {
                    y yVar = new y(qVar);
                    yVar.a(d);
                    if (d >= 500 && d <= 599 && tVar.B()) {
                        return new b(jn.a, yVar);
                    }
                    throw yVar;
                }
                d dVar = new d(qVar);
                dVar.a(d);
                throw dVar;
            }
            o oVar = new o();
            oVar.a(d);
            return new b("network", oVar);
        } else if (tVar.A()) {
            return new b("connection", new r());
        } else {
            throw new r(iOException);
        }
    }
}
