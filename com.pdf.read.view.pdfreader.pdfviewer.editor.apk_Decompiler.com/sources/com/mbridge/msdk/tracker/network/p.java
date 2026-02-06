package com.mbridge.msdk.tracker.network;

import android.os.SystemClock;
import android.text.TextUtils;
import com.facebook.appevents.integrity.IntegrityManager;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.e4;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.same.report.c;
import com.mbridge.msdk.foundation.same.report.metrics.d;
import com.mbridge.msdk.foundation.tools.o0;
import com.mbridge.msdk.thrid.okhttp.a0;
import com.mbridge.msdk.thrid.okhttp.b0;
import com.mbridge.msdk.thrid.okhttp.g;
import com.mbridge.msdk.thrid.okhttp.o;
import com.mbridge.msdk.thrid.okhttp.u;
import com.mbridge.msdk.thrid.okhttp.w;
import com.mbridge.msdk.thrid.okhttp.y;
import com.mbridge.msdk.tracker.e;
import java.io.IOException;
import java.net.InetAddress;
import java.net.InetSocketAddress;
import java.net.Proxy;
import java.util.List;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicInteger;
import org.json.JSONException;
import org.json.JSONObject;

public class p {
    private volatile long A;
    private volatile long B;
    private volatile long C;
    private volatile long D;
    private volatile long E;
    private volatile long F;
    private volatile long G;
    private volatile long H;
    private volatile List<InetAddress> I;
    private volatile InetSocketAddress J;
    private volatile Proxy K;
    private volatile o L;
    private volatile u M;
    private volatile IOException N;
    private volatile boolean O = false;
    private volatile Exception P;
    private volatile boolean Q = false;
    private long R;
    private long S;
    private long T;
    private long U;
    protected volatile String a = "";

    /* renamed from: b  reason: collision with root package name */
    private volatile String f6020b = "";
    private volatile String c = "";
    private volatile String d = "";
    private volatile String e = "";
    private volatile long f;
    private volatile int g = -1;
    private volatile String h = "";
    private volatile int i = -1;
    private volatile String j = "un_known";
    private volatile String k = "";
    private volatile String l = "okhttp";
    private volatile boolean m = false;
    private final AtomicInteger n = new AtomicInteger(0);
    private volatile String o = "";
    private volatile long p = 0;
    private volatile long q = 0;
    private volatile long r = 0;
    private volatile long s;
    private volatile long t;
    private volatile IOException u;
    private volatile long v;
    private volatile long w;
    private volatile String x = "system";
    private volatile long y;
    private volatile long z;

    public p(String str, String str2) {
        this.j = str;
        this.k = str2;
        this.d = UUID.randomUUID().toString();
    }

