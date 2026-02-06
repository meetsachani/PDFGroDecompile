package com.inmobi.media;

import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.m6  reason: case insensitive filesystem */
public final class C5916m6 {
    public final int a;

    /* renamed from: b  reason: collision with root package name */
    public final Integer f4533b;

    public C5916m6(int i) {
        this.a = i;
        this.f4533b = null;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C5916m6)) {
            return false;
        }
        C5916m6 m6Var = (C5916m6) obj;
        return this.a == m6Var.a && C8255OooO0o0.OooO0o(this.f4533b, m6Var.f4533b);
    }

    public final int hashCode() {
        int hashCode = Integer.hashCode(this.a) * 31;
        Integer num = this.f4533b;
        return hashCode + (num == null ? 0 : num.hashCode());
    }

    public final String toString() {
        return "OpenRequestResultData(result=" + this.a + ", errorCode=" + this.f4533b + ')';
    }

    public C5916m6(int i, Integer num) {
        this.a = i;
        this.f4533b = num;
    }
}
