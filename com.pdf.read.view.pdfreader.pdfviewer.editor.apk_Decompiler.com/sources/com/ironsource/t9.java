package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class t9 {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5247b;
    @NotNull
    private final String c;
    @NotNull
    private final String d;

    public t9() {
        this((String) null, (String) null, (String) null, (String) null, 15, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ t9 a(t9 t9Var, String str, String str2, String str3, String str4, int i, Object obj) {
        if ((i & 1) != 0) {
            str = t9Var.a;
        }
        if ((i & 2) != 0) {
            str2 = t9Var.f5247b;
        }
        if ((i & 4) != 0) {
            str3 = t9Var.c;
        }
        if ((i & 8) != 0) {
            str4 = t9Var.d;
        }
        return t9Var.a(str, str2, str3, str4);
    }

    @NotNull
    public final String b() {
        return this.f5247b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @NotNull
    public final String d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.d;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof t9)) {
            return false;
        }
        t9 t9Var = (t9) obj;
        return C8255OooO0o0.OooO0o(this.a, t9Var.a) && C8255OooO0o0.OooO0o(this.f5247b, t9Var.f5247b) && C8255OooO0o0.OooO0o(this.c, t9Var.c) && C8255OooO0o0.OooO0o(this.d, t9Var.d);
    }

    @NotNull
    public final String f() {
        return this.c;
    }

    @NotNull
    public final String g() {
        return this.a;
    }

    @NotNull
    public final String h() {
        return this.f5247b;
    }

    public int hashCode() {
        return this.d.hashCode() + OooOOO0.HISPj7KHQ7(OooOOO0.HISPj7KHQ7(this.a.hashCode() * 31, 31, this.f5247b), 31, this.c);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("CustomAdapterSettings(customNetworkAdapterName=");
        sb.append(this.a);
        sb.append(", customRewardedVideoAdapterName=");
        sb.append(this.f5247b);
        sb.append(", customInterstitialAdapterName=");
        sb.append(this.c);
        sb.append(", customBannerAdapterName=");
        return OooOOO0.OooO0OO(sb, this.d, ')');
    }

    public t9(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str, "customNetworkAdapterName");
        C8255OooO0o0.OooOOO0(str2, "customRewardedVideoAdapterName");
        C8255OooO0o0.OooOOO0(str3, "customInterstitialAdapterName");
        C8255OooO0o0.OooOOO0(str4, "customBannerAdapterName");
        this.a = str;
        this.f5247b = str2;
        this.c = str3;
        this.d = str4;
    }

    @NotNull
    public final t9 a(@NotNull String str, @NotNull String str2, @NotNull String str3, @NotNull String str4) {
        C8255OooO0o0.OooOOO0(str, "customNetworkAdapterName");
        C8255OooO0o0.OooOOO0(str2, "customRewardedVideoAdapterName");
        C8255OooO0o0.OooOOO0(str3, "customInterstitialAdapterName");
        C8255OooO0o0.OooOOO0(str4, "customBannerAdapterName");
        return new t9(str, str2, str3, str4);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ t9(String str, String str2, String str3, String str4, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str, (i & 2) != 0 ? "" : str2, (i & 4) != 0 ? "" : str3, (i & 8) != 0 ? "" : str4);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
