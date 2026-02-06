package com.ironsource.mediationsdk.ads.nativead;

import android.app.Activity;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.ironsource.co;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.eo;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdDataInterface;
import com.ironsource.mediationsdk.ads.nativead.interfaces.NativeAdInterface;
import com.ironsource.mediationsdk.ads.nativead.internal.InternalNativeAdListener;
import com.ironsource.mediationsdk.adunit.adapter.internal.nativead.AdapterNativeAdViewBinder;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.p;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.q9;
import java.util.UUID;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Unit;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.o0oo0oO.C6615HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayNativeAd implements NativeAdInterface, NativeAdDataInterface, InternalNativeAdListener {
    @Nullable
    private String a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private Placement f4924b;
    @Nullable
    private LevelPlayNativeAdListener c;
    @Nullable
    private co d;
    @Nullable
    private AdapterNativeAdData e;
    @Nullable
    private AdapterNativeAdViewBinder f;
    @NotNull
    private final AtomicBoolean g;

    public static final class Builder {
        @Nullable
        private String a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private LevelPlayNativeAdListener f4925b;

        @NotNull
        public final LevelPlayNativeAd build() {
            return new LevelPlayNativeAd(this, (C8263OyIbF7L6XB) null);
        }

        @Nullable
        public final LevelPlayNativeAdListener getMListener$mediationsdk_release() {
            return this.f4925b;
        }

        @Nullable
        public final String getMPlacementName$mediationsdk_release() {
            return this.a;
        }

        public final void setMListener$mediationsdk_release(@Nullable LevelPlayNativeAdListener levelPlayNativeAdListener) {
            this.f4925b = levelPlayNativeAdListener;
        }

        public final void setMPlacementName$mediationsdk_release(@Nullable String str) {
            this.a = str;
        }

        @NotNull
        public final Builder withActivity(@Nullable Activity activity) {
            ContextProvider.getInstance().updateActivity(activity);
            IronLog ironLog = IronLog.INTERNAL;
            StringBuilder sb = new StringBuilder("activity is updated to: ");
            sb.append(activity != null ? activity.hashCode() : 0);
            ironLog.verbose(sb.toString());
            return this;
        }

        @NotNull
        public final Builder withListener(@NotNull LevelPlayNativeAdListener levelPlayNativeAdListener) {
            C8255OooO0o0.OooOOO0(levelPlayNativeAdListener, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
            this.f4925b = levelPlayNativeAdListener;
            return this;
        }

        @NotNull
        public final Builder withPlacementName(@Nullable String str) {
            this.a = str;
            return this;
        }
    }

    private LevelPlayNativeAd(Builder builder) {
        this.g = new AtomicBoolean(false);
        this.a = builder.getMPlacementName$mediationsdk_release();
        this.c = builder.getMListener$mediationsdk_release();
    }

    private final void a() {
        LevelPlayNativeAdListener levelPlayNativeAdListener = this.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("init() has failed", IronSourceConstants.NATIVE_AD_UNIT));
        }
    }

    private final void b() {
        if (this.g.compareAndSet(false, true)) {
            co c2 = p.j().c();
            this.d = c2;
            if (c2 != null) {
                c2.a((InternalNativeAdListener) this);
                eo j = p.j().j(this.a);
                C8255OooO0o0.OooOO0o(j, "getInstance().getNativeAdPlacement(mPlacementName)");
                this.f4924b = new Placement(j);
            }
        }
    }

    public void destroyAd() {
        IronLog.API.info(String.valueOf(this));
        try {
            co coVar = this.d;
            if (coVar != null) {
                coVar.M();
            }
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.API.error("destroyNativeAd()");
        }
    }

    @Nullable
    public String getAdvertiser() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getAdvertiser();
        }
        return null;
    }

    @Nullable
    public String getBody() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getBody();
        }
        return null;
    }

    @Nullable
    public String getCallToAction() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getCallToAction();
        }
        return null;
    }

    @Nullable
    public NativeAdDataInterface.Image getIcon() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getIcon();
        }
        return null;
    }

    @Nullable
    public final AdapterNativeAdViewBinder getNativeAdViewBinder() {
        return this.f;
    }

    @Nullable
    public final UUID getObjectId() {
        co coVar = this.d;
        if (coVar != null) {
            return coVar.k();
        }
        return null;
    }

    @Nullable
    public String getTitle() {
        AdapterNativeAdData adapterNativeAdData = this.e;
        if (adapterNativeAdData != null) {
            return adapterNativeAdData.getTitle();
        }
        return null;
    }

    public void loadAd() {
        IronLog.API.info(String.valueOf(this));
        String b2 = p.j().b();
        C8255OooO0o0.OooOO0o(b2, "initError");
        if (b2.length() > 0) {
            LevelPlayNativeAdListener levelPlayNativeAdListener = this.c;
            if (levelPlayNativeAdListener != null) {
                levelPlayNativeAdListener.onAdLoadFailed(this, ErrorBuilder.buildInitFailedError("loadAd(): ".concat(b2), IronSourceConstants.NATIVE_AD_UNIT));
                return;
            }
            return;
        }
        IronSourceThreadManager.INSTANCE.getInitHandler().post(new C6600OooOo00((Object) this, 5));
    }

    public void onNativeAdClicked(@Nullable AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C6615HISPj7KHQ7(this, adInfo, 0), 0, 2, (Object) null);
    }

    public void onNativeAdImpression(@Nullable AdInfo adInfo) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C6615HISPj7KHQ7(this, adInfo, 1), 0, 2, (Object) null);
    }

    public void onNativeAdLoadFailed(@Nullable IronSourceError ironSourceError) {
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C6585OooO0o0(24, this, ironSourceError), 0, 2, (Object) null);
    }

    public void onNativeAdLoaded(@Nullable AdInfo adInfo, @NotNull AdapterNativeAdData adapterNativeAdData, @NotNull AdapterNativeAdViewBinder adapterNativeAdViewBinder) {
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "nativeAdViewBinder");
        IronLog.CALLBACK.info(String.valueOf(this));
        IronSourceThreadManager.postOnUiThreadTask$default(IronSourceThreadManager.INSTANCE, new C3377HISPj7KHQ7((Object) this, (Object) adapterNativeAdData, (Object) adapterNativeAdViewBinder, (Object) adInfo, 29), 0, 2, (Object) null);
    }

    public final void setListener(@Nullable LevelPlayNativeAdListener levelPlayNativeAdListener) {
        this.c = levelPlayNativeAdListener;
    }

    public /* synthetic */ LevelPlayNativeAd(Builder builder, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(builder);
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayNativeAd levelPlayNativeAd) {
        Unit unit;
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "this$0");
        levelPlayNativeAd.b();
        co coVar = levelPlayNativeAd.d;
        if (coVar != null) {
            coVar.a(levelPlayNativeAd.f4924b);
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            levelPlayNativeAd.a();
        }
    }

    /* access modifiers changed from: private */
    public static final void b(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdImpression(levelPlayNativeAd, adInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayNativeAd levelPlayNativeAd, AdapterNativeAdData adapterNativeAdData, AdapterNativeAdViewBinder adapterNativeAdViewBinder, AdInfo adInfo) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "this$0");
        C8255OooO0o0.OooOOO0(adapterNativeAdData, "$adapterNativeAdData");
        C8255OooO0o0.OooOOO0(adapterNativeAdViewBinder, "$nativeAdViewBinder");
        levelPlayNativeAd.e = adapterNativeAdData;
        levelPlayNativeAd.f = adapterNativeAdViewBinder;
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoaded(levelPlayNativeAd, adInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayNativeAd levelPlayNativeAd, AdInfo adInfo) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdClicked(levelPlayNativeAd, adInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayNativeAd levelPlayNativeAd, IronSourceError ironSourceError) {
        C8255OooO0o0.OooOOO0(levelPlayNativeAd, "this$0");
        LevelPlayNativeAdListener levelPlayNativeAdListener = levelPlayNativeAd.c;
        if (levelPlayNativeAdListener != null) {
            levelPlayNativeAdListener.onAdLoadFailed(levelPlayNativeAd, ironSourceError);
        }
    }
}
