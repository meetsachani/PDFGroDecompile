package androidx.compose.foundation;

import android.content.Context;
import android.os.Build;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import oOOO0O0O.Ooooo0o.C0888HISPj7KHQ7;
import oOOO0O0O.Ooooo0o.OooOOO;
import oOOO0O0O.Ooooo0o.OooOOO0;
import oOOO0O0O.o000000o.OooO0O0;
import oOOO0O0O.o000000o.OyIbF7L6XB;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class Wja3o2vx62 {
    private static final C0888HISPj7KHQ7 NoOpOverscrollEffect = new Object();
    /* access modifiers changed from: private */
    public static final OooO0O0 StretchOverscrollNonClippingLayer;

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.Ooooo0o.HISPj7KHQ7, java.lang.Object] */
    static {
        OooO0O0 oooO0O0 = OyIbF7L6XB.o0000OO0;
        if (Build.VERSION.SDK_INT >= 31) {
            oooO0O0 = C6887OooO0oo.Oooo0o0(C6887OooO0oo.Oooo0o0(oooO0O0, AndroidOverscrollKt$StretchOverscrollNonClippingLayer$1.INSTANCE), AndroidOverscrollKt$StretchOverscrollNonClippingLayer$2.INSTANCE);
        }
        StretchOverscrollNonClippingLayer = oooO0O0;
    }

    public static final OooOOO Wja3o2vx62(C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOO0(-81138291);
        Context context = (Context) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.DxDJysLV5r());
        OooOOO0 oooOOO0 = (OooOOO0) dxDJysLV5r.OooOOOO(OooO0OO.HISPj7KHQ7());
        dxDJysLV5r.o0ooOO0(511388516);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(context) | dxDJysLV5r.OooO0oO(oooOOO0);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            OooooOo = oooOOO0 != null ? new HISPj7KHQ7(context, oooOOO0) : NoOpOverscrollEffect;
            dxDJysLV5r.o000000(OooooOo);
        }
        dxDJysLV5r.OooOo(false);
        OooOOO oooOOO = (OooOOO) OooooOo;
        dxDJysLV5r.OooOo(false);
        return oooOOO;
    }
}
