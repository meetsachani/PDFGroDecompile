package androidx.compose.material;

import androidx.compose.animation.core.HISPj7KHQ7;
import androidx.compose.animation.core.SJowARcXwM;
import androidx.compose.runtime.DxDJysLV5r;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.Ooooo00.C0831BsUTWEAMAI;
import oOOO0O0O.OooooOO.C0931OooO00o;
import oOOO0O0O.OooooOO.C0933OooO0OO;
import oOOO0O0O.OooooOO.C0935OooO0o;
import oOOO0O0O.OooooOO.C0939R7N8DF4OVS;
import oOOO0O0O.OooooOO.C0940SJowARcXwM;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o00Ooo.C2579Oooo0OO;
import oOOO0O0O.o00oO0o.C3017OooOo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOOO0 implements C2579Oooo0OO {
    private final float defaultElevation;
    /* access modifiers changed from: private */
    public final float focusedElevation;
    /* access modifiers changed from: private */
    public final float hoveredElevation;
    /* access modifiers changed from: private */
    public final float pressedElevation;

    public OooOOO0(float f, float f2, float f3, float f4) {
        this.defaultElevation = f;
        this.pressedElevation = f2;
        this.hoveredElevation = f3;
        this.focusedElevation = f4;
    }

    public final C0831BsUTWEAMAI DxDJysLV5r(C0933OooO0OO oooO0OO, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0OO, "interactionSource");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        Object cWbN6pumKk = C0810OooO0o.cWbN6pumKk(dxDJysLV5r, -478475335, -492369756);
        if (cWbN6pumKk == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            cWbN6pumKk = new androidx.compose.runtime.snapshots.DxDJysLV5r();
            dxDJysLV5r.o000000(cWbN6pumKk);
        }
        dxDJysLV5r.OooOo(false);
        androidx.compose.runtime.snapshots.DxDJysLV5r dxDJysLV5r2 = (androidx.compose.runtime.snapshots.DxDJysLV5r) cWbN6pumKk;
        C3017OooOo.BsUTWEAMAI(oooO0OO, new DefaultFloatingActionButtonElevation$elevation$1(oooO0OO, dxDJysLV5r2, (C9872eyd3OXAZgV<? super DefaultFloatingActionButtonElevation$elevation$1>) null), dxDJysLV5r);
        C0931OooO00o oooO00o = (C0931OooO00o) OooOO0.o0000O(dxDJysLV5r2);
        float f = oooO00o instanceof C0935OooO0o ? this.pressedElevation : oooO00o instanceof C0940SJowARcXwM ? this.hoveredElevation : oooO00o instanceof C0939R7N8DF4OVS ? this.focusedElevation : this.defaultElevation;
        dxDJysLV5r.o0ooOO0(-492369756);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = new HISPj7KHQ7(new C1482DxDJysLV5r(f), SJowARcXwM.BsUTWEAMAI(), (Object) null);
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) OooooOo;
        C3017OooOo.BsUTWEAMAI(new C1482DxDJysLV5r(f), new DefaultFloatingActionButtonElevation$elevation$2(hISPj7KHQ7, this, f, oooO00o, (C9872eyd3OXAZgV<? super DefaultFloatingActionButtonElevation$elevation$2>) null), dxDJysLV5r);
        C0831BsUTWEAMAI R7N8DF4OVS = hISPj7KHQ7.R7N8DF4OVS();
        dxDJysLV5r.OooOo(false);
        return R7N8DF4OVS;
    }
}
