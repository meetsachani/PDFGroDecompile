package com.mbridge.msdk.thrid.okhttp.internal.http;

import com.ironsource.dc;
import com.ironsource.ko;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.d;
import com.mbridge.msdk.thrid.okhttp.internal.connection.c;
import com.mbridge.msdk.thrid.okhttp.internal.connection.e;
import com.mbridge.msdk.thrid.okhttp.internal.connection.g;
import com.mbridge.msdk.thrid.okhttp.internal.http2.a;
import com.mbridge.msdk.thrid.okhttp.n;
import com.mbridge.msdk.thrid.okhttp.q;
import com.mbridge.msdk.thrid.okhttp.r;
import com.mbridge.msdk.thrid.okhttp.t;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.x;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.thrid.okhttp.z;
import java.io.Closeable;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InterruptedIOException;
import java.net.ProtocolException;
import java.net.Proxy;
import java.net.SocketTimeoutException;
import java.security.cert.CertificateException;
import javax.net.ssl.HostnameVerifier;
import javax.net.ssl.SSLHandshakeException;
import javax.net.ssl.SSLPeerUnverifiedException;
import javax.net.ssl.SSLSocketFactory;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class j implements r {
    private final t a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f5927b;
    private volatile g c;
    private Object d;
    private volatile boolean e;

    public j(t tVar, boolean z) {
        this.a = tVar;
        this.f5927b = z;
    }

    public void a() {
        this.e = true;
        g gVar = this.c;
        if (gVar != null) {
            gVar.a();
        }
    }

    public boolean b() {
        return this.e;
    }

    public void a(Object obj) {
        this.d = obj;
    }

    public y a(r.a aVar) throws IOException {
        w d2 = aVar.d();
        g gVar = (g) aVar;
        d e2 = gVar.e();
        n g = gVar.g();
        g gVar2 = new g(this.a.f(), a(d2.g()), e2, g, this.d);
        this.c = gVar2;
        int i = 0;
        y yVar = null;
        while (!this.e) {
            try {
                y a2 = gVar.a(d2, gVar2, (c) null, (c) null);
                if (yVar != null) {
                    a2 = a2.o().d(yVar.o().a((z) null).a()).a();
                }
                try {
                    w a3 = a(a2, gVar2.h());
                    if (a3 == null) {
                        gVar2.f();
                        return a2;
                    }
                    com.mbridge.msdk.thrid.okhttp.internal.c.a((Closeable) a2.d());
                    int i2 = i + 1;
                    if (i2 <= 20) {
                        a3.a();
                        if (!a(a2, a3.g())) {
                            gVar2.f();
                            gVar2 = new g(this.a.f(), a(a3.g()), e2, g, this.d);
                            this.c = gVar2;
                        } else if (gVar2.b() != null) {
                            throw new IllegalStateException("Closing the body of " + a2 + " didn't close its backing stream. Bad interceptor?");
                        }
                        yVar = a2;
                        d2 = a3;
                        i = i2;
                    } else {
                        gVar2.f();
                        throw new ProtocolException(C2371HISPj7KHQ7.cWbN6pumKk(i2, "Too many follow-up requests: "));
                    }
                } catch (IOException e3) {
                    gVar2.f();
                    throw e3;
                }
            } catch (e e4) {
                if (!a(e4.b(), gVar2, false, d2)) {
                    throw e4.a();
                }
            } catch (IOException e5) {
                if (!a(e5, gVar2, !(e5 instanceof a), d2)) {
                    throw e5;
                }
            } catch (Throwable th) {
                gVar2.a((IOException) null);
                gVar2.f();
                throw th;
            }
        }
        gVar2.f();
        throw new IOException("Canceled");
    }

    private com.mbridge.msdk.thrid.okhttp.a a(q qVar) {
        com.mbridge.msdk.thrid.okhttp.e eVar;
        HostnameVerifier hostnameVerifier;
        SSLSocketFactory sSLSocketFactory;
        if (qVar.h()) {
            sSLSocketFactory = this.a.B();
            hostnameVerifier = this.a.o();
            eVar = this.a.c();
        } else {
            sSLSocketFactory = null;
            hostnameVerifier = null;
            eVar = null;
        }
        return new com.mbridge.msdk.thrid.okhttp.a(qVar.g(), qVar.j(), this.a.k(), this.a.A(), sSLSocketFactory, hostnameVerifier, eVar, this.a.w(), this.a.v(), this.a.u(), this.a.g(), this.a.x());
    }

    private boolean a(IOException iOException, g gVar, boolean z, w wVar) {
        gVar.a(iOException);
        if (!this.a.z()) {
            return false;
        }
        if ((!z || !a(iOException, wVar)) && a(iOException, z) && gVar.d()) {
            return true;
        }
        return false;
    }

    private boolean a(IOException iOException, w wVar) {
        wVar.a();
        return iOException instanceof FileNotFoundException;
    }

    private boolean a(IOException iOException, boolean z) {
        if (iOException instanceof ProtocolException) {
            return false;
        }
        if (iOException instanceof InterruptedIOException) {
            if (!(iOException instanceof SocketTimeoutException) || z) {
                return false;
            }
            return true;
        } else if ((!(iOException instanceof SSLHandshakeException) || !(iOException.getCause() instanceof CertificateException)) && !(iOException instanceof SSLPeerUnverifiedException)) {
            return true;
        } else {
            return false;
        }
    }

    private w a(y yVar, a0 a0Var) throws IOException {
        String b2;
        q e2;
        if (yVar != null) {
            int k = yVar.k();
            String e3 = yVar.r().e();
            x xVar = null;
            if (k == 307 || k == 308) {
                if (!e3.equals(ko.a) && !e3.equals("HEAD")) {
                    return null;
                }
            } else if (k == 401) {
                return this.a.a().a(a0Var, yVar);
            } else {
                if (k != 503) {
                    if (k != 407) {
                        if (k != 408) {
                            switch (k) {
                                case NOTICE_VALUE:
                                case MRAID_ERROR_VALUE:
                                case INVALID_IFA_STATUS_VALUE:
                                case 303:
                                    break;
                                default:
                                    return null;
                            }
                        } else if (!this.a.z()) {
                            return null;
                        } else {
                            yVar.r().a();
                            if ((yVar.p() == null || yVar.p().k() != 408) && a(yVar, 0) <= 0) {
                                return yVar.r();
                            }
                            return null;
                        }
                    } else if (a0Var.b().type() == Proxy.Type.HTTP) {
                        return this.a.w().a(a0Var, yVar);
                    } else {
                        throw new ProtocolException("Received HTTP_PROXY_AUTH (407) code while not using proxy");
                    }
                } else if ((yVar.p() == null || yVar.p().k() != 503) && a(yVar, Integer.MAX_VALUE) == 0) {
                    return yVar.r();
                } else {
                    return null;
                }
            }
            if (!this.a.m() || (b2 = yVar.b("Location")) == null || (e2 = yVar.r().g().e(b2)) == null) {
                return null;
            }
            if (!e2.l().equals(yVar.r().g().l()) && !this.a.n()) {
                return null;
            }
            w.a f = yVar.r().f();
            if (f.a(e3)) {
                boolean c2 = f.c(e3);
                if (f.b(e3)) {
                    f.a(ko.a, (x) null);
                } else {
                    if (c2) {
                        xVar = yVar.r().a();
                    }
                    f.a(e3, xVar);
                }
                if (!c2) {
                    f.a("Transfer-Encoding");
                    f.a("Content-Length");
                    f.a(dc.K);
                }
            }
            if (!a(yVar, e2)) {
                f.a("Authorization");
            }
            return f.a(e2).a();
        }
        throw new IllegalStateException();
    }

    private int a(y yVar, int i) {
        String b2 = yVar.b("Retry-After");
        if (b2 == null) {
            return i;
        }
        if (b2.matches("\\d+")) {
            return Integer.valueOf(b2).intValue();
        }
        return Integer.MAX_VALUE;
    }

    private boolean a(y yVar, q qVar) {
        q g = yVar.r().g();
        return g.g().equals(qVar.g()) && g.j() == qVar.j() && g.l().equals(qVar.l());
    }
}
