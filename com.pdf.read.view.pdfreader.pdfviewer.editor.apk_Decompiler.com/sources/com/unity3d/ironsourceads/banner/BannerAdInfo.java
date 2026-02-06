package com.unity3d.ironsourceads.banner;

import com.ironsource.sdk.controller.f;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class BannerAdInfo {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f6885b;

    public BannerAdInfo(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "instanceId");
        C8255OooO0o0.OooOOO0(str2, f.b.c);
        this.a = str;
        this.f6885b = str2;
    }

    public static /* synthetic */ BannerAdInfo copy$default(BannerAdInfo bannerAdInfo, String str, String str2, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bannerAdInfo.a;
        }
        if ((i & 2) != 0) {
            str2 = bannerAdInfo.f6885b;
        }
        return bannerAdInfo.copy(str, str2);
    }

    @NotNull
    public final String component1() {
        return this.a;
    }

    @NotNull
    public final String component2() {
        return this.f6885b;
    }

    @NotNull
    public final BannerAdInfo copy(@NotNull String str, @NotNull String str2) {
        C8255OooO0o0.OooOOO0(str, "instanceId");
        C8255OooO0o0.OooOOO0(str2, f.b.c);
        return new BannerAdInfo(str, str2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof BannerAdInfo)) {
            return false;
        }
        BannerAdInfo bannerAdInfo = (BannerAdInfo) obj;
        return C8255OooO0o0.OooO0o(this.a, bannerAdInfo.a) && C8255OooO0o0.OooO0o(this.f6885b, bannerAdInfo.f6885b);
    }

    @NotNull
    public final String getAdId() {
        return this.f6885b;
    }

    @NotNull
    public final String getInstanceId() {
        return this.a;
    }

    public int hashCode() {
        return this.f6885b.hashCode() + (this.a.hashCode() * 31);
    }

    @NotNull
    public String toString() {
        StringBuilder sb = new StringBuilder("[instanceId: '");
        sb.append(this.a);
        sb.append("', adId: '");
        return C2371HISPj7KHQ7.OooO0oO(sb, this.f6885b, "']");
    }
}
