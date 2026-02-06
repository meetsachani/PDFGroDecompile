package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ek {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4734b;

    public ek(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "advId");
        C8255OooO0o0.OooOOO0(str2, "advIdType");
        this.a = str;
        this.f4734b = str2;
    }

    public static /* synthetic */ ek a(ek ekVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ekVar.a;
        }
        if ((i & 2) != 0) {
            str2 = ekVar.f4734b;
        }
        return ekVar.a(str, str2);
    }

    @NotNull
    public final String b() {
        return this.f4734b;
    }

    @NotNull
    public final String c() {
        return this.a;
    }

    @NotNull
    public final String d() {
        return this.f4734b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ek)) {
            return false;
        }
        ek ekVar = (ek) obj;
        return C8255OooO0o0.OooO0o(this.a, ekVar.a) && C8255OooO0o0.OooO0o(this.f4734b, ekVar.f4734b);
    }

    public int hashCode() {
        return this.f4734b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("IronSourceAdvId(advId=");
        sb.append(this.a);
        sb.append(", advIdType=");
        return OooOOO0.OooO0OO(sb, this.f4734b, ')');
    }

    @NotNull
    public final ek a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "advId");
        C8255OooO0o0.OooOOO0(str2, "advIdType");
        return new ek(str, str2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
