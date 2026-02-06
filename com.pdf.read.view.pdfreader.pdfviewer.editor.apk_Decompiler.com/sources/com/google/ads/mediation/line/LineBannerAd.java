package com.google.ads.mediation.line;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import android.view.View;
import com.five_corp.ad.FiveAdCustomLayoutEventListener;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.internal.context.g;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.AdSize;
import com.google.android.gms.ads.MediationUtils;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationBannerAd;
import com.google.android.gms.ads.mediation.MediationBannerAdCallback;
import com.google.android.gms.ads.mediation.MediationBannerAdConfiguration;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineBannerAd implements MediationBannerAd, FiveAdLoadListener, FiveAdCustomLayoutEventListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    public static final int ERROR_CODE_MISMATCH_AD_SIZE = 103;
    @NotNull
    public static final String ERROR_MSG_MISMATCH_AD_SIZE = "Unexpected ad size loaded. Expected %sx%s but received %sx%s.";
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(LineBannerAd.class).getSimpleName();
    @NotNull
    private final AdSize adSize;
    /* access modifiers changed from: private */
    public OyIbF7L6XB adView;
    @NotNull
    private final String appId;
    @NotNull
    private final String bidResponse;
    @NotNull
    private final Context context;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback;
    /* access modifiers changed from: private */
    @Nullable
    public MediationBannerAdCallback mediationBannerAdCallback;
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
        public final Object m239newInstancegIAlus(@NotNull MediationBannerAdConfiguration mediationBannerAdConfiguration, @NotNull MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationBannerAdConfiguration, "mediationBannerAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Context context = mediationBannerAdConfiguration.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            Bundle serverParameters = mediationBannerAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            AdSize adSize = mediationBannerAdConfiguration.getAdSize();
            C8255OooO0o0.OooOO0o(adSize, "getAdSize(...)");
            String string = serverParameters.getString(LineMediationAdapter.KEY_APP_ID);
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(101, LineMediationAdapter.ERROR_MSG_MISSING_APP_ID, "com.google.ads.mediation.line");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String string2 = serverParameters.getString(LineMediationAdapter.KEY_SLOT_ID);
            String bidResponse = mediationBannerAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationBannerAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            return Result.m4391constructorimpl(new LineBannerAd(context, string, string2, bidResponse, watermark, mediationAdLoadCallback, adSize, mediationBannerAdConfiguration.getMediationExtras(), (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ LineBannerAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback mediationAdLoadCallback2, AdSize adSize2, Bundle bundle, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context2, str, str2, str3, str4, mediationAdLoadCallback2, adSize2, bundle);
    }

    @NotNull
    public View getView() {
        OyIbF7L6XB oyIbF7L6XB = this.adView;
        if (oyIbF7L6XB != null) {
            return oyIbF7L6XB;
        }
        C8255OooO0o0.Ooooo00("adView");
        throw null;
    }

    public final void loadAd() {
        String str = this.slotId;
        if (str == null || str.length() == 0) {
            this.mediationAdLoadCallback.onFailure(new AdError(102, LineMediationAdapter.ERROR_MSG_MISSING_SLOT_ID, "com.google.ads.mediation.line"));
            return;
        }
        LineInitializer.INSTANCE.initialize(this.context, this.appId);
        SdkFactory delegate$line_release = LineSdkFactory.INSTANCE.getDelegate$line_release();
        Context context2 = this.context;
        OyIbF7L6XB createFiveAdCustomLayout = delegate$line_release.createFiveAdCustomLayout(context2, this.slotId, this.adSize.getWidthInPixels(context2));
        this.adView = createFiveAdCustomLayout;
        if (createFiveAdCustomLayout != null) {
            createFiveAdCustomLayout.setLoadListener(this);
            Bundle bundle = this.networkExtras;
            boolean z = false;
            if (bundle != null) {
                OyIbF7L6XB oyIbF7L6XB = this.adView;
                if (oyIbF7L6XB != null) {
                    oyIbF7L6XB.enableSound(bundle.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, false));
                } else {
                    C8255OooO0o0.Ooooo00("adView");
                    throw null;
                }
            }
            OyIbF7L6XB oyIbF7L6XB2 = this.adView;
            if (oyIbF7L6XB2 != null) {
                synchronized (oyIbF7L6XB2.o0000o0o) {
                    try {
                        if (oyIbF7L6XB2.o0000o == FiveAdState.NOT_LOADED) {
                            oyIbF7L6XB2.o0000o = FiveAdState.LOADING;
                            z = true;
                        }
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                if (z) {
                    oyIbF7L6XB2.o0000OOO.R7N8DF4OVS.Wja3o2vx62(oyIbF7L6XB2.o0000Oo0, g.a, oyIbF7L6XB2.o0000OoO.DxDJysLV5r(), oyIbF7L6XB2.o0000oOo);
                    return;
                }
                oyIbF7L6XB2.o0000OOo.Wja3o2vx62(FiveAdErrorCode.INVALID_STATE);
                Log.e(OyIbF7L6XB.o000, "Invalid state, loadAdAsync is ignored.");
                return;
            }
            C8255OooO0o0.Ooooo00("adView");
            throw null;
        }
        C8255OooO0o0.Ooooo00("adView");
        throw null;
    }

    public final void loadRtbAd() {
        BsUTWEAMAI HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(this.context, LineInitializer.INSTANCE.getFiveAdConfig(this.appId), false);
        if (HISPj7KHQ7 != null) {
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.bidResponse, this.watermark);
            int widthInPixels = this.adSize.getWidthInPixels(this.context);
            LineBannerAd$loadRtbAd$1 lineBannerAd$loadRtbAd$1 = new LineBannerAd$loadRtbAd$1(this);
            g gVar = g.a;
            com.facebook.internal.BsUTWEAMAI bsUTWEAMAI = new com.facebook.internal.BsUTWEAMAI((Object) HISPj7KHQ7, (Object) lineBannerAd$loadRtbAd$1, widthInPixels, 2);
            HISPj7KHQ7.SJowARcXwM.post(new OooOo(HISPj7KHQ7, eyd3oxazgv, gVar, new R7N8DF4OVS(lineBannerAd$loadRtbAd$1, 3), bsUTWEAMAI, 5));
        }
    }

    public void onClick(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad did record a click.");
        MediationBannerAdCallback mediationBannerAdCallback2 = this.mediationBannerAdCallback;
        if (mediationBannerAdCallback2 != null) {
            mediationBannerAdCallback2.reportAdClicked();
            mediationBannerAdCallback2.onAdLeftApplication();
        }
    }

    public void onFiveAdLoad(@NotNull FiveAdInterface fiveAdInterface) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        String str = TAG;
        String slotId2 = fiveAdInterface.getSlotId();
        Log.d(str, "Finished loading Line Banner Ad for slotId: " + slotId2);
        OyIbF7L6XB oyIbF7L6XB = fiveAdInterface instanceof OyIbF7L6XB ? (OyIbF7L6XB) fiveAdInterface : null;
        if (oyIbF7L6XB != null) {
            float f = this.context.getResources().getDisplayMetrics().density;
            AdSize adSize2 = new AdSize(C8275HISPj7KHQ7.OoooOO0(((float) oyIbF7L6XB.getLogicalWidth()) / f), C8275HISPj7KHQ7.OoooOO0(((float) oyIbF7L6XB.getLogicalHeight()) / f));
            int width = adSize2.getWidth();
            int height = adSize2.getHeight();
            Log.d(str, "Received Banner Ad dimensions: " + width + " x " + height);
            if (MediationUtils.findClosestSize(this.context, this.adSize, C8368OooOo0o.Oooo0o0(adSize2)) == null) {
                String format = String.format(ERROR_MSG_MISMATCH_AD_SIZE, Arrays.copyOf(new Object[]{Integer.valueOf(this.adSize.getWidth()), Integer.valueOf(this.adSize.getHeight()), Integer.valueOf(oyIbF7L6XB.getLogicalWidth()), Integer.valueOf(oyIbF7L6XB.getLogicalHeight())}, 4));
                Log.w(str, format);
                this.mediationAdLoadCallback.onFailure(new AdError(103, format, "com.google.ads.mediation.line"));
                return;
            }
        }
        OyIbF7L6XB oyIbF7L6XB2 = this.adView;
        if (oyIbF7L6XB2 != null) {
            oyIbF7L6XB2.setEventListener(this);
            this.mediationBannerAdCallback = this.mediationAdLoadCallback.onSuccess(this);
            return;
        }
        C8255OooO0o0.Ooooo00("adView");
        throw null;
    }

    public void onFiveAdLoadError(@NotNull FiveAdInterface fiveAdInterface, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_LOADING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        this.mediationAdLoadCallback.onFailure(adError);
    }

    public void onImpression(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad recorded an impression.");
        MediationBannerAdCallback mediationBannerAdCallback2 = this.mediationBannerAdCallback;
        if (mediationBannerAdCallback2 != null) {
            mediationBannerAdCallback2.reportAdImpression();
        }
    }

    public void onPause(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad paused");
    }

    public void onPlay(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad played");
    }

    public void onRemove(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad removed");
    }

    public void onViewError(@NotNull OyIbF7L6XB oyIbF7L6XB, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "fiveAdErrorCode");
        Log.w(TAG, "There was an error displaying the ad.");
    }

    public void onViewThrough(@NotNull OyIbF7L6XB oyIbF7L6XB) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "fiveAdCustomLayout");
        Log.d(TAG, "Line banner ad viewed");
    }

    private LineBannerAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback<MediationBannerAd, MediationBannerAdCallback> mediationAdLoadCallback2, AdSize adSize2, Bundle bundle) {
        this.context = context2;
        this.appId = str;
        this.slotId = str2;
        this.bidResponse = str3;
        this.watermark = str4;
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.adSize = adSize2;
        this.networkExtras = bundle;
    }
}
