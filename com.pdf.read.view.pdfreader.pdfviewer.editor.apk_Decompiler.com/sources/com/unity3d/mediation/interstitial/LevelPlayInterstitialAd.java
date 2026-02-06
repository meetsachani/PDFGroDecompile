package com.unity3d.mediation.interstitial;

import android.app.Activity;
import com.ironsource.c2;
import com.ironsource.fd;
import com.ironsource.hm;
import com.ironsource.km;
import com.ironsource.m1;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.on;
import com.ironsource.s9;
import com.ironsource.tf;
import com.ironsource.uq;
import com.unity3d.mediation.LevelPlay;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class LevelPlayInterstitialAd {
    @NotNull
    public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final km f6907b;

    public static final class Companion {
        private Companion() {
        }

        public final boolean isPlacementCapped(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, uq.d);
            return hm.n.a(str, LevelPlay.AdFormat.INTERSTITIAL);
        }

        public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class Config implements hm.b {
        @NotNull
        public static final Companion Companion = new Companion((C8263OyIbF7L6XB) null);
        @Nullable
        private final Double a;

        public static final class Builder {
            @Nullable
            private Double a;

            @NotNull
            public final Config build() {
                return new Config(this.a);
            }

            @NotNull
            public final Builder setBidFloor(double d) {
                this.a = Double.valueOf(d);
                return this;
            }
        }

        public static final class Companion {
            private Companion() {
            }

            @NotNull
            public final Config empty() {
                return new Config((Double) null);
            }

            public /* synthetic */ Companion(C8263OyIbF7L6XB oyIbF7L6XB) {
                this();
            }
        }

        public Config(@Nullable Double d) {
            this.a = d;
        }

        public static /* synthetic */ Config copy$default(Config config, Double d, int i, Object obj) {
            if ((i & 1) != 0) {
                d = config.a;
            }
            return config.copy(d);
        }

        @Nullable
        public final Double component1() {
            return this.a;
        }

        @NotNull
        public final Config copy(@Nullable Double d) {
            return new Config(d);
        }

        public boolean equals(@Nullable Object obj) {
            if (this == obj) {
                return true;
            }
            return (obj instanceof Config) && C8255OooO0o0.OooO0o(this.a, ((Config) obj).a);
        }

        @Nullable
        public Double getBidFloor() {
            return this.a;
        }

        public int hashCode() {
            Double d = this.a;
            if (d == null) {
                return 0;
            }
            return d.hashCode();
        }

        @NotNull
        public String toString() {
            return "Config(bidFloor=" + this.a + ')';
        }
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayInterstitialAd(@NotNull String str) {
        this(str, Config.Companion.empty());
        C8255OooO0o0.OooOOO0(str, "adUnitId");
    }

    public static final boolean isPlacementCapped(@NotNull String str) {
        return Companion.isPlacementCapped(str);
    }

    public static /* synthetic */ void showAd$default(LevelPlayInterstitialAd levelPlayInterstitialAd, Activity activity, String str, int i, Object obj) {
        if ((i & 2) != 0) {
            str = null;
        }
        levelPlayInterstitialAd.showAd(activity, str);
    }

    @NotNull
    public final String getAdId() {
        return this.f6907b.b();
    }

    @NotNull
    public final String getAdUnitId() {
        return this.a;
    }

    public final boolean isAdReady() {
        return this.f6907b.c();
    }

    public final void loadAd() {
        this.f6907b.d();
    }

    public final void setListener(@Nullable LevelPlayInterstitialAdListener levelPlayInterstitialAdListener) {
        this.f6907b.a(levelPlayInterstitialAdListener);
    }

    public final void showAd(@NotNull Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        showAd$default(this, activity, (String) null, 2, (Object) null);
    }

    public LevelPlayInterstitialAd(@NotNull String str, @NotNull hm.c cVar) {
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(cVar, "payload");
        IronLog ironLog = IronLog.API;
        StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("adUnitId: ", str, ", config: ");
        OooOOO0.append(cVar.c());
        ironLog.info(OooOOO0.toString());
        this.a = str;
        this.f6907b = new km(str, cVar.c(), cVar.b(), cVar.a(), cVar.f(), cVar.d(), cVar.e());
    }

    public final void showAd(@NotNull Activity activity, @Nullable String str) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.f6907b.a(activity, str);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public LevelPlayInterstitialAd(@NotNull String str, @NotNull Config config) {
        this(str, new hm.c(new m1(IronSource.AD_UNIT.INTERSTITIAL, c2.b.MEDIATION), new fd(), on.s.d(), new s9.a(), tf.a, config));
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        C8255OooO0o0.OooOOO0(config, "config");
    }
}
