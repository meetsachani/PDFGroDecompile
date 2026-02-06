package com.vungle.ads.internal;

import android.content.Context;
import android.content.Intent;
import com.ironsource.d9;
import com.vungle.ads.AdExpiredError;
import com.vungle.ads.AdExpiredOnPlayError;
import com.vungle.ads.AdMarkupInvalidError;
import com.vungle.ads.AdMarkupJsonError;
import com.vungle.ads.AdNotLoadedCantPlay;
import com.vungle.ads.InvalidAdStateError;
import com.vungle.ads.InvalidBannerSizeError;
import com.vungle.ads.InvalidWaterfallPlacementError;
import com.vungle.ads.PlacementAdTypeMismatchError;
import com.vungle.ads.PlacementNotFoundError;
import com.vungle.ads.SdkNotInitialized;
import com.vungle.ads.ServiceLocator$Companion;
import com.vungle.ads.VungleError;
import com.vungle.ads.internal.load.AdRequest;
import com.vungle.ads.internal.load.BaseAdLoader;
import com.vungle.ads.internal.load.RealtimeAdLoader;
import com.vungle.ads.internal.model.BidPayload;
import com.vungle.ads.internal.network.VungleApiClient;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import com.vungle.ads.internal.protos.Sdk$SDKMetric;
import com.vungle.ads.internal.signals.SignalManager;
import com.vungle.ads.internal.task.CleanupJob;
import com.vungle.ads.internal.ui.AdActivity;
import java.lang.ref.WeakReference;
import java.util.List;
import kotlin.LazyThreadSafetyMode;
import kotlin.NoWhenBranchMatchedException;
import kotlin.NotImplementedError;
import oOOO0O0O.oO00o.C7406OooO0o0;
import oOOO0O0O.oO00oO0.C7449OooOo0;
import oOOO0O0O.oO00oO0.o0000O00;
import oOOO0O0O.oO00oO0O.C7506Wja3o2vx62;
import oOOO0O0O.oO00oO0o.C7513eyd3OXAZgV;
import oOOO0O0O.oO00oOo0.C7538HISPj7KHQ7;
import oOOO0O0O.oO0OO00O.C7753OooO0oO;
import oOOO0O0O.oO0OO00O.OooO;
import oOOO0O0O.oO0OO0oO.R7N8DF4OVS;
import oOOO0O0O.oO0OOO0O.C7804OooO0Oo;
import oOOO0O0O.oO0OOO0O.DxDJysLV5r;
import oOOO0O0O.oO0OOO0O.HISPj7KHQ7;
import oOOO0O0O.oO0OOO0O.Wja3o2vx62;
import oOOO0O0O.oO0OOO0O.eyd3OXAZgV;
import oOOO0O0O.oO0OOOo0.C7843OoooO;
import oOOO0O0O.oO0OOOo0.C7846OoooO0O;
import oOOO0O0O.oO0OOOo0.C7847OoooOO0;
import oOOO0O0O.oO0OOOo0.C7848OoooOOO;
import oOOO0O0O.oO0OOOo0.C7850OoooOo0;
import oOOO0O0O.oO0OOOo0.SJowARcXwM;
import oOOO0O0O.oO0OoooO.C8044OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0O;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oO0ooO0.C8626OooO0Oo;
import oOOO0O0O.oO0ooO0.C8639Wja3o2vx62;
import oOOO0O0O.oOo00o0o.C9885HISPj7KHQ7;
import oOOO0O0O.oOo00o0o.C9888cWbN6pumKk;
import oOOO0O0O.oOo00oO0.C9900OooO0oo;
import oOOO0O0O.oOo00oO0.C9903SJowARcXwM;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public abstract class AdInternal implements C9885HISPj7KHQ7 {
    @NotNull
    public static final HISPj7KHQ7 Companion = new HISPj7KHQ7((C8263OyIbF7L6XB) null);
    @NotNull
    private static final String TAG = "AdInternal";
    /* access modifiers changed from: private */
    public static final boolean THROW_ON_ILLEGAL_TRANSITION = false;
    @NotNull
    private static final C8639Wja3o2vx62 json = C8626OooO0Oo.HISPj7KHQ7(AdInternal$Companion$json$1.INSTANCE);
    @Nullable
    private C9885HISPj7KHQ7 adLoaderCallback;
    @NotNull
    private AdState adState = AdState.NEW;
    @Nullable
    private C7449OooOo0 advertisement;
    @Nullable
    private BaseAdLoader baseAdLoader;
    @Nullable
    private BidPayload bidPayload;
    @NotNull
    private final Context context;
    @Nullable
    private C7847OoooOO0 loadMetric;
    @Nullable
    private C7753OooO0oO logEntry;
    @Nullable
    private o0000O00 placement;
    @Nullable
    private WeakReference<Context> playContext;
    @Nullable
    private C7847OoooOO0 requestMetric;
    @NotNull
    private final C7847OoooOO0 showToValidationMetric;
    @NotNull
    private final C8218SJowARcXwM signalManager$delegate;
    @NotNull
    private final C7847OoooOO0 validationToPresentMetric;
    @NotNull
    private final C8218SJowARcXwM vungleApiClient$delegate;

    public enum AdState {
        ;

        public static final class ERROR extends AdState {
            public ERROR(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return adState == AdState.FINISHED;
            }
        }

        public static final class FINISHED extends AdState {
            public FINISHED(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return false;
            }
        }

        public static final class LOADING extends AdState {
            public LOADING(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return adState == AdState.READY || adState == AdState.ERROR;
            }
        }

        public static final class NEW extends AdState {
            public NEW(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return adState == AdState.LOADING || adState == AdState.READY || adState == AdState.ERROR;
            }
        }

        public static final class PLAYING extends AdState {
            public PLAYING(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return adState == AdState.FINISHED || adState == AdState.ERROR;
            }
        }

        public static final class READY extends AdState {
            public READY(String str, int i) {
                super(str, i, (C8263OyIbF7L6XB) null);
            }

            public boolean canTransitionTo(@NotNull AdState adState) {
                C8255OooO0o0.OooOOO0(adState, "adState");
                return adState == AdState.PLAYING || adState == AdState.FINISHED || adState == AdState.ERROR;
            }
        }

        public abstract boolean canTransitionTo(@NotNull AdState adState);

        public final boolean isTerminalState() {
            return OooOO0O.o00Ooo(FINISHED, ERROR).contains(this);
        }

        @NotNull
        public final AdState transitionTo(@NotNull AdState adState) {
            C8255OooO0o0.OooOOO0(adState, "adState");
            if (this != adState && !canTransitionTo(adState)) {
                String str = "Cannot transition from " + name() + " to " + adState.name();
                if (!AdInternal.THROW_ON_ILLEGAL_TRANSITION) {
                    OooO.Companion.e(AdInternal.TAG, "Illegal state transition", new IllegalStateException(str));
                } else {
                    throw new IllegalStateException(str);
                }
            }
            return adState;
        }
    }

    public AdInternal(@NotNull Context context2) {
        C8255OooO0o0.OooOOO0(context2, "context");
        this.context = context2;
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        this.vungleApiClient$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$special$$inlined$inject$1(context2));
        this.showToValidationMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_SHOW_TO_VALIDATION_DURATION_MS);
        this.validationToPresentMetric = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_VALIDATION_TO_PRESENT_DURATION_MS);
        this.signalManager$delegate = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$special$$inlined$inject$2(context2));
    }

    /* renamed from: _set_adState_$lambda-1$lambda-0  reason: not valid java name */
    private static final C9903SJowARcXwM m4330_set_adState_$lambda1$lambda0(C8218SJowARcXwM sJowARcXwM) {
        return (C9903SJowARcXwM) sJowARcXwM.getValue();
    }

    public static /* synthetic */ VungleError canPlayAd$default(AdInternal adInternal, boolean z, int i, Object obj) {
        if (obj == null) {
            if ((i & 1) != 0) {
                z = false;
            }
            return adInternal.canPlayAd(z);
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: canPlayAd");
    }

    private final SignalManager getSignalManager() {
        return (SignalManager) this.signalManager$delegate.getValue();
    }

    private final VungleApiClient getVungleApiClient() {
        return (VungleApiClient) this.vungleApiClient$delegate.getValue();
    }

    /* renamed from: loadAd$lambda-2  reason: not valid java name */
    private static final C7506Wja3o2vx62 m4331loadAd$lambda2(C8218SJowARcXwM sJowARcXwM) {
        return (C7506Wja3o2vx62) sJowARcXwM.getValue();
    }

    /* renamed from: loadAd$lambda-3  reason: not valid java name */
    private static final R7N8DF4OVS m4332loadAd$lambda3(C8218SJowARcXwM sJowARcXwM) {
        return (R7N8DF4OVS) sJowARcXwM.getValue();
    }

    /* renamed from: loadAd$lambda-4  reason: not valid java name */
    private static final oOOO0O0O.oO0OO00O.OooOO0O m4333loadAd$lambda4(C8218SJowARcXwM sJowARcXwM) {
        return (oOOO0O0O.oO0OO00O.OooOO0O) sJowARcXwM.getValue();
    }

    /* renamed from: loadAd$lambda-5  reason: not valid java name */
    private static final C7406OooO0o0 m4334loadAd$lambda5(C8218SJowARcXwM sJowARcXwM) {
        return (C7406OooO0o0) sJowARcXwM.getValue();
    }

    /* renamed from: onSuccess$lambda-10$lambda-8  reason: not valid java name */
    private static final oOOO0O0O.oO0OoooO.OooOO0O m4335onSuccess$lambda10$lambda8(C8218SJowARcXwM sJowARcXwM) {
        return (oOOO0O0O.oO0OoooO.OooOO0O) sJowARcXwM.getValue();
    }

    public void adLoadedAndUpdateConfigure$vungle_ads_release(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
    }

    @Nullable
    public final VungleError canPlayAd(boolean z) {
        VungleError vungleError;
        C7449OooOo0 oooOo0 = this.advertisement;
        if (oooOo0 == null) {
            vungleError = new AdNotLoadedCantPlay("adv is null on onPlay=" + z);
        } else {
            AdState adState2 = this.adState;
            if (adState2 == AdState.PLAYING) {
                vungleError = new InvalidAdStateError(Sdk$SDKError.Reason.AD_IS_PLAYING, "Current ad is playing");
            } else if (adState2 != AdState.READY) {
                Sdk$SDKError.Reason reason = Sdk$SDKError.Reason.AD_NOT_LOADED;
                vungleError = new InvalidAdStateError(reason, this.adState + " is not READY");
            } else if (oooOo0 == null || !oooOo0.hasExpired()) {
                return null;
            } else {
                vungleError = z ? new AdExpiredOnPlayError() : new AdExpiredError("adv has expired on canPlayAd()");
            }
        }
        if (z) {
            vungleError.setLogEntry$vungle_ads_release(this.logEntry).logErrorNoReturnValue$vungle_ads_release();
        }
        return vungleError;
    }

    public final void cancelDownload$vungle_ads_release() {
        BaseAdLoader baseAdLoader2 = this.baseAdLoader;
        if (baseAdLoader2 != null) {
            baseAdLoader2.cancel();
        }
    }

    @Nullable
    public abstract C7848OoooOOO getAdSizeForAdRequest();

    @NotNull
    public final AdState getAdState() {
        return this.adState;
    }

    @Nullable
    public final C7449OooOo0 getAdvertisement() {
        return this.advertisement;
    }

    @Nullable
    public final BidPayload getBidPayload() {
        return this.bidPayload;
    }

    @NotNull
    public final Context getContext() {
        return this.context;
    }

    @Nullable
    public final C7753OooO0oO getLogEntry$vungle_ads_release() {
        return this.logEntry;
    }

    @Nullable
    public final o0000O00 getPlacement() {
        return this.placement;
    }

    @NotNull
    public final C7847OoooOO0 getShowToValidationMetric$vungle_ads_release() {
        return this.showToValidationMetric;
    }

    @NotNull
    public final C7847OoooOO0 getValidationToPresentMetric$vungle_ads_release() {
        return this.validationToPresentMetric;
    }

    public final boolean isErrorTerminal$vungle_ads_release(int i) {
        return this.adState == AdState.READY && i == 304;
    }

    public abstract boolean isValidAdSize(@Nullable C7848OoooOOO ooooOOO);

    public abstract boolean isValidAdTypeForPlacement(@NotNull o0000O00 o0000o00);

    public final void loadAd(@NotNull String str, @Nullable String str2, @NotNull C9885HISPj7KHQ7 hISPj7KHQ7) {
        Sdk$SDKError.Reason reason;
        String str3 = str;
        String str4 = str2;
        C9885HISPj7KHQ7 hISPj7KHQ72 = hISPj7KHQ7;
        C8255OooO0o0.OooOOO0(str3, d9.j);
        C8255OooO0o0.OooOOO0(hISPj7KHQ72, "adLoaderCallback");
        SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, Sdk$SDKMetric.SDKMetricType.LOAD_AD_API, 0, this.logEntry, (String) null, 10, (Object) null);
        C7847OoooOO0 ooooOO0 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_ADO_DURATION_MS);
        this.loadMetric = ooooOO0;
        ooooOO0.markStart();
        this.adLoaderCallback = hISPj7KHQ72;
        if (!C7850OoooOo0.Companion.isInitialized()) {
            hISPj7KHQ72.onFailure(new SdkNotInitialized("SDK not initialized").setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        ConfigManager configManager = ConfigManager.INSTANCE;
        o0000O00 placement2 = configManager.getPlacement(str3);
        if (placement2 != null) {
            this.placement = placement2;
            if (!isValidAdTypeForPlacement(placement2)) {
                hISPj7KHQ72.onFailure(new PlacementAdTypeMismatchError(placement2.getReferenceId()).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
                return;
            } else if ((placement2.getHeaderBidding() && (str4 == null || str2.length() == 0)) || !(placement2.getHeaderBidding() || str4 == null || str2.length() == 0)) {
                hISPj7KHQ72.onFailure(new InvalidWaterfallPlacementError(str3).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
                return;
            }
        } else if (configManager.configLastValidatedTimestamp() == -1) {
            o0000O00 o0000o00 = new o0000O00(str, false, (String) null, 6, (C8263OyIbF7L6XB) null);
            this.placement = o0000o00;
            placement2 = o0000o00;
        } else {
            hISPj7KHQ72.onFailure(new PlacementNotFoundError(str3).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        C7848OoooOOO adSizeForAdRequest = getAdSizeForAdRequest();
        String str5 = null;
        if (!isValidAdSize(adSizeForAdRequest)) {
            if (adSizeForAdRequest != null) {
                str5 = adSizeForAdRequest.toString();
            }
            hISPj7KHQ72.onFailure(new InvalidBannerSizeError(str5).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        AdState adState2 = this.adState;
        if (adState2 != AdState.NEW) {
            switch (Wja3o2vx62.$EnumSwitchMapping$0[adState2.ordinal()]) {
                case 1:
                    throw new NotImplementedError((String) null, 1, (C8263OyIbF7L6XB) null);
                case 2:
                    reason = Sdk$SDKError.Reason.AD_IS_LOADING;
                    break;
                case 3:
                    reason = Sdk$SDKError.Reason.AD_ALREADY_LOADED;
                    break;
                case 4:
                    reason = Sdk$SDKError.Reason.AD_IS_PLAYING;
                    break;
                case 5:
                    reason = Sdk$SDKError.Reason.AD_CONSUMED;
                    break;
                case 6:
                    reason = Sdk$SDKError.Reason.AD_ALREADY_FAILED;
                    break;
                default:
                    throw new NoWhenBranchMatchedException();
            }
            hISPj7KHQ72.onFailure(new InvalidAdStateError(reason, this.adState + " state is incorrect for load").setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
            return;
        }
        C7847OoooOO0 ooooOO02 = new C7847OoooOO0(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_ADO_DURATION_MS);
        this.requestMetric = ooooOO02;
        ooooOO02.markStart();
        if (!(str4 == null || str2.length() == 0)) {
            try {
                C8639Wja3o2vx62 wja3o2vx62 = json;
                this.bidPayload = (BidPayload) wja3o2vx62.HISPj7KHQ7(str4, C8368OooOo0o.OoooOoo(wja3o2vx62.DxDJysLV5r(), C8256OooO0oO.OooO0Oo(BidPayload.class)));
            } catch (IllegalArgumentException e) {
                hISPj7KHQ72.onFailure(new AdMarkupInvalidError("Unable to decode payload into BidPayload object. Error: " + e.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
                return;
            } catch (Throwable th) {
                hISPj7KHQ72.onFailure(new AdMarkupJsonError(th.getLocalizedMessage()).setLogEntry$vungle_ads_release(this.logEntry).logError$vungle_ads_release());
                return;
            }
        }
        setAdState(AdState.LOADING);
        ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
        Context context2 = this.context;
        LazyThreadSafetyMode lazyThreadSafetyMode = LazyThreadSafetyMode.SYNCHRONIZED;
        C8218SJowARcXwM HISPj7KHQ7 = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$loadAd$$inlined$inject$1(context2));
        C8218SJowARcXwM HISPj7KHQ72 = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$loadAd$$inlined$inject$2(this.context));
        C8218SJowARcXwM HISPj7KHQ73 = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$loadAd$$inlined$inject$3(this.context));
        C8218SJowARcXwM HISPj7KHQ74 = kotlin.HISPj7KHQ7.HISPj7KHQ7(lazyThreadSafetyMode, new AdInternal$loadAd$$inlined$inject$4(this.context));
        if (str4 == null || str2.length() == 0) {
            AdRequest adRequest = new AdRequest(placement2, (BidPayload) null, adSizeForAdRequest);
            this.baseAdLoader = new C9888cWbN6pumKk(this.context, getVungleApiClient(), m4332loadAd$lambda3(HISPj7KHQ72), m4331loadAd$lambda2(HISPj7KHQ7), m4334loadAd$lambda5(HISPj7KHQ74), m4333loadAd$lambda4(HISPj7KHQ73), adRequest);
        } else {
            this.baseAdLoader = new RealtimeAdLoader(this.context, getVungleApiClient(), m4332loadAd$lambda3(HISPj7KHQ72), m4331loadAd$lambda2(HISPj7KHQ7), m4334loadAd$lambda5(HISPj7KHQ74), m4333loadAd$lambda4(HISPj7KHQ73), new AdRequest(placement2, this.bidPayload, adSizeForAdRequest));
        }
        BaseAdLoader baseAdLoader2 = this.baseAdLoader;
        if (baseAdLoader2 != null) {
            baseAdLoader2.setLogEntry$vungle_ads_release(this.logEntry);
        }
        BaseAdLoader baseAdLoader3 = this.baseAdLoader;
        if (baseAdLoader3 != null) {
            baseAdLoader3.loadAd(this);
        }
    }

    public void onFailure(@NotNull VungleError vungleError) {
        C8255OooO0o0.OooOOO0(vungleError, "error");
        setAdState(AdState.ERROR);
        C7847OoooOO0 ooooOO0 = this.loadMetric;
        if (ooooOO0 != null) {
            ooooOO0.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_LOAD_TO_FAIL_CALLBACK_DURATION_MS);
            ooooOO0.markEnd();
            SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(ooooOO0, this.logEntry, String.valueOf(vungleError.getCode()));
        }
        C9885HISPj7KHQ7 hISPj7KHQ7 = this.adLoaderCallback;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onFailure(vungleError);
        }
    }

    public void onSuccess(@NotNull C7449OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        this.advertisement = oooOo0;
        setAdState(AdState.READY);
        adLoadedAndUpdateConfigure$vungle_ads_release(oooOo0);
        C9885HISPj7KHQ7 hISPj7KHQ7 = this.adLoaderCallback;
        if (hISPj7KHQ7 != null) {
            hISPj7KHQ7.onSuccess(oooOo0);
        }
        C7847OoooOO0 ooooOO0 = this.loadMetric;
        if (ooooOO0 != null) {
            if (!oooOo0.adLoadOptimizationEnabled()) {
                ooooOO0.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_LOAD_TO_CALLBACK_DURATION_MS);
            }
            ooooOO0.markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, ooooOO0, this.logEntry, (String) null, 4, (Object) null);
        }
        C7847OoooOO0 ooooOO02 = this.requestMetric;
        if (ooooOO02 != null) {
            if (!oooOo0.adLoadOptimizationEnabled()) {
                ooooOO02.setMetricType(Sdk$SDKMetric.SDKMetricType.AD_REQUEST_TO_CALLBACK_DURATION_MS);
            }
            ooooOO02.markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, ooooOO02, this.logEntry, (String) null, 4, (Object) null);
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            C8218SJowARcXwM HISPj7KHQ7 = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new AdInternal$onSuccess$lambda10$$inlined$inject$1(this.context));
            List<String> tpatUrls$default = C7449OooOo0.getTpatUrls$default(oooOo0, C7804OooO0Oo.AD_LOAD_DURATION, String.valueOf(ooooOO02.getValue()), (String) null, 4, (Object) null);
            if (tpatUrls$default != null) {
                for (String oooO0oO : tpatUrls$default) {
                    oOOO0O0O.oO0OoooO.OooOO0O.sendTpat$default(m4335onSuccess$lambda10$lambda8(HISPj7KHQ7), new C8044OooO0oO(oooO0oO).tpatKey(C7804OooO0Oo.AD_LOAD_DURATION).withLogEntry(this.logEntry).build(), false, 2, (Object) null);
                }
            }
        }
    }

    public final void play(@Nullable Context context2, @NotNull C7513eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "adPlayCallback");
        this.showToValidationMetric.markStart();
        this.playContext = context2 != null ? new WeakReference<>(context2) : null;
        VungleError canPlayAd = canPlayAd(true);
        if (canPlayAd != null) {
            eyd3oxazgv.onFailure(canPlayAd);
            if (isErrorTerminal$vungle_ads_release(canPlayAd.getCode())) {
                setAdState(AdState.ERROR);
                return;
            }
            return;
        }
        C7449OooOo0 oooOo0 = this.advertisement;
        if (oooOo0 != null) {
            eyd3OXAZgV eyd3oxazgv2 = new eyd3OXAZgV(eyd3oxazgv, this);
            cancelDownload$vungle_ads_release();
            renderAd$vungle_ads_release(eyd3oxazgv2, oooOo0);
        }
    }

    public void renderAd$vungle_ads_release(@Nullable C7513eyd3OXAZgV eyd3oxazgv, @NotNull C7449OooOo0 oooOo0) {
        Context context2;
        C8255OooO0o0.OooOOO0(oooOo0, "advertisement");
        C7538HISPj7KHQ7 hISPj7KHQ7 = AdActivity.Companion;
        hISPj7KHQ7.setEventListener$vungle_ads_release(new DxDJysLV5r(eyd3oxazgv, this.placement));
        hISPj7KHQ7.setAdvertisement$vungle_ads_release(oooOo0);
        hISPj7KHQ7.setBidPayload$vungle_ads_release(this.bidPayload);
        WeakReference<Context> weakReference = this.playContext;
        if (weakReference == null || (context2 = weakReference.get()) == null) {
            context2 = this.context;
        }
        C8255OooO0o0.OooOO0o(context2, "playContext?.get() ?: context");
        o0000O00 o0000o00 = this.placement;
        if (o0000o00 != null) {
            Intent createIntent = hISPj7KHQ7.createIntent(context2, o0000o00.getReferenceId(), oooOo0.eventId());
            oOOO0O0O.oO0OO00O.HISPj7KHQ7 hISPj7KHQ72 = oOOO0O0O.oO0OO00O.DxDJysLV5r.Companion;
            if (!hISPj7KHQ72.isForeground()) {
                OooO.Companion.d(TAG, "The ad activity is in background on play.");
                createIntent.putExtra(AdActivity.AD_INVISIBLE_LOGGED_KEY, true);
                SJowARcXwM.INSTANCE.logMetric$vungle_ads_release(new C7843OoooO(Sdk$SDKMetric.SDKMetricType.AD_VISIBILITY), this.logEntry, "1");
            }
            this.showToValidationMetric.markEnd();
            SJowARcXwM.logMetric$vungle_ads_release$default(SJowARcXwM.INSTANCE, this.showToValidationMetric, this.logEntry, (String) null, 4, (Object) null);
            this.validationToPresentMetric.markStart();
            hISPj7KHQ72.startWhenForeground(context2, (Intent) null, createIntent, (oOOO0O0O.oO00oOo0.R7N8DF4OVS) null);
        }
    }

    public final void setAdState(@NotNull AdState adState2) {
        C7449OooOo0 oooOo0;
        String eventId;
        C8255OooO0o0.OooOOO0(adState2, "value");
        if (!(!adState2.isTerminalState() || (oooOo0 = this.advertisement) == null || (eventId = oooOo0.eventId()) == null)) {
            ServiceLocator$Companion serviceLocator$Companion = C7846OoooO0O.Companion;
            C8218SJowARcXwM HISPj7KHQ7 = kotlin.HISPj7KHQ7.HISPj7KHQ7(LazyThreadSafetyMode.SYNCHRONIZED, new AdInternal$_set_adState_$lambda1$$inlined$inject$1(this.context));
            ((C9900OooO0oo) m4330_set_adState_$lambda1$lambda0(HISPj7KHQ7)).execute(CleanupJob.Companion.makeJobInfo(eventId));
        }
        this.adState = this.adState.transitionTo(adState2);
    }

    public final void setAdvertisement(@Nullable C7449OooOo0 oooOo0) {
        this.advertisement = oooOo0;
    }

    public final void setBidPayload(@Nullable BidPayload bidPayload2) {
        this.bidPayload = bidPayload2;
    }

    public final void setLogEntry$vungle_ads_release(@Nullable C7753OooO0oO oooO0oO) {
        this.logEntry = oooO0oO;
    }

    public final void setPlacement(@Nullable o0000O00 o0000o00) {
        this.placement = o0000o00;
    }
}
