package oOOO0O0O.oO00o0oo;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

/* renamed from: oOOO0O0O.oO00o0oo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C7437Wja3o2vx62 {
    @NotNull
    private final String bidToken;
    @NotNull
    private final String errorMessage;

    public C7437Wja3o2vx62(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "bidToken");
        C8255OooO0o0.OooOOO0(str2, "errorMessage");
        this.bidToken = str;
        this.errorMessage = str2;
    }

    public static /* synthetic */ C7437Wja3o2vx62 copy$default(C7437Wja3o2vx62 wja3o2vx62, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = wja3o2vx62.bidToken;
        }
        if ((i & 2) != 0) {
            str2 = wja3o2vx62.errorMessage;
        }
        return wja3o2vx62.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.bidToken;
    }

    @NotNull
    public final String component2() {
        return this.errorMessage;
    }

    @NotNull
    public final C7437Wja3o2vx62 copy(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "bidToken");
        C8255OooO0o0.OooOOO0(str2, "errorMessage");
        return new C7437Wja3o2vx62(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C7437Wja3o2vx62)) {
            return false;
        }
        C7437Wja3o2vx62 wja3o2vx62 = (C7437Wja3o2vx62) obj;
        return C8255OooO0o0.OooO0o(this.bidToken, wja3o2vx62.bidToken) && C8255OooO0o0.OooO0o(this.errorMessage, wja3o2vx62.errorMessage);
    }

    @NotNull
    public final String getBidToken() {
        return this.bidToken;
    }

    @NotNull
    public final String getErrorMessage() {
        return this.errorMessage;
    }

    public int hashCode() {
        return this.errorMessage.hashCode() + (this.bidToken.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("BiddingTokenInfo(bidToken=");
        sb.append(this.bidToken);
        sb.append(", errorMessage=");
        return OooOOO0.OooO0OO(sb, this.errorMessage, ')');
    }
}
