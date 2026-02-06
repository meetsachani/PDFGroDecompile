package com.google.ads.mediation.line;

import android.content.Context;
import android.os.Bundle;
import android.util.Log;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.FiveAdVideoRewardEventListener;
import com.five_corp.ad.FiveAdViewEventListener;
import com.five_corp.ad.HISPj7KHQ7;
import com.five_corp.ad.internal.context.g;
import com.five_corp.ad.internal.f;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAd;
import com.google.android.gms.ads.mediation.MediationRewardedAdCallback;
import com.google.android.gms.ads.mediation.MediationRewardedAdConfiguration;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Arrays;
import java.util.NoSuchElementException;
import kotlin.Result;
import kotlin.Wja3o2vx62;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.C3966OooO0Oo;
import oOOO0O0O.o0OO0o00.C3982OooO0o0;
import oOOO0O0O.o0OO0o00.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineRewardedAd implements MediationRewardedAd, FiveAdLoadListener, FiveAdVideoRewardEventListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @Nullable
    private static final String TAG = C8256OooO0oO.Wja3o2vx62(LineRewardedAd.class).getSimpleName();
    @NotNull
    private final String appId;
    @NotNull
    private final String bidResponse;
    @NotNull
    private final Context context;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback;
    /* access modifiers changed from: private */
    @Nullable
    public MediationRewardedAdCallback mediationRewardedAdCallback;
    /* access modifiers changed from: private */
    @Nullable
    public final Bundle networkExtras;
    /* access modifiers changed from: private */
    public C3966OooO0Oo rewardedAd;
    @Nullable
    private final String slotId;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        @NotNull
        /* renamed from: newInstance-gIAlu-s  reason: not valid java name */
        public final Object m243newInstancegIAlus(@NotNull MediationRewardedAdConfiguration mediationRewardedAdConfiguration, @NotNull MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback) {
            C8255OooO0o0.OooOOO0(mediationRewardedAdConfiguration, "mediationRewardedAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationAdLoadCallback");
            Bundle serverParameters = mediationRewardedAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString(LineMediationAdapter.KEY_APP_ID);
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(101, LineMediationAdapter.ERROR_MSG_MISSING_APP_ID, "com.google.ads.mediation.line");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String string2 = serverParameters.getString(LineMediationAdapter.KEY_SLOT_ID);
            String bidResponse = mediationRewardedAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationRewardedAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            Context context = mediationRewardedAdConfiguration.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            return Result.m4391constructorimpl(new LineRewardedAd(context, string, string2, bidResponse, watermark, mediationAdLoadCallback, mediationRewardedAdConfiguration.getMediationExtras(), (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public /* synthetic */ LineRewardedAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback mediationAdLoadCallback2, Bundle bundle, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context2, str, str2, str3, str4, mediationAdLoadCallback2, bundle);
    }

    public final void loadAd() {
        String str = this.slotId;
        if (str == null || str.length() == 0) {
            this.mediationAdLoadCallback.onFailure(new AdError(102, LineMediationAdapter.ERROR_MSG_MISSING_SLOT_ID, "com.google.ads.mediation.line"));
            return;
        }
        LineInitializer.INSTANCE.initialize(this.context, this.appId);
        C3966OooO0Oo createFiveVideoRewarded = LineSdkFactory.INSTANCE.getDelegate$line_release().createFiveVideoRewarded(this.context, this.slotId);
        this.rewardedAd = createFiveVideoRewarded;
        if (createFiveVideoRewarded != null) {
            createFiveVideoRewarded.setLoadListener(this);
            Bundle bundle = this.networkExtras;
            boolean z = true;
            if (bundle != null) {
                C3966OooO0Oo oooO0Oo = this.rewardedAd;
                if (oooO0Oo != null) {
                    oooO0Oo.enableSound(bundle.getBoolean(LineExtras.KEY_ENABLE_AD_SOUND, true));
                } else {
                    C8255OooO0o0.Ooooo00("rewardedAd");
                    throw null;
                }
            }
            C3966OooO0Oo oooO0Oo2 = this.rewardedAd;
            if (oooO0Oo2 != null) {
                synchronized (oooO0Oo2.o0000o0) {
                    try {
                        if (oooO0Oo2.o0000o0O == FiveAdState.NOT_LOADED) {
                            oooO0Oo2.o0000o0O = FiveAdState.LOADING;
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
                    oooO0Oo2.o0000OO.R7N8DF4OVS.Wja3o2vx62(oooO0Oo2.o0000OOo, g.d, oooO0Oo2.o0000Oo.DxDJysLV5r(), oooO0Oo2.o0000oO0);
                    return;
                }
                oooO0Oo2.o0000OOO.Wja3o2vx62(FiveAdErrorCode.INVALID_STATE);
                Log.e(C3966OooO0Oo.o0000oOo, "Invalid state, loadAdAsync is ignored.");
                return;
            }
            C8255OooO0o0.Ooooo00("rewardedAd");
            throw null;
        }
        C8255OooO0o0.Ooooo00("rewardedAd");
        throw null;
    }

    public final void loadRtbAd() {
        BsUTWEAMAI HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(this.context, LineInitializer.INSTANCE.getFiveAdConfig(this.appId), false);
        if (HISPj7KHQ7 != null) {
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.bidResponse, this.watermark);
            LineRewardedAd$loadRtbAd$1 lineRewardedAd$loadRtbAd$1 = new LineRewardedAd$loadRtbAd$1(this);
            g gVar = g.d;
            com.facebook.login.BsUTWEAMAI bsUTWEAMAI = new com.facebook.login.BsUTWEAMAI(18, HISPj7KHQ7, lineRewardedAd$loadRtbAd$1);
            HISPj7KHQ7.SJowARcXwM.post(new OooOo(HISPj7KHQ7, eyd3oxazgv, gVar, new R7N8DF4OVS(lineRewardedAd$loadRtbAd$1, 2), bsUTWEAMAI, 5));
        }
    }

    public void onClick(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad did record a click.");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.reportAdClicked();
        }
    }

    public void onFiveAdLoad(@NotNull FiveAdInterface fiveAdInterface) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        String str = TAG;
        String slotId2 = fiveAdInterface.getSlotId();
        Log.d(str, "Finished loading Line Rewarded Ad for slotId: " + slotId2);
        this.mediationRewardedAdCallback = this.mediationAdLoadCallback.onSuccess(this);
        C3966OooO0Oo oooO0Oo = this.rewardedAd;
        if (oooO0Oo != null) {
            oOOO0O0O.o0OO0o00.Wja3o2vx62 wja3o2vx62 = new oOOO0O0O.o0OO0o00.Wja3o2vx62(this, oooO0Oo, 2);
            C3982OooO0o0 oooO0o0 = oooO0Oo.o0000Oo0;
            oooO0o0.DxDJysLV5r.set(wja3o2vx62);
            oooO0o0.BsUTWEAMAI.set(new SJowARcXwM(this, oooO0Oo, 1));
            return;
        }
        C8255OooO0o0.Ooooo00("rewardedAd");
        throw null;
    }

    public void onFiveAdLoadError(@NotNull FiveAdInterface fiveAdInterface, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_LOADING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        this.mediationAdLoadCallback.onFailure(adError);
    }

    public void onFullScreenClose(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad closed");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onAdClosed();
        }
    }

    public void onFullScreenOpen(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad opened");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onAdOpened();
        }
    }

    public void onImpression(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad recorded an impression.");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.reportAdImpression();
        }
    }

    public void onPause(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad paused");
    }

    public void onPlay(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad played");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onVideoStart();
        }
    }

    public void onReward(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded ad user earned reward");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onUserEarnedReward();
        }
    }

    public void onViewError(@NotNull C3966OooO0Oo oooO0Oo, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "fiveAdErrorCode");
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_SHOWING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onAdFailedToShow(adError);
        }
    }

    public void onViewThrough(@NotNull C3966OooO0Oo oooO0Oo) {
        C8255OooO0o0.OooOOO0(oooO0Oo, "fiveAdVideoReward");
        Log.d(TAG, "Line rewarded video ad viewed");
        MediationRewardedAdCallback mediationRewardedAdCallback2 = this.mediationRewardedAdCallback;
        if (mediationRewardedAdCallback2 != null) {
            mediationRewardedAdCallback2.onVideoComplete();
        }
    }

    public void showAd(@NotNull Context context2) {
        HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(context2, "context");
        C3966OooO0Oo oooO0Oo = this.rewardedAd;
        if (oooO0Oo != null) {
            synchronized (oooO0Oo.o0000o0) {
                hISPj7KHQ7 = oooO0Oo.o0000o0o;
            }
            if (hISPj7KHQ7 == null) {
                C3982OooO0o0 oooO0o0 = oooO0Oo.o0000Oo0;
                FiveAdErrorCode fiveAdErrorCode = FiveAdErrorCode.INVALID_STATE;
                FiveAdViewEventListener fiveAdViewEventListener = (FiveAdViewEventListener) oooO0o0.eyd3OXAZgV.get();
                if (fiveAdViewEventListener != null) {
                    fiveAdViewEventListener.onFiveAdViewError(oooO0o0.HISPj7KHQ7, fiveAdErrorCode);
                }
                f fVar = (f) oooO0o0.DxDJysLV5r.get();
                if (fVar != null) {
                    fVar.a(fiveAdErrorCode);
                }
                Log.e(C3966OooO0Oo.o0000oOo, "Invalid state, showAd is ignored.");
                return;
            }
            hISPj7KHQ7.OooO00o();
            return;
        }
        C8255OooO0o0.Ooooo00("rewardedAd");
        throw null;
    }

    private LineRewardedAd(Context context2, String str, String str2, String str3, String str4, MediationAdLoadCallback<MediationRewardedAd, MediationRewardedAdCallback> mediationAdLoadCallback2, Bundle bundle) {
        this.context = context2;
        this.appId = str;
        this.slotId = str2;
        this.bidResponse = str3;
        this.watermark = str4;
        this.mediationAdLoadCallback = mediationAdLoadCallback2;
        this.networkExtras = bundle;
    }
}
