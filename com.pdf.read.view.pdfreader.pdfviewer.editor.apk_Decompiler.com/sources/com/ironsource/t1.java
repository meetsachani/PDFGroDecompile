package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import java.util.List;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class t1 {
    @Nullable
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final List<NetworkSettings> f5229b;
    @NotNull
    private final xk c;

    public t1(@Nullable String str, @NotNull List<? extends NetworkSettings> list, @NotNull xk xkVar) {
        C8255OooO0o0.OooOOO0(list, "providerList");
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
        this.a = str;
        this.f5229b = list;
        this.c = xkVar;
    }

    public static /* synthetic */ t1 a(t1 t1Var, String str, List<NetworkSettings> list, xk xkVar, int i, Object obj) {
        if ((i & 1) != 0) {
            str = t1Var.a;
        }
        if ((i & 2) != 0) {
            list = t1Var.f5229b;
        }
        if ((i & 4) != 0) {
            xkVar = t1Var.c;
        }
        return t1Var.a(str, list, xkVar);
    }

    @NotNull
    public final List<NetworkSettings> b() {
        return this.f5229b;
    }

    @NotNull
    public final xk c() {
        return this.c;
    }

    @NotNull
    public final List<NetworkSettings> d() {
        return this.f5229b;
    }

    @NotNull
    public final xk e() {
        return this.c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t1)) {
            return false;
        }
        t1 t1Var = (t1) obj;
        return C8255OooO0o0.OooO0o(this.a, t1Var.a) && C8255OooO0o0.OooO0o(this.f5229b, t1Var.f5229b) && C8255OooO0o0.OooO0o(this.c, t1Var.c);
    }

    @Nullable
    public final String f() {
        return this.a;
    }

    public int hashCode() {
        String str = this.a;
        return this.c.hashCode() + C0810OooO0o.BsUTWEAMAI((str == null ? 0 : str.hashCode()) * 31, 31, this.f5229b);
    }

    @NotNull
    public String toString() {
        return "AdUnitCommonData(userId=" + this.a + ", providerList=" + this.f5229b + ", publisherDataHolder=" + this.c + ')';
    }

    @NotNull
    public final t1 a(@Nullable String str, @NotNull List<? extends NetworkSettings> list, @NotNull xk xkVar) {
        C8255OooO0o0.OooOOO0(list, "providerList");
        C8255OooO0o0.OooOOO0(xkVar, "publisherDataHolder");
        return new t1(str, list, xkVar);
    }

    @Nullable
    public final String a() {
        return this.a;
    }
}
