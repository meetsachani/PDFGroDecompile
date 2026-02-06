package oOOO0O0O.o0oo0O0O;

import android.util.Log;
import androidx.recyclerview.widget.C0372OooOO0o;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o0oo0O0.C6481R7N8DF4OVS;
import oOOO0O0O.o0oo0O0.C6483Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0O0O.cWbN6pumKk  reason: case insensitive filesystem */
public abstract class C6495cWbN6pumKk extends C6496eyd3OXAZgV {
    private static final String TAG = "ARVItemChangeAnimMgr";

    public final boolean BsUTWEAMAI(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6487DxDJysLV5r dxDJysLV5r = (C6487DxDJysLV5r) r7n8df4ovs;
        C0372OooOO0o oooOO0o2 = dxDJysLV5r.Wja3o2vx62;
        if (oooOO0o2 != null && (oooOO0o == null || oooOO0o2 == oooOO0o)) {
            OooO00o(dxDJysLV5r, oooOO0o2);
            Wja3o2vx62(dxDJysLV5r, dxDJysLV5r.Wja3o2vx62);
            dxDJysLV5r.HISPj7KHQ7(dxDJysLV5r.Wja3o2vx62);
        }
        C0372OooOO0o oooOO0o3 = dxDJysLV5r.HISPj7KHQ7;
        if (oooOO0o3 != null && (oooOO0o == null || oooOO0o3 == oooOO0o)) {
            OooO00o(dxDJysLV5r, oooOO0o3);
            Wja3o2vx62(dxDJysLV5r, dxDJysLV5r.HISPj7KHQ7);
            dxDJysLV5r.HISPj7KHQ7(dxDJysLV5r.HISPj7KHQ7);
        }
        return dxDJysLV5r.Wja3o2vx62 == null && dxDJysLV5r.HISPj7KHQ7 == null;
    }

    public final void OooO0OO(C6492R7N8DF4OVS r7n8df4ovs) {
        C6487DxDJysLV5r dxDJysLV5r = (C6487DxDJysLV5r) r7n8df4ovs;
        C0372OooOO0o oooOO0o = dxDJysLV5r.Wja3o2vx62;
        if (oooOO0o != null) {
            C6481R7N8DF4OVS r7n8df4ovs2 = (C6481R7N8DF4OVS) this;
            C1552OoooOoo Wja3o2vx62 = C1550OoooOo0.Wja3o2vx62(oooOO0o.itemView);
            Wja3o2vx62.cWbN6pumKk(r7n8df4ovs2.HISPj7KHQ7.OooO00o());
            Wja3o2vx62.OooO0Oo((float) (dxDJysLV5r.BsUTWEAMAI - dxDJysLV5r.eyd3OXAZgV));
            Wja3o2vx62.OooO0o0((float) (dxDJysLV5r.R7N8DF4OVS - dxDJysLV5r.DxDJysLV5r));
            Wja3o2vx62.HISPj7KHQ7(0.0f);
            r7n8df4ovs2.OooO0o(dxDJysLV5r, dxDJysLV5r.Wja3o2vx62, Wja3o2vx62);
        }
        C0372OooOO0o oooOO0o2 = dxDJysLV5r.HISPj7KHQ7;
        if (oooOO0o2 != null) {
            C6481R7N8DF4OVS r7n8df4ovs3 = (C6481R7N8DF4OVS) this;
            C1552OoooOoo Wja3o2vx622 = C1550OoooOo0.Wja3o2vx62(oooOO0o2.itemView);
            Wja3o2vx622.OooO0Oo(0.0f);
            Wja3o2vx622.OooO0o0(0.0f);
            Wja3o2vx622.cWbN6pumKk(r7n8df4ovs3.HISPj7KHQ7.OooO00o());
            Wja3o2vx622.HISPj7KHQ7(1.0f);
            r7n8df4ovs3.OooO0o(dxDJysLV5r, dxDJysLV5r.HISPj7KHQ7, Wja3o2vx622);
        }
    }

    /* renamed from: OooO0oO */
    public final void Wja3o2vx62(C6487DxDJysLV5r dxDJysLV5r, C0372OooOO0o oooOO0o) {
        C6483Wja3o2vx62 wja3o2vx62 = this.HISPj7KHQ7;
        if (wja3o2vx62.OooOO0O()) {
            Log.d(TAG, "dispatchChangeFinished(" + oooOO0o + ")");
        }
        C0372OooOO0o oooOO0o2 = dxDJysLV5r.Wja3o2vx62;
        wja3o2vx62.DxDJysLV5r(oooOO0o);
    }

    public final void eyd3OXAZgV(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o) {
        C6487DxDJysLV5r dxDJysLV5r = (C6487DxDJysLV5r) r7n8df4ovs;
        if (this.HISPj7KHQ7.OooOO0O()) {
            Log.d(TAG, "dispatchChangeStarting(" + oooOO0o + ")");
        }
        C0372OooOO0o oooOO0o2 = dxDJysLV5r.Wja3o2vx62;
    }
}
