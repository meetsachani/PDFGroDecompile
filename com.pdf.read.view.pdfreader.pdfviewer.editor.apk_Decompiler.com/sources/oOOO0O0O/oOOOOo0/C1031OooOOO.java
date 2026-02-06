package oOOO0O0O.Oooooo0;

import androidx.compose.foundation.lazy.DxDJysLV5r;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo0.OooOOO  reason: case insensitive filesystem */
public final class C1031OooOOO {
    private static final C1032OooOOO0 Companion = new Object();
    private boolean hadFirstNotEmptyLayout;
    private final C3036Oooo0oO index$delegate;
    private Object lastKnownFirstItemKey;
    private final C3036Oooo0oO scrollOffset$delegate;

    public C1031OooOOO(int i, int i2) {
        C1018HISPj7KHQ7 hISPj7KHQ7 = new C1018HISPj7KHQ7(i);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.index$delegate = BsUTWEAMAI.cWbN6pumKk(hISPj7KHQ7, oooo00o);
        this.scrollOffset$delegate = BsUTWEAMAI.cWbN6pumKk(Integer.valueOf(i2), oooo00o);
    }

    public final void BsUTWEAMAI(C1026OooO0oO oooO0oO) {
        SJowARcXwM OooO0OO;
        oooO0oO.cWbN6pumKk();
        this.lastKnownFirstItemKey = null;
        if (this.hadFirstNotEmptyLayout || oooO0oO.HISPj7KHQ7() > 0) {
            this.hadFirstNotEmptyLayout = true;
            int SJowARcXwM = oooO0oO.SJowARcXwM();
            if (((float) SJowARcXwM) >= 0.0f) {
                SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
                try {
                    OooO0OO = OooOO0.OooO0OO();
                    oooO0oO.cWbN6pumKk();
                    DxDJysLV5r(0, SJowARcXwM);
                    Unit unit = Unit.INSTANCE;
                    SJowARcXwM.OooOO0(OooO0OO);
                    OooOO0.DxDJysLV5r();
                } catch (Throwable th) {
                    OooOO0.DxDJysLV5r();
                    throw th;
                }
            } else {
                throw new IllegalStateException(C0810OooO0o.OooO0Oo("scrollOffset should be non-negative (", SJowARcXwM, ')').toString());
            }
        }
    }

    public final void DxDJysLV5r(int i, int i2) {
        if (((float) i) >= 0.0f) {
            if (i != HISPj7KHQ7()) {
                this.index$delegate.setValue(new C1018HISPj7KHQ7(i));
            }
            if (i2 != Wja3o2vx62()) {
                this.scrollOffset$delegate.setValue(Integer.valueOf(i2));
                return;
            }
            return;
        }
        throw new IllegalArgumentException(C0810OooO0o.OooO0Oo("Index should be non-negative (", i, ')').toString());
    }

    public final int HISPj7KHQ7() {
        return ((C1018HISPj7KHQ7) this.index$delegate.getValue()).HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(C1023OooO0Oo oooO0Oo) {
        SJowARcXwM OooO0OO;
        C8255OooO0o0.OooOOO0(oooO0Oo, "itemProvider");
        SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
        try {
            OooO0OO = OooOO0.OooO0OO();
            C1032OooOOO0 oooOOO0 = Companion;
            Object obj = this.lastKnownFirstItemKey;
            int HISPj7KHQ7 = HISPj7KHQ7();
            oooOOO0.getClass();
            if (obj != null) {
                DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) oooO0Oo;
                if (HISPj7KHQ7 >= dxDJysLV5r.eyd3OXAZgV()) {
                    Integer num = (Integer) dxDJysLV5r.Wja3o2vx62().get(obj);
                    if (num != null) {
                        HISPj7KHQ7 = num.intValue();
                    }
                } else {
                    dxDJysLV5r.DxDJysLV5r(HISPj7KHQ7);
                    throw null;
                }
            }
            DxDJysLV5r(HISPj7KHQ7, Wja3o2vx62());
            Unit unit = Unit.INSTANCE;
            SJowARcXwM.OooOO0(OooO0OO);
            OooOO0.DxDJysLV5r();
        } catch (Throwable th) {
            OooOO0.DxDJysLV5r();
            throw th;
        }
    }

    public final int Wja3o2vx62() {
        return ((Number) this.scrollOffset$delegate.getValue()).intValue();
    }

    public final void eyd3OXAZgV(int i, int i2) {
        DxDJysLV5r(i, i2);
        this.lastKnownFirstItemKey = null;
    }
}
