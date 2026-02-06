package com.applovin.impl;

import com.applovin.impl.mediation.h;
import com.applovin.mediation.MaxError;
import oOOO0O0O.o000ooo0.OooOOO0;

public class q4 {
    private final r4 a;

    /* renamed from: b  reason: collision with root package name */
    private final String f3450b;
    private final String c;
    private final String d;
    private final MaxError e;
    private final long f;
    private final long g;
    private final boolean h;

    public interface a {
        void a(q4 q4Var);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    private q4(r4 r4Var, h hVar, String str, MaxError maxError, long j, long j2) {
        this(r4Var, str, maxError, j, j2, hVar != null ? hVar.i() : null, hVar != null ? hVar.b() : null, false);
    }

    public static q4 a(r4 r4Var, h hVar, String str, long j, long j2) {
        if (r4Var == null) {
            throw new IllegalArgumentException("No spec specified");
        } else if (hVar != null) {
            return new q4(r4Var, hVar, str, (MaxError) null, j, j2);
        } else {
            throw new IllegalArgumentException("No adapterWrapper specified");
        }
    }

    public long b() {
        return this.g;
    }

    public MaxError c() {
        return this.e;
    }

    public String d() {
        return this.f3450b;
    }

    public String e() {
        return this.d;
    }

    public r4 f() {
        return this.a;
    }

    public boolean g() {
        return this.h;
    }

    public String toString() {
        StringBuilder sb = new StringBuilder("SignalCollectionResult{mSignalProviderSpec=");
        sb.append(this.a);
        sb.append(", mSdkVersion='");
        sb.append(this.f3450b);
        sb.append("', mAdapterVersion='");
        sb.append(this.c);
        sb.append("', mSignalDataLength='");
        String str = this.d;
        sb.append(str != null ? str.length() : 0);
        sb.append("', mErrorMessage=");
        MaxError maxError = this.e;
        return OooOOO0.OooO0OO(sb, maxError != null ? maxError.getMessage() : "", '}');
    }

    private q4(r4 r4Var, String str, MaxError maxError, long j, long j2, String str2, String str3, boolean z) {
        this.a = r4Var;
        this.d = str;
        this.e = maxError;
        this.f = j;
        this.g = j2;
        this.f3450b = str2;
        this.c = str3;
        this.h = z;
    }

    public static q4 a(r4 r4Var, MaxError maxError) {
        return a(r4Var, (h) null, maxError, -1, -1);
    }

    public static q4 a(r4 r4Var, h hVar, MaxError maxError, long j, long j2) {
        if (r4Var != null) {
            return new q4(r4Var, hVar, (String) null, maxError, j, j2);
        }
        throw new IllegalArgumentException("No spec specified");
    }

    public static q4 a(q4 q4Var) {
        return new q4(q4Var.f(), q4Var.e(), q4Var.c(), q4Var.f, q4Var.g, q4Var.d(), q4Var.a(), true);
    }

    public String a() {
        return this.c;
    }
}
