package oOOO0O0O.OooOo0O;

import android.view.View;
import android.view.WindowInsets;
import oOOO0O0O.OooOoO0.OooO0O0;

/* renamed from: oOOO0O0O.OooOo0O.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0453BsUTWEAMAI implements View.OnApplyWindowInsetsListener {
    public final /* synthetic */ OooO0O0 HISPj7KHQ7;

    public C0453BsUTWEAMAI(OooO0O0 oooO0O0) {
        this.HISPj7KHQ7 = oooO0O0;
    }

    public final WindowInsets onApplyWindowInsets(View view, WindowInsets windowInsets) {
        OyIbF7L6XB oyIbF7L6XB = null;
        OyIbF7L6XB oyIbF7L6XB2 = windowInsets == null ? null : new OyIbF7L6XB(windowInsets);
        OooO0O0 oooO0O0 = this.HISPj7KHQ7;
        oooO0O0.getClass();
        int DxDJysLV5r = oyIbF7L6XB2.DxDJysLV5r();
        int OooOoo0 = oooO0O0.HISPj7KHQ7.OooOoo0(DxDJysLV5r);
        if (DxDJysLV5r != OooOoo0) {
            oyIbF7L6XB2 = oyIbF7L6XB2.BsUTWEAMAI(oyIbF7L6XB2.Wja3o2vx62(), OooOoo0, oyIbF7L6XB2.eyd3OXAZgV(), oyIbF7L6XB2.HISPj7KHQ7());
        }
        int i = C0456R7N8DF4OVS.HISPj7KHQ7;
        WindowInsets windowInsets2 = (WindowInsets) OyIbF7L6XB.R7N8DF4OVS(oyIbF7L6XB2);
        WindowInsets onApplyWindowInsets = view.onApplyWindowInsets(windowInsets2);
        if (onApplyWindowInsets != windowInsets2) {
            windowInsets2 = new WindowInsets(onApplyWindowInsets);
        }
        if (windowInsets2 != null) {
            oyIbF7L6XB = new OyIbF7L6XB(windowInsets2);
        }
        return (WindowInsets) OyIbF7L6XB.R7N8DF4OVS(oyIbF7L6XB);
    }
}
