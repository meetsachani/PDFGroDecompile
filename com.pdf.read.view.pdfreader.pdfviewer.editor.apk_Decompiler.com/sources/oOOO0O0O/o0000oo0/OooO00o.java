package oOOO0O0O.o0000Oo0;

import android.content.Context;
import android.os.Build;
import android.view.accessibility.AccessibilityManager;

public final class OooO00o implements cWbN6pumKk {
    private static final OyIbF7L6XB Companion = new Object();
    private final AccessibilityManager accessibilityManager;

    public OooO00o(Context context) {
        Object systemService = context.getSystemService("accessibility");
        if (systemService != null) {
            this.accessibilityManager = (AccessibilityManager) systemService;
            return;
        }
        throw new NullPointerException("null cannot be cast to non-null type android.view.accessibility.AccessibilityManager");
    }

    public final long HISPj7KHQ7(long j, boolean z) {
        if (j >= 2147483647L) {
            return j;
        }
        int i = z ? 7 : 3;
        if (Build.VERSION.SDK_INT >= 29) {
            int HISPj7KHQ7 = C1234OooOoOO.HISPj7KHQ7.HISPj7KHQ7(this.accessibilityManager, (int) j, i);
            if (HISPj7KHQ7 != Integer.MAX_VALUE) {
                return (long) HISPj7KHQ7;
            }
        } else if (!z || !this.accessibilityManager.isTouchExplorationEnabled()) {
            return j;
        }
        return Long.MAX_VALUE;
    }
}
