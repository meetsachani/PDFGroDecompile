package com.moloco.sdk.publisher;

import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class MolocoAd {
    public static final int $stable = 0;
    @NotNull
    private final String adUnitId;
    @NotNull
    private final String networkName;
    @Nullable
    private final Float revenue;

    public MolocoAd(@NotNull String str, @NotNull String str2, @Nullable Float f) {
        C8255OooO0o0.OooOOO0(str, "networkName");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        this.networkName = str;
        this.adUnitId = str2;
        this.revenue = f;
    }

    public static /* synthetic */ MolocoAd copy$default(MolocoAd molocoAd, String str, String str2, Float f, int i, Object obj) {
        if ((i & 1) != 0) {
            str = molocoAd.networkName;
        }
        if ((i & 2) != 0) {
            str2 = molocoAd.adUnitId;
        }
        if ((i & 4) != 0) {
            f = molocoAd.revenue;
        }
        return molocoAd.copy(str, str2, f);
    }

    @NotNull
    public final String component1() {
        return this.networkName;
    }

    @NotNull
    public final String component2() {
        return this.adUnitId;
    }

    @Nullable
    public final Float component3() {
        return this.revenue;
    }

    @NotNull
    public final MolocoAd copy(@NotNull String str, @NotNull String str2, @Nullable Float f) {
        C8255OooO0o0.OooOOO0(str, "networkName");
        C8255OooO0o0.OooOOO0(str2, "adUnitId");
        return new MolocoAd(str, str2, f);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof MolocoAd)) {
            return false;
        }
        MolocoAd molocoAd = (MolocoAd) obj;
        return C8255OooO0o0.OooO0o(this.networkName, molocoAd.networkName) && C8255OooO0o0.OooO0o(this.adUnitId, molocoAd.adUnitId) && C8255OooO0o0.OooO0o(this.revenue, molocoAd.revenue);
    }

    @NotNull
    public final String getAdUnitId() {
        return this.adUnitId;
    }

    @NotNull
    public final String getNetworkName() {
        return this.networkName;
    }

    @Nullable
    public final Float getRevenue() {
        return this.revenue;
    }

    public int hashCode() {
        int HISPj7KHQ7 = OooOOO0.HISPj7KHQ7(this.networkName.hashCode() * 31, 31, this.adUnitId);
        Float f = this.revenue;
        return HISPj7KHQ7 + (f == null ? 0 : f.hashCode());
    }

    @NotNull
    public String toString() {
        return "MolocoAd(networkName=" + this.networkName + ", adUnitId=" + this.adUnitId + ", revenue=" + this.revenue + ')';
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ MolocoAd(String str, String str2, Float f, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(str, str2, (i & 4) != 0 ? null : f);
    }
}
