package oOOO0O0O.Oooo00O;

import android.view.View;
import android.view.ViewGroup;
import androidx.activity.ComponentActivity;
import androidx.compose.runtime.internal.HISPj7KHQ7;
import androidx.compose.ui.platform.OooO00o;
import androidx.lifecycle.ViewTreeLifecycleOwner;
import androidx.lifecycle.ViewTreeViewModelStoreOwner;
import oOOO0O0O.o00oO0o.C3002OooO0Oo;

/* renamed from: oOOO0O0O.Oooo00O.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C0605eyd3OXAZgV {
    private static final ViewGroup.LayoutParams DefaultActivityContentLayoutParams = new ViewGroup.LayoutParams(-2, -2);

    public static void HISPj7KHQ7(ComponentActivity componentActivity, HISPj7KHQ7 hISPj7KHQ7) {
        View childAt = ((ViewGroup) componentActivity.getWindow().getDecorView().findViewById(16908290)).getChildAt(0);
        OooO00o oooO00o = childAt instanceof OooO00o ? (OooO00o) childAt : null;
        if (oooO00o != null) {
            oooO00o.setParentCompositionContext((C3002OooO0Oo) null);
            oooO00o.setContent(hISPj7KHQ7);
            return;
        }
        OooO00o oooO00o2 = new OooO00o(componentActivity);
        oooO00o2.setParentCompositionContext((C3002OooO0Oo) null);
        oooO00o2.setContent(hISPj7KHQ7);
        View decorView = componentActivity.getWindow().getDecorView();
        if (ViewTreeLifecycleOwner.get(decorView) == null) {
            ViewTreeLifecycleOwner.set(decorView, componentActivity);
        }
        if (ViewTreeViewModelStoreOwner.get(decorView) == null) {
            ViewTreeViewModelStoreOwner.set(decorView, componentActivity);
        }
        if (androidx.savedstate.HISPj7KHQ7.HISPj7KHQ7(decorView) == null) {
            androidx.savedstate.HISPj7KHQ7.Wja3o2vx62(decorView, componentActivity);
        }
        componentActivity.setContentView(oooO00o2, DefaultActivityContentLayoutParams);
    }
}
