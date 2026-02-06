package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.e5  reason: case insensitive filesystem */
public final class C5795e5 {
    public final B6 a;

    /* renamed from: b  reason: collision with root package name */
    public final double f4487b;

    public C5795e5(B6 b6, double d) {
        C8255OooO0o0.OooOOO0(b6, "logLevel");
        this.a = b6;
        this.f4487b = d;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5795e5)) {
            return false;
        }
        C5795e5 e5Var = (C5795e5) obj;
        return this.a == e5Var.a && Double.compare(this.f4487b, e5Var.f4487b) == 0;
    }

    public final int hashCode() {
        return Double.hashCode(this.f4487b) + (this.a.hashCode() * 31);
    }

    public final String toString() {
        return "LoggerConfiguration(logLevel=" + this.a + ", samplingFactor=" + this.f4487b + ')';
    }
}
