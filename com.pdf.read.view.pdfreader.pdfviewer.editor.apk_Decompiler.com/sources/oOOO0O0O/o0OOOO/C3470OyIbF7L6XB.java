package oOOO0O0O.o0ooOO;

import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.graphics.painter.HISPj7KHQ7;
import androidx.compose.ui.platform.C0349OooO0o0;
import coil.compose.BsUTWEAMAI;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o00000Oo.C1096OooOOo0;
import oOOO0O0O.o00000oo.C1137BsUTWEAMAI;
import oOOO0O0O.o0000OO.R7N8DF4OVS;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.o00oOo0O.C3139OyIbF7L6XB;
import oOOO0O0O.o00oOo0O.C3143cWbN6pumKk;
import oOOO0O0O.o0oOOo.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0ooOO.OyIbF7L6XB  reason: case insensitive filesystem */
public abstract class C3470OyIbF7L6XB {
    private static final C3472SJowARcXwM FakeTransitionTarget = new Object();

    public static final BsUTWEAMAI HISPj7KHQ7(C3139OyIbF7L6XB oyIbF7L6XB, cWbN6pumKk cwbn6pumkk, Function1 function1, Function1 function12, R7N8DF4OVS r7n8df4ovs, int i, C3061cWbN6pumKk cwbn6pumkk2) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk2;
        dxDJysLV5r.o0ooOO0(-2020614074);
        C3139OyIbF7L6XB Wja3o2vx62 = OooO0OO.Wja3o2vx62(oyIbF7L6XB, dxDJysLV5r);
        Object OooO0Oo = Wja3o2vx62.OooO0Oo();
        if (OooO0Oo instanceof C3143cWbN6pumKk) {
            throw new IllegalArgumentException("Unsupported type: ImageRequest.Builder. Did you forget to call ImageRequest.Builder.build()?");
        } else if (OooO0Oo instanceof C1096OooOOo0) {
            Wja3o2vx62("ImageBitmap");
            throw null;
        } else if (OooO0Oo instanceof C1137BsUTWEAMAI) {
            Wja3o2vx62("ImageVector");
            throw null;
        } else if (OooO0Oo instanceof HISPj7KHQ7) {
            Wja3o2vx62("Painter");
            throw null;
        } else if (Wja3o2vx62.OooOooO() == null) {
            dxDJysLV5r.o0ooOO0(-492369756);
            Object OooooOo = dxDJysLV5r.OooooOo();
            if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
                OooooOo = new BsUTWEAMAI(Wja3o2vx62, cwbn6pumkk);
                dxDJysLV5r.o000000(OooooOo);
            }
            dxDJysLV5r.OooOo(false);
            BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) OooooOo;
            bsUTWEAMAI.OooOOO0(function1);
            bsUTWEAMAI.OooOO0(function12);
            bsUTWEAMAI.OooO0oO(r7n8df4ovs);
            bsUTWEAMAI.OooO0oo(i);
            bsUTWEAMAI.OooOO0O(((Boolean) dxDJysLV5r.OooOOOO(C0349OooO0o0.HISPj7KHQ7())).booleanValue());
            bsUTWEAMAI.OooO(cwbn6pumkk);
            bsUTWEAMAI.OooOO0o(Wja3o2vx62);
            bsUTWEAMAI.HISPj7KHQ7();
            dxDJysLV5r.OooOo(false);
            return bsUTWEAMAI;
        } else {
            throw new IllegalArgumentException("request.target must be null.".toString());
        }
    }

    public static void Wja3o2vx62(String str) {
        throw new IllegalArgumentException(OooOOO0.OooO0O0("Unsupported type: ", str, ". ", OooOOO0.OooO00o("If you wish to display this ", str, ", use androidx.compose.foundation.Image.")));
    }
}
