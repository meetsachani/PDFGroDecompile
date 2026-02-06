package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import oOOO0O0O.oO0ooO00.Oooo000;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.o0ooOoO  reason: case insensitive filesystem */
public final class C7501o0ooOoO {
    @NotNull
    public static final C7500o0ooOO0 Companion = new C7500o0ooOO0((C8263OyIbF7L6XB) null);
    @Nullable
    private final Integer tcfStatus;

    public C7501o0ooOoO() {
        this((Integer) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ C7501o0ooOoO copy$default(C7501o0ooOoO o0ooooo, Integer num, int i, Object obj) {
        if ((i & 1) != 0) {
            num = o0ooooo.tcfStatus;
        }
        return o0ooooo.copy(num);
    }

    public static /* synthetic */ void getTcfStatus$annotations() {
    }

    public static final void write$Self(@NotNull C7501o0ooOoO o0ooooo, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(o0ooooo, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || o0ooooo.tcfStatus != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, Oooo000.HISPj7KHQ7, o0ooooo.tcfStatus);
        }
    }

    @Nullable
    public final Integer component1() {
        return this.tcfStatus;
    }

    @NotNull
    public final C7501o0ooOoO copy(@Nullable Integer num) {
        return new C7501o0ooOoO(num);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7501o0ooOoO) && C8255OooO0o0.OooO0o(this.tcfStatus, ((C7501o0ooOoO) obj).tcfStatus);
    }

    @Nullable
    public final Integer getTcfStatus() {
        return this.tcfStatus;
    }

    public int hashCode() {
        Integer num = this.tcfStatus;
        if (num == null) {
            return 0;
        }
        return num.hashCode();
    }

    @NotNull
    public String toString() {
        return "IABSettings(tcfStatus=" + this.tcfStatus + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ C7501o0ooOoO(int i, Integer num, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.tcfStatus = null;
        } else {
            this.tcfStatus = num;
        }
    }

    public C7501o0ooOoO(@Nullable Integer num) {
        this.tcfStatus = num;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C7501o0ooOoO(Integer num, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : num);
    }
}
