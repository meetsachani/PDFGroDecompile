package androidx.compose.foundation.text;

import androidx.compose.foundation.layout.OooO;
import androidx.compose.foundation.text.selection.HandleReferencePoint;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.Wja3o2vx62;
import androidx.compose.ui.platform.C0348OooO0Oo;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOOoOoOO.C9591OooOO0o;

public abstract class HISPj7KHQ7 {
    private static final float CursorHandleHeight;
    private static final float CursorHandleWidth;
    private static final float Sqrt2 = 1.4142135f;

    static {
        float f = (float) 25;
        CursorHandleHeight = f;
        CursorHandleWidth = (f * 2.0f) / 2.4142137f;
    }

    public static final void HISPj7KHQ7(long j, OooO0O0 oooO0O0, Function2 function2, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(-5185995);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0o(j) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i & 112) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(oooO0O0) ? 32 : 16;
        }
        if ((i & 896) == 0) {
            i2 |= dxDJysLV5r.OooO0oO(function2) ? 256 : 128;
        }
        if ((i2 & 731) != 146 || !dxDJysLV5r.OoooO0()) {
            androidx.compose.foundation.text.selection.HISPj7KHQ7.Wja3o2vx62(j, HandleReferencePoint.TopMiddle, oOOO0O0O.o0O0O00.HISPj7KHQ7.Wja3o2vx62(dxDJysLV5r, -1458480226, new AndroidCursorHandle_androidKt$CursorHandle$1(function2, oooO0O0, i2)), dxDJysLV5r, (i2 & 14) | 432);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AndroidCursorHandle_androidKt$CursorHandle$2(j, oooO0O0, function2, i));
        }
    }

    public static final void Wja3o2vx62(OooO0O0 oooO0O0, C3061cWbN6pumKk cwbn6pumkk, int i) {
        int i2;
        C8255OooO0o0.OooOOO0(oooO0O0, "modifier");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(694251107);
        if ((i & 14) == 0) {
            i2 = (dxDJysLV5r.OooO0oO(oooO0O0) ? 4 : 2) | i;
        } else {
            i2 = i;
        }
        if ((i2 & 11) != 2 || !dxDJysLV5r.OoooO0()) {
            C9591OooOO0o.DxDJysLV5r(Wja3o2vx62.HISPj7KHQ7(OooO.OooO0OO(oooO0O0, CursorHandleWidth, CursorHandleHeight), C0348OooO0Oo.HISPj7KHQ7(), AndroidCursorHandle_androidKt$drawCursorHandle$1.INSTANCE), dxDJysLV5r);
        } else {
            dxDJysLV5r.o0OoOo0();
        }
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new AndroidCursorHandle_androidKt$DefaultCursorHandle$1(oooO0O0, i));
        }
    }
}
