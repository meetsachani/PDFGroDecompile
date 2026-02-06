package oOOO0O0O.o0oo0O0O;

import android.animation.TimeInterpolator;
import android.animation.ValueAnimator;
import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.C1552OoooOoo;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.o0oo0O0.C6483Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0O0O.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C6496eyd3OXAZgV {
    private static TimeInterpolator sDefaultInterpolator;
    public final ArrayList DxDJysLV5r = new ArrayList();
    public final C6483Wja3o2vx62 HISPj7KHQ7;
    public final ArrayList Wja3o2vx62 = new ArrayList();
    public final ArrayList eyd3OXAZgV = new ArrayList();

    public C6496eyd3OXAZgV(C6483Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = wja3o2vx62;
    }

    public abstract boolean BsUTWEAMAI(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);

    public final void DxDJysLV5r(C0372OooOO0o oooOO0o) {
        ArrayList arrayList = this.eyd3OXAZgV;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            List list = (List) arrayList.get(size);
            for (int size2 = list.size() - 1; size2 >= 0; size2--) {
                if (BsUTWEAMAI((C6492R7N8DF4OVS) list.get(size2), oooOO0o) && oooOO0o != null) {
                    list.remove(size2);
                }
            }
            if (oooOO0o == null) {
                list.clear();
            }
            if (list.isEmpty()) {
                arrayList.remove(list);
            }
        }
    }

    public final void HISPj7KHQ7() {
        ArrayList arrayList = this.DxDJysLV5r;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            C1550OoooOo0.Wja3o2vx62(((C0372OooOO0o) arrayList.get(size)).itemView).Wja3o2vx62();
        }
    }

    public abstract void OooO00o(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);

    public abstract void OooO0O0(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);

    public abstract void OooO0OO(C6492R7N8DF4OVS r7n8df4ovs);

    public final void OooO0Oo(C0372OooOO0o oooOO0o) {
        if (sDefaultInterpolator == null) {
            sDefaultInterpolator = new ValueAnimator().getInterpolator();
        }
        oooOO0o.itemView.animate().setInterpolator(sDefaultInterpolator);
        this.HISPj7KHQ7.cWbN6pumKk(oooOO0o);
    }

    public final void OooO0o(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o, C1552OoooOoo ooooOoo) {
        ooooOoo.OyIbF7L6XB(new C6494Wja3o2vx62(this, r7n8df4ovs, oooOO0o, ooooOoo));
        if (oooOO0o != null) {
            this.DxDJysLV5r.add(oooOO0o);
            ooooOoo.OooO0OO();
            return;
        }
        throw new IllegalStateException("item is null");
    }

    public final void OooO0o0(long j, boolean z) {
        ArrayList arrayList = this.Wja3o2vx62;
        ArrayList arrayList2 = new ArrayList(arrayList);
        arrayList.clear();
        if (z) {
            this.eyd3OXAZgV.add(arrayList2);
            C4815DxDJysLV5r dxDJysLV5r = new C4815DxDJysLV5r(2, this, arrayList2);
            View view = ((C6492R7N8DF4OVS) arrayList2.get(0)).Wja3o2vx62().itemView;
            int i = C1550OoooOo0.HISPj7KHQ7;
            view.postOnAnimationDelayed(dxDJysLV5r, j);
            return;
        }
        Iterator it2 = arrayList2.iterator();
        while (it2.hasNext()) {
            OooO0OO((C6492R7N8DF4OVS) it2.next());
        }
        arrayList2.clear();
    }

    public abstract void OyIbF7L6XB(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);

    public final void R7N8DF4OVS(C0372OooOO0o oooOO0o) {
        ArrayList arrayList = this.Wja3o2vx62;
        for (int size = arrayList.size() - 1; size >= 0; size--) {
            if (BsUTWEAMAI((C6492R7N8DF4OVS) arrayList.get(size), oooOO0o) && oooOO0o != null) {
                arrayList.remove(size);
            }
        }
        if (oooOO0o == null) {
            arrayList.clear();
        }
    }

    public final boolean SJowARcXwM() {
        return !this.Wja3o2vx62.isEmpty() || !this.DxDJysLV5r.isEmpty() || !this.eyd3OXAZgV.isEmpty();
    }

    public abstract void Wja3o2vx62(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);

    public final boolean cWbN6pumKk() {
        return !this.Wja3o2vx62.isEmpty();
    }

    public abstract void eyd3OXAZgV(C6492R7N8DF4OVS r7n8df4ovs, C0372OooOO0o oooOO0o);
}
