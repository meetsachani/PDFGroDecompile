package oOOO0O0O.o00Oo0;

import androidx.compose.foundation.text.selection.SelectionMode;
import androidx.compose.ui.node.R7N8DF4OVS;
import java.util.List;
import kotlin.Pair;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.HISPj7KHQ7.Wja3o2vx62;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000o0O.OooOO0O;
import oOOO0O0O.o0000o0O.OooOOO0;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;

/* renamed from: oOOO0O0O.o00Oo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C2364cWbN6pumKk implements C2362SJowARcXwM {
    private final Function0<C1174OooO0Oo> coordinatesCallback;
    private final Function0<OooOO0O> layoutResultCallback;
    private final long selectableId;

    public C2364cWbN6pumKk(long j, Function0 function0, Function0 function02) {
        this.selectableId = j;
        this.coordinatesCallback = function0;
        this.layoutResultCallback = function02;
    }

    public final OooO00o BsUTWEAMAI() {
        OooOO0O invoke = this.layoutResultCallback.invoke();
        if (invoke == null) {
            return null;
        }
        return DxDJysLV5r.OooO0oO(C8368OooOo0o.OooO0o0(0, invoke.OyIbF7L6XB().OooO00o().length()), false, this.selectableId, invoke);
    }

    public final long DxDJysLV5r(int i) {
        OooOO0O invoke = this.layoutResultCallback.invoke();
        if (invoke == null) {
            int i2 = OooOOO0.HISPj7KHQ7;
            return OooOOO0.Zero;
        }
        int length = invoke.OyIbF7L6XB().OooO00o().length();
        if (length < 1) {
            int i3 = OooOOO0.HISPj7KHQ7;
            return OooOOO0.Zero;
        }
        int OooO0o0 = invoke.OooO0o0(C6676OooO0o.OoooO00(i, 0, length - 1));
        return C8368OooOo0o.OooO0o0(invoke.OooO(OooO0o0), invoke.OooO0OO(OooO0o0, true));
    }

    public final oOOO0O0O.o00000OO.DxDJysLV5r HISPj7KHQ7(int i) {
        OooOO0O invoke = this.layoutResultCallback.invoke();
        if (invoke == null) {
            return oOOO0O0O.o00000OO.DxDJysLV5r.Zero;
        }
        int length = invoke.OyIbF7L6XB().OooO00o().length();
        return length < 1 ? oOOO0O0O.o00000OO.DxDJysLV5r.Zero : invoke.eyd3OXAZgV(C6676OooO0o.OoooO00(i, 0, length - 1));
    }

    public final long R7N8DF4OVS() {
        return this.selectableId;
    }

    public final Pair SJowARcXwM(long j, long j2, eyd3OXAZgV eyd3oxazgv, boolean z, R7N8DF4OVS r7n8df4ovs, C2356OooO0Oo oooO0Oo, OooO00o oooO00o) {
        OooO00o oooO00o2 = oooO00o;
        C8255OooO0o0.OooOOO0(oooO0Oo, "adjustment");
        if (oooO00o2 == null || (this.selectableId == oooO00o.DxDJysLV5r().eyd3OXAZgV() && this.selectableId == oooO00o.Wja3o2vx62().eyd3OXAZgV())) {
            C1174OooO0Oo eyd3OXAZgV = eyd3OXAZgV();
            if (eyd3OXAZgV == null) {
                return new Pair(null, Boolean.FALSE);
            }
            OooOO0O invoke = this.layoutResultCallback.invoke();
            if (invoke == null) {
                return new Pair(null, Boolean.FALSE);
            }
            long o00000oo = r7n8df4ovs.o00000oo(eyd3OXAZgV, eyd3OXAZgV.Zero);
            long SJowARcXwM = eyd3OXAZgV.SJowARcXwM(j, o00000oo);
            long SJowARcXwM2 = eyd3OXAZgV.SJowARcXwM(j2, o00000oo);
            eyd3OXAZgV eyd3oxazgv2 = eyd3oxazgv != null ? new eyd3OXAZgV(eyd3OXAZgV.SJowARcXwM(eyd3oxazgv.OooO0OO(), o00000oo)) : null;
            long j3 = this.selectableId;
            oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r = new oOOO0O0O.o00000OO.DxDJysLV5r(0.0f, 0.0f, (float) ((int) (invoke.OooOOOo() >> 32)), (float) ((int) (invoke.OooOOOo() & 4294967295L)));
            oOOO0O0O.o00000OO.DxDJysLV5r dxDJysLV5r2 = dxDJysLV5r;
            if (!SelectionMode.Vertical.m144isSelected2x9bVx0$foundation_release(dxDJysLV5r, SJowARcXwM, SJowARcXwM2)) {
                return new Pair(null, Boolean.FALSE);
            }
            int OooOO0 = DxDJysLV5r.OooOO0(invoke, dxDJysLV5r2, SJowARcXwM);
            int OooOO02 = DxDJysLV5r.OooOO0(invoke, dxDJysLV5r2, SJowARcXwM2);
            int OooOO03 = eyd3oxazgv2 != null ? DxDJysLV5r.OooOO0(invoke, dxDJysLV5r2, eyd3oxazgv2.OooO0OO()) : -1;
            long HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7(invoke, C8368OooOo0o.OooO0o0(OooOO0, OooOO02), OooOO03, z, oooO00o2 != null ? new OooOOO0(oooO00o.R7N8DF4OVS()) : null);
            OooO00o OooO0oO = DxDJysLV5r.OooO0oO(HISPj7KHQ7, OooOOO0.R7N8DF4OVS(HISPj7KHQ7), j3, invoke);
            boolean z2 = true;
            boolean z3 = !OooO0oO.equals(oooO00o2);
            if (!z ? OooOO02 == OooOO03 : OooOO0 == OooOO03) {
                if (!z3) {
                    z2 = false;
                }
            }
            return new Pair(OooO0oO, Boolean.valueOf(z2));
        }
        throw new IllegalArgumentException("The given previousSelection doesn't belong to this selectable.".toString());
    }

    public final long Wja3o2vx62(OooO00o oooO00o, boolean z) {
        if ((z && oooO00o.DxDJysLV5r().eyd3OXAZgV() != this.selectableId) || (!z && oooO00o.Wja3o2vx62().eyd3OXAZgV() != this.selectableId)) {
            return eyd3OXAZgV.Zero;
        }
        if (eyd3OXAZgV() == null) {
            return eyd3OXAZgV.Zero;
        }
        OooOO0O invoke = this.layoutResultCallback.invoke();
        if (invoke == null) {
            return eyd3OXAZgV.Zero;
        }
        int Wja3o2vx62 = (z ? oooO00o.DxDJysLV5r() : oooO00o.Wja3o2vx62()).Wja3o2vx62();
        return Wja3o2vx62.BsUTWEAMAI(OooO0O0.OooOO0(invoke, Wja3o2vx62, z, oooO00o.eyd3OXAZgV()), invoke.OooO00o(invoke.OooO0o0(Wja3o2vx62)));
    }

    public final oOOO0O0O.o0000o0O.DxDJysLV5r cWbN6pumKk() {
        OooOO0O invoke = this.layoutResultCallback.invoke();
        return invoke == null ? new oOOO0O0O.o0000o0O.DxDJysLV5r("", (List) null, 6) : invoke.OyIbF7L6XB().OooO00o();
    }

    public final C1174OooO0Oo eyd3OXAZgV() {
        C1174OooO0Oo invoke = this.coordinatesCallback.invoke();
        if (invoke == null || !((R7N8DF4OVS) invoke).o00000Oo()) {
            return null;
        }
        return invoke;
    }
}
