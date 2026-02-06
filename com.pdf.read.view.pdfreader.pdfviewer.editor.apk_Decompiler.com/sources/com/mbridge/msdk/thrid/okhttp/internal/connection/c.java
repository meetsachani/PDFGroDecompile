package com.mbridge.msdk.thrid.okhttp.internal.connection;

import com.mbridge.msdk.foundation.download.Command;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.h;
import com.mbridge.msdk.thrid.okhttp.internal.http1.a;
import com.mbridge.msdk.thrid.okhttp.internal.http2.b;
import com.mbridge.msdk.thrid.okhttp.internal.http2.f;
import com.mbridge.msdk.thrid.okhttp.internal.http2.g;
import com.mbridge.msdk.thrid.okhttp.internal.http2.i;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okio.d;
import com.mbridge.msdk.thrid.okio.e;
import com.mbridge.msdk.thrid.okio.l;
import com.mbridge.msdk.thrid.okio.s;
import java.io.IOException;
import java.lang.ref.Reference;
import java.net.ConnectException;
import java.net.Proxy;
import java.net.Socket;
import java.net.SocketException;
import java.net.SocketTimeoutException;
import java.security.cert.X509Certificate;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import javax.net.ssl.SSLPeerUnverifiedException;

public final class c extends g.j implements com.mbridge.msdk.thrid.okhttp.g {

    /* renamed from: b  reason: collision with root package name */
    private final h f5917b;
    private final a0 c;
    private Socket d;
    private Socket e;
    private o f;
    private u g;
    private g h;
    private e i;
    private d j;
    public boolean k;
    public int l;
    public int m = 1;
    public final List<Reference<g>> n = new ArrayList();
    public long o = Long.MAX_VALUE;

    public c(h hVar, a0 a0Var) {
        this.f5917b = hVar;
        this.c = a0Var;
    }

