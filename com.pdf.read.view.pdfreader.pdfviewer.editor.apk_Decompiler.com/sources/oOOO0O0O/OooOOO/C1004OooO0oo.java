package oOOO0O0O.Oooooo;

import androidx.compose.foundation.lazy.grid.Wja3o2vx62;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.snapshots.eyd3OXAZgV;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000000.SJowARcXwM;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.Oooooo.OooO0oo  reason: case insensitive filesystem */
public final class C1004OooO0oo {
    private static final C1003OooO0oO Companion = new Object();
    private boolean hadFirstNotEmptyLayout;
    private final C3036Oooo0oO index$delegate;
    private Object lastKnownFirstItemKey;
    private final C3036Oooo0oO scrollOffset$delegate;

    public C1004OooO0oo(int i, int i2) {
        C0998DxDJysLV5r dxDJysLV5r = new C0998DxDJysLV5r(i);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.index$delegate = BsUTWEAMAI.cWbN6pumKk(dxDJysLV5r, oooo00o);
        this.scrollOffset$delegate = BsUTWEAMAI.cWbN6pumKk(Integer.valueOf(i2), oooo00o);
    }

    public final void BsUTWEAMAI(C1002OooO0o0 oooO0o0) {
        SJowARcXwM OooO0OO;
        OooOOO0[] Wja3o2vx62;
        OooOOO0[] Wja3o2vx622;
        OooOOOO cWbN6pumKk = oooO0o0.cWbN6pumKk();
        if (!(cWbN6pumKk == null || (Wja3o2vx622 = cWbN6pumKk.Wja3o2vx62()) == null || Wja3o2vx622.length == 0)) {
            OooOOO0 oooOOO0 = Wja3o2vx622[0];
        }
        this.lastKnownFirstItemKey = null;
        if (this.hadFirstNotEmptyLayout || oooO0o0.HISPj7KHQ7() > 0) {
            this.hadFirstNotEmptyLayout = true;
            int SJowARcXwM = oooO0o0.SJowARcXwM();
            if (((float) SJowARcXwM) >= 0.0f) {
                SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
                try {
                    OooO0OO = OooOO0.OooO0OO();
                    OooOOOO cWbN6pumKk2 = oooO0o0.cWbN6pumKk();
                    if (!(cWbN6pumKk2 == null || (Wja3o2vx62 = cWbN6pumKk2.Wja3o2vx62()) == null)) {
                        if (Wja3o2vx62.length != 0) {
                            OooOOO0 oooOOO02 = Wja3o2vx62[0];
                        }
                    }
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
                this.index$delegate.setValue(new C0998DxDJysLV5r(i));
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
        return ((C0998DxDJysLV5r) this.index$delegate.getValue()).HISPj7KHQ7();
    }

    public final void R7N8DF4OVS(C1012SJowARcXwM sJowARcXwM) {
        SJowARcXwM OooO0OO;
        C8255OooO0o0.OooOOO0(sJowARcXwM, "itemProvider");
        SJowARcXwM OooOO0 = eyd3OXAZgV.OooOO0((SJowARcXwM) eyd3OXAZgV.threadSnapshot.HISPj7KHQ7(), (Function1) null, false);
        try {
            OooO0OO = OooOO0.OooO0OO();
            C1003OooO0oO oooO0oO = Companion;
            Object obj = this.lastKnownFirstItemKey;
            int HISPj7KHQ7 = HISPj7KHQ7();
            oooO0oO.getClass();
            if (obj != null) {
                Wja3o2vx62 wja3o2vx62 = (Wja3o2vx62) sJowARcXwM;
                if (HISPj7KHQ7 >= wja3o2vx62.eyd3OXAZgV()) {
                    Integer num = (Integer) wja3o2vx62.Wja3o2vx62().get(obj);
                    if (num != null) {
                        HISPj7KHQ7 = num.intValue();
                    }
                } else {
                    wja3o2vx62.DxDJysLV5r(HISPj7KHQ7);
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
