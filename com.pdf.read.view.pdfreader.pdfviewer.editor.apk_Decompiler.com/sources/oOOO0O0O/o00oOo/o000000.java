package oOOO0O0O.o00OoO;

import android.view.View;
import androidx.recyclerview.widget.StaggeredGridLayoutManager;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class o000000 {
    public final int BsUTWEAMAI;
    public int DxDJysLV5r = 0;
    public final ArrayList HISPj7KHQ7 = new ArrayList();
    public final /* synthetic */ StaggeredGridLayoutManager R7N8DF4OVS;
    public int Wja3o2vx62 = Integer.MIN_VALUE;
    public int eyd3OXAZgV = Integer.MIN_VALUE;

    public o000000(StaggeredGridLayoutManager staggeredGridLayoutManager, int i) {
        this.R7N8DF4OVS = staggeredGridLayoutManager;
        this.BsUTWEAMAI = i;
    }

    public final int BsUTWEAMAI(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.R7N8DF4OVS;
        int OooO0O0 = staggeredGridLayoutManager.Wja3o2vx62.OooO0O0();
        int cWbN6pumKk = staggeredGridLayoutManager.Wja3o2vx62.cWbN6pumKk();
        int i3 = i2 > i ? 1 : -1;
        while (i != i2) {
            View view = (View) this.HISPj7KHQ7.get(i);
            int BsUTWEAMAI2 = staggeredGridLayoutManager.Wja3o2vx62.BsUTWEAMAI(view);
            int Wja3o2vx622 = staggeredGridLayoutManager.Wja3o2vx62.Wja3o2vx62(view);
            boolean z = false;
            boolean z2 = BsUTWEAMAI2 <= cWbN6pumKk;
            if (Wja3o2vx622 >= OooO0O0) {
                z = true;
            }
            if (z2 && z && (BsUTWEAMAI2 < OooO0O0 || Wja3o2vx622 > cWbN6pumKk)) {
                return staggeredGridLayoutManager.getPosition(view);
            }
            i += i3;
        }
        return -1;
    }

    public final int DxDJysLV5r() {
        boolean z = this.R7N8DF4OVS.DxDJysLV5r;
        ArrayList arrayList = this.HISPj7KHQ7;
        return z ? BsUTWEAMAI(0, arrayList.size()) : BsUTWEAMAI(arrayList.size() - 1, -1);
    }

    public final void HISPj7KHQ7() {
        View view = (View) C2371HISPj7KHQ7.BsUTWEAMAI(1, this.HISPj7KHQ7);
        this.eyd3OXAZgV = this.R7N8DF4OVS.Wja3o2vx62.Wja3o2vx62(view);
        ((o000OOo) view.getLayoutParams()).getClass();
    }

    public final int R7N8DF4OVS(int i) {
        int i2 = this.eyd3OXAZgV;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.HISPj7KHQ7.size() == 0) {
            return i;
        }
        HISPj7KHQ7();
        return this.eyd3OXAZgV;
    }

    public final int SJowARcXwM(int i) {
        int i2 = this.Wja3o2vx62;
        if (i2 != Integer.MIN_VALUE) {
            return i2;
        }
        if (this.HISPj7KHQ7.size() == 0) {
            return i;
        }
        View view = (View) this.HISPj7KHQ7.get(0);
        this.Wja3o2vx62 = this.R7N8DF4OVS.Wja3o2vx62.BsUTWEAMAI(view);
        ((o000OOo) view.getLayoutParams()).getClass();
        return this.Wja3o2vx62;
    }

    public final void Wja3o2vx62() {
        this.HISPj7KHQ7.clear();
        this.Wja3o2vx62 = Integer.MIN_VALUE;
        this.eyd3OXAZgV = Integer.MIN_VALUE;
        this.DxDJysLV5r = 0;
    }

    public final View cWbN6pumKk(int i, int i2) {
        StaggeredGridLayoutManager staggeredGridLayoutManager = this.R7N8DF4OVS;
        ArrayList arrayList = this.HISPj7KHQ7;
        View view = null;
        if (i2 != -1) {
            int size = arrayList.size() - 1;
            while (size >= 0) {
                View view2 = (View) arrayList.get(size);
                if ((staggeredGridLayoutManager.DxDJysLV5r && staggeredGridLayoutManager.getPosition(view2) >= i) || ((!staggeredGridLayoutManager.DxDJysLV5r && staggeredGridLayoutManager.getPosition(view2) <= i) || !view2.hasFocusable())) {
                    break;
                }
                size--;
                view = view2;
            }
        } else {
            int size2 = arrayList.size();
            int i3 = 0;
            while (i3 < size2) {
                View view3 = (View) arrayList.get(i3);
                if ((staggeredGridLayoutManager.DxDJysLV5r && staggeredGridLayoutManager.getPosition(view3) <= i) || ((!staggeredGridLayoutManager.DxDJysLV5r && staggeredGridLayoutManager.getPosition(view3) >= i) || !view3.hasFocusable())) {
                    break;
                }
                i3++;
                view = view3;
            }
        }
        return view;
    }

    public final int eyd3OXAZgV() {
        boolean z = this.R7N8DF4OVS.DxDJysLV5r;
        ArrayList arrayList = this.HISPj7KHQ7;
        return z ? BsUTWEAMAI(arrayList.size() - 1, -1) : BsUTWEAMAI(0, arrayList.size());
    }
}
