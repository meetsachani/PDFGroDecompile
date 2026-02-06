package androidx.navigation;

import android.os.Bundle;
import java.util.List;
import java.util.ListIterator;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oooo.C7098Wja3o2vx62;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOOoo.C8313OooO0Oo;
import oOOO0O0O.oO0oOOoo.C8320R7N8DF4OVS;
import oOOO0O0O.oO0oOOoo.C8323cWbN6pumKk;
import oOOO0O0O.oOooo0o.C3499OooOOO0;
import oOOO0O0O.oOooo0o.C3511OooOoOO;
import oOOO0O0O.oOooo0o.OooOo;

public abstract class OooO00o {
    private C3511OooOoOO _state;
    private boolean isAttached;

    public void BsUTWEAMAI(List list, C3499OooOOO0 oooOOO0) {
        C8320R7N8DF4OVS r7n8df4ovs = new C8320R7N8DF4OVS(new C8323cWbN6pumKk(C8313OooO0Oo.cWbN6pumKk(OooOO0.o000000(list), new Navigator$navigate$1(this, oooOOO0, (OooOo) null)), false, new C7098Wja3o2vx62(22)));
        while (r7n8df4ovs.hasNext()) {
            Wja3o2vx62().OooO00o((eyd3OXAZgV) r7n8df4ovs.next());
        }
    }

    public cWbN6pumKk DxDJysLV5r(cWbN6pumKk cwbn6pumkk, Bundle bundle, C3499OooOOO0 oooOOO0) {
        return cwbn6pumkk;
    }

    public abstract cWbN6pumKk HISPj7KHQ7();

    public void OooO00o(eyd3OXAZgV eyd3oxazgv, boolean z) {
        C8255OooO0o0.OooOOO0(eyd3oxazgv, "popUpTo");
        List list = (List) Wja3o2vx62().HISPj7KHQ7().getValue();
        if (list.contains(eyd3oxazgv)) {
            ListIterator listIterator = list.listIterator(list.size());
            eyd3OXAZgV eyd3oxazgv2 = null;
            while (OooO0O0()) {
                eyd3oxazgv2 = (eyd3OXAZgV) listIterator.previous();
                if (C8255OooO0o0.OooO0o(eyd3oxazgv2, eyd3oxazgv)) {
                    break;
                }
            }
            if (eyd3oxazgv2 != null) {
                Wja3o2vx62().cWbN6pumKk(eyd3oxazgv2, z);
                return;
            }
            return;
        }
        throw new IllegalStateException(("popBackStack was called with " + eyd3oxazgv + " which does not exist in back stack " + list).toString());
    }

    public boolean OooO0O0() {
        return true;
    }

    public Bundle OyIbF7L6XB() {
        return null;
    }

    public void R7N8DF4OVS(DxDJysLV5r dxDJysLV5r) {
        this._state = dxDJysLV5r;
        this.isAttached = true;
    }

    public void SJowARcXwM(Bundle bundle) {
    }

    public final C3511OooOoOO Wja3o2vx62() {
        C3511OooOoOO oooOoOO = this._state;
        if (oooOoOO != null) {
            return oooOoOO;
        }
        throw new IllegalStateException("You cannot access the Navigator's state until the Navigator is attached".toString());
    }

    public void cWbN6pumKk(eyd3OXAZgV eyd3oxazgv) {
        cWbN6pumKk DxDJysLV5r = eyd3oxazgv.DxDJysLV5r();
        if (!(DxDJysLV5r instanceof cWbN6pumKk)) {
            DxDJysLV5r = null;
        }
        if (DxDJysLV5r != null) {
            DxDJysLV5r(DxDJysLV5r, (Bundle) null, C5505OooOOO0.o0OO00O(Navigator$onLaunchSingleTop$1.INSTANCE));
            Wja3o2vx62().BsUTWEAMAI(eyd3oxazgv);
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.isAttached;
    }
}
