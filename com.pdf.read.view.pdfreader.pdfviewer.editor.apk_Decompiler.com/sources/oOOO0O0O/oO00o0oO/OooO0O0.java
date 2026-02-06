package oOOO0O0O.oO00o0oO;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import oOOO0O0O.oO0ooO00.o00O0O;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class OooO0O0 {
    @NotNull
    public static final OooO00o Companion = new OooO00o((C8263OyIbF7L6XB) null);
    @Nullable
    private String country;
    @Nullable
    private Integer dma;
    @Nullable
    private String regionState;

    public OooO0O0() {
    }

    private static /* synthetic */ void getCountry$annotations() {
    }

    private static /* synthetic */ void getDma$annotations() {
    }

    private static /* synthetic */ void getRegionState$annotations() {
    }

    public static final void write$Self(@NotNull OooO0O0 oooO0O0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooO0O0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooO0O0.country != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, o00O0O.HISPj7KHQ7, oooO0O0.country);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO0O0.regionState != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 1, o00O0O.HISPj7KHQ7, oooO0O0.regionState);
        }
        if (wja3o2vx62.OooO0o(serialDescriptor) || oooO0O0.dma != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 2, Oooo000.HISPj7KHQ7, oooO0O0.dma);
        }
    }

    @NotNull
    public final OooO0O0 setCountry(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "country");
        this.country = str;
        return this;
    }

    @NotNull
    public final OooO0O0 setDma(int i) {
        this.dma = Integer.valueOf(i);
        return this;
    }

    @NotNull
    public final OooO0O0 setRegionState(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "regionState");
        this.regionState = str;
        return this;
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ OooO0O0(int i, String str, String str2, Integer num, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.country = null;
        } else {
            this.country = str;
        }
        if ((i & 2) == 0) {
            this.regionState = null;
        } else {
            this.regionState = str2;
        }
        if ((i & 4) == 0) {
            this.dma = null;
        } else {
            this.dma = num;
        }
    }
}
