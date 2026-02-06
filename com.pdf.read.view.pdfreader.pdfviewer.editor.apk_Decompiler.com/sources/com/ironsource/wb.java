package com.ironsource;

import com.ironsource.mediationsdk.logger.IronSourceError;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class wb {
    @NotNull
    public static final wb a = new wb();

    private wb() {
    }

    @NotNull
    public final IronSourceError a() {
        return a(this, xg.ISErrorInitDecryptionFailure, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError b() {
        return a(this, xg.ISErrorInitHttpRequestFailed, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError c() {
        return a(this, xg.ISErrorInitInvalidResponse, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError d() {
        return a(this, xg.ISErrorLoadADMDecryptionFailure, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError e() {
        return a(this, xg.ISErrorLoadADMEmptyServerData, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError f() {
        return a(this, xg.ISErrorLoadADMEmptyWaterfall, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError g() {
        return a(this, xg.ISErrorLoadADMInvalidConfigurationForRequestedNetwork, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError h() {
        return a(this, xg.ISErrorLoadADMInvalidJSON, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError i() {
        return a(this, xg.ISErrorLoadADMNoAuctionID, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError j() {
        return a(this, xg.ISErrorLoadADMNoConfigurationForRequestedNetwork, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError k() {
        return a(this, xg.ISErrorLoadBannerNetworkViewIsNull, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError l() {
        return a(this, xg.ISErrorLoadBannerNotSupportedSize, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError m() {
        return a(this, xg.ISErrorLoadBannerSizeIsNull, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError n() {
        return a(this, xg.ISErrorLoadBiddingInNonBidding, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError o() {
        return a(this, xg.ISErrorLoadInstanceNotInInitResponse, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError p() {
        return a(this, xg.ISErrorLoadNoAdFormatConfigurations, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError q() {
        return a(this, xg.ISErrorLoadNullADM, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError r() {
        return a(this, xg.ISErrorLoadSDKNotInitialized, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError s() {
        return a(this, xg.ISErrorLoadTimedOut, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError t() {
        return a(this, xg.ISErrorShowNotReadyToShowAd, (IronSourceError) null, 2, (Object) null);
    }

    @NotNull
    public final IronSourceError a(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "networkError");
        return a(xg.ISErrorInitNetworkFailed, ironSourceError);
    }

    @NotNull
    public final IronSourceError b(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "error");
        return a(xg.ISErrorLoadNetworkFailed, ironSourceError);
    }

    @NotNull
    public final IronSourceError c(@NotNull IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(ironSourceError, "networkError");
        return a(xg.ISErrorShowNetworkFailed, ironSourceError);
    }

    @NotNull
    public final IronSourceError d(@Nullable String str) {
        return a(xg.ISErrorRewardedLoadNoConfig, str);
    }

    public static /* synthetic */ IronSourceError a(wb wbVar, xg xgVar, IronSourceError ironSourceError, int i, Object obj) {
        if ((i & 2) != 0) {
            ironSourceError = null;
        }
        return wbVar.a(xgVar, ironSourceError);
    }

    public static /* synthetic */ IronSourceError b(wb wbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return wbVar.b(str);
    }

    public static /* synthetic */ IronSourceError c(wb wbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return wbVar.d(str);
    }

    public static /* synthetic */ IronSourceError a(wb wbVar, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = "";
        }
        return wbVar.a(str);
    }

    @NotNull
    public final IronSourceError b(@Nullable String str) {
        return a(xg.ISErrorInterstitialLoadNoConfig, str);
    }

    @NotNull
    public final IronSourceError c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "description");
        return a(xg.ISErrorLoadNetworkFailed, str);
    }

    private final IronSourceError a(xg xgVar, IronSourceError ironSourceError) {
        String str;
        if (ironSourceError != null) {
            str = xgVar.c() + " Underlying network error: '" + ironSourceError.getErrorCode() + ':' + ironSourceError.getErrorMessage() + '\'';
        } else {
            str = xgVar.c();
        }
        return new IronSourceError(xgVar.b(), str);
    }

    private final IronSourceError a(xg xgVar, String str) {
        if (str == null || str.length() == 0) {
            str = xgVar.c();
        }
        return new IronSourceError(xgVar.b(), str);
    }

    @NotNull
    public final IronSourceError a(@Nullable String str) {
        return a(xg.ISErrorBannerLoadNoConfig, str);
    }
}
