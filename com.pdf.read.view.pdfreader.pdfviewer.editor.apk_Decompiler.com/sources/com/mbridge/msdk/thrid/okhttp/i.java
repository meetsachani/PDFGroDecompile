package com.mbridge.msdk.thrid.okhttp;

import com.ironsource.mediationsdk.logger.IronSourceError;
import com.mbridge.msdk.thrid.okhttp.internal.c;
import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import javax.net.ssl.SSLSocket;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class i {
    private static final f[] e;
    private static final f[] f;
    public static final i g;
    public static final i h;
    public static final i i;
    public static final i j = new a(false).a();
    final boolean a;

    /* renamed from: b  reason: collision with root package name */
    final boolean f5910b;
    final String[] c;
    final String[] d;

    static {
        f fVar = f.n1;
        f fVar2 = f.o1;
        f fVar3 = f.p1;
        f fVar4 = f.q1;
        f fVar5 = f.r1;
        f fVar6 = f.Z0;
        f fVar7 = f.d1;
        f fVar8 = f.a1;
        f fVar9 = f.e1;
        f fVar10 = f.k1;
        f fVar11 = f.j1;
        f[] fVarArr = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11};
        e = fVarArr;
        f[] fVarArr2 = {fVar, fVar2, fVar3, fVar4, fVar5, fVar6, fVar7, fVar8, fVar9, fVar10, fVar11, f.K0, f.L0, f.i0, f.j0, f.G, f.K, f.k};
        f = fVarArr2;
        a a2 = new a(true).a(fVarArr);
        b0 b0Var = b0.TLS_1_3;
        b0 b0Var2 = b0.TLS_1_2;
        g = a2.a(b0Var, b0Var2).a(true).a();
        a a3 = new a(true).a(fVarArr2);
        b0 b0Var3 = b0.TLS_1_1;
        b0 b0Var4 = b0.TLS_1_0;
        h = a3.a(b0Var, b0Var2, b0Var3, b0Var4).a(true).a();
        i = new a(true).a(fVarArr2).a(b0Var4).a(true).a();
    }

    public i(a aVar) {
        this.a = aVar.a;
        this.c = aVar.f5911b;
        this.d = aVar.c;
        this.f5910b = aVar.d;
    }

    public List<f> a() {
        String[] strArr = this.c;
        if (strArr != null) {
            return f.a(strArr);
        }
        return null;
    }

    public boolean b() {
        return this.a;
    }

    public boolean c() {
        return this.f5910b;
    }

    public List<b0> d() {
        String[] strArr = this.d;
        if (strArr != null) {
            return b0.a(strArr);
        }
        return null;
    }

    public boolean equals(Object obj) {
        if (!(obj instanceof i)) {
            return false;
        }
        if (obj == this) {
            return true;
        }
        i iVar = (i) obj;
        boolean z = this.a;
        if (z != iVar.a) {
            return false;
        }
        return !z || (Arrays.equals(this.c, iVar.c) && Arrays.equals(this.d, iVar.d) && this.f5910b == iVar.f5910b);
    }

    public int hashCode() {
        if (this.a) {
            return ((((Arrays.hashCode(this.c) + IronSourceError.ERROR_NON_EXISTENT_INSTANCE) * 31) + Arrays.hashCode(this.d)) * 31) + (this.f5910b ^ true ? 1 : 0);
        }
        return 17;
    }

    public String toString() {
        if (!this.a) {
            return "ConnectionSpec()";
        }
        String str = "[all enabled]";
        String obj = this.c != null ? a().toString() : str;
        if (this.d != null) {
            str = d().toString();
        }
        return C2371HISPj7KHQ7.OooO0O0(")", OooOOO0.OooO0oo("ConnectionSpec(cipherSuites=", obj, ", tlsVersions=", str, ", supportsTlsExtensions="), this.f5910b);
    }

    public static final class a {
        boolean a;

        /* renamed from: b  reason: collision with root package name */
        String[] f5911b;
        String[] c;
        boolean d;

        public a(boolean z) {
            this.a = z;
        }

        public a a(f... fVarArr) {
            if (this.a) {
                String[] strArr = new String[fVarArr.length];
                for (int i = 0; i < fVarArr.length; i++) {
                    strArr[i] = fVarArr[i].a;
                }
                return a(strArr);
            }
            throw new IllegalStateException("no cipher suites for cleartext connections");
        }

        public a b(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no TLS versions for cleartext connections");
            } else if (strArr.length != 0) {
                this.c = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one TLS version is required");
            }
        }

        public a(i iVar) {
            this.a = iVar.a;
            this.f5911b = iVar.c;
            this.c = iVar.d;
            this.d = iVar.f5910b;
        }

        public a a(String... strArr) {
            if (!this.a) {
                throw new IllegalStateException("no cipher suites for cleartext connections");
            } else if (strArr.length != 0) {
                this.f5911b = (String[]) strArr.clone();
                return this;
            } else {
                throw new IllegalArgumentException("At least one cipher suite is required");
            }
        }

        public a a(b0... b0VarArr) {
            if (this.a) {
                String[] strArr = new String[b0VarArr.length];
                for (int i = 0; i < b0VarArr.length; i++) {
                    strArr[i] = b0VarArr[i].a;
                }
                return b(strArr);
            }
            throw new IllegalStateException("no TLS versions for cleartext connections");
        }

        public a a(boolean z) {
            if (this.a) {
                this.d = z;
                return this;
            }
            throw new IllegalStateException("no TLS extensions for cleartext connections");
        }

        public i a() {
            return new i(this);
        }
    }

    private i b(SSLSocket sSLSocket, boolean z) {
        String[] strArr;
        String[] strArr2;
        if (this.c != null) {
            strArr = c.a((Comparator<? super String>) f.f5908b, sSLSocket.getEnabledCipherSuites(), this.c);
        } else {
            strArr = sSLSocket.getEnabledCipherSuites();
        }
        if (this.d != null) {
            strArr2 = c.a((Comparator<? super String>) c.q, sSLSocket.getEnabledProtocols(), this.d);
        } else {
            strArr2 = sSLSocket.getEnabledProtocols();
        }
        String[] supportedCipherSuites = sSLSocket.getSupportedCipherSuites();
        int a2 = c.a(f.f5908b, supportedCipherSuites, "TLS_FALLBACK_SCSV");
        if (z && a2 != -1) {
            strArr = c.a(strArr, supportedCipherSuites[a2]);
        }
        return new a(this).a(strArr).b(strArr2).a();
    }

    public void a(SSLSocket sSLSocket, boolean z) {
        i b2 = b(sSLSocket, z);
        String[] strArr = b2.d;
        if (strArr != null) {
            sSLSocket.setEnabledProtocols(strArr);
        }
        String[] strArr2 = b2.c;
        if (strArr2 != null) {
            sSLSocket.setEnabledCipherSuites(strArr2);
        }
    }

    public boolean a(SSLSocket sSLSocket) {
        if (!this.a) {
            return false;
        }
        String[] strArr = this.d;
        if (strArr != null && !c.b(c.q, strArr, sSLSocket.getEnabledProtocols())) {
            return false;
        }
        String[] strArr2 = this.c;
        if (strArr2 == null || c.b(f.f5908b, strArr2, sSLSocket.getEnabledCipherSuites())) {
            return true;
        }
        return false;
    }
}