    private void P() {
        try {
            JSONObject x2 = x();
            e a2 = a(x2, "m_request_end");
            if (MBridgeConstans.DEBUG) {
                o0.a("NetworkMonitor_" + H(), "request  end  monitor = " + x2.toString());
            }
            d.b().d().d(a2);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                o0.b("NetworkMonitor", "reportRequestEnd ", th);
            }
        }
    }

    private void Q() {
        try {
            JSONObject z2 = z();
            e a2 = a(z2, "m_request_start");
            if (MBridgeConstans.DEBUG) {
                o0.a("NetworkMonitor_" + H(), "request start monitor = " + z2.toString());
            }
            d.b().d().d(a2);
        } catch (Throwable th) {
            if (MBridgeConstans.DEBUG) {
                o0.b("NetworkMonitor", "reportRequestStart ", th);
            }
        }
    }

    private void T() {
        this.N = null;
        this.u = null;
        this.P = null;
        this.s = 0;
        this.t = 0;
        this.v = 0;
        this.w = 0;
        this.y = 0;
        this.z = 0;
        this.A = 0;
        this.B = 0;
        this.C = 0;
        this.D = 0;
        this.E = 0;
        this.F = 0;
        this.G = 0;
        this.H = 0;
        this.q = 0;
        this.r = 0;
        this.m = false;
        this.g = -1;
        this.i = -1;
        this.h = "";
        this.o = "";
        this.p = 0;
        this.Q = false;
    }

    private JSONObject x() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", "m_request_end");
        jSONObject.put("uuid", M());
        jSONObject.put("request_uuid", A());
        jSONObject.put("url", L());
        jSONObject.put(e4.f, I());
        jSONObject.put("timeout_connection", e());
        jSONObject.put("timeout_read", s());
        jSONObject.put("timeout_write", N());
        jSONObject.put("scene", H());
        jSONObject.put("lrid", n());
        jSONObject.put("method", o());
        jSONObject.put("adtp", b());
        jSONObject.put("http_stack", m());
        jSONObject.put("retry_count", v() - 1);
        jSONObject.put("request_wait_duration", this.f);
        jSONObject.put(IronSourceConstants.EVENTS_DURATION, j());
        jSONObject.put("request_duration", w());
        jSONObject.put("response_code", E());
        String h2 = h();
        jSONObject.put("dns_result", h2);
        jSONObject.put("dns_status", TextUtils.isEmpty(h2) ? 2 : 1);
        jSONObject.put("is_connection_acquired", O() ? 1 : 0);
        jSONObject.put(IntegrityManager.INTEGRITY_TYPE_ADDRESS, c());
        jSONObject.put("port", p());
        jSONObject.put("proxy", r());
        jSONObject.put(d9.i.C, q());
        jSONObject.put("tls_version", J());
        jSONObject.put(FirebaseAnalytics.Param.CONTENT_TYPE, f());
        int G2 = G();
        jSONObject.put("result", G2);
        if (G2 != 1) {
            jSONObject.put("error_type", l());
            jSONObject.put("reason", k());
        }
        jSONObject.put("dns_duration", g());
        jSONObject.put("connect_duration", d());
        jSONObject.put("request_header_duration", y());
        jSONObject.put("request_body_duration", t());
        jSONObject.put("request_body_size", u());
        jSONObject.put("response_header_duration", F());
        jSONObject.put("response_body_duration", C());
        jSONObject.put("response_body_size", D());
        jSONObject.put("transmission_duration", K());
        jSONObject.put("current_response_body_size", B());
        jSONObject.put("dns_type", i());
        return jSONObject;
    }

    private JSONObject z() throws JSONException {
        JSONObject jSONObject = new JSONObject();
        jSONObject.put("key", "m_request_start");
        jSONObject.put("uuid", M());
        jSONObject.put("request_uuid", A());
        jSONObject.put("lrid", n());
        jSONObject.put("url", L());
        jSONObject.put(e4.f, I());
        jSONObject.put("timeout_connection", e());
        jSONObject.put("timeout_read", s());
        jSONObject.put("timeout_write", N());
        jSONObject.put("scene", H());
        jSONObject.put("method", o());
        jSONObject.put("adtp", b());
        jSONObject.put("http_stack", m());
        jSONObject.put("retry_count", v() - 1);
        jSONObject.put("request_wait_duration", this.f);
        return jSONObject;
    }

    public String A() {
        return TextUtils.isEmpty(this.e) ? "" : this.e;
    }

    public long B() {
        return this.r;
    }

    public long C() {
        return this.H - this.G;
    }

    public long D() {
        return this.q;
    }

    public int E() {
        return this.i;
    }

    public long F() {
        return this.F - this.E;
    }

    public int G() {
        return this.g;
    }

    public String H() {
        return TextUtils.isEmpty(this.j) ? "un_known" : this.j;
    }

    public long I() {
        return this.R;
    }

    public String J() {
        if (this.L != null) {
            try {
                b0 c2 = this.L.c();
                return c2 == null ? "" : c2.a();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("NetworkMonitor", "getTlsVersion ", e2);
                }
            }
        }
        return "";
    }

    public long K() {
        return this.E - this.A;
    }

    public String L() {
        return TextUtils.isEmpty(this.a) ? "" : this.a;
    }

    public String M() {
        return TextUtils.isEmpty(this.d) ? "" : this.d;
    }

    public long N() {
        return this.U;
    }

    public boolean O() {
        return this.m;
    }

    public void R() {
        this.C = SystemClock.elapsedRealtime();
    }

    public void S() {
        this.A = SystemClock.elapsedRealtime();
    }

    public void U() {
        this.G = SystemClock.elapsedRealtime();
    }

    public void V() {
        this.E = SystemClock.elapsedRealtime();
    }

    public void W() {
    }

    public void a(String str) {
        this.c = str;
    }

    public void b(g gVar) {
    }

    public void c(String str) {
        this.x = str;
    }

    public void d(String str) {
        this.h = str;
    }

    public void e(long j2) {
        this.S = j2;
    }

    public void f(String str) {
        this.a = str;
    }

    public long g() {
        return this.w - this.v;
    }

    public String h() {
        if (this.I == null || this.I.isEmpty()) {
            return "";
        }
        StringBuilder sb = new StringBuilder();
        int i2 = 0;
        while (i2 < this.I.size()) {
            try {
                InetAddress inetAddress = this.I.get(i2);
                if (inetAddress != null) {
                    sb.append(inetAddress.getHostAddress());
                    if (i2 != this.I.size() - 1) {
                        sb.append(",");
                    }
                }
                i2++;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("NetworkMonitor", "getDnsResult ", e2);
                }
            }
        }
        return sb.toString();
    }

    public void i(long j2) {
        this.R = j2;
    }

    public void j(long j2) {
        this.U = j2;
    }

    public String k() {
        try {
            if (this.N != null) {
                String name = this.N.getClass().getName();
                String message = this.N.getMessage();
                if (!TextUtils.isEmpty(message)) {
                    return a("connection: %s ", name, message);
                }
            }
            if (this.u != null) {
                String name2 = this.u.getClass().getName();
                String message2 = this.u.getMessage();
                if (!TextUtils.isEmpty(message2)) {
                    return a("call: %s ", name2, message2);
                }
            }
            if (this.P == null) {
                return "un_known";
            }
            String name3 = this.P.getClass().getName();
            String message3 = this.P.getMessage();
            return !TextUtils.isEmpty(message3) ? a("error: %s ", name3, message3) : "un_known";
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return "un_known";
            }
            o0.b("NetworkMonitor", "getError ", e2);
            return "un_known";
        }
    }

    public String l() {
        return this.h;
    }

    public String m() {
        return this.l;
    }

    public String n() {
        return TextUtils.isEmpty(this.f6020b) ? "" : this.f6020b;
    }

    public String o() {
        return TextUtils.isEmpty(this.k) ? "" : this.k;
    }

    public int p() {
        if (this.J != null) {
            return this.J.getPort();
        }
        return -1;
    }

    public String q() {
        return this.M != null ? this.M.toString() : "";
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0006, code lost:
        r0 = r2.K.type();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String r() {
        /*
            r2 = this;
            java.net.Proxy r0 = r2.K
            java.lang.String r1 = ""
            if (r0 == 0) goto L_0x0014
            java.net.Proxy r0 = r2.K
            java.net.Proxy$Type r0 = r0.type()
            if (r0 != 0) goto L_0x000f
            return r1
        L_0x000f:
            java.lang.String r0 = r0.toString()
            return r0
        L_0x0014:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.tracker.network.p.r():java.lang.String");
    }

    public long s() {
        return this.T;
    }

    public long t() {
        return this.D - this.C;
    }

    public long u() {
        return this.p;
    }

    public int v() {
        return this.n.getAndAdd(0);
    }

    public long w() {
        return this.t - this.s;
    }

    public long y() {
        return this.B - this.A;
    }

    public void a(com.mbridge.msdk.thrid.okhttp.d dVar) {
        this.s = SystemClock.elapsedRealtime();
    }

    public String b() {
        return TextUtils.isEmpty(this.c) ? "" : this.c;
    }

    public String c() {
        if (this.J != null) {
            try {
                InetAddress address = this.J.getAddress();
                if (address == null) {
                    return "";
                }
                String hostAddress = address.getHostAddress();
                if (TextUtils.isEmpty(hostAddress)) {
                    return "";
                }
                return hostAddress;
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("NetworkMonitor", "getAddress ", e2);
                }
            }
        }
        return "";
    }

    public long d() {
        return this.z - this.y;
    }

    public long e() {
        return this.S;
    }

    public void f(long j2) {
        this.T = j2;
    }

    public void g(long j2) {
        this.p = j2;
    }

    public String i() {
        return TextUtils.isEmpty(this.x) ? "system" : this.x;
    }

    public long j() {
        return (this.t - this.s) + this.f;
    }

    public void a() {
        this.v = SystemClock.elapsedRealtime();
    }

    public void b(int i2) {
        this.i = i2;
    }

    public void d(long j2) {
        this.H = SystemClock.elapsedRealtime();
    }

    public void e(String str) {
        this.f6020b = str;
    }

    public String f() {
        return com.mbridge.msdk.foundation.same.d.a(this.o);
    }

    public void a(List<InetAddress> list) {
        this.w = SystemClock.elapsedRealtime();
        this.I = list;
    }

    public void b(long j2) {
        this.D = SystemClock.elapsedRealtime();
    }

    public void b(String str) {
        this.o = str;
    }

    public void a(InetSocketAddress inetSocketAddress, Proxy proxy) {
        this.y = SystemClock.elapsedRealtime();
        this.J = inetSocketAddress;
        this.K = proxy;
        this.O = true;
    }

    public void c(long j2) {
        this.r = j2;
    }

    public void a(o oVar) {
        this.L = oVar;
    }

    public void a(u uVar, IOException iOException) {
        this.z = SystemClock.elapsedRealtime();
        this.M = uVar;
        this.N = iOException;
    }

    public void h(long j2) {
        this.q = j2;
    }

    public void a(g gVar) {
        this.m = !this.O;
        if (this.m && gVar != null) {
            try {
                this.M = gVar.a();
                a0 c2 = gVar.c();
                if (c2 != null) {
                    this.J = c2.d();
                    this.K = c2.b();
                }
                this.L = gVar.b();
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    o0.b("NetworkMonitor", "connectionAcquired ", e2);
                }
            }
        }
    }

    public void a(w wVar) {
        this.B = SystemClock.elapsedRealtime();
    }

    public void a(y yVar) {
        this.F = SystemClock.elapsedRealtime();
        if (yVar != null) {
            try {
                com.mbridge.msdk.thrid.okhttp.p m2 = yVar.m();
                if (m2 != null) {
                    String b2 = m2.b(dc.K);
                    if (TextUtils.isEmpty(b2)) {
                        b2 = "";
                    }
                    b(b2);
                }
            } catch (Exception e2) {
                b("unknown");
                if (MBridgeConstans.DEBUG) {
                    o0.b("NetworkMonitor", "responseHeadersEnd ", e2);
                }
            }
        }
    }

    public void a(IOException iOException) {
        long elapsedRealtime = SystemClock.elapsedRealtime();
        this.t = elapsedRealtime;
        this.u = iOException;
        a(iOException, elapsedRealtime);
    }

    private void a(IOException iOException, long j2) {
        if (iOException != null) {
            if (this.v == 0) {
                this.v = j2;
            }
            if (this.w == 0) {
                this.w = j2;
            }
            if (this.y == 0) {
                this.y = j2;
            }
            if (this.z == 0) {
                this.z = j2;
            }
            if (this.A == 0) {
                this.A = j2;
            }
            if (this.B == 0) {
                this.B = j2;
            }
            if (this.C == 0) {
                this.C = j2;
            }
            if (this.D == 0) {
                this.D = j2;
            }
            if (this.E == 0) {
                this.E = j2;
            }
            if (this.F == 0) {
                this.F = j2;
            }
            if (this.G == 0) {
                this.G = j2;
            }
            if (this.H == 0) {
                this.H = j2;
            }
        }
    }

    private static String a(String str, String str2, String str3) {
        StringBuilder sb = new StringBuilder();
        if (TextUtils.isEmpty(str2)) {
            str2 = "IOException";
        }
        sb.append(String.format(str, new Object[]{str2}));
        sb.append(TextUtils.isEmpty(str3) ? "" : str3.replaceAll("[\\n\\r]", MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR));
        return sb.toString();
    }

    public void a(long j2) {
        this.e = UUID.randomUUID().toString();
        this.f = j2;
        this.n.addAndGet(1);
        T();
        this.Q = true;
        Q();
    }

    public void a(Exception exc) {
        this.P = exc;
    }

    public void a(int i2) {
        this.g = i2;
        if (this.Q) {
            this.Q = false;
            P();
        }
    }

    private static e a(JSONObject jSONObject, String str) {
        e eVar = new e(str);
        eVar.a(0);
        eVar.b(0);
        eVar.a(c.d());
        eVar.a(jSONObject);
        return eVar;
    }
}
