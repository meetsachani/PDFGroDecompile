package oOOO0O0O.oO00oO0;

import kotlinx.serialization.descriptors.SerialDescriptor;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oO0oo.C8535Wja3o2vx62;
import oOOO0O0O.oO0oo0o0.C8599DxDJysLV5r;
import oOOO0O0O.oO0ooO00.C8691OoooOoO;
import oOOO0O0O.oO0ooO00.C8698Oooooo;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8599DxDJysLV5r
/* renamed from: oOOO0O0O.oO00oO0.OoooO0  reason: case insensitive filesystem */
public final class C7469OoooO0 {
    @NotNull
    public static final C7470OoooO00 Companion = new C7470OoooO00((C8263OyIbF7L6XB) null);
    @NotNull
    private final String tcf;

    @C8197BsUTWEAMAI
    public /* synthetic */ C7469OoooO0(int i, String str, C8698Oooooo oooooo) {
        if (1 == (i & 1)) {
            this.tcf = str;
        } else {
            C8691OoooOoO.BsUTWEAMAI(i, 1, C7459Oooo.INSTANCE.getDescriptor());
            throw null;
        }
    }

    public static /* synthetic */ C7469OoooO0 copy$default(C7469OoooO0 ooooO0, String str, int i, Object obj) {
        if ((i & 1) != 0) {
            str = ooooO0.tcf;
        }
        return ooooO0.copy(str);
    }

    public static /* synthetic */ void getTcf$annotations() {
    }

    public static final void write$Self(@NotNull C7469OoooO0 ooooO0, @NotNull C8535Wja3o2vx62 wja3o2vx62, @NotNull SerialDescriptor serialDescriptor) {
        C8255OooO0o0.OooOOO0(ooooO0, "self");
        C8255OooO0o0.OooOOO0(wja3o2vx62, "output");
        C8255OooO0o0.OooOOO0(serialDescriptor, "serialDesc");
        wja3o2vx62.OooOOo0(serialDescriptor, 0, ooooO0.tcf);
    }

    @NotNull
    public final String component1() {
        return this.tcf;
    }

    @NotNull
    public final C7469OoooO0 copy(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "tcf");
        return new C7469OoooO0(str);
    }

    public boolean equals(@Nullable Object obj) {
        if (this == obj) {
            return true;
        }
        return (obj instanceof C7469OoooO0) && C8255OooO0o0.OooO0o(this.tcf, ((C7469OoooO0) obj).tcf);
    }

    @NotNull
    public final String getTcf() {
        return this.tcf;
    }

    public int hashCode() {
        return this.tcf.hashCode();
    }

    @NotNull
    public String toString() {
        return OooOOO0.OooO0OO(new StringBuilder("IAB(tcf="), this.tcf, ')');
    }

    public C7469OoooO0(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "tcf");
        this.tcf = str;
    }
}
