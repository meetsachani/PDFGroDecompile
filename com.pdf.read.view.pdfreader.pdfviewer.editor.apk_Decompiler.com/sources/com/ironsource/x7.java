package com.ironsource;

import com.ironsource.mediationsdk.d;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.s7;
import java.util.List;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;

public final class x7<Smash extends s7<?>> extends rx<Smash> {
    private boolean h;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public x7(int i, boolean z, @NotNull List<? extends Smash> list, boolean z2) {
        super(i, z, list);
        C8255OooO0o0.OooOOO0(list, d.h);
        this.h = z2;
    }

    public void c(@NotNull Smash smash) {
        String str;
        C8255OooO0o0.OooOOO0(smash, "smash");
        if (!smash.w()) {
            IronLog.INTERNAL.verbose(smash.g().name() + " - Smash " + smash.c() + " (non-bidder) is ready to load");
            smash.a(true);
            c().add(smash);
            return;
        }
        this.h = true;
        if (d() == 0) {
            str = "Advanced Loading: Starting to load bidder " + smash.c() + ". No other instances will be loaded at the same time.";
            smash.a(true);
            c().add(smash);
        } else {
            str = "Advanced Loading: Won't start loading bidder " + smash.c() + " as a non bidder is being loaded";
        }
        IronLog.INTERNAL.verbose(smash.g().name() + " - " + str);
        IronSourceUtils.sendAutomationLog(str);
    }

    public boolean e() {
        return super.e() || this.h;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ x7(int i, boolean z, List list, boolean z2, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this(i, z, list, (i2 & 8) != 0 ? false : z2);
    }
}
