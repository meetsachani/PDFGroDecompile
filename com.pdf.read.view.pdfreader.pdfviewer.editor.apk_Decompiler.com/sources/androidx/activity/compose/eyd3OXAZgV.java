package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.runtime.DxDJysLV5r;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import oOOO0O0O.Oooo000.C0592OooOOOo;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class eyd3OXAZgV {
    private static final C3045OoooOo0 LocalFullyDrawnReporterOwner = BsUTWEAMAI.DxDJysLV5r(LocalFullyDrawnReporterOwner$LocalFullyDrawnReporterOwner$1.INSTANCE);

    public static C0592OooOOOo HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) cwbn6pumkk;
        C0592OooOOOo oooOOOo = (C0592OooOOOo) dxDJysLV5r.OooOOOO(LocalFullyDrawnReporterOwner);
        if (oooOOOo == null) {
            dxDJysLV5r.o00oO0O(-1738308180);
            oooOOOo = cWbN6pumKk.HISPj7KHQ7((View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk()));
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o00oO0O(-1738310474);
            dxDJysLV5r.OooOo(false);
        }
        if (oooOOOo == null) {
            dxDJysLV5r.o00oO0O(-1738306337);
            C0592OooOOOo oooOOOo2 = (Context) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.DxDJysLV5r());
            while (true) {
                if (!(oooOOOo2 instanceof ContextWrapper)) {
                    oooOOOo2 = null;
                    break;
                } else if (oooOOOo2 instanceof C0592OooOOOo) {
                    break;
                } else {
                    oooOOOo2 = ((ContextWrapper) oooOOOo2).getBaseContext();
                }
            }
            C0592OooOOOo oooOOOo3 = oooOOOo2;
            dxDJysLV5r.OooOo(false);
            return oooOOOo3;
        }
        dxDJysLV5r.o00oO0O(-1738310398);
        dxDJysLV5r.OooOo(false);
        return oooOOOo;
    }
}
