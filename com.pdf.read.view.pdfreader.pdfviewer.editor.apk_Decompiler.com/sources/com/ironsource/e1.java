package com.ironsource;

import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.sdk.controller.f;
import com.unity3d.mediation.LevelPlay;
import java.util.UUID;
import kotlin.NoWhenBranchMatchedException;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class e1 {
    @NotNull
    private final IronSource.AD_UNIT a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final UUID f4719b;
    @NotNull
    private final String c;
    @Nullable
    private Placement d;
    @Nullable
    private final jv e;
    @Nullable
    private final Double f;

    public /* synthetic */ class a {
        public static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(11:0|1|2|3|4|5|6|7|8|9|11) */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0010 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x0019 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0022 */
        static {
            /*
                com.ironsource.mediationsdk.IronSource$AD_UNIT[] r0 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x0010 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0010 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0010 }
            L_0x0010:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0019 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0019 }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0019 }
            L_0x0019:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0022 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0022 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0022 }
            L_0x0022:
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x002b }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x002b }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x002b }
            L_0x002b:
                a = r0
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.e1.a.<clinit>():void");
        }
    }

    public e1(@NotNull IronSource.AD_UNIT ad_unit, @NotNull UUID uuid, @NotNull String str, @Nullable Placement placement, @Nullable jv jvVar, @Nullable Double d2) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        C8255OooO0o0.OooOOO0(uuid, f.b.c);
        C8255OooO0o0.OooOOO0(str, "adUnitId");
        this.a = ad_unit;
        this.f4719b = uuid;
        this.c = str;
        this.d = placement;
        this.e = jvVar;
        this.f = d2;
    }

    @NotNull
    public final IronSource.AD_UNIT a() {
        return this.a;
    }

    @NotNull
    public final UUID b() {
        return this.f4719b;
    }

    @NotNull
    public final String c() {
        return this.c;
    }

    @Nullable
    public final Double d() {
        return this.f;
    }

    @NotNull
    public final LevelPlay.AdFormat e() {
        int i = a.a[this.a.ordinal()];
        if (i == 1) {
            return LevelPlay.AdFormat.REWARDED;
        }
        if (i == 2) {
            return LevelPlay.AdFormat.INTERSTITIAL;
        }
        if (i == 3) {
            return LevelPlay.AdFormat.BANNER;
        }
        if (i == 4) {
            return LevelPlay.AdFormat.NATIVE_AD;
        }
        throw new NoWhenBranchMatchedException();
    }

    @Nullable
    public final Placement f() {
        return this.d;
    }

    @Nullable
    public final jv g() {
        return this.e;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ e1(IronSource.AD_UNIT ad_unit, UUID uuid, String str, Placement placement, jv jvVar, Double d2, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(ad_unit, uuid, str, (i & 8) != 0 ? null : placement, (i & 16) != 0 ? null : jvVar, (i & 32) != 0 ? null : d2);
    }

    public final void a(@Nullable Placement placement) {
        this.d = placement;
    }
}
