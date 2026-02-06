package androidx.navigation;

import android.view.View;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;

public abstract class OyIbF7L6XB {
    public static final BsUTWEAMAI HISPj7KHQ7(View view) {
        C8255OooO0o0.OooOOO0(view, "view");
        BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) C8313OooO0Oo.eyd3OXAZgV(C8313OooO0Oo.SJowARcXwM(C8313OooO0Oo.DxDJysLV5r(Navigation$findViewNavController$1.INSTANCE, view), Navigation$findViewNavController$2.INSTANCE));
        if (bsUTWEAMAI != null) {
            return bsUTWEAMAI;
        }
        throw new IllegalStateException("View " + view + " does not have a NavController set");
    }
}
