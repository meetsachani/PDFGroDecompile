package androidx.activity.compose;

import android.content.Context;
import android.content.ContextWrapper;
import android.view.View;
import androidx.activity.cWbN6pumKk;
import androidx.compose.runtime.BsUTWEAMAI;
import androidx.compose.ui.platform.AndroidCompositionLocals_androidKt;
import oOOO0O0O.Oooo000.C0599OooOoO;
import oOOO0O0O.o00oO0o.C3045OoooOo0;
import oOOO0O0O.o00oO0o.C3061cWbN6pumKk;

public abstract class DxDJysLV5r {
    private static final C3045OoooOo0 LocalOnBackPressedDispatcherOwner = BsUTWEAMAI.DxDJysLV5r(LocalOnBackPressedDispatcherOwner$LocalOnBackPressedDispatcherOwner$1.INSTANCE);

    public static C0599OooOoO HISPj7KHQ7(C3061cWbN6pumKk cwbn6pumkk) {
        androidx.compose.runtime.DxDJysLV5r dxDJysLV5r = (androidx.compose.runtime.DxDJysLV5r) cwbn6pumkk;
        C0599OooOoO oooOoO = (C0599OooOoO) dxDJysLV5r.OooOOOO(LocalOnBackPressedDispatcherOwner);
        if (oooOoO == null) {
            dxDJysLV5r.o00oO0O(544166745);
            oooOoO = cWbN6pumKk.Wja3o2vx62((View) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.cWbN6pumKk()));
            dxDJysLV5r.OooOo(false);
        } else {
            dxDJysLV5r.o00oO0O(544164296);
            dxDJysLV5r.OooOo(false);
        }
        if (oooOoO == null) {
            dxDJysLV5r.o00oO0O(544168748);
            C0599OooOoO oooOoO2 = (Context) dxDJysLV5r.OooOOOO(AndroidCompositionLocals_androidKt.DxDJysLV5r());
            while (true) {
                if (!(oooOoO2 instanceof ContextWrapper)) {
                    oooOoO2 = null;
                    break;
                } else if (oooOoO2 instanceof C0599OooOoO) {
                    break;
                } else {
                    oooOoO2 = ((ContextWrapper) oooOoO2).getBaseContext();
                }
            }
            C0599OooOoO oooOoO3 = oooOoO2;
            dxDJysLV5r.OooOo(false);
            return oooOoO3;
        }
        dxDJysLV5r.o00oO0O(544164377);
        dxDJysLV5r.OooOo(false);
        return oooOoO;
    }
}
