package com.google.ads.mediation.line;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdInterstitialEventListener;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.f;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAd;
import com.google.android.gms.ads.mediation.MediationInterstitialAdCallback;
import com.google.android.gms.ads.mediation.MediationInterstitialAdConfiguration;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.OooO00o;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineInterstitialAd implements MediationInterstitialAd, FiveAdLoadListener, FiveAdInterstitialEventListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(LineInterstitialAd.class).getSimpleName();
    @NotNull
    private final String appId;
    @NotNull
    private final String bidResponse;
    @NotNull
    private final Context context;
    /* access modifiers changed from: private */
    public OooO00o interstitialAd;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback;
    /* access modifiers changed from: private */
    @Nullable
    public MediationInterstitialAdCallback mediationInterstitialAdCallback;
    /* access modifiers changed from: private */
    @Nullable
    public final Bundle networkExtras;
    @Nullable
    private final String slotId;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m240newInstancegIAlus(@NotNull MediationInterstitialAdConfiguration mediationInterstitialAdConfiguration, @NotNull MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationInterstitialAdConfiguration, "mediationInterstitialAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Bundle serverParameters = mediationInterstitialAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString(LineMediationAdapter.KEY_APP_ID);
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(101, LineMediationAdapter.ERROR_MSG_MISSING_APP_ID, "com.google.ads.mediation.line");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String string2 = serverParameters.getString(LineMediationAdapter.KEY_SLOT_ID);
            String bidResponse = mediationInterstitialAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationInterstitialAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            Context context = mediationInterstitialAdConfiguration.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            return Result.m4391constructorimpl(new LineInterstitialAd(context, string, string2, bidResponse, watermark, mediationAdLoadCallback, mediationInterstitialAdConfiguration.getMediationExtras(), (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ LineInterstitialAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback mediationAdLoadCallback2, Bundle bundle, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context2, str, str2, str3, str4, mediationAdLoadCallback2, bundle);
    }

    public final void loadAd() {
        String str = this.slotId;
        if (str == null || str.length() == 0) {
            this.mediationAdLoadCallback.onFailure(new AdError(102, LineMediationAdapter.ERROR_MSG_MISSING_SLOT_ID, "com.google.ads.mediation.line"));
            return;
        }
        LineInitializer.INSTANCE.initialize(this.context, this.appId);
        OooO00o createFiveAdInterstitial = LineSdkFactory.INSTANCE.getDelegate$line_release().createFiveAdInterstitial(this.context, this.slotId);
        this.interstitialAd = createFiveAdInterstitial;
        if (createFiveAdInterstitial != null) {
            createFiveAdInterstitial.setLoadListener(this);
            Bundle bundle = this.networkExtras;
            boolean z = true;
            if (bundle != null) {
                OooO00o oooO00o = this.interstitialAd;
                if (oooO00o != null) {
                    oooO00o.enableSound(bundle.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, true));
                } else {
                    C8255OooO0o0.Ooooo00("interstitialAd");
                    throw null;
                }
            }
            OooO00o oooO00o2 = this.interstitialAd;
            if (oooO00o2 != null) {
                synchronized (oooO00o2.o0000o0) {
                    try {
                        if (oooO00o2.o0000o0O == FiveAdState.NOT_LOADED) {
                            oooO00o2.o0000o0O = FiveAdState.LOADING;
                        } else {
                            z = false;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                if (z) {
                    oooO00o2.o0000OO.R7N8DF4OVS.Wja3o2vx62(oooO00o2.o0000OOo, g.c, oooO00o2.o0000Oo.DxDJysLV5r(), oooO00o2.o0000oO0);
                    return;
                }
                oooO00o2.o0000OOO.Wja3o2vx62(FiveAdErrorCode.INVALID_STATE);
                Log.e(OooO00o.o0000oOo, "Invalid state, loadAdAsync is ignored.");
                return;
            }
            C8255OooO0o0.Ooooo00("interstitialAd");
            throw null;
        }
        C8255OooO0o0.Ooooo00("interstitialAd");
        throw null;
    }

    public final void loadRtbAd() {
        BsUTWEAMAI HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(this.context, LineInitializer.INSTANCE.getFiveAdConfig(this.appId), false);
        if (HISPj7KHQ7 != null) {
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.bidResponse, this.watermark);
            LineInterstitialAd$loadRtbAd$1 lineInterstitialAd$loadRtbAd$1 = new LineInterstitialAd$loadRtbAd$1(this);
            g gVar = g.c;
            com.facebook.login.BsUTWEAMAI bsUTWEAMAI = new com.facebook.login.BsUTWEAMAI(17, HISPj7KHQ7, lineInterstitialAd$loadRtbAd$1);
            HISPj7KHQ7.SJowARcXwM.post(new OooOo(HISPj7KHQ7, eyd3oxazgv, gVar, new R7N8DF4OVS(lineInterstitialAd$loadRtbAd$1, 5), bsUTWEAMAI, 5));
        }
    }

    public void onClick(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial ad did record a click.");
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.reportAdClicked();
            mediationInterstitialAdCallback2.onAdLeftApplication();
        }
    }

    public void onFiveAdLoad(@NotNull FiveAdInterface fiveAdInterface) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        String str = TAG;
        String slotId2 = fiveAdInterface.getSlotId();
        Log.d(str, "Finished loading Line Interstitial Ad for slotId: " + slotId2);
        this.mediationInterstitialAdCallback = this.mediationAdLoadCallback.onSuccess(this);
        OooO00o oooO00o = this.interstitialAd;
        if (oooO00o != null) {
            oOOO0O0O.o0OO0o00.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.o0OO0o00.Wja3o2vx62(this, oooO00o, 1);
            C3982OooO0o0 oooO0o0 = oooO00o.o0000Oo0;
            oooO0o0.DxDJysLV5r.set(wja3o2vx62);
            oooO0o0.BsUTWEAMAI.set(new SJowARcXwM(this, oooO00o, 0));
            return;
        }
        C8255OooO0o0.Ooooo00("interstitialAd");
        throw null;
    }

    public void onFiveAdLoadError(@NotNull FiveAdInterface fiveAdInterface, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_LOADING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        this.mediationAdLoadCallback.onFailure(adError);
    }

    public void onFullScreenClose(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial ad closed");
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.onAdClosed();
        }
    }

    public void onFullScreenOpen(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial video ad opened");
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.onAdOpened();
        }
    }

    public void onImpression(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial ad recorded an impression.");
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.reportAdImpression();
        }
    }

    public void onPause(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial video ad paused");
    }

    public void onPlay(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial video ad played");
    }

    public void onViewError(@NotNull OooO00o oooO00o, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_SHOWING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        MediationInterstitialAdCallback mediationInterstitialAdCallback2 = this.mediationInterstitialAdCallback;
        if (mediationInterstitialAdCallback2 != null) {
            mediationInterstitialAdCallback2.onAdFailedToShow(adError);
        }
    }

    public void onViewThrough(@NotNull OooO00o oooO00o) {
        C8255OooO0o0.OooOOO0(oooO00o, "fiveAdInterstitial");
        Log.d(TAG, "Line interstitial video ad viewed");
    }

    public void showAd(@NotNull Context context2) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context2, "context");
        OooO00o oooO00o = this.interstitialAd;
        if (oooO00o != null) {
            synchronized (oooO00o.o0000o0) {
                hISPj7KHQ7 = oooO00o.o0000o0o;
            }
            if (hISPj7KHQ7 == null) {
                C3982OooO0o0 oooO0o0 = oooO00o.o0000Oo0;
                FiveAdErrorCode fiveAdErrorCode = FiveAdErrorCode.INVALID_STATE;
                FiveAdViewEventListener fiveAdViewEventListener = (FiveAdViewEventListener) oooO0o0.eyd3OXAZgV.get();
                if (fiveAdViewEventListener != null) {
                    fiveAdViewEventListener.onFiveAdViewError(oooO0o0.HISPj7KHQ7, fiveAdErrorCode);
                }
                f fVar = (f) oooO0o0.DxDJysLV5r.get();
                if (fVar != null) {
                    fVar.a(fiveAdErrorCode);
                }
                Log.e(OooO00o.o0000oOo, "Invalid state, showAd is ignored.");
                return;
            }
            hISPj7KHQ7.OooO00o();
            return;
        }
        C8255OooO0o0.Ooooo00("interstitialAd");
        throw null;
    }

    private LineInterstitialAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback<MediationInterstitialAd, MediationInterstitialAdCallback> mediationAdLoadCallback2, Bundle bundle) {
        this.context = context2;
        this.appId = str;
        this.slotId = str2;
        this.bidResponse = str3;
        this.watermark = str4;
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.networkExtras = bundle;
    }
}
