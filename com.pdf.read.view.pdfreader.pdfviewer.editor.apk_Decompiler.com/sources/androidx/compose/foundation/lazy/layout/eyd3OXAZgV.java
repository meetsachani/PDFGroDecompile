package androidx.compose.foundation.lazy.layout;

import android.view.View;
import androidx.compose.runtime.C0346OooO0Oo;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.layout.OooO00o;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import oOOO0O0O.OoooooO.C1049OooO0OO;
import oOOO0O0O.OoooooO.C1052OooO0o0;
import oOOO0O0O.OoooooO.C1056R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3058R7N8DF4OVS;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public abstract class eyd3OXAZgV {
    public static final void HISPj7KHQ7(C1049OooO0OO oooO0OO, C1056R7N8DF4OVS r7n8df4ovs, OooO00o oooO00o, C3061cWbN6pumKk cwbn6pumkk, int i) {
        C8255OooO0o0.OooOOO0(oooO0OO, "prefetchState");
        C8255OooO0o0.OooOOO0(r7n8df4ovs, "itemContentFactory");
        C8255OooO0o0.OooOOO0(oooO00o, "subcomposeLayoutState");
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        dxDJysLV5r.o0ooOOo(1113453182);
        View view = (View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk());
        dxDJysLV5r.o0ooOO0(1618982084);
        boolean OooO0oO = dxDJysLV5r.OooO0oO(oooO00o) | dxDJysLV5r.OooO0oO(oooO0OO) | dxDJysLV5r.OooO0oO(view);
        Object OooooOo = dxDJysLV5r.OooooOo();
        if (OooO0oO || OooooOo == C3058R7N8DF4OVS.HISPj7KHQ7()) {
            dxDJysLV5r.o000000(new C1052OooO0o0(oooO0OO, oooO00o, r7n8df4ovs, view));
        }
        dxDJysLV5r.OooOo(false);
        C0346OooO0Oo OooOoo0 = dxDJysLV5r.OooOoo0();
        if (OooOoo0 != null) {
            OooOoo0.OooOoO0(new LazyLayoutPrefetcher_androidKt$LazyLayoutPrefetcher$2(oooO0OO, r7n8df4ovs, oooO00o, i));
        }
    }
}
