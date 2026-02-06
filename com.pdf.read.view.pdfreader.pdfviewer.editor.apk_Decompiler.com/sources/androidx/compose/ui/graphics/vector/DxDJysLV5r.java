package androidx.compose.ui.graphics.vector;

import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import androidx.compose.ui.unit.LayoutDirection;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import kotlin.jvm.functions.Function4;
import oOOO0O0O.o00000OO.R7N8DF4OVS;
import oOOO0O0O.o00000Oo.C1093OooOO0o;
import oOOO0O0O.o00000oo.C1171Wja3o2vx62;
import oOOO0O0O.o0000Ooo.C1286SJowARcXwM;
import oOOO0O0O.o0000Ooo.C1287Wja3o2vx62;
import oOOO0O0O.o00oO0o.C2997HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3001OooO0OO;
import oOOO0O0O.o00oO0o.C3005OooO0oO;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3031Oooo00o;
import oOOO0O0O.o00oO0o.C3036Oooo0oO;
import oOOO0O0O.o00oO0o.C3057OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class DxDJysLV5r extends HISPj7KHQ7 {
    private final C3036Oooo0oO autoMirror$delegate;
    private C3001OooO0OO composition;
    private float currentAlpha = 1.0f;
    private C1093OooOO0o currentColorFilter;
    private final C3036Oooo0oO isDirty$delegate;
    private final C3036Oooo0oO size$delegate;
    /* access modifiers changed from: private */
    public final Wja3o2vx62 vector;

    public DxDJysLV5r() {
        R7N8DF4OVS r7n8df4ovs = new R7N8DF4OVS(R7N8DF4OVS.Zero);
        C3031Oooo00o oooo00o = C3031Oooo00o.o0000Oo;
        this.size$delegate = BsUTWEAMAI.cWbN6pumKk(r7n8df4ovs, oooo00o);
        this.autoMirror$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.FALSE, oooo00o);
        Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62();
        wja3o2vx62.OooO0OO(new VectorPainter$vector$1$1(this));
        this.vector = wja3o2vx62;
        this.isDirty$delegate = BsUTWEAMAI.cWbN6pumKk(Boolean.TRUE, oooo00o);
    }

    public final void BsUTWEAMAI(C1093OooOO0o oooOO0o) {
        this.currentColorFilter = oooOO0o;
    }

    public final void OooO00o(String str, float f, float f2, Function4 function4, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(str, "name");
        C8255OooO0o0.OooOOO0(function4, "content");
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1264894527);
        Wja3o2vx62 wja3o2vx62 = this.vector;
        wja3o2vx62.OooO0Oo(str);
        wja3o2vx62.OooO0o(f);
        wja3o2vx62.OooO0o0(f2);
        C3057OyIbF7L6XB OooO0OO = dxDJysLV5r.OooO0OO();
        C3001OooO0OO oooO0OO = this.composition;
        if (oooO0OO == null || oooO0OO.isDisposed()) {
            C1171Wja3o2vx62 SJowARcXwM = this.vector.SJowARcXwM();
            C8255OooO0o0.OooOOO0(SJowARcXwM, "root");
            oooO0OO = new C3005OooO0oO(OooO0OO, new C2997HISPj7KHQ7(SJowARcXwM));
        }
        this.composition = oooO0OO;
        oooO0OO.Wja3o2vx62(new androidx.compose.runtime.internal.HISPj7KHQ7(-1916507005, new VectorPainter$composeVector$1(function4, this), true));
        C3017OooOo.Wja3o2vx62(oooO0OO, new VectorPainter$RenderVector$2(oooO0OO), dxDJysLV5r);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new VectorPainter$RenderVector$3(this, str, f, f2, function4, i));
        }
    }

    public final void OooO0OO(boolean z) {
        this.autoMirror$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooO0Oo(boolean z) {
        this.isDirty$delegate.setValue(Boolean.valueOf(z));
    }

    public final void OooO0o(long j) {
        this.size$delegate.setValue(new R7N8DF4OVS(j));
    }

    public final void OooO0o0(C1093OooOO0o oooOO0o) {
        this.vector.OooO0O0(oooOO0o);
    }

    public final void OyIbF7L6XB(C1286SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "<this>");
        Wja3o2vx62 wja3o2vx62 = this.vector;
        C1093OooOO0o oooOO0o = this.currentColorFilter;
        if (oooOO0o == null) {
            oooOO0o = wja3o2vx62.cWbN6pumKk();
        }
        if (!((Boolean) this.autoMirror$delegate.getValue()).booleanValue() || sJowARcXwM.getLayoutDirection() != LayoutDirection.Rtl) {
            wja3o2vx62.R7N8DF4OVS(sJowARcXwM, this.currentAlpha, oooOO0o);
        } else {
            long OoooOOO = sJowARcXwM.OoooOOO();
            C1287Wja3o2vx62 wja3o2vx622 = (C1287Wja3o2vx62) sJowARcXwM.OoooO0();
            long Wja3o2vx62 = wja3o2vx622.Wja3o2vx62();
            wja3o2vx622.HISPj7KHQ7().OooO0OO();
            ((eyd3OXAZgV) wja3o2vx622.eyd3OXAZgV()).OooOOO(-1.0f, 1.0f, OoooOOO);
            wja3o2vx62.R7N8DF4OVS(sJowARcXwM, this.currentAlpha, oooOO0o);
            wja3o2vx622.HISPj7KHQ7().OyIbF7L6XB();
            wja3o2vx622.DxDJysLV5r(Wja3o2vx62);
        }
        if (((Boolean) this.isDirty$delegate.getValue()).booleanValue()) {
            OooO0Oo(false);
        }
    }

    public final long SJowARcXwM() {
        return ((R7N8DF4OVS) this.size$delegate.getValue()).OooO00o();
    }

    public final void eyd3OXAZgV(float f) {
        this.currentAlpha = f;
    }
}
