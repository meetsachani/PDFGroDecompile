package com.ironsource;

import com.ironsource.mediationsdk.d;
import java.util.Map;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class n5 {
    @NotNull
    private final String a;

    /* renamed from: b  reason: collision with root package name */
    private final d f5016b = d.b();

    public n5(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.s);
        this.a = str;
    }

    public static /* synthetic */ n5 a(n5 n5Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = n5Var.a;
        }
        return n5Var.a(str);
    }

    private final String c() {
        return this.a;
    }

    @NotNull
    public final Map<String, String> b() {
        Map<String, String> b2 = this.f5016b.b(this.a);
        C8255OooO0o0.OooOO0o(b2, "auctionDataUtils.getAuct…verDataParams(serverData)");
        return b2;
    }

    @NotNull
    public final String d() {
        String c = this.f5016b.c(this.a);
        C8255OooO0o0.OooOO0o(c, "auctionDataUtils.getDyna…romServerData(serverData)");
        return c;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof n5) && C8255OooO0o0.OooO0o(this.a, ((n5) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("AuctionServerData(serverData="), this.a, ')');
    }

    @NotNull
    public final n5 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, m5.s);
        return new n5(str);
    }

    @NotNull
    public final String a() {
        String a2 = this.f5016b.a(this.a);
        C8255OooO0o0.OooOO0o(a2, "auctionDataUtils.getAdmFromServerData(serverData)");
        return a2;
    }
}
