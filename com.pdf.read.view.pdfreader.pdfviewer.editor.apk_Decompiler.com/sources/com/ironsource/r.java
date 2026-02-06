package com.ironsource;

import com.ironsource.gf;
import com.ironsource.mediationsdk.IronSource;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.Pair;
import kotlin.collections.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class r implements gf, gf.a {
    @NotNull
    private final Map<IronSource.AD_UNIT, AtomicBoolean> a = HISPj7KHQ7.SJowARcXwM(new Pair(IronSource.AD_UNIT.REWARDED_VIDEO, new AtomicBoolean(false)), new Pair(IronSource.AD_UNIT.INTERSTITIAL, new AtomicBoolean(false)), new Pair(IronSource.AD_UNIT.BANNER, new AtomicBoolean(false)));

    public void a(@NotNull IronSource.AD_UNIT ad_unit, boolean z) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        AtomicBoolean atomicBoolean = this.a.get(ad_unit);
        if (atomicBoolean != null) {
            atomicBoolean.set(z);
        }
    }

    public boolean a(@NotNull IronSource.AD_UNIT ad_unit) {
        C8255OooO0o0.OooOOO0(ad_unit, "adFormat");
        AtomicBoolean atomicBoolean = this.a.get(ad_unit);
        if (atomicBoolean != null) {
            return atomicBoolean.get();
        }
        return false;
    }
}
