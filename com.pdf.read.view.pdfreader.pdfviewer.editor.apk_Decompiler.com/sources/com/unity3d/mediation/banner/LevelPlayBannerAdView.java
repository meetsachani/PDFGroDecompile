package com.unity3d.mediation.banner;

import android.content.Context;
import android.util.AttributeSet;
import android.widget.FrameLayout;
import com.ironsource.d9;
import com.ironsource.m1;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.ml;
import com.ironsource.tf;
import com.ironsource.uq;
import com.ironsource.w6;
import com.unity3d.mediation.LevelPlayAdSize;
import kotlin.Pair;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayBannerAdView extends FrameLayout {
    @NotNull
    private final ml a;

    public static final class Config {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @Nullable
        private final LevelPlayAdSize a;
        @Nullable

        /* renamed from: b  reason: collision with root package name */
        private final Double f6904b;
        @Nullable
        private final String c;

        public static final class Builder {
            @Nullable
            private LevelPlayAdSize a;
            @Nullable

            /* renamed from: b  reason: collision with root package name */
            private Double f6905b;
            @Nullable
            private String c;

            @NotNull
            public final Config build() {
                return new Config(this.a, this.f6905b, this.c);
            }

            @NotNull
            public final Builder setAdSize(@NotNull LevelPlayAdSize levelPlayAdSize) {
                C8255OooO0o0.OooOOO0(levelPlayAdSize, d9.h.O);
                this.a = levelPlayAdSize;
                return this;
            }

            @NotNull
            public final Builder setBidFloor(double d) {
                this.f6905b = Double.valueOf(d);
                return this;
            }

            @NotNull
            public final Builder setPlacementName(@NotNull String str) {
                C8255OooO0o0.OooOOO0(str, uq.d);
                this.c = str;
                return this;
            }
        }

        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final Config empty() {
                return new Config((LevelPlayAdSize) null, (Double) null, (String) null, 7, (C8263OyIbF7L6XB) null);
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public Config() {
            this((LevelPlayAdSize) null, (Double) null, (String) null, 7, (C8263OyIbF7L6XB) null);
        }

        public static /* synthetic */ Config copy$default(Config config, LevelPlayAdSize levelPlayAdSize, Double d, String str, int i, Object obj) {
            if ((i & 1) != 0) {
                levelPlayAdSize = config.a;
            }
            if ((i & 2) != 0) {
                d = config.f6904b;
            }
            if ((i & 4) != 0) {
                str = config.c;
            }
            return config.copy(levelPlayAdSize, d, str);
        }

        @Nullable
        public final LevelPlayAdSize component1() {
            return this.a;
        }

        @Nullable
        public final Double component2() {
            return this.f6904b;
        }

        @Nullable
        public final String component3() {
            return this.c;
        }

        @NotNull
        public final Config copy(@Nullable LevelPlayAdSize levelPlayAdSize, @Nullable Double d, @Nullable String str) {
            return new Config(levelPlayAdSize, d, str);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            if (!(obj instanceof Config)) {
                return false;
            }
            Config config = (Config) obj;
            return C8255OooO0o0.OooO0o(this.a, config.a) && C8255OooO0o0.OooO0o(this.f6904b, config.f6904b) && C8255OooO0o0.OooO0o(this.c, config.c);
        }

        @Nullable
        public final LevelPlayAdSize getAdSize() {
            return this.a;
        }

        @Nullable
        public final Double getBidFloor() {
            return this.f6904b;
        }

        @Nullable
        public final String getPlacementName() {
            return this.c;
        }

        public int hashCode() {
            LevelPlayAdSize levelPlayAdSize = this.a;
            int i = 0;
            int hashCode = (levelPlayAdSize == null ? 0 : levelPlayAdSize.hashCode()) * 31;
            Double d = this.f6904b;
            int hashCode2 = (hashCode + (d == null ? 0 : d.hashCode())) * 31;
            String str = this.c;
            if (str != null) {
                i = str.hashCode();
            }
            return hashCode2 + i;
        }

        @NotNull
        public String toString() {
            StringBuilder sb = new StringBuilder("Config(adSize=");
            sb.append(this.a);
            sb.append(", bidFloor=");
            sb.append(this.f6904b);
            sb.append(", placementName=");
            return OooOOO0.OooO0OO(sb, this.c, ')');
        }

        public Config(@Nullable LevelPlayAdSize levelPlayAdSize, @Nullable Double d, @Nullable String str) {
            this.a = levelPlayAdSize;
            this.f6904b = d;
            this.c = str;
        }

        /* JADX INFO: this call moved to the top of the method (can break code semantics) */
        public /* synthetic */ Config(LevelPlayAdSize levelPlayAdSize, Double d, String str, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
            this((i & 1) != 0 ? null : levelPlayAdSize, (i & 2) != 0 ? null : d, (i & 4) != 0 ? null : str);
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context) {
        this(context, (AttributeSet) null, 0, 6, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final ml a(String str, Config config) {
        Context context = getContext();
        C8255OooO0o0.OooOO0o(context, "context");
        w6 a2 = a(context);
        addView(a2);
        return new ml(tf.a.a(), str, a2, config, (m1) null, 16, (C8263OyIbF7L6XB) null);
    }

    public final void destroy() {
        this.a.b();
    }

    @NotNull
    public final String getAdId() {
        String uuid = this.a.c().toString();
        C8255OooO0o0.OooOO0o(uuid, "bannerViewInternal.adId.toString()");
        return uuid;
    }

    @NotNull
    public final LevelPlayAdSize getAdSize() {
        return this.a.d();
    }

    @NotNull
    public final String getAdUnitId() {
        return this.a.e();
    }

    @Nullable
    public final LevelPlayBannerAdViewListener getBannerListener() {
        return this.a.f();
    }

    @NotNull
    public final String getPlacementName() {
        return this.a.g();
    }

    public final void loadAd() {
        this.a.i();
    }

    public final void pauseAutoRefresh() {
        this.a.j();
    }

    public final void resumeAutoRefresh() {
        this.a.k();
    }

    @C8197BsUTWEAMAI
    public final void setAdSize(@NotNull LevelPlayAdSize levelPlayAdSize) {
        C8255OooO0o0.OooOOO0(levelPlayAdSize, d9.h.O);
        this.a.a(levelPlayAdSize);
    }

    public final void setBannerListener(@Nullable LevelPlayBannerAdViewListener levelPlayBannerAdViewListener) {
        this.a.a(levelPlayBannerAdViewListener);
    }

    @C8197BsUTWEAMAI
    public final void setPlacementName(@Nullable String str) {
        ml mlVar = this.a;
        if (str == null) {
            str = "";
        }
        mlVar.a(str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet) {
        this(context, attributeSet, 0, 4, (C8263OyIbF7L6XB) null);
        C8255OooO0o0.OooOOO0(context, "context");
    }

    private final w6 a(Context context) {
        w6 w6Var = new w6(context);
        w6Var.setLayoutParams(new FrameLayout.LayoutParams(-1, -1));
        return w6Var;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
        C8255OooO0o0.OooOOO0(context, "context");
        IronLog.API.info("context: ".concat(context.getClass().getSimpleName()));
        Pair<String, Config> a2 = ml.n.a(context, attributeSet);
        this.a = a(a2.component1(), a2.component2());
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ LevelPlayBannerAdView(Context context, AttributeSet attributeSet, int i, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(context, (i2 & 2) != 0 ? null : attributeSet, (i2 & 4) != 0 ? 0 : i);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context, @NotNull String str) {
        this(context, str, Config.Companion.empty());
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public LevelPlayBannerAdView(@NotNull Context context, @NotNull String str, @NotNull Config config) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(config, "config");
        IronLog ironLog = IronLog.API;
        ironLog.info("adUnitId: " + str + ", config: " + config + ", context: " + context.getClass().getSimpleName());
        this.a = a(str, config);
    }
}
