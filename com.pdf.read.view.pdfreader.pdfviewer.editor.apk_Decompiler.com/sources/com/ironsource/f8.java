package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class f8 {
    @NotNull
    private String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private String f4752b;
    @NotNull
    private String c;

    public f8(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "cachedAppKey");
        C8255OooO0o0.OooOOO0(str2, "cachedUserId");
        C8255OooO0o0.OooOOO0(str3, "cachedSettings");
        this.a = str;
        this.f4752b = str2;
        this.c = str3;
    }

    public static /* synthetic */ f8 a(f8 f8Var, String str, String str2, String str3, int i, Object obj) {
        if ((i & 1) != 0) {
            str = f8Var.a;
        }
        if ((i & 2) != 0) {
            str2 = f8Var.f4752b;
        }
        if ((i & 4) != 0) {
            str3 = f8Var.c;
        }
        return f8Var.a(str, str2, str3);
    }

    @NotNull
    public final String b() {
        return this.f4752b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @NotNull
    public final String e() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f8)) {
            return false;
        }
        f8 f8Var = (f8) obj;
        return C8255OooO0o0.OooO0o(this.a, f8Var.a) && C8255OooO0o0.OooO0o(this.f4752b, f8Var.f4752b) && C8255OooO0o0.OooO0o(this.c, f8Var.c);
    }

    @NotNull
    public final String f() {
        return this.f4752b;
    }

    public int hashCode() {
        return this.c.hashCode() + OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f4752b);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("CachedResponse(cachedAppKey=");
        sb.append(this.a);
        sb.append(", cachedUserId=");
        sb.append(this.f4752b);
        sb.append(", cachedSettings=");
        return OooOOO0.OooO0OO(sb, this.c, ')');
    }

    @NotNull
    public final f8 a(@NotNull String str, @NotNull String str2, @NotNull String str3) {
        C8255OooO0o0.OooOOO0(str, "cachedAppKey");
        C8255OooO0o0.OooOOO0(str2, "cachedUserId");
        C8255OooO0o0.OooOOO0(str3, "cachedSettings");
        return new f8(str, str2, str3);
    }

    public final void b(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.c = str;
    }

    public final void c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.f4752b = str;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.a = str;
    }
}
