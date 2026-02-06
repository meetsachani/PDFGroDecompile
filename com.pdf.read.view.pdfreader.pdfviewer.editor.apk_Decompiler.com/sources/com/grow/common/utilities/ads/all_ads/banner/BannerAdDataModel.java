package com.grow.common.utilities.ads.all_ads.banner;

import androidx.annotation.Keep;
import com.google.android.gms.ads.AdView;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class BannerAdDataModel {
    @NotNull
    private String eventName;
    private boolean isAdLoading;
    private int isAdStatus;
    private long loadedTime;
    @Nullable
    private AdView mBannerAdView;
    @NotNull
    private String name;
    @Nullable
    private String oldActName;

    public BannerAdDataModel() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ BannerAdDataModel copy$default(BannerAdDataModel bannerAdDataModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = bannerAdDataModel.name;
        }
        return bannerAdDataModel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final BannerAdDataModel copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new BannerAdDataModel(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof BannerAdDataModel) && C8255OooO0o0.OooO0o(this.name, ((BannerAdDataModel) obj).name);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getLoadedTime() {
        return this.loadedTime;
    }

    @Nullable
    public final AdView getMBannerAdView() {
        return this.mBannerAdView;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final String getOldActName() {
        return this.oldActName;
    }

    public int hashCode() {
        return this.name.hashCode();
    }

    public final boolean isAdLoading() {
        return this.isAdLoading;
    }

    public final int isAdStatus() {
        return this.isAdStatus;
    }

    public final void setAdLoading(boolean z) {
        this.isAdLoading = z;
    }

    public final void setAdStatus(int i) {
        this.isAdStatus = i;
    }

    public final void setEventName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.eventName = str;
    }

    public final void setLoadedTime(long j) {
        this.loadedTime = j;
    }

    public final void setMBannerAdView(@Nullable AdView adView) {
        this.mBannerAdView = adView;
    }

    public final void setName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.name = str;
    }

    public final void setOldActName(@Nullable String str) {
        this.oldActName = str;
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO00o("BannerAdDataModel(name=", this.name, ")");
    }

    public BannerAdDataModel(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.name = str;
        this.isAdStatus = -1;
        this.eventName = "";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BannerAdDataModel(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str);
    }
}
