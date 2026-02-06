package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.NetworkSettings;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class t7 implements c3 {
    @NotNull
    private final u8 a;
    @Nullable

    /* renamed from: b  reason: collision with root package name */
    private final er f5245b;
    @NotNull
    private final IronSource.AD_UNIT c;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(9:0|1|2|3|4|5|6|7|9) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        static {
            /*
                com.ironsource.mediationsdk.IronSource$AD_UNIT[] r0 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.t7.a.<clinit>():void");
        }
    }

    public t7(@NotNull u8 u8Var, @Nullable er erVar, @NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(u8Var, "adFormatConfigurations");
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        this.a = u8Var;
        this.f5245b = erVar;
        this.c = ad_unit;
    }

    @Nullable
    public cj a(@NotNull ar arVar) {
        NetworkSettings b2;
        bs f;
        C8255OooO0o0.OooOOO0(arVar, "providerName");
        er erVar = this.f5245b;
        if (erVar == null || (b2 = erVar.b(arVar.value())) == null) {
            return null;
        }
        int i = a.a[this.c.ordinal()];
        if (i == 1) {
            u6 c2 = this.a.c();
            if (c2 != null) {
                return new z6(new a3(b2, b2.getBannerSettings(), this.c), c2);
            }
            return null;
        } else if (i == 2) {
            uj d = this.a.d();
            if (d != null) {
                return new xj(new a3(b2, b2.getInterstitialSettings(), this.c), d);
            }
            return null;
        } else if (i == 3 && (f = this.a.f()) != null) {
            return new or(new a3(b2, b2.getRewardedVideoSettings(), this.c), f);
        } else {
            return null;
        }
    }
}
