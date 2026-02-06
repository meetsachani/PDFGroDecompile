package com.ironsource.mediationsdk.model;

import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.nq;
import com.ironsource.uq;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8197BsUTWEAMAI
public final class Placement extends BasePlacement {
    @NotNull
    private String e;
    private int f;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Placement(int i, @NotNull String str, boolean z, @NotNull String str2, int i2, @Nullable nq nqVar) {
        super(i, str, z, nqVar);
        C8255OooO0o0.OooOOO0(str, uq.d);
        C8255OooO0o0.OooOOO0(str2, IronSourceConstants.EVENTS_REWARD_NAME);
        this.f = i2;
        this.e = str2;
    }

    public final int getRewardAmount() {
        return this.f;
    }

    @NotNull
    public final String getRewardName() {
        return this.e;
    }

    @NotNull
    public String toString() {
        return super.toString() + ", reward name: " + this.e + " , amount: " + this.f;
    }

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Placement(@NotNull BasePlacement basePlacement) {
        super(basePlacement.getPlacementId(), basePlacement.getPlacementName(), basePlacement.isDefault(), basePlacement.getPlacementAvailabilitySettings());
        C8255OooO0o0.OooOOO0(basePlacement, "placement");
        this.e = "";
    }
}
