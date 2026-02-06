package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
public final class OooOOO0 {
    @NotNull
    public static final C7444OooOO0o Companion = new C7444OooOO0o((C8263OyIbF7L6XB) null);
    @Nullable
    private final C7445OooOOOo om;

    public OooOOO0() {
        this((C7445OooOOOo) null, 1, (C8263OyIbF7L6XB) null);
    }

    public static /* synthetic */ OooOOO0 copy$default(OooOOO0 oooOOO0, C7445OooOOOo oooOOOo, int i, Object obj) {
        if ((i & 1) != 0) {
            oooOOOo = oooOOO0.om;
        }
        return oooOOO0.copy(oooOOOo);
    }

    public static final void write$Self(@NotNull OooOOO0 oooOOO0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(oooOOO0, "self");
        if (C5436HISPj7KHQ7.OooOOOO(wja3o2vx62, "output", serialDescriptor, "serialDesc", serialDescriptor) || oooOOO0.om != null) {
            wja3o2vx62.OyIbF7L6XB(serialDescriptor, 0, OooOOO.INSTANCE, oooOOO0.om);
        }
    }

    @Nullable
    public final C7445OooOOOo component1() {
        return this.om;
    }

    @NotNull
    public final OooOOO0 copy(@Nullable C7445OooOOOo oooOOOo) {
        return new OooOOO0(oooOOOo);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof OooOOO0) && C8255OooO0o0.OooO0o(this.om, ((OooOOO0) obj).om);
    }

    @Nullable
    public final C7445OooOOOo getOm() {
        return this.om;
    }

    public int hashCode() {
        C7445OooOOOo oooOOOo = this.om;
        if (oooOOOo == null) {
            return 0;
        }
        return oooOOOo.hashCode();
    }

    @NotNull
    public String toString() {
        return "ViewAbility(om=" + this.om + ')';
    }

    @C8197BsUTWEAMAI
    public /* synthetic */ OooOOO0(int i, C7445OooOOOo oooOOOo, C8698Oooooo oooooo) {
        if ((i & 1) == 0) {
            this.om = null;
        } else {
            this.om = oooOOOo;
        }
    }

    public OooOOO0(@Nullable C7445OooOOOo oooOOOo) {
        this.om = oooOOOo;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ OooOOO0(C7445OooOOOo oooOOOo, int i, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i & 1) != 0 ? null : oooOOOo);
    }
}
