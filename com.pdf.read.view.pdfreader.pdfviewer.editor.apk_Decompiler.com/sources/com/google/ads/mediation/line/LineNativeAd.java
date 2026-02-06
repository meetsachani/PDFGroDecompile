package com.google.ads.mediation.line;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.net.Uri;
import android.os.Bundle;
import android.os.Handler;
import android.util.Log;
import android.view.View;
import com.five_corp.ad.FiveAdErrorCode;
import com.five_corp.ad.FiveAdInterface;
import com.five_corp.ad.FiveAdLoadListener;
import com.five_corp.ad.FiveAdNativeEventListener;
import com.five_corp.ad.FiveAdState;
import com.five_corp.ad.internal.context.g;
import com.google.android.gms.ads.AdError;
import com.google.android.gms.ads.VideoOptions;
import com.google.android.gms.ads.mediation.MediationAdLoadCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdCallback;
import com.google.android.gms.ads.mediation.MediationNativeAdConfiguration;
import com.google.android.gms.ads.mediation.NativeAdMapper;
import com.google.android.gms.ads.nativead.NativeAd;
import com.google.android.gms.ads.nativead.NativeAdOptions;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.concurrent.CancellationException;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o0OO.DxDJysLV5r;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OO.eyd3OXAZgV;
import oOOO0O0O.o0OO0Ooo.BsUTWEAMAI;
import oOOO0O0O.o0OO0Ooo.C3970OooOO0o;
import oOOO0O0O.o0OO0Ooo.OooO0O0;
import oOOO0O0O.o0OO0Ooo.OooO0OO;
import oOOO0O0O.o0OO0Ooo.OooOOO0;
import oOOO0O0O.o0OO0o0.C3979cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8388OoooO0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LineNativeAd extends NativeAdMapper implements FiveAdLoadListener, FiveAdNativeEventListener {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    /* access modifiers changed from: private */
    @Nullable
    public static final String TAG = C8256OooO0oO.Wja3o2vx62(LineNativeAd.class).getSimpleName();
    /* access modifiers changed from: private */
    @NotNull
    public final C8365OooOo0 adapterScope;
    @NotNull
    private final String appId;
    @NotNull
    private final String bidResponse;
    /* access modifiers changed from: private */
    @NotNull
    public final Context context;
    /* access modifiers changed from: private */
    @Nullable
    public MediationNativeAdCallback mediationNativeAdCallback;
    /* access modifiers changed from: private */
    @NotNull
    public final MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationNativeAdLoadCallback;
    /* access modifiers changed from: private */
    public OooO0OO nativeAd;
    /* access modifiers changed from: private */
    @NotNull
    public final NativeAdOptions nativeAdOptions;
    @Nullable
    private final String slotId;
    @NotNull
    private final String watermark;

    public static final class Companion {
        private Companion() {
        }

        /* renamed from: newInstance-0E7RQCE$default  reason: not valid java name */
        public static Object m241newInstance0E7RQCE$default(Companion companion, MediationNativeAdConfiguration mediationNativeAdConfiguration, MediationAdLoadCallback mediationAdLoadCallback, C9869SJowARcXwM sJowARcXwM, int i, Object obj) {
            if ((i & 4) != 0) {
                sJowARcXwM = new C8388OoooO0(LineSdkFactory.INSTANCE.getBACKGROUND_EXECUTOR$line_release());
            }
            return companion.m242newInstance0E7RQCE(mediationNativeAdConfiguration, mediationAdLoadCallback, sJowARcXwM);
        }

        @NotNull
        /* renamed from: newInstance-0E7RQCE  reason: not valid java name */
        public final Object m242newInstance0E7RQCE(@NotNull MediationNativeAdConfiguration mediationNativeAdConfiguration, @NotNull MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, @NotNull C9869SJowARcXwM sJowARcXwM) {
            C8255OooO0o0.OooOOO0(mediationNativeAdConfiguration, "mediationNativeAdConfiguration");
            C8255OooO0o0.OooOOO0(mediationAdLoadCallback, "mediationNativeAdLoadCallback");
            C8255OooO0o0.OooOOO0(sJowARcXwM, "coroutineContext");
            Context context = mediationNativeAdConfiguration.getContext();
            C8255OooO0o0.OooOO0o(context, "getContext(...)");
            Bundle serverParameters = mediationNativeAdConfiguration.getServerParameters();
            C8255OooO0o0.OooOO0o(serverParameters, "getServerParameters(...)");
            String string = serverParameters.getString(LineMediationAdapter.KEY_APP_ID);
            if (string == null || string.length() == 0) {
                AdError adError = new AdError(101, LineMediationAdapter.ERROR_MSG_MISSING_APP_ID, "com.google.ads.mediation.line");
                mediationAdLoadCallback.onFailure(adError);
                return Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(new NoSuchElementException(adError.getMessage())));
            }
            String string2 = serverParameters.getString(LineMediationAdapter.KEY_SLOT_ID);
            String bidResponse = mediationNativeAdConfiguration.getBidResponse();
            C8255OooO0o0.OooOO0o(bidResponse, "getBidResponse(...)");
            String watermark = mediationNativeAdConfiguration.getWatermark();
            C8255OooO0o0.OooOO0o(watermark, "getWatermark(...)");
            NativeAdOptions nativeAdOptions = mediationNativeAdConfiguration.getNativeAdOptions();
            C8255OooO0o0.OooOO0o(nativeAdOptions, "getNativeAdOptions(...)");
            return Result.m4391constructorimpl(new LineNativeAd(context, string, string2, bidResponse, watermark, nativeAdOptions, mediationAdLoadCallback, C6887OooO0oo.HISPj7KHQ7(sJowARcXwM), (C8263OyIbF7L6XB) null));
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class LineNativeImage extends NativeAd.Image {
        @NotNull
        private final Drawable drawable;

        public LineNativeImage(@NotNull Drawable drawable2) {
            C8255OooO0o0.OooOOO0(drawable2, "drawable");
            this.drawable = drawable2;
        }

        @NotNull
        public Drawable getDrawable() {
            return this.drawable;
        }

        public double getScale() {
            return 1.0d;
        }

        @NotNull
        public Uri getUri() {
            Uri uri = Uri.EMPTY;
            C8255OooO0o0.OooOO0o(uri, "EMPTY");
            return uri;
        }
    }

    public /* synthetic */ LineNativeAd(Context context2, String str, String str2, String str3, String str4, NativeAdOptions nativeAdOptions2, MediationAdLoadCallback mediationAdLoadCallback, C8365OooOo0 oooOo0, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context2, str, str2, str3, str4, nativeAdOptions2, mediationAdLoadCallback, oooOo0);
    }

    /* access modifiers changed from: private */
    public final Object loadImages(C9872eyd3OXAZgV<? super Boolean> eyd3oxazgv) {
        OooO0O0 oooO0O0;
        C8347OooO0O0 oooO0O02 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv));
        oooO0O02.OooOO0();
        OooO0OO access$getNativeAd$p = this.nativeAd;
        if (access$getNativeAd$p != null) {
            LineNativeAd$loadImages$2$1 lineNativeAd$loadImages$2$1 = new LineNativeAd$loadImages$2$1(this);
            DxDJysLV5r HISPj7KHQ7 = access$getNativeAd$p.HISPj7KHQ7();
            Handler handler = access$getNativeAd$p.o0000oo0;
            if (HISPj7KHQ7 == null) {
                handler.post(new OooO0O0(lineNativeAd$loadImages$2$1, 0));
            } else {
                C3979cWbN6pumKk cwbn6pumkk = HISPj7KHQ7.HISPj7KHQ7.OooO0OO;
                if (cwbn6pumkk == null) {
                    handler.post(new OooO0O0(lineNativeAd$loadImages$2$1, 1));
                } else {
                    HISPj7KHQ7.cWbN6pumKk.OooO0Oo(cwbn6pumkk, new C3970OooOO0o(lineNativeAd$loadImages$2$1, 0));
                }
            }
            OooO0OO access$getNativeAd$p2 = this.nativeAd;
            if (access$getNativeAd$p2 != null) {
                LineNativeAd$loadImages$2$2 lineNativeAd$loadImages$2$2 = new LineNativeAd$loadImages$2$2(this, oooO0O02);
                DxDJysLV5r HISPj7KHQ72 = access$getNativeAd$p2.HISPj7KHQ7();
                Handler handler2 = access$getNativeAd$p2.o0000oo0;
                if (HISPj7KHQ72 == null) {
                    oooO0O0 = new OooO0O0(lineNativeAd$loadImages$2$2, 2);
                } else {
                    C3979cWbN6pumKk cwbn6pumkk2 = HISPj7KHQ72.HISPj7KHQ7.OooO0Oo;
                    if (cwbn6pumkk2 == null) {
                        oooO0O0 = new OooO0O0(lineNativeAd$loadImages$2$2, 3);
                    } else {
                        HISPj7KHQ72.cWbN6pumKk.OooO0Oo(cwbn6pumkk2, new C3970OooOO0o(lineNativeAd$loadImages$2$2, 1));
                        Object OooO = oooO0O02.OooO();
                        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
                        return OooO;
                    }
                }
                handler2.post(oooO0O0);
                Object OooO2 = oooO0O02.OooO();
                CoroutineSingletons coroutineSingletons2 = CoroutineSingletons.COROUTINE_SUSPENDED;
                return OooO2;
            }
            C8255OooO0o0.Ooooo00("nativeAd");
            throw null;
        }
        C8255OooO0o0.Ooooo00("nativeAd");
        throw null;
    }

    /* access modifiers changed from: private */
    public final Object mapNativeAd(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object OooOo0O = C6887OooO0oo.OooOo0O(new LineNativeAd$mapNativeAd$2(this, (C9872eyd3OXAZgV<? super LineNativeAd$mapNativeAd$2>) null), eyd3oxazgv);
        return OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED ? OooOo0O : Unit.INSTANCE;
    }

    public final void loadAd() {
        String str = this.slotId;
        if (str == null || str.length() == 0) {
            this.mediationNativeAdLoadCallback.onFailure(new AdError(102, LineMediationAdapter.ERROR_MSG_MISSING_SLOT_ID, "com.google.ads.mediation.line"));
            return;
        }
        LineInitializer.INSTANCE.initialize(this.context, this.appId);
        this.nativeAd = LineSdkFactory.INSTANCE.getDelegate$line_release().createFiveAdNative(this.context, this.slotId);
        VideoOptions videoOptions = this.nativeAdOptions.getVideoOptions();
        boolean z = true;
        if (videoOptions != null) {
            OooO0OO oooO0OO = this.nativeAd;
            if (oooO0OO != null) {
                oooO0OO.enableSound(!videoOptions.getStartMuted());
            } else {
                C8255OooO0o0.Ooooo00("nativeAd");
                throw null;
            }
        }
        OooO0OO oooO0OO2 = this.nativeAd;
        if (oooO0OO2 != null) {
            oooO0OO2.setLoadListener(this);
            OooO0OO oooO0OO3 = this.nativeAd;
            if (oooO0OO3 != null) {
                synchronized (oooO0OO3.o0000o0O) {
                    try {
                        if (oooO0OO3.o0000o0o == FiveAdState.NOT_LOADED) {
                            oooO0OO3.o0000o0o = FiveAdState.LOADING;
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
                    oooO0OO3.o0000OO.R7N8DF4OVS.Wja3o2vx62(oooO0OO3.o0000OOo, g.f4089b, oooO0OO3.o0000Oo.DxDJysLV5r(), oooO0OO3.o0000oOO);
                    return;
                }
                oooO0OO3.o0000OOO.Wja3o2vx62(FiveAdErrorCode.INVALID_STATE);
                Log.e("com.five_corp.ad.FiveAdNative", "Invalid state, loadAdAsync is ignored.");
                return;
            }
            C8255OooO0o0.Ooooo00("nativeAd");
            throw null;
        }
        C8255OooO0o0.Ooooo00("nativeAd");
        throw null;
    }

    public final void loadRtbAd() {
        BsUTWEAMAI HISPj7KHQ7 = BsUTWEAMAI.HISPj7KHQ7(this.context, LineInitializer.INSTANCE.getFiveAdConfig(this.appId), false);
        if (HISPj7KHQ7 != null) {
            eyd3OXAZgV eyd3oxazgv = new eyd3OXAZgV(this.bidResponse, this.watermark);
            LineNativeAd$loadRtbAd$1 lineNativeAd$loadRtbAd$1 = new LineNativeAd$loadRtbAd$1(this);
            g gVar = g.f4089b;
            com.facebook.login.BsUTWEAMAI bsUTWEAMAI = new com.facebook.login.BsUTWEAMAI(16, HISPj7KHQ7, lineNativeAd$loadRtbAd$1);
            HISPj7KHQ7.SJowARcXwM.post(new OooOo(HISPj7KHQ7, eyd3oxazgv, gVar, new R7N8DF4OVS(lineNativeAd$loadRtbAd$1, 4), bsUTWEAMAI, 5));
        }
    }

    public void onClick(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line native ad did record a click.");
        MediationNativeAdCallback mediationNativeAdCallback2 = this.mediationNativeAdCallback;
        if (mediationNativeAdCallback2 != null) {
            mediationNativeAdCallback2.reportAdClicked();
            mediationNativeAdCallback2.onAdLeftApplication();
        }
    }

    public void onFiveAdLoad(@NotNull FiveAdInterface fiveAdInterface) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        String str = TAG;
        String slotId2 = fiveAdInterface.getSlotId();
        Log.d(str, "Finished loading Line Native Ad for slotId: " + slotId2);
        HISPj7KHQ7.HISPj7KHQ7(this.adapterScope, (C9869SJowARcXwM) null, new LineNativeAd$onFiveAdLoad$1(this, (C9872eyd3OXAZgV<? super LineNativeAd$onFiveAdLoad$1>) null), 3);
    }

    public void onFiveAdLoadError(@NotNull FiveAdInterface fiveAdInterface, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(fiveAdInterface, "ad");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, IronSourceConstants.EVENTS_ERROR_CODE);
        C6887OooO0oo.OooO0oo(this.adapterScope, (CancellationException) null);
        AdError adError = new AdError(fiveAdErrorCode.value, String.format(LineMediationAdapter.ERROR_MSG_AD_LOADING, Arrays.copyOf(new Object[]{fiveAdErrorCode.name()}, 1)), LineMediationAdapter.SDK_ERROR_DOMAIN);
        Log.w(TAG, adError.getMessage());
        this.mediationNativeAdLoadCallback.onFailure(adError);
    }

    public void onImpression(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line native ad recorded an impression.");
        MediationNativeAdCallback mediationNativeAdCallback2 = this.mediationNativeAdCallback;
        if (mediationNativeAdCallback2 != null) {
            mediationNativeAdCallback2.reportAdImpression();
        }
    }

    public void onPause(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line video native ad paused");
    }

    public void onPlay(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line video native ad start");
    }

    public void onRemove(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line native ad closed");
    }

    public void onViewError(@NotNull OooO0OO oooO0OO, @NotNull FiveAdErrorCode fiveAdErrorCode) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        C8255OooO0o0.OooOOO0(fiveAdErrorCode, "fiveAdErrorCode");
        Log.w(TAG, "There was an error displaying the ad.");
    }

    public void onViewThrough(@NotNull OooO0OO oooO0OO) {
        C8255OooO0o0.OooOOO0(oooO0OO, "fiveAdNative");
        Log.d(TAG, "Line video native ad viewed");
    }

    public void trackViews(@NotNull View view, @NotNull Map<String, View> map, @NotNull Map<String, View> map2) {
        com.five_corp.ad.HISPj7KHQ7 hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(view, "containerView");
        C8255OooO0o0.OooOOO0(map, "clickableAssetViews");
        C8255OooO0o0.OooOOO0(map2, "nonClickableAssetViews");
        OooO0OO oooO0OO = this.nativeAd;
        if (oooO0OO != null) {
            View adChoicesContent = getAdChoicesContent();
            List<View> o0000oo0 = OooOO0.o0000oo0(map.values());
            synchronized (oooO0OO.o0000o0O) {
                hISPj7KHQ7 = oooO0OO.o0000o;
            }
            if (hISPj7KHQ7 == null) {
                Log.e("com.five_corp.ad.FiveAdNative", "You can call `registerViews` after ad is loaded.");
                return;
            }
            hISPj7KHQ7.OyIbF7L6XB.R7N8DF4OVS = view;
            if (adChoicesContent != null) {
                adChoicesContent.setOnClickListener(new OooOOO0(hISPj7KHQ7, 0));
            }
            for (View onClickListener : o0000oo0) {
                onClickListener.setOnClickListener(new OooOOO0(hISPj7KHQ7, 1));
            }
            return;
        }
        C8255OooO0o0.Ooooo00("nativeAd");
        throw null;
    }

    private LineNativeAd(Context context2, String str, String str2, String str3, String str4, NativeAdOptions nativeAdOptions2, MediationAdLoadCallback<NativeAdMapper, MediationNativeAdCallback> mediationAdLoadCallback, C8365OooOo0 oooOo0) {
        this.context = context2;
        this.appId = str;
        this.slotId = str2;
        this.bidResponse = str3;
        this.watermark = str4;
        this.nativeAdOptions = nativeAdOptions2;
        this.mediationNativeAdLoadCallback = mediationAdLoadCallback;
        this.adapterScope = oooOo0;
    }
}
