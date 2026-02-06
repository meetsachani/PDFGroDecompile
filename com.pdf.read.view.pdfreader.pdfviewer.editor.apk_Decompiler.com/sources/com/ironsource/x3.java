package com.ironsource;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class x3 {
    @NotNull
    private final String a;

    public x3() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ x3 a(x3 x3Var, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = x3Var.a;
        }
        return x3Var.a(str);
    }

    @NotNull
    public final String b() {
        return this.a;
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof x3) && C8255OooO0o0.OooO0o(this.a, ((x3) obj).a);
    }

    public int hashCode() {
        return this.a.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("ApplicationAuctionSettings(auctionData="), this.a, ')');
    }

    public x3(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "auctionData");
        this.a = str;
    }

    @NotNull
    public final x3 a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "auctionData");
        return new x3(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x3(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str);
    }

    @NotNull
    public final String a() {
        return this.a;
    }
}
