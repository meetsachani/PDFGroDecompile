package com.ironsource.mediationsdk.model;

import com.ironsource.nq;
import com.ironsource.uq;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8197BsUTWEAMAI
public abstract class BasePlacement {
    private final int a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4967b;
    private final boolean c;
    @Nullable
    private final nq d;

    public BasePlacement(int i, @NotNull String str, boolean z, @Nullable nq nqVar) {
        C8255OooO0o0.OooOOO0(str, uq.d);
        this.a = i;
        this.f4967b = str;
        this.c = z;
        this.d = nqVar;
    }

    @Nullable
    public final nq getPlacementAvailabilitySettings() {
        return this.d;
    }

    public final int getPlacementId() {
        return this.a;
    }

    @NotNull
    public final String getPlacementName() {
        return this.f4967b;
    }

    public final boolean isDefault() {
        return this.c;
    }

    public final boolean isPlacementId(int i) {
        return this.a == i;
    }

    @NotNull
    public String toString() {
        return "placement name: " + this.f4967b;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ BasePlacement(int i, String str, boolean z, nq nqVar, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? 0 : i, str, (i2 & 4) != 0 ? false : z, (i2 & 8) != 0 ? null : nqVar);
    }
}
