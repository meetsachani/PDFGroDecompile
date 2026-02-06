package com.grow.common.utilities.ads.model;

import androidx.annotation.Keep;
import com.google.android.gms.ads.AdView;
import com.google.android.gms.ads.appopen.AppOpenAd;
import com.google.android.gms.ads.interstitial.InterstitialAd;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.rewarded.RewardedAd;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public final class AdDataModel {
    private int adActualPosition;
    @NotNull
    private String bannerAdType;
    @Nullable
    private transient Function0<Unit> callback;
    @Nullable
    private String currentActName;
    @NotNull
    private String eventName;
    private boolean isAdLoading;
    private int isAdStatus;
    private boolean isBannerAndNativeInUse;
    private long loadedTime;
    @Nullable
    private transient Function0<Unit> mAdClickedCallback;
    @Nullable
    private transient InterstitialAd mAdInterstitialAd;
    @NotNull
    private transient String mAdUnitName;
    @Nullable
    private transient AppOpenAd mAppOpenAd;
    @Nullable
    private transient AdView mBannerAdView;
    @Nullable
    private transient NativeAd mNativeAd;
    @NotNull
    private transient String mNativeAdId;
    @Nullable
    private transient RewardedAd mRewardedAd;
    @NotNull
    private final String name;
    @Nullable
    private transient Function0<Unit> nativeOrBannerAdLoadedCallback;
    @Nullable
    private String oldActName;
    private boolean wantToDestroyObjectAfterImpression;

    public AdDataModel() {
        this((String) null, (String) null, false, false, 0, false, (String) null, 0, 255, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ AdDataModel copy$default(AdDataModel adDataModel, String str, String str2, boolean z, boolean z2, int i, boolean z3, String str3, int i2, int i3, Object obj) {
        AdDataModel adDataModel2 = adDataModel;
        int i4 = i3;
        return adDataModel.copy((i4 & 1) != 0 ? adDataModel2.name : str, (i4 & 2) != 0 ? adDataModel2.bannerAdType : str2, (i4 & 4) != 0 ? adDataModel2.isBannerAndNativeInUse : z, (i4 & 8) != 0 ? adDataModel2.wantToDestroyObjectAfterImpression : z2, (i4 & 16) != 0 ? adDataModel2.isAdStatus : i, (i4 & 32) != 0 ? adDataModel2.isAdLoading : z3, (i4 & 64) != 0 ? adDataModel2.currentActName : str3, (i4 & 128) != 0 ? adDataModel2.adActualPosition : i2);
    }

    @NotNull
    public final String component1() {
        return this.name;
    }

    @NotNull
    public final String component2() {
        return this.bannerAdType;
    }

    public final boolean component3() {
        return this.isBannerAndNativeInUse;
    }

    public final boolean component4() {
        return this.wantToDestroyObjectAfterImpression;
    }

    public final int component5() {
        return this.isAdStatus;
    }

    public final boolean component6() {
        return this.isAdLoading;
    }

    @Nullable
    public final String component7() {
        return this.currentActName;
    }

    public final int component8() {
        return this.adActualPosition;
    }

    @NotNull
    public final AdDataModel copy(@NotNull String str, @NotNull String str2, boolean z, boolean z2, int i, boolean z3, @Nullable String str3, int i2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "bannerAdType");
        return new AdDataModel(str, str2, z, z2, i, z3, str3, i2);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof AdDataModel)) {
            return false;
        }
        AdDataModel adDataModel = (AdDataModel) obj;
        return C8255OooO0o0.OooO0o(this.name, adDataModel.name) && C8255OooO0o0.OooO0o(this.bannerAdType, adDataModel.bannerAdType) && this.isBannerAndNativeInUse == adDataModel.isBannerAndNativeInUse && this.wantToDestroyObjectAfterImpression == adDataModel.wantToDestroyObjectAfterImpression && this.isAdStatus == adDataModel.isAdStatus && this.isAdLoading == adDataModel.isAdLoading && C8255OooO0o0.OooO0o(this.currentActName, adDataModel.currentActName) && this.adActualPosition == adDataModel.adActualPosition;
    }

    public final int getAdActualPosition() {
        return this.adActualPosition;
    }

    @NotNull
    public final String getBannerAdType() {
        return this.bannerAdType;
    }

    @Nullable
    public final Function0<Unit> getCallback() {
        return this.callback;
    }

    @Nullable
    public final String getCurrentActName() {
        return this.currentActName;
    }

    @NotNull
    public final String getEventName() {
        return this.eventName;
    }

    public final long getLoadedTime() {
        return this.loadedTime;
    }

    @Nullable
    public final Function0<Unit> getMAdClickedCallback() {
        return this.mAdClickedCallback;
    }

    @Nullable
    public final InterstitialAd getMAdInterstitialAd() {
        return this.mAdInterstitialAd;
    }

    @NotNull
    public final String getMAdUnitName() {
        return this.mAdUnitName;
    }

    @Nullable
    public final AppOpenAd getMAppOpenAd() {
        return this.mAppOpenAd;
    }

    @Nullable
    public final AdView getMBannerAdView() {
        return this.mBannerAdView;
    }

    @Nullable
    public final NativeAd getMNativeAd() {
        return this.mNativeAd;
    }

    @NotNull
    public final String getMNativeAdId() {
        return this.mNativeAdId;
    }

    @Nullable
    public final RewardedAd getMRewardedAd() {
        return this.mRewardedAd;
    }

    @NotNull
    public final String getName() {
        return this.name;
    }

    @Nullable
    public final Function0<Unit> getNativeOrBannerAdLoadedCallback() {
        return this.nativeOrBannerAdLoadedCallback;
    }

    @Nullable
    public final String getOldActName() {
        return this.oldActName;
    }

    public final boolean getWantToDestroyObjectAfterImpression() {
        return this.wantToDestroyObjectAfterImpression;
    }

    public int hashCode() {
        int R7N8DF4OVS = C0810OooO0o.R7N8DF4OVS(C0810OooO0o.Wja3o2vx62(this.isAdStatus, C0810OooO0o.R7N8DF4OVS(C0810OooO0o.R7N8DF4OVS(OooOOO0.HISPj7KHQ7(this.name.hashCode() * 31, 31, this.bannerAdType), 31, this.isBannerAndNativeInUse), 31, this.wantToDestroyObjectAfterImpression), 31), 31, this.isAdLoading);
        String str = this.currentActName;
        return Integer.hashCode(this.adActualPosition) + ((R7N8DF4OVS + (str == null ? 0 : str.hashCode())) * 31);
    }

    public final boolean isAdLoading() {
        return this.isAdLoading;
    }

    public final int isAdStatus() {
        return this.isAdStatus;
    }

    public final boolean isBannerAndNativeInUse() {
        return this.isBannerAndNativeInUse;
    }

    public final void setAdActualPosition(int i) {
        this.adActualPosition = i;
    }

    public final void setAdLoading(boolean z) {
        this.isAdLoading = z;
    }

    public final void setAdStatus(int i) {
        this.isAdStatus = i;
    }

    public final void setBannerAdType(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.bannerAdType = str;
    }

    public final void setBannerAndNativeInUse(boolean z) {
        this.isBannerAndNativeInUse = z;
    }

    public final void setCallback(@Nullable Function0<Unit> function0) {
        this.callback = function0;
    }

    public final void setCurrentActName(@Nullable String str) {
        this.currentActName = str;
    }

    public final void setEventName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.eventName = str;
    }

    public final void setLoadedTime(long j) {
        this.loadedTime = j;
    }

    public final void setMAdClickedCallback(@Nullable Function0<Unit> function0) {
        this.mAdClickedCallback = function0;
    }

    public final void setMAdInterstitialAd(@Nullable InterstitialAd interstitialAd) {
        this.mAdInterstitialAd = interstitialAd;
    }

    public final void setMAdUnitName(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.mAdUnitName = str;
    }

    public final void setMAppOpenAd(@Nullable AppOpenAd appOpenAd) {
        this.mAppOpenAd = appOpenAd;
    }

    public final void setMBannerAdView(@Nullable AdView adView) {
        this.mBannerAdView = adView;
    }

    public final void setMNativeAd(@Nullable NativeAd nativeAd) {
        this.mNativeAd = nativeAd;
    }

    public final void setMNativeAdId(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "<set-?>");
        this.mNativeAdId = str;
    }

    public final void setMRewardedAd(@Nullable RewardedAd rewardedAd) {
        this.mRewardedAd = rewardedAd;
    }

    public final void setNativeOrBannerAdLoadedCallback(@Nullable Function0<Unit> function0) {
        this.nativeOrBannerAdLoadedCallback = function0;
    }

    public final void setOldActName(@Nullable String str) {
        this.oldActName = str;
    }

    public final void setWantToDestroyObjectAfterImpression(boolean z) {
        this.wantToDestroyObjectAfterImpression = z;
    }

    @NotNull
    public String toString() {
        String str = this.name;
        String str2 = this.bannerAdType;
        boolean z = this.isBannerAndNativeInUse;
        boolean z2 = this.wantToDestroyObjectAfterImpression;
        int i = this.isAdStatus;
        boolean z3 = this.isAdLoading;
        String str3 = this.currentActName;
        int i2 = this.adActualPosition;
        StringBuilder OooO0oo = OooOOO0.OooO0oo("AdDataModel(name=", str, ", bannerAdType=", str2, ", isBannerAndNativeInUse=");
        OooO0oo.append(z);
        OooO0oo.append(", wantToDestroyObjectAfterImpression=");
        OooO0oo.append(z2);
        OooO0oo.append(", isAdStatus=");
        OooO0oo.append(i);
        OooO0oo.append(", isAdLoading=");
        OooO0oo.append(z3);
        OooO0oo.append(", currentActName=");
        OooO0oo.append(str3);
        OooO0oo.append(", adActualPosition=");
        OooO0oo.append(i2);
        OooO0oo.append(")");
        return OooO0oo.toString();
    }

    public AdDataModel(@NotNull String str, @NotNull String str2, boolean z, boolean z2, int i, boolean z3, @Nullable String str3, int i2) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(str2, "bannerAdType");
        this.name = str;
        this.bannerAdType = str2;
        this.isBannerAndNativeInUse = z;
        this.wantToDestroyObjectAfterImpression = z2;
        this.isAdStatus = i;
        this.isAdLoading = z3;
        this.currentActName = str3;
        this.adActualPosition = i2;
        this.eventName = "";
        this.mAdUnitName = "";
        this.mNativeAdId = "";
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ AdDataModel(java.lang.String r10, java.lang.String r11, boolean r12, boolean r13, int r14, boolean r15, java.lang.String r16, int r17, int r18, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r19) {
        /*
            r9 = this;
            r0 = r18
            r1 = r0 & 1
            if (r1 == 0) goto L_0x0009
            java.lang.String r1 = "AD"
            goto L_0x000a
        L_0x0009:
            r1 = r10
        L_0x000a:
            r2 = r0 & 2
            if (r2 == 0) goto L_0x0011
            java.lang.String r2 = ""
            goto L_0x0012
        L_0x0011:
            r2 = r11
        L_0x0012:
            r3 = r0 & 4
            r4 = 0
            if (r3 == 0) goto L_0x0019
            r3 = r4
            goto L_0x001a
        L_0x0019:
            r3 = r12
        L_0x001a:
            r5 = r0 & 8
            if (r5 == 0) goto L_0x0020
            r5 = 1
            goto L_0x0021
        L_0x0020:
            r5 = r13
        L_0x0021:
            r6 = r0 & 16
            r7 = -1
            if (r6 == 0) goto L_0x0028
            r6 = r7
            goto L_0x0029
        L_0x0028:
            r6 = r14
        L_0x0029:
            r8 = r0 & 32
            if (r8 == 0) goto L_0x002e
            goto L_0x002f
        L_0x002e:
            r4 = r15
        L_0x002f:
            r8 = r0 & 64
            if (r8 == 0) goto L_0x0035
            r8 = 0
            goto L_0x0037
        L_0x0035:
            r8 = r16
        L_0x0037:
            r0 = r0 & 128(0x80, float:1.794E-43)
            if (r0 == 0) goto L_0x003c
            goto L_0x003e
        L_0x003c:
            r7 = r17
        L_0x003e:
            r10 = r9
            r11 = r1
            r12 = r2
            r13 = r3
            r14 = r5
            r15 = r6
            r16 = r4
            r17 = r8
            r18 = r7
            r10.<init>(r11, r12, r13, r14, r15, r16, r17, r18)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.grow.common.utilities.ads.model.AdDataModel.<init>(java.lang.String, java.lang.String, boolean, boolean, int, boolean, java.lang.String, int, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }
}
