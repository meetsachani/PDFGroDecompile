package com.ironsource;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class j5 {
    @NotNull
    private final String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final JSONObject f4850b;
    @Nullable
    private final m5 c;
    private final int d;
    @NotNull
    private final String e;

    public j5(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable m5 m5Var, int i, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "auctionId");
        C8255OooO0o0.OooOOO0(str2, IronSourceConstants.AUCTION_FALLBACK);
        this.a = str;
        this.f4850b = jSONObject;
        this.c = m5Var;
        this.d = i;
        this.e = str2;
    }

    public static /* synthetic */ j5 a(j5 j5Var, String str, JSONObject jSONObject, m5 m5Var, int i, String str2, int i2, Object obj) {
        if ((i2 & 1) != 0) {
            str = j5Var.a;
        }
        if ((i2 & 2) != 0) {
            jSONObject = j5Var.f4850b;
        }
        JSONObject jSONObject2 = jSONObject;
        if ((i2 & 4) != 0) {
            m5Var = j5Var.c;
        }
        m5 m5Var2 = m5Var;
        if ((i2 & 8) != 0) {
            i = j5Var.d;
        }
        int i3 = i;
        if ((i2 & 16) != 0) {
            str2 = j5Var.e;
        }
        return j5Var.a(str, jSONObject2, m5Var2, i3, str2);
    }

    @Nullable
    public final JSONObject b() {
        return this.f4850b;
    }

    @Nullable
    public final m5 c() {
        return this.c;
    }

    public final int d() {
        return this.d;
    }

    @NotNull
    public final String e() {
        return this.e;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof j5)) {
            return false;
        }
        j5 j5Var = (j5) obj;
        return C8255OooO0o0.OooO0o(this.a, j5Var.a) && C8255OooO0o0.OooO0o(this.f4850b, j5Var.f4850b) && C8255OooO0o0.OooO0o(this.c, j5Var.c) && this.d == j5Var.d && C8255OooO0o0.OooO0o(this.e, j5Var.e);
    }

    @NotNull
    public final String f() {
        return this.e;
    }

    @NotNull
    public final String g() {
        return this.a;
    }

    @Nullable
    public final JSONObject h() {
        return this.f4850b;
    }

    public int hashCode() {
        int hashCode = this.a.hashCode() * 31;
        JSONObject jSONObject = this.f4850b;
        int i = 0;
        int hashCode2 = (hashCode + (jSONObject == null ? 0 : jSONObject.hashCode())) * 31;
        m5 m5Var = this.c;
        if (m5Var != null) {
            i = m5Var.hashCode();
        }
        return this.e.hashCode() + C0810OooO0o.Wja3o2vx62(this.d, (hashCode2 + i) * 31, 31);
    }

    public final int i() {
        return this.d;
    }

    @Nullable
    public final m5 j() {
        return this.c;
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("AuctionResponseData(auctionId=");
        sb.append(this.a);
        sb.append(", auctionResponseGenericParam=");
        sb.append(this.f4850b);
        sb.append(", genericNotifications=");
        sb.append(this.c);
        sb.append(", auctionTrial=");
        sb.append(this.d);
        sb.append(", auctionFallback=");
        return OooOOO0.OooO0OO(sb, this.e, ')');
    }

    @NotNull
    public final j5 a(@NotNull String str, @Nullable JSONObject jSONObject, @Nullable m5 m5Var, int i, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "auctionId");
        C8255OooO0o0.OooOOO0(str2, IronSourceConstants.AUCTION_FALLBACK);
        return new j5(str, jSONObject, m5Var, i, str2);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
