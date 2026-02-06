package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ps {
    @NotNull
    public static final a c = new a((C8263OyIbF7L6XB) null);
    public static final int d = 2070;
    public static final int e = 2080;
    public static final int f = 2090;
    public static final int g = 2100;
    public static final int h = 2110;
    private final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5069b;

    public static final class a {
        private a() {
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public ps(int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        this.a = i;
        this.f5069b = str;
    }

    public final int a() {
        return this.a;
    }

    @NotNull
    public final String b() {
        return this.f5069b;
    }

    public final int c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.f5069b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ps)) {
            return false;
        }
        ps psVar = (ps) obj;
        return this.a == psVar.a && C8255OooO0o0.OooO0o(this.f5069b, psVar.f5069b);
    }

    public int hashCode() {
        return this.f5069b.hashCode() + (Integer.hashCode(this.a) * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("SdkError(errorCode=");
        sb.append(this.a);
        sb.append(", errorMessage=");
        return OooOOO0.OooO0OO(sb, this.f5069b, ')');
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public ps(@org.jetbrains.annotations.NotNull com.ironsource.mediationsdk.logger.IronSourceError r3) {
        /*
            r2 = this;
            java.lang.String r0 = "error"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            int r0 = r3.getErrorCode()
            java.lang.String r3 = r3.getErrorMessage()
            java.lang.String r1 = "error.errorMessage"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r1)
            r2.<init>(r0, r3)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.ps.<init>(com.ironsource.mediationsdk.logger.IronSourceError):void");
    }

    @NotNull
    public final ps a(int i, @NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "errorMessage");
        return new ps(i, str);
    }

    public static /* synthetic */ ps a(ps psVar, int i, String str, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            i = psVar.a;
        }
        if ((i2 & 2) != 0) {
            str = psVar.f5069b;
        }
        return psVar.a(i, str);
    }
}
