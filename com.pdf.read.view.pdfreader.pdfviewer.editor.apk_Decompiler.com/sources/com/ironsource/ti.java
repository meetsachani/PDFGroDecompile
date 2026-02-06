package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ti {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5257b;
    @Nullable
    private u0 c;
    private boolean d;
    @Nullable
    private String e;
    @Nullable
    private String f;

    public ti(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(str2, "userId");
        this.a = str;
        this.f5257b = str2;
    }

    public static /* synthetic */ ti a(ti tiVar, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = tiVar.a;
        }
        if ((i & 2) != 0) {
            str2 = tiVar.f5257b;
        }
        return tiVar.a(str, str2);
    }

    @NotNull
    public final String b() {
        return this.f5257b;
    }

    public final boolean c() {
        return this.d;
    }

    @NotNull
    public final String d() {
        return this.a;
    }

    @Nullable
    public final u0 e() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof ti)) {
            return false;
        }
        ti tiVar = (ti) obj;
        return C8255OooO0o0.OooO0o(this.a, tiVar.a) && C8255OooO0o0.OooO0o(this.f5257b, tiVar.f5257b);
    }

    @Nullable
    public final String f() {
        return this.f;
    }

    @Nullable
    public final String g() {
        return this.e;
    }

    @NotNull
    public final String h() {
        return this.f5257b;
    }

    public int hashCode() {
        return this.f5257b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("InitConfig(appKey=");
        sb.append(this.a);
        sb.append(", userId=");
        return OooOOO0.OooO0OO(sb, this.f5257b, ')');
    }

    @NotNull
    public final ti a(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "appKey");
        C8255OooO0o0.OooOOO0(str2, "userId");
        return new ti(str, str2);
    }

    public final void b(@Nullable String str) {
        this.e = str;
    }

    public final <T> T a(@NotNull nn<ti, T> nnVar) {
        C8255OooO0o0.OooOOO0(nnVar, "mapper");
        return nnVar.a(this);
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void a(@Nullable u0 u0Var) {
        this.c = u0Var;
    }

    public final void a(@Nullable String str) {
        this.f = str;
    }

    public final void a(boolean z) {
        this.d = z;
    }
}
