package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class m3 implements n3 {
    @NotNull
    private final IronSource.AD_UNIT a;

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
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.m3.a.<clinit>():void");
        }
    }

    public m3(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        this.a = ad_unit;
    }

    @NotNull
    public o3 a(@NotNull j3 j3Var) {
        C8255OooO0o0.OooOOO0(j3Var, "eventBaseData");
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            return new tj(j3Var);
        }
        if (i == 2) {
            return new as(j3Var);
        }
        if (i == 3) {
            return new r6(j3Var);
        }
        throw new IllegalArgumentException("Unsupported ad format: " + this.a);
    }
}
