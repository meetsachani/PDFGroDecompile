package com.ironsource;

import com.ironsource.mediationsdk.model.BasePlacement;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class h7 extends BasePlacement {
    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public h7(int i, @NotNull String str, boolean z, @Nullable nq nqVar) {
        super(i, str, z, nqVar);
        C8255OooO0o0.OooOOO0(str, uq.d);
    }

    @NotNull
    public String toString() {
        return super.toString() + ", placementId: " + getPlacementId();
    }
}
