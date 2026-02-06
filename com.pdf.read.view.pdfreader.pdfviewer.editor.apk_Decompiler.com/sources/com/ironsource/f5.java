package com.ironsource;

import com.ironsource.mediationsdk.h;
import java.util.HashMap;
import java.util.Map;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class f5 {
    @NotNull
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final boolean f4750b;
    private boolean c;
    @NotNull
    private String d = "";
    @NotNull
    private Map<String, ? extends Object> e = HISPj7KHQ7.BsUTWEAMAI();
    @Nullable
    private h f;
    @NotNull
    private Map<String, Object> g = new HashMap();

    public f5(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.a = str;
        this.f4750b = z;
    }

    public static /* synthetic */ f5 a(f5 f5Var, String str, boolean z, int i, Object obj) {
        if ((i & 1) != 0) {
            str = f5Var.a;
        }
        if ((i & 2) != 0) {
            z = f5Var.f4750b;
        }
        return f5Var.a(str, z);
    }

    public final void b(@NotNull Map<String, ? extends Object> map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.e = map;
    }

    @NotNull
    public final Map<String, Object> c() {
        return this.g;
    }

    @Nullable
    public final h d() {
        return this.f;
    }

    public final boolean e() {
        return this.f4750b;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof f5)) {
            return false;
        }
        f5 f5Var = (f5) obj;
        return C8255OooO0o0.OooO0o(this.a, f5Var.a) && this.f4750b == f5Var.f4750b;
    }

    @NotNull
    public final Map<String, Object> f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        boolean z = this.f4750b;
        if (z) {
            z = true;
        }
        return hashCode + (z ? 1 : 0);
    }

    public final boolean i() {
        return this.c;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AuctionRequestInstanceInfo(name=");
        sb.append(this.a);
        sb.append(", bidder=");
        return C2371HISPj7KHQ7.OooO0oo(sb, this.f4750b, ')');
    }

    @NotNull
    public final f5 a(@NotNull String str, boolean z) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new f5(str, z);
    }

    public final boolean b() {
        return this.f4750b;
    }

    @NotNull
    public final String a() {
        return this.a;
    }

    public final void a(@Nullable h hVar) {
        this.f = hVar;
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.d = str;
    }

    public final void a(@NotNull Map<String, Object> map) {
        C8255OooO0o0.OooOOO0(map, "<set-?>");
        this.g = map;
    }

    public final void a(boolean z) {
        this.c = z;
    }
}