    private w e() throws IOException {
        w a = new w.a().a(this.c.a().k()).a("CONNECT", (x) null).b("Host", com.mbridge.msdk.thrid.okhttp.internal.c.a(this.c.a().k(), true)).b("Proxy-Connection", "Keep-Alive").b(Command.HTTP_HEADER_USER_AGENT, com.mbridge.msdk.thrid.okhttp.internal.d.a()).a();
        w a2 = this.c.a().g().a(this.c, new y.a().a(a).a(u.HTTP_1_1).a(407).a("Preemptive Authenticate").a(com.mbridge.msdk.thrid.okhttp.internal.c.c).b(-1).a(-1).b("Proxy-Authenticate", "OkHttp-Preemptive").a());
        return a2 != null ? a2 : a;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0082 A[Catch:{ IOException -> 0x009d }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x00a5  */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00ce  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00db  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(int r17, int r18, int r19, int r20, boolean r21, com.mbridge.msdk.thrid.okhttp.d r22, com.mbridge.msdk.thrid.okhttp.n r23) {
        /*
            r16 = this;
            r7 = r16
            r8 = r22
            r9 = r23
            com.mbridge.msdk.thrid.okhttp.u r0 = r7.g
            if (r0 != 0) goto L_0x0144
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c
            com.mbridge.msdk.thrid.okhttp.a r0 = r0.a()
            java.util.List r0 = r0.b()
            com.mbridge.msdk.thrid.okhttp.internal.connection.b r10 = new com.mbridge.msdk.thrid.okhttp.internal.connection.b
            r10.<init>(r0)
            com.mbridge.msdk.thrid.okhttp.a0 r1 = r7.c
            com.mbridge.msdk.thrid.okhttp.a r1 = r1.a()
            javax.net.ssl.SSLSocketFactory r1 = r1.j()
            if (r1 != 0) goto L_0x0066
            com.mbridge.msdk.thrid.okhttp.i r1 = com.mbridge.msdk.thrid.okhttp.i.j
            boolean r0 = r0.contains(r1)
            if (r0 == 0) goto L_0x0059
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c
            com.mbridge.msdk.thrid.okhttp.a r0 = r0.a()
            com.mbridge.msdk.thrid.okhttp.q r0 = r0.k()
            java.lang.String r0 = r0.g()
            com.mbridge.msdk.thrid.okhttp.internal.platform.g r1 = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d()
            boolean r1 = r1.b((java.lang.String) r0)
            if (r1 == 0) goto L_0x0046
            goto L_0x0078
        L_0x0046:
            com.mbridge.msdk.thrid.okhttp.internal.connection.e r1 = new com.mbridge.msdk.thrid.okhttp.internal.connection.e
            java.net.UnknownServiceException r2 = new java.net.UnknownServiceException
            java.lang.String r3 = "CLEARTEXT communication to "
            java.lang.String r4 = " not permitted by network security policy"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.OooO00o(r3, r0, r4)
            r2.<init>(r0)
            r1.<init>(r2)
            throw r1
        L_0x0059:
            com.mbridge.msdk.thrid.okhttp.internal.connection.e r0 = new com.mbridge.msdk.thrid.okhttp.internal.connection.e
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "CLEARTEXT communication not enabled for client"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x0066:
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c
            com.mbridge.msdk.thrid.okhttp.a r0 = r0.a()
            java.util.List r0 = r0.e()
            com.mbridge.msdk.thrid.okhttp.u r1 = com.mbridge.msdk.thrid.okhttp.u.H2_PRIOR_KNOWLEDGE
            boolean r0 = r0.contains(r1)
            if (r0 != 0) goto L_0x0137
        L_0x0078:
            r11 = 0
            r12 = r11
        L_0x007a:
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c     // Catch:{ IOException -> 0x009d }
            boolean r0 = r0.c()     // Catch:{ IOException -> 0x009d }
            if (r0 == 0) goto L_0x00a5
            r1 = r16
            r2 = r17
            r3 = r18
            r4 = r19
            r5 = r22
            r6 = r23
            r1.a(r2, r3, r4, r5, r6)     // Catch:{ IOException -> 0x009d }
            java.net.Socket r0 = r7.d     // Catch:{ IOException -> 0x009d }
            if (r0 != 0) goto L_0x0096
            goto L_0x00c1
        L_0x0096:
            r13 = r17
            r14 = r18
        L_0x009a:
            r15 = r20
            goto L_0x00ad
        L_0x009d:
            r0 = move-exception
            r13 = r17
            r14 = r18
        L_0x00a2:
            r15 = r20
            goto L_0x00f4
        L_0x00a5:
            r13 = r17
            r14 = r18
            r7.a((int) r13, (int) r14, (com.mbridge.msdk.thrid.okhttp.d) r8, (com.mbridge.msdk.thrid.okhttp.n) r9)     // Catch:{ IOException -> 0x00f2 }
            goto L_0x009a
        L_0x00ad:
            r7.a((com.mbridge.msdk.thrid.okhttp.internal.connection.b) r10, (int) r15, (com.mbridge.msdk.thrid.okhttp.d) r8, (com.mbridge.msdk.thrid.okhttp.n) r9)     // Catch:{ IOException -> 0x00f0 }
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c     // Catch:{ IOException -> 0x00f0 }
            java.net.InetSocketAddress r0 = r0.d()     // Catch:{ IOException -> 0x00f0 }
            com.mbridge.msdk.thrid.okhttp.a0 r1 = r7.c     // Catch:{ IOException -> 0x00f0 }
            java.net.Proxy r1 = r1.b()     // Catch:{ IOException -> 0x00f0 }
            com.mbridge.msdk.thrid.okhttp.u r2 = r7.g     // Catch:{ IOException -> 0x00f0 }
            r9.connectEnd(r8, r0, r1, r2)     // Catch:{ IOException -> 0x00f0 }
        L_0x00c1:
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c
            boolean r0 = r0.c()
            if (r0 == 0) goto L_0x00db
            java.net.Socket r0 = r7.d
            if (r0 == 0) goto L_0x00ce
            goto L_0x00db
        L_0x00ce:
            java.net.ProtocolException r0 = new java.net.ProtocolException
            java.lang.String r1 = "Too many tunnel connections attempted: 21"
            r0.<init>(r1)
            com.mbridge.msdk.thrid.okhttp.internal.connection.e r1 = new com.mbridge.msdk.thrid.okhttp.internal.connection.e
            r1.<init>(r0)
            throw r1
        L_0x00db:
            com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = r7.h
            if (r0 == 0) goto L_0x00ef
            com.mbridge.msdk.thrid.okhttp.h r1 = r7.f5917b
            monitor-enter(r1)
            com.mbridge.msdk.thrid.okhttp.internal.http2.g r0 = r7.h     // Catch:{ all -> 0x00ec }
            int r0 = r0.k()     // Catch:{ all -> 0x00ec }
            r7.m = r0     // Catch:{ all -> 0x00ec }
            monitor-exit(r1)     // Catch:{ all -> 0x00ec }
            goto L_0x00ef
        L_0x00ec:
            r0 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00ec }
            throw r0
        L_0x00ef:
            return
        L_0x00f0:
            r0 = move-exception
            goto L_0x00f4
        L_0x00f2:
            r0 = move-exception
            goto L_0x00a2
        L_0x00f4:
            java.net.Socket r1 = r7.e
            com.mbridge.msdk.thrid.okhttp.internal.c.a((java.net.Socket) r1)
            java.net.Socket r1 = r7.d
            com.mbridge.msdk.thrid.okhttp.internal.c.a((java.net.Socket) r1)
            r7.e = r11
            r7.d = r11
            r7.i = r11
            r7.j = r11
            r7.f = r11
            r7.g = r11
            r7.h = r11
            com.mbridge.msdk.thrid.okhttp.a0 r1 = r7.c
            java.net.InetSocketAddress r3 = r1.d()
            com.mbridge.msdk.thrid.okhttp.a0 r1 = r7.c
            java.net.Proxy r4 = r1.b()
            r5 = 0
            r1 = r23
            r2 = r22
            r6 = r0
            r1.connectFailed(r2, r3, r4, r5, r6)
            if (r12 != 0) goto L_0x0129
            com.mbridge.msdk.thrid.okhttp.internal.connection.e r12 = new com.mbridge.msdk.thrid.okhttp.internal.connection.e
            r12.<init>(r0)
            goto L_0x012c
        L_0x0129:
            r12.a(r0)
        L_0x012c:
            if (r21 == 0) goto L_0x0136
            boolean r0 = r10.a((java.io.IOException) r0)
            if (r0 == 0) goto L_0x0136
            goto L_0x007a
        L_0x0136:
            throw r12
        L_0x0137:
            com.mbridge.msdk.thrid.okhttp.internal.connection.e r0 = new com.mbridge.msdk.thrid.okhttp.internal.connection.e
            java.net.UnknownServiceException r1 = new java.net.UnknownServiceException
            java.lang.String r2 = "H2_PRIOR_KNOWLEDGE cannot be used with HTTPS"
            r1.<init>(r2)
            r0.<init>(r1)
            throw r0
        L_0x0144:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "already connected"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.c.a(int, int, int, int, boolean, com.mbridge.msdk.thrid.okhttp.d, com.mbridge.msdk.thrid.okhttp.n):void");
    }

    public o b() {
        return this.f;
    }

    public a0 c() {
        return this.c;
    }

    public void d() {
        com.mbridge.msdk.thrid.okhttp.internal.c.a(this.d);
    }

    public boolean f() {
        return this.h != null;
    }

    public Socket g() {
        return this.e;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("Connection{");
        sb.append(this.c.a().k().g());
        sb.append(":");
        sb.append(this.c.a().k().j());
        sb.append(", proxy=");
        sb.append(this.c.b());
        sb.append(" hostAddress=");
        sb.append(this.c.d());
        sb.append(" cipherSuite=");
        o oVar = this.f;
        sb.append(oVar != null ? oVar.a() : "none");
        sb.append(" protocol=");
        sb.append(this.g);
        sb.append('}');
        return sb.toString();
    }

    private void a(int i2, int i3, int i4, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws IOException {
        w e2 = e();
        q g2 = e2.g();
        int i5 = 0;
        while (i5 < 21) {
            a(i2, i3, dVar, nVar);
            e2 = a(i3, i4, e2, g2);
            if (e2 != null) {
                com.mbridge.msdk.thrid.okhttp.internal.c.a(this.d);
                this.d = null;
                this.j = null;
                this.i = null;
                nVar.connectEnd(dVar, this.c.d(), this.c.b(), (u) null);
                i5++;
            } else {
                return;
            }
        }
    }

    private void a(int i2, int i3, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws IOException {
        Proxy b2 = this.c.b();
        this.d = (b2.type() == Proxy.Type.DIRECT || b2.type() == Proxy.Type.HTTP) ? this.c.a().i().createSocket() : new Socket(b2);
        nVar.connectStart(dVar, this.c.d(), b2);
        this.d.setSoTimeout(i3);
        try {
            com.mbridge.msdk.thrid.okhttp.internal.platform.g.d().a(this.d, this.c.d(), i2);
            try {
                this.i = l.a(l.b(this.d));
                this.j = l.a(l.a(this.d));
            } catch (NullPointerException e2) {
                if ("throw with null exception".equals(e2.getMessage())) {
                    throw new IOException(e2);
                }
            }
        } catch (ConnectException e3) {
            ConnectException connectException = new ConnectException("Failed to connect to " + this.c.d());
            connectException.initCause(e3);
            throw connectException;
        }
    }

    private void a(b bVar, int i2, com.mbridge.msdk.thrid.okhttp.d dVar, n nVar) throws IOException {
        if (this.c.a().j() == null) {
            List<u> e2 = this.c.a().e();
            u uVar = u.H2_PRIOR_KNOWLEDGE;
            if (e2.contains(uVar)) {
                this.e = this.d;
                this.g = uVar;
                a(i2);
                return;
            }
            this.e = this.d;
            this.g = u.HTTP_1_1;
            return;
        }
        nVar.secureConnectStart(dVar);
        a(bVar);
        nVar.secureConnectEnd(dVar, this.f);
        if (this.g == u.HTTP_2) {
            a(i2);
        }
    }

    private void a(int i2) throws IOException {
        this.e.setSoTimeout(0);
        g a = new g.h(true).a(this.e, this.c.a().k().g(), this.i, this.j).a((g.j) this).a(i2).a();
        this.h = a;
        a.m();
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v0, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v1, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v2, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v3, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v4, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v5, resolved type: java.lang.String} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v11, resolved type: javax.net.ssl.SSLSocket} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v12, resolved type: java.lang.String} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x0132 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0138 A[Catch:{ all -> 0x0129 }] */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x013b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.mbridge.msdk.thrid.okhttp.internal.connection.b r8) throws java.io.IOException {
        /*
            r7 = this;
            com.mbridge.msdk.thrid.okhttp.a0 r0 = r7.c
            com.mbridge.msdk.thrid.okhttp.a r0 = r0.a()
            javax.net.ssl.SSLSocketFactory r1 = r0.j()
            r2 = 0
            java.net.Socket r3 = r7.d     // Catch:{ AssertionError -> 0x012b }
            com.mbridge.msdk.thrid.okhttp.q r4 = r0.k()     // Catch:{ AssertionError -> 0x012b }
            java.lang.String r4 = r4.g()     // Catch:{ AssertionError -> 0x012b }
            com.mbridge.msdk.thrid.okhttp.q r5 = r0.k()     // Catch:{ AssertionError -> 0x012b }
            int r5 = r5.j()     // Catch:{ AssertionError -> 0x012b }
            r6 = 1
            java.net.Socket r1 = r1.createSocket(r3, r4, r5, r6)     // Catch:{ AssertionError -> 0x012b }
            javax.net.ssl.SSLSocket r1 = (javax.net.ssl.SSLSocket) r1     // Catch:{ AssertionError -> 0x012b }
            com.mbridge.msdk.thrid.okhttp.i r8 = r8.a((javax.net.ssl.SSLSocket) r1)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            boolean r3 = r8.c()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            if (r3 == 0) goto L_0x004a
            com.mbridge.msdk.thrid.okhttp.internal.platform.g r3 = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.q r4 = r0.k()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r4 = r4.g()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.util.List r5 = r0.e()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r3.a((javax.net.ssl.SSLSocket) r1, (java.lang.String) r4, (java.util.List<com.mbridge.msdk.thrid.okhttp.u>) r5)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            goto L_0x004a
        L_0x0042:
            r8 = move-exception
            r2 = r1
            goto L_0x0139
        L_0x0046:
            r8 = move-exception
            r2 = r1
            goto L_0x012c
        L_0x004a:
            r1.startHandshake()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            javax.net.ssl.SSLSession r3 = r1.getSession()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.o r4 = com.mbridge.msdk.thrid.okhttp.o.a(r3)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            javax.net.ssl.HostnameVerifier r5 = r0.d()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.q r6 = r0.k()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r6 = r6.g()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            boolean r3 = r5.verify(r6, r3)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            if (r3 != 0) goto L_0x00db
            java.util.List r8 = r4.b()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            boolean r2 = r8.isEmpty()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r3 = "Hostname "
            if (r2 != 0) goto L_0x00bc
            r2 = 0
            java.lang.Object r8 = r8.get(r2)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.security.cert.X509Certificate r8 = (java.security.cert.X509Certificate) r8     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            javax.net.ssl.SSLPeerUnverifiedException r2 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r4.<init>(r3)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.q r0 = r0.k()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = r0.g()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = " not verified:\n    certificate: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = com.mbridge.msdk.thrid.okhttp.e.a((java.security.cert.Certificate) r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = "\n    DN: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.security.Principal r0 = r8.getSubjectDN()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = r0.getName()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = "\n    subjectAltNames: "
            r4.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.util.List r8 = com.mbridge.msdk.thrid.okhttp.internal.tls.d.a(r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r4.append(r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r8 = r4.toString()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r2.<init>(r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            throw r2     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
        L_0x00bc:
            javax.net.ssl.SSLPeerUnverifiedException r8 = new javax.net.ssl.SSLPeerUnverifiedException     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r2.<init>(r3)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.q r0 = r0.k()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = r0.g()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r2.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = " not verified (no certificates)"
            r2.append(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = r2.toString()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r8.<init>(r0)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            throw r8     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
        L_0x00db:
            com.mbridge.msdk.thrid.okhttp.e r3 = r0.a()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.q r0 = r0.k()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r0 = r0.g()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.util.List r5 = r4.b()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r3.a(r0, r5)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            boolean r8 = r8.c()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            if (r8 == 0) goto L_0x00fc
            com.mbridge.msdk.thrid.okhttp.internal.platform.g r8 = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d()     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.lang.String r2 = r8.b((javax.net.ssl.SSLSocket) r1)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
        L_0x00fc:
            r7.e = r1     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okio.s r8 = com.mbridge.msdk.thrid.okio.l.b(r1)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okio.e r8 = com.mbridge.msdk.thrid.okio.l.a((com.mbridge.msdk.thrid.okio.s) r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r7.i = r8     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            java.net.Socket r8 = r7.e     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okio.r r8 = com.mbridge.msdk.thrid.okio.l.a((java.net.Socket) r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okio.d r8 = com.mbridge.msdk.thrid.okio.l.a((com.mbridge.msdk.thrid.okio.r) r8)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r7.j = r8     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            r7.f = r4     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            if (r2 == 0) goto L_0x011d
            com.mbridge.msdk.thrid.okhttp.u r8 = com.mbridge.msdk.thrid.okhttp.u.a(r2)     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            goto L_0x011f
        L_0x011d:
            com.mbridge.msdk.thrid.okhttp.u r8 = com.mbridge.msdk.thrid.okhttp.u.HTTP_1_1     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
        L_0x011f:
            r7.g = r8     // Catch:{ AssertionError -> 0x0046, all -> 0x0042 }
            com.mbridge.msdk.thrid.okhttp.internal.platform.g r8 = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d()
            r8.a((javax.net.ssl.SSLSocket) r1)
            return
        L_0x0129:
            r8 = move-exception
            goto L_0x0139
        L_0x012b:
            r8 = move-exception
        L_0x012c:
            boolean r0 = com.mbridge.msdk.thrid.okhttp.internal.c.a((java.lang.AssertionError) r8)     // Catch:{ all -> 0x0129 }
            if (r0 == 0) goto L_0x0138
            java.io.IOException r0 = new java.io.IOException     // Catch:{ all -> 0x0129 }
            r0.<init>(r8)     // Catch:{ all -> 0x0129 }
            throw r0     // Catch:{ all -> 0x0129 }
        L_0x0138:
            throw r8     // Catch:{ all -> 0x0129 }
        L_0x0139:
            if (r2 == 0) goto L_0x0142
            com.mbridge.msdk.thrid.okhttp.internal.platform.g r0 = com.mbridge.msdk.thrid.okhttp.internal.platform.g.d()
            r0.a((javax.net.ssl.SSLSocket) r2)
        L_0x0142:
            com.mbridge.msdk.thrid.okhttp.internal.c.a((java.net.Socket) r2)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.thrid.okhttp.internal.connection.c.a(com.mbridge.msdk.thrid.okhttp.internal.connection.b):void");
    }

    private w a(int i2, int i3, w wVar, q qVar) throws IOException {
        String str = "CONNECT " + com.mbridge.msdk.thrid.okhttp.internal.c.a(qVar, true) + " HTTP/1.1";
        while (true) {
            a aVar = new a((t) null, (g) null, this.i, this.j);
            TimeUnit timeUnit = TimeUnit.MILLISECONDS;
            this.i.b().a((long) i2, timeUnit);
            this.j.b().a((long) i3, timeUnit);
            aVar.a(wVar.c(), str);
            aVar.a();
            y a = aVar.a(false).a(wVar).a();
            long a2 = com.mbridge.msdk.thrid.okhttp.internal.http.e.a(a);
            if (a2 == -1) {
                a2 = 0;
            }
            s b2 = aVar.b(a2);
            com.mbridge.msdk.thrid.okhttp.internal.c.b(b2, Integer.MAX_VALUE, timeUnit);
            b2.close();
            int k2 = a.k();
            if (k2 != 200) {
                if (k2 == 407) {
                    w a3 = this.c.a().g().a(this.c, a);
                    if (a3 == null) {
                        throw new IOException("Failed to authenticate with proxy");
                    } else if ("close".equalsIgnoreCase(a.b("Connection"))) {
                        return a3;
                    } else {
                        wVar = a3;
                    }
                } else {
                    throw new IOException("Unexpected response code for CONNECT: " + a.k());
                }
            } else if (this.i.a().f() && this.j.a().f()) {
                return null;
            } else {
                throw new IOException("TLS tunnel buffered too many bytes!");
            }
        }
    }

    public boolean a(com.mbridge.msdk.thrid.okhttp.a aVar, a0 a0Var) {
        Proxy.Type type;
        if (this.n.size() >= this.m || this.k || !com.mbridge.msdk.thrid.okhttp.internal.a.a.a(this.c.a(), aVar)) {
            return false;
        }
        if (aVar.k().g().equals(c().a().k().g())) {
            return true;
        }
        if (this.h == null || a0Var == null || a0Var.b().type() != (type = Proxy.Type.DIRECT) || this.c.b().type() != type || !this.c.d().equals(a0Var.d()) || a0Var.a().d() != com.mbridge.msdk.thrid.okhttp.internal.tls.d.a || !a(aVar.k())) {
            return false;
        }
        try {
            aVar.a().a(aVar.k().g(), b().b());
            return true;
        } catch (SSLPeerUnverifiedException unused) {
            return false;
        }
    }

    public boolean a(q qVar) {
        if (qVar.j() != this.c.a().k().j()) {
            return false;
        }
        if (qVar.g().equals(this.c.a().k().g())) {
            return true;
        }
        if (this.f == null || !com.mbridge.msdk.thrid.okhttp.internal.tls.d.a.a(qVar.g(), (X509Certificate) this.f.b().get(0))) {
            return false;
        }
        return true;
    }

    public com.mbridge.msdk.thrid.okhttp.internal.http.c a(t tVar, r.a aVar, g gVar) throws SocketException {
        if (this.h != null) {
            return new f(tVar, aVar, gVar, this.h);
        }
        this.e.setSoTimeout(aVar.b());
        TimeUnit timeUnit = TimeUnit.MILLISECONDS;
        this.i.b().a((long) aVar.b(), timeUnit);
        this.j.b().a((long) aVar.c(), timeUnit);
        return new a(tVar, gVar, this.i, this.j);
    }

    public boolean a(boolean z) {
        int soTimeout;
        if (this.e.isClosed() || this.e.isInputShutdown() || this.e.isOutputShutdown()) {
            return false;
        }
        g gVar = this.h;
        if (gVar != null) {
            return gVar.f(System.nanoTime());
        }
        if (z) {
            try {
                soTimeout = this.e.getSoTimeout();
                this.e.setSoTimeout(1);
                if (this.i.f()) {
                    this.e.setSoTimeout(soTimeout);
                    return false;
                }
                this.e.setSoTimeout(soTimeout);
                return true;
            } catch (SocketTimeoutException unused) {
            } catch (IOException unused2) {
                return false;
            } catch (Throwable th) {
                this.e.setSoTimeout(soTimeout);
                throw th;
            }
        }
        return true;
    }

    public void a(i iVar) throws IOException {
        iVar.a(b.REFUSED_STREAM);
    }

    public void a(g gVar) {
        synchronized (this.f5917b) {
            this.m = gVar.k();
        }
    }

    public u a() {
        return this.g;
    }
}
