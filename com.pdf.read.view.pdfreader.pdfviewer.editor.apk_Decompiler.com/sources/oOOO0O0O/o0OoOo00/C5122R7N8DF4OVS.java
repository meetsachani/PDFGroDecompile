package oOOO0O0O.o0OoOo00;

import android.view.View;
import oOOO0O0O.o000Oooo.C1565Wja3o2vx62;
import oOOO0O0O.o000o000.R7N8DF4OVS;
import oOOO0O0O.oOOO0OO.C9206OooO00o;

/* renamed from: oOOO0O0O.o0OoOo00.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C5122R7N8DF4OVS extends C1565Wja3o2vx62 {
    public final /* synthetic */ int HISPj7KHQ7;
    public final /* synthetic */ boolean Wja3o2vx62;
    public final /* synthetic */ C5125cWbN6pumKk eyd3OXAZgV;

    public C5122R7N8DF4OVS(C5125cWbN6pumKk cwbn6pumkk, int i, boolean z) {
        this.eyd3OXAZgV = cwbn6pumkk;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = z;
    }

    public final void onInitializeAccessibilityNodeInfo(View view, R7N8DF4OVS r7n8df4ovs) {
        super.onInitializeAccessibilityNodeInfo(view, r7n8df4ovs);
        int i = this.HISPj7KHQ7;
        int i2 = 0;
        int i3 = i;
        while (true) {
            C5125cWbN6pumKk cwbn6pumkk = this.eyd3OXAZgV;
            if (i2 < i) {
                C5107OooO0o oooO0o = cwbn6pumkk.HISPj7KHQ7;
                if (oooO0o.o0000OOO.getItemViewType(i2) == 2 || oooO0o.o0000OOO.getItemViewType(i2) == 3) {
                    i3--;
                }
                i2++;
            } else {
                cwbn6pumkk.getClass();
                r7n8df4ovs.OooOooO(C9206OooO00o.HISPj7KHQ7(i3, 1, 1, 1, this.Wja3o2vx62, view.isSelected()));
                return;
            }
        }
    }
}
