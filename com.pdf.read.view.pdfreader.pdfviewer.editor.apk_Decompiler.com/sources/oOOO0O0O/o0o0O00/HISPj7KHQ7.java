package oOOO0O0O.o0O0O00;

import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o00oO0o.C3047OoooOoo;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class HISPj7KHQ7 {
    private static final int BITS_PER_SLOT = 3;
    private static final Object lambdaKey = new Object();

    public static final int HISPj7KHQ7(int i, int i2) {
        return i << (((i2 % 10) * 3) + 1);
    }

    public static final androidx.compose.runtime.internal.HISPj7KHQ7 Wja3o2vx62(C3061cWbN6pumKk cwbn6pumkk, int i, Lambda lambda) {
        androidx.compose.runtime.internal.HISPj7KHQ7 hISPj7KHQ7;
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o00Ooo(Integer.rotateLeft(i, 1), lambdaKey);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            hISPj7KHQ7 = new androidx.compose.runtime.internal.HISPj7KHQ7(i, lambda, true);
            dxDJysLV5r.o000000(hISPj7KHQ7);
        } else {
            C8255OooO0o0.OooOO0O(OooooOo, "null cannot be cast to non-null type androidx.compose.runtime.internal.ComposableLambdaImpl");
            hISPj7KHQ7 = (androidx.compose.runtime.internal.HISPj7KHQ7) OooooOo;
            hISPj7KHQ7.OooOO0O(lambda);
        }
        dxDJysLV5r.OooOo(false);
        return hISPj7KHQ7;
    }

    public static final boolean eyd3OXAZgV(C3047OoooOoo ooooOoo, C0346OooO0Oo oooO0Oo) {
        if (ooooOoo != null) {
            if (ooooOoo instanceof C0346OooO0Oo) {
                C0346OooO0Oo oooO0Oo2 = (C0346OooO0Oo) ooooOoo;
                if (!oooO0Oo2.OooO0oO() || ooooOoo.equals(oooO0Oo) || C8255OooO0o0.OooO0o(oooO0Oo2.SJowARcXwM(), oooO0Oo.SJowARcXwM())) {
                    return true;
                }
            }
            return false;
        }
        return true;
    }
}
