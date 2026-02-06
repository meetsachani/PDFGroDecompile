package oOOO0O0O.o00o0000;

import android.os.Build;
import android.view.View;

/* renamed from: oOOO0O0O.o00o0000.Oooo00o  reason: case insensitive filesystem */
public class C2686Oooo00o extends Oooo000 {
    private static boolean sTryHiddenSetTransitionVisibility = true;

    public void DxDJysLV5r(View view, int i) {
        if (Build.VERSION.SDK_INT == 28) {
            super.DxDJysLV5r(view, i);
        } else if (sTryHiddenSetTransitionVisibility) {
            try {
                C2685Oooo00O.HISPj7KHQ7(view, i);
            } catch (NoSuchMethodError unused) {
                sTryHiddenSetTransitionVisibility = false;
            }
        }
    }
}
