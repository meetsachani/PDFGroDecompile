package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class vp {
    @NotNull
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final String f5301b;

    public vp(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        this.a = str;
        this.f5301b = str2;
    }

    public static /* synthetic */ vp a(vp vpVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = vpVar.a;
        }
        if ((i & 2) != 0) {
            str2 = vpVar.f5301b;
        }
        return vpVar.a(str, str2);
    }

    @Nullable
    public final String b() {
        return this.f5301b;
    }

    @Nullable
    public final String c() {
        return this.f5301b;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof vp)) {
            return false;
        }
        vp vpVar = (vp) obj;
        return C8255OooO0o0.OooO0o(this.a, vpVar.a) && C8255OooO0o0.OooO0o(this.f5301b, vpVar.f5301b);
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        String str = this.f5301b;
        return hashCode + (str == null ? 0 : str.hashCode());
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("OpenUrl(url=");
        sb.append(this.a);
        sb.append(", packageName=");
        return OooOOO0.OooO0OO(sb, this.f5301b, ')');
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ vp(String str, String str2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, (i & 2) != 0 ? "" : str2);
    }

    @NotNull
    public final vp a(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "url");
        return new vp(str, str2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
