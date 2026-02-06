package com.grow.common.utilities.ads.all_ads.interstitial;

import androidx.annotation.Keep;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class InterstitialAdDataModel {
    @NotNull
    private String eventName;
    private boolean isAdLoading;
    private int isAdStatus;
    @Nullable
    private InterstitialAd mAdInterstitialAd;
    @NotNull
    private String name;
    @Nullable
    private String oldActName;

    public InterstitialAdDataModel() {
        this((String) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ InterstitialAdDataModel copy$default(InterstitialAdDataModel interstitialAdDataModel, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = interstitialAdDataModel.name;
        }
        return interstitialAdDataModel.copy(str);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final InterstitialAdDataModel copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        return new InterstitialAdDataModel(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof InterstitialAdDataModel) && C8255OooO0o0.OooO0o(this.name, ((InterstitialAdDataModel) obj).name);
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    @Nullable
    public final InterstitialAd getMAdInterstitialAd() {
        return this.mAdInterstitialAd;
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

    public final void setMAdInterstitialAd(@Nullable InterstitialAd interstitialAd) {
        this.mAdInterstitialAd = interstitialAd;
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
        return OooOOO0.OooO00o("InterstitialAdDataModel(name=", this.name, ")");
    }

    public InterstitialAdDataModel(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "name");
        this.name = str;
        this.isAdStatus = -1;
        this.eventName = "";
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ InterstitialAdDataModel(String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? "" : str);
    }
}
