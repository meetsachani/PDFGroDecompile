package oOOO0O0O.Ooooo0o;

import android.graphics.Rect;
import android.view.View;
import androidx.compose.ui.node.R7N8DF4OVS;
import com.ironsource.e9;
import java.util.List;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000OO.DxDJysLV5r;
import oOOO0O0O.o00000OO.eyd3OXAZgV;
import oOOO0O0O.o0000OO.C1174OooO0Oo;
import oOOO0O0O.o0000OO.C1180OooOOo;
import oOOO0O0O.o0ooOO0.BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class OooO0OO implements C1180OooOOo {
    private final Function1<C1174OooO0Oo, DxDJysLV5r> exclusion;
    private Rect rect;
    private final View view;

    public OooO0OO(View view2, Function1 function1) {
        C8255OooO0o0.OooOOO0(view2, "view");
        this.view = view2;
        this.exclusion = function1;
    }

    public final void OooOoOO(C1174OooO0Oo oooO0Oo) {
        Rect rect2;
        R7N8DF4OVS r7n8df4ovs;
        C1174OooO0Oo oooO0Oo2 = oooO0Oo;
        C8255OooO0o0.OooOOO0(oooO0Oo2, e9.f);
        Function1<C1174OooO0Oo, DxDJysLV5r> function1 = this.exclusion;
        if (function1 == null) {
            rect2 = C8255OooO0o0.Ooooo0o(Wja3o2vx62.OooO0OO(oooO0Oo));
        } else {
            DxDJysLV5r invoke = function1.invoke(oooO0Oo2);
            R7N8DF4OVS r7n8df4ovs2 = (R7N8DF4OVS) oooO0Oo2;
            R7N8DF4OVS o0O0O00 = r7n8df4ovs2.o0O0O00();
            while (true) {
                R7N8DF4OVS r7n8df4ovs3 = o0O0O00;
                r7n8df4ovs = r7n8df4ovs2;
                r7n8df4ovs2 = r7n8df4ovs3;
                if (r7n8df4ovs2 == null) {
                    break;
                }
                o0O0O00 = r7n8df4ovs2.o0O0O00();
            }
            long o00000oo = r7n8df4ovs.o00000oo(oooO0Oo2, invoke.OooO0OO());
            long o00000oo2 = r7n8df4ovs.o00000oo(oooO0Oo2, invoke.OooO0Oo());
            long o00000oo3 = r7n8df4ovs.o00000oo(oooO0Oo2, invoke.BsUTWEAMAI());
            long o00000oo4 = r7n8df4ovs.o00000oo(oooO0Oo2, invoke.R7N8DF4OVS());
            float R7N8DF4OVS = eyd3OXAZgV.R7N8DF4OVS(o00000oo);
            float OooOOo0 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo0(new float[]{eyd3OXAZgV.R7N8DF4OVS(o00000oo2), eyd3OXAZgV.R7N8DF4OVS(o00000oo3), eyd3OXAZgV.R7N8DF4OVS(o00000oo4)}, R7N8DF4OVS);
            float cWbN6pumKk = eyd3OXAZgV.cWbN6pumKk(o00000oo);
            float OooOOo02 = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOo0(new float[]{eyd3OXAZgV.cWbN6pumKk(o00000oo2), eyd3OXAZgV.cWbN6pumKk(o00000oo3), eyd3OXAZgV.cWbN6pumKk(o00000oo4)}, cWbN6pumKk);
            float R7N8DF4OVS2 = eyd3OXAZgV.R7N8DF4OVS(o00000oo);
            float OooOOOO = oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOOO(new float[]{eyd3OXAZgV.R7N8DF4OVS(o00000oo2), eyd3OXAZgV.R7N8DF4OVS(o00000oo3), eyd3OXAZgV.R7N8DF4OVS(o00000oo4)}, R7N8DF4OVS2);
            float cWbN6pumKk2 = eyd3OXAZgV.cWbN6pumKk(o00000oo);
            rect2 = new Rect(C8275HISPj7KHQ7.OoooOO0(OooOOo0), C8275HISPj7KHQ7.OoooOO0(OooOOo02), C8275HISPj7KHQ7.OoooOO0(OooOOOO), C8275HISPj7KHQ7.OoooOO0(oOOO0O0O.HISPj7KHQ7.eyd3OXAZgV.OooOOOO(new float[]{eyd3OXAZgV.cWbN6pumKk(o00000oo2), eyd3OXAZgV.cWbN6pumKk(o00000oo3), eyd3OXAZgV.cWbN6pumKk(o00000oo4)}, cWbN6pumKk2)));
        }
        R7N8DF4OVS(rect2);
    }

    public final void R7N8DF4OVS(Rect rect2) {
        BsUTWEAMAI bsUTWEAMAI = new BsUTWEAMAI(new Rect[16]);
        List DxDJysLV5r = this.view.getSystemGestureExclusionRects();
        C8255OooO0o0.OooOO0o(DxDJysLV5r, "view.systemGestureExclusionRects");
        bsUTWEAMAI.eyd3OXAZgV(bsUTWEAMAI.OooO0Oo(), DxDJysLV5r);
        Rect rect3 = this.rect;
        if (rect3 != null) {
            bsUTWEAMAI.OooO(rect3);
        }
        if (rect2 != null && !rect2.isEmpty()) {
            bsUTWEAMAI.Wja3o2vx62(rect2);
        }
        this.view.setSystemGestureExclusionRects(bsUTWEAMAI.cWbN6pumKk());
        this.rect = rect2;
    }
}
