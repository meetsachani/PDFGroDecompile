package com.ironsource;

import android.app.Activity;
import android.content.Context;
import android.content.res.TypedArray;
import android.util.AttributeSet;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.ironsource.c2;
import com.ironsource.d9;
import com.ironsource.environment.ContextProvider;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.mediation.R;
import com.unity3d.mediation.LevelPlay;
import com.unity3d.mediation.LevelPlayAdError;
import com.unity3d.mediation.LevelPlayAdInfo;
import com.unity3d.mediation.LevelPlayAdSize;
import com.unity3d.mediation.banner.LevelPlayBannerAdView;
import com.unity3d.mediation.banner.LevelPlayBannerAdViewListener;
import java.util.UUID;
import kotlin.Pair;
import kotlin.Unit;
import oOOO0O0O.o00o0Oo.C2815SJowARcXwM;
import oOOO0O0O.o0oo0OoO.C6579OooO;
import oOOO0O0O.o0oo0OoO.C6585OooO0o0;
import oOOO0O0O.o0oo0OoO.C6587OooO0oo;
import oOOO0O0O.o0oo0OoO.C6610SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class ml implements w5 {
    @NotNull
    public static final a n = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final UUID a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f5000b;
    @NotNull
    private final w6 c;
    @NotNull
    private final LevelPlayBannerAdView.Config d;
    @NotNull
    private final m1 e;
    @NotNull
    private final ni f;
    @NotNull
    private LevelPlayAdSize g;
    @Nullable
    private LevelPlayBannerAdViewListener h;
    @NotNull
    private String i;
    @Nullable
    private v5 j;
    @Nullable
    private Boolean k;
    private Placement l;
    private boolean m;

    public static final class a {
        private a() {
        }

        @NotNull
        public final Pair<String, LevelPlayBannerAdView.Config> a(@NotNull Context context, @Nullable AttributeSet attributeSet) {
            C8255OooO0o0.OooOOO0(context, "context");
            String str = "";
            if (attributeSet == null) {
                return new Pair<>(str, LevelPlayBannerAdView.Config.Companion.empty());
            }
            TypedArray obtainStyledAttributes = context.obtainStyledAttributes(attributeSet, R.styleable.LevelPlayBannerAdView);
            C8255OooO0o0.OooOO0o(obtainStyledAttributes, "context.obtainStyledAttr…le.LevelPlayBannerAdView)");
            try {
                LevelPlayBannerAdView.Config.Builder builder = new LevelPlayBannerAdView.Config.Builder();
                if (obtainStyledAttributes.hasValue(R.styleable.LevelPlayBannerAdView_bidFloor)) {
                    builder.setBidFloor((double) obtainStyledAttributes.getFloat(R.styleable.LevelPlayBannerAdView_bidFloor, -1.0f));
                }
                String string = obtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adSize);
                if (string != null) {
                    builder.setAdSize(LevelPlayAdSize.Companion.createAdSize$mediationsdk_release(string));
                }
                String string2 = obtainStyledAttributes.getString(R.styleable.LevelPlayBannerAdView_adUnitId);
                if (string2 != null) {
                    str = string2;
                }
                Pair<String, LevelPlayBannerAdView.Config> pair = new Pair<>(str, builder.build());
                obtainStyledAttributes.recycle();
                return pair;
            } catch (Throwable th) {
                obtainStyledAttributes.recycle();
                throw th;
            }
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public ml(@NotNull UUID uuid, @NotNull String str, @NotNull w6 w6Var, @NotNull LevelPlayBannerAdView.Config config, @NotNull m1 m1Var) {
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(w6Var, "bannerContainer");
        C8255OooO0o0.OooOOO0(config, "config");
        C8255OooO0o0.OooOOO0(m1Var, "adTools");
        this.a = uuid;
        this.f5000b = str;
        this.c = w6Var;
        this.d = config;
        this.e = m1Var;
        this.f = on.s.d().o();
        LevelPlayAdSize adSize = config.getAdSize();
        this.g = adSize == null ? LevelPlayAdSize.BANNER : adSize;
        String placementName = config.getPlacementName();
        this.i = placementName == null ? "" : placementName;
        m1Var.e().a((b2) new n(IronSource.AD_UNIT.BANNER, uuid, str));
        Double bidFloor = config.getBidFloor();
        if (bidFloor != null) {
            m1Var.e().f().a(bidFloor.doubleValue());
        }
    }

    private final v5 a() {
        this.l = this.e.a(this.i);
        Context context = this.c.getContext();
        if (context instanceof Activity) {
            ContextProvider.getInstance().updateActivity((Activity) context);
        }
        UUID uuid = this.a;
        String str = this.f5000b;
        Placement placement = this.l;
        if (placement != null) {
            j6 j6Var = new j6(uuid, str, placement, this.g, (Boolean) null, (Long) null, this.f.a(), this.d.getBidFloor(), 48, (C8263OyIbF7L6XB) null);
            this.e.e().a((b2) new a2(this.e, j6Var, (String) null, 4, (C8263OyIbF7L6XB) null));
            ISBannerSize a2 = this.e.a(j6Var.h());
            bc e2 = this.e.e();
            m1 m1Var = this.e;
            Placement placement2 = this.l;
            if (placement2 != null) {
                e2.a((b2) new y6(m1Var, a2, placement2.getPlacementName()));
                return new v5(this, this.e, j6Var, this.c);
            }
            C8255OooO0o0.Ooooo00("bannerPlacement");
            throw null;
        }
        C8255OooO0o0.Ooooo00("bannerPlacement");
        throw null;
    }

    private final boolean h() {
        LevelPlayAdError levelPlayAdError;
        if (this.f5000b.length() == 0) {
            String uuid = this.a.toString();
            C8255OooO0o0.OooOO0o(uuid, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid, this.f5000b, LevelPlayAdError.ERROR_CODE_NO_AD_UNIT_ID_SPECIFIED, "Ad unit ID should be specified");
        } else if (!this.e.g()) {
            String uuid2 = this.a.toString();
            C8255OooO0o0.OooOO0o(uuid2, "adId.toString()");
            levelPlayAdError = new LevelPlayAdError(uuid2, this.f5000b, LevelPlayAdError.ERROR_CODE_LOAD_BEFORE_INIT_SUCCESS_CALLBACK, "load must be called after init success callback");
        } else {
            fm a2 = on.s.d().t().a();
            if (a2 != null && a2.a(this.f5000b, LevelPlay.AdFormat.BANNER)) {
                return true;
            }
            LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = this.h;
            if (levelPlayBannerAdViewListener != null) {
                String uuid3 = this.a.toString();
                C8255OooO0o0.OooOO0o(uuid3, "adId.toString()");
                levelPlayBannerAdViewListener.onAdLoadFailed(new LevelPlayAdError(uuid3, this.f5000b, LevelPlayAdError.ERROR_CODE_INVALID_AD_UNIT_ID, "Invalid ad unit id"));
            }
            return false;
        }
        a(levelPlayAdError);
        return false;
    }

    public final void b() {
        IronLog.API.info("LevelPlayBannerAdView.destroyBanner()");
        this.e.d(new C6587OooO0oo(this, 1));
    }

    @NotNull
    public final UUID c() {
        return this.a;
    }

    @NotNull
    public final LevelPlayAdSize d() {
        return this.g;
    }

    @NotNull
    public final String e() {
        return this.f5000b;
    }

    @Nullable
    public final LevelPlayBannerAdViewListener f() {
        return this.h;
    }

    @NotNull
    public final String g() {
        return this.i;
    }

    public final void i() {
        IronLog.API.info("LevelPlayBannerAdView.loadAd()");
        this.e.d(new C6587OooO0oo(this, 2));
    }

    public final void j() {
        Unit unit;
        IronLog.API.info("LevelPlayBannerAdView.pauseAutoRefresh()");
        if (this.j != null) {
            this.e.d(new C6587OooO0oo(this, 0));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.k = Boolean.FALSE;
        }
    }

    public final void k() {
        Unit unit;
        IronLog.API.info("LevelPlayBannerAdView.resumeAutoRefresh()");
        if (this.j != null) {
            this.e.d(new C6587OooO0oo(this, 3));
            unit = Unit.INSTANCE;
        } else {
            unit = null;
        }
        if (unit == null) {
            this.k = Boolean.TRUE;
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ ml(UUID uuid, String str, w6 w6Var, LevelPlayBannerAdView.Config config, m1 m1Var, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? tf.a.a() : uuid, str, w6Var, config, (i2 & 16) != 0 ? new m1(IronSource.AD_UNIT.BANNER, c2.b.MEDIATION) : m1Var);
    }

    /* access modifiers changed from: private */
    public static final void a(ml mlVar) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        if (!mlVar.m) {
            IronLog.INTERNAL.warning(m1.a(mlVar.e, "Banner not loaded", (String) null, 2, (Object) null));
        } else if (mlVar.j == null) {
            IronLog.INTERNAL.warning(m1.a(mlVar.e, "Banner already destroyed", (String) null, 2, (Object) null));
        } else {
            xm.a((xm) mlVar.e, (Runnable) new C6587OooO0oo(mlVar, 4), 0, 2, (Object) null);
            v5 v5Var = mlVar.j;
            if (v5Var != null) {
                v5Var.g();
            }
            mlVar.j = null;
            mlVar.k = null;
            mlVar.h = null;
        }
    }

    /* access modifiers changed from: private */
    public static final void b(ml mlVar) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        mlVar.c.removeAllViews();
        ViewParent parent = mlVar.c.getParent();
        ViewGroup viewGroup = parent instanceof ViewGroup ? (ViewGroup) parent : null;
        if (viewGroup != null) {
            viewGroup.removeView(mlVar.c);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(ml mlVar) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        if (mlVar.m) {
            IronLog.INTERNAL.warning(m1.a(mlVar.e, "Banner load already called", (String) null, 2, (Object) null));
            return;
        }
        mlVar.m = true;
        if (mlVar.h()) {
            v5 a2 = mlVar.a();
            Boolean bool = mlVar.k;
            if (bool != null) {
                if (bool.booleanValue()) {
                    a2.e();
                } else {
                    a2.c();
                }
            }
            a2.f();
            mlVar.j = a2;
        }
    }

    /* access modifiers changed from: private */
    public static final void d(ml mlVar) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        mlVar.e.e().f().b();
        v5 v5Var = mlVar.j;
        if (v5Var != null) {
            v5Var.c();
        }
    }

    /* access modifiers changed from: private */
    public static final void e(ml mlVar) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        mlVar.e.e().f().c();
        v5 v5Var = mlVar.j;
        if (v5Var != null) {
            v5Var.e();
        }
    }

    /* access modifiers changed from: private */
    public static final void a(ml mlVar, LevelPlayAdSize levelPlayAdSize) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        C8255OooO0o0.OooOOO0(levelPlayAdSize, "$adSize");
        if (!mlVar.m) {
            mlVar.g = levelPlayAdSize;
        }
    }

    public void b(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C6579OooO(levelPlayAdInfo, this, 2));
    }

    public void c(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C6579OooO(levelPlayAdInfo, this, 1));
    }

    public void d(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C6579OooO(levelPlayAdInfo, this, 4));
    }

    public void e(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C6579OooO(levelPlayAdInfo, this, 3));
    }

    /* access modifiers changed from: private */
    public static final void a(ml mlVar, LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        mlVar.h = levelPlayBannerAdViewListener;
    }

    /* access modifiers changed from: private */
    public static final void b(LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdDisplayed() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayed(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void c(LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLeftApplication() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLeftApplication(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void d(LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdScreenDismissed() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdCollapsed(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void e(LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdScreenPresented() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdExpanded(levelPlayAdInfo);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(ml mlVar, String str) {
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        C8255OooO0o0.OooOOO0(str, "$placementName");
        if (!mlVar.m) {
            mlVar.i = str;
        }
    }

    public void a(@Nullable LevelPlayAdError levelPlayAdError) {
        if (levelPlayAdError != null) {
            this.e.e(new C6585OooO0o0(4, levelPlayAdError, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayAdError levelPlayAdError, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$it");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLoadFailed() error: " + levelPlayAdError);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoadFailed(levelPlayAdError);
        }
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C6579OooO(levelPlayAdInfo, this, 0));
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdClicked() adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdClicked(levelPlayAdInfo);
        }
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo, @Nullable LevelPlayAdError levelPlayAdError) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        if (levelPlayAdError != null) {
            this.e.e(new C6610SJowARcXwM(levelPlayAdInfo, 4, levelPlayAdError, this));
        }
    }

    /* access modifiers changed from: private */
    public static final void a(LevelPlayAdInfo levelPlayAdInfo, LevelPlayAdError levelPlayAdError, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(levelPlayAdError, "$it");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdDisplayFailed() adInfo " + levelPlayAdInfo + " error: " + levelPlayAdError);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdDisplayFailed(levelPlayAdInfo, levelPlayAdError);
        }
    }

    public void a(@NotNull LevelPlayAdInfo levelPlayAdInfo, boolean z) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "adInfo");
        this.e.e(new C2815SJowARcXwM(z, (Object) levelPlayAdInfo, (Object) this, 6));
    }

    public final void a(@NotNull LevelPlayAdSize levelPlayAdSize) {
        C8255OooO0o0.OooOOO0(levelPlayAdSize, d9.h.O);
        IronLog ironLog = IronLog.API;
        ironLog.info("LevelPlayBannerAdView.setBannerAdSize() adSize: " + levelPlayAdSize);
        this.e.d(new C6585OooO0o0(7, this, levelPlayAdSize));
    }

    public final void a(@Nullable LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        IronLog.API.info("LevelPlayBannerAdView.setBannerListener()");
        this.e.d(new C6585OooO0o0(5, this, levelPlayBannerAdViewListener));
    }

    public final void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        IronLog.API.info("LevelPlayBannerAdView.setPlacementName() placementName: ".concat(str));
        this.e.d(new C6585OooO0o0(6, this, str));
    }

    /* access modifiers changed from: private */
    public static final void a(boolean z, LevelPlayAdInfo levelPlayAdInfo, ml mlVar) {
        C8255OooO0o0.OooOOO0(levelPlayAdInfo, "$adInfo");
        C8255OooO0o0.OooOOO0(mlVar, "this$0");
        IronLog ironLog = IronLog.CALLBACK;
        ironLog.info("LevelPlayBannerAdViewListener.onBannerAdLoaded() isReload: " + z + " adInfo: " + levelPlayAdInfo);
        LevelPlayBannerAdViewListener levelPlayBannerAdViewListener = mlVar.h;
        if (levelPlayBannerAdViewListener != null) {
            levelPlayBannerAdViewListener.onAdLoaded(levelPlayAdInfo);
        }
    }
}
