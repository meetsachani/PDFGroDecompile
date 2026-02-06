package oOOO0O0O.o0oo0O0O;

import android.util.Log;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.o0oo0O0.C6483Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0O0O.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6486BsUTWEAMAI extends C6496eyd3OXAZgV {
    private static final String TAG = "ARVItemAddAnimMgr";

    public final boolean BsUTWEAMAI(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6488HISPj7KHQ7 hISPj7KHQ7 = (C6488HISPj7KHQ7) r7n8df4ovs;
        C0372OooOO0o oooOO0o2 = hISPj7KHQ7.HISPj7KHQ7;
        if (oooOO0o2 == null || (oooOO0o != null && oooOO0o2 != oooOO0o)) {
            return false;
        }
        OooO00o(hISPj7KHQ7, oooOO0o2);
        OooO0oO(hISPj7KHQ7.HISPj7KHQ7);
        hISPj7KHQ7.HISPj7KHQ7(hISPj7KHQ7.HISPj7KHQ7);
        return true;
    }

    public final void OooO0oO(C0372OooOO0o oooOO0o) {
        C6483Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        if (wja3o2vx62.OooOO0O()) {
            Log.d(TAG, "dispatchAddFinished(" + oooOO0o + ")");
        }
        wja3o2vx62.DxDJysLV5r(oooOO0o);
    }

    public final /* bridge */ /* synthetic */ void Wja3o2vx62(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6488HISPj7KHQ7 hISPj7KHQ7 = (C6488HISPj7KHQ7) r7n8df4ovs;
        OooO0oO(oooOO0o);
    }

    public final void eyd3OXAZgV(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6488HISPj7KHQ7 hISPj7KHQ7 = (C6488HISPj7KHQ7) r7n8df4ovs;
        if (this.HISPj7KHQ7.OooOO0O()) {
            Log.d(TAG, "dispatchAddStarting(" + oooOO0o + ")");
        }
    }
}
