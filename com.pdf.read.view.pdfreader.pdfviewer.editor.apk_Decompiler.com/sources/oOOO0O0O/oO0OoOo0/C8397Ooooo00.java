package oOOO0O0O.oO0oOoO0;

import kotlin.Unit;
import kotlinx.coroutines.OyIbF7L6XB;

/* renamed from: oOOO0O0O.oO0oOoO0.Ooooo00  reason: case insensitive filesystem */
public class C8397Ooooo00 extends OyIbF7L6XB implements C8355OooOO0O {
    private final boolean handlesException;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public C8397Ooooo00(C8395OoooOoO ooooOoO) {
        super(true);
        boolean z = true;
        OoooO0O(ooooOoO);
        C8350OooO0o Oooo0oO = Oooo0oO();
        C8352OooO0oO oooO0oO = Oooo0oO instanceof C8352OooO0oO ? (C8352OooO0oO) Oooo0oO : null;
        if (oooO0oO != null) {
            OyIbF7L6XB OooO0Oo = oooO0oO.OooO0Oo();
            while (true) {
                if (!OooO0Oo.Oooo0()) {
                    C8350OooO0o Oooo0oO2 = OooO0Oo.Oooo0oO();
                    C8352OooO0oO oooO0oO2 = Oooo0oO2 instanceof C8352OooO0oO ? (C8352OooO0oO) Oooo0oO2 : null;
                    if (oooO0oO2 == null) {
                        break;
                    }
                    OooO0Oo = oooO0oO2.OooO0Oo();
                } else {
                    break;
                }
            }
            this.handlesException = z;
        }
        z = false;
        this.handlesException = z;
    }

    public final boolean Oooo0() {
        return this.handlesException;
    }

    public final boolean Oooo0O0() {
        return true;
    }

    public final boolean Ooooooo() {
        return OoooOOO(Unit.INSTANCE);
    }
}
