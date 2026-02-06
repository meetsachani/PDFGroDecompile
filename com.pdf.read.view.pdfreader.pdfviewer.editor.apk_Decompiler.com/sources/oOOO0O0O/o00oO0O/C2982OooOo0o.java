package oOOO0O0O.o00oO0O;

import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00oO0o.C2996DxDJysLV5r;
import oOOO0O0O.o00oO0o.C3003OooO0o;
import oOOO0O0O.o00oO0o.C3066o00o0O;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;

/* renamed from: oOOO0O0O.o00oO0O.OooOo0o  reason: case insensitive filesystem */
public abstract class C2982OooOo0o {
    private final int ints;
    private final int objects;

    public C2982OooOo0o(int i, int i2) {
        this.ints = i;
        this.objects = i2;
    }

    public String BsUTWEAMAI(int i) {
        return C0810OooO0o.OooO0Oo("IntParameter(", i, ')');
    }

    public final int DxDJysLV5r() {
        return this.objects;
    }

    public abstract void HISPj7KHQ7(OooOo oooOo, C2996DxDJysLV5r dxDJysLV5r, C3066o00o0O o00o0o, C3003OooO0o oooO0o);

    public String R7N8DF4OVS(int i) {
        return C0810OooO0o.OooO0Oo("ObjectParameter(", i, ')');
    }

    public final int Wja3o2vx62() {
        return this.ints;
    }

    public final String eyd3OXAZgV() {
        String simpleName = C8256OooO0oO.Wja3o2vx62(getClass()).getSimpleName();
        return simpleName == null ? "" : simpleName;
    }

    public final String toString() {
        return eyd3OXAZgV();
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ C2982OooOo0o(int i, int i2, int i3) {
        this((i3 & 1) != 0 ? 0 : i, (i3 & 2) != 0 ? 0 : i2);
    }
}
