package oOOO0O0O.o00OoO;

import android.view.View;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0o;
import java.util.List;

/* renamed from: oOOO0O0O.o00OoO.Oooo0o  reason: case insensitive filesystem */
public final class C2416Oooo0o {
    public int BsUTWEAMAI;
    public int DxDJysLV5r;
    public boolean HISPj7KHQ7;
    public int OooO00o;
    public List OooO0O0;
    public boolean OooO0OO;
    public int OyIbF7L6XB;
    public int R7N8DF4OVS;
    public int SJowARcXwM;
    public int Wja3o2vx62;
    public int cWbN6pumKk;
    public int eyd3OXAZgV;

    public final void HISPj7KHQ7(View view) {
        int layoutPosition;
        int size = this.OooO0O0.size();
        View view2 = null;
        int i = Integer.MAX_VALUE;
        for (int i2 = 0; i2 < size; i2++) {
            View view3 = ((C0372OooOO0o) this.OooO0O0.get(i2)).itemView;
            C2435Oooooo oooooo = (C2435Oooooo) view3.getLayoutParams();
            if (view3 != view && !oooooo.HISPj7KHQ7.isRemoved() && (layoutPosition = (oooooo.HISPj7KHQ7.getLayoutPosition() - this.DxDJysLV5r) * this.BsUTWEAMAI) >= 0 && layoutPosition < i) {
                view2 = view3;
                if (layoutPosition == 0) {
                    break;
                }
                i = layoutPosition;
            }
        }
        if (view2 == null) {
            this.DxDJysLV5r = -1;
        } else {
            this.DxDJysLV5r = ((C2435Oooooo) view2.getLayoutParams()).HISPj7KHQ7.getLayoutPosition();
        }
    }

    public final View Wja3o2vx62(OooO0o oooO0o) {
        List list = this.OooO0O0;
        if (list != null) {
            int size = list.size();
            for (int i = 0; i < size; i++) {
                View view = ((C0372OooOO0o) this.OooO0O0.get(i)).itemView;
                C2435Oooooo oooooo = (C2435Oooooo) view.getLayoutParams();
                if (!oooooo.HISPj7KHQ7.isRemoved() && this.DxDJysLV5r == oooooo.HISPj7KHQ7.getLayoutPosition()) {
                    HISPj7KHQ7(view);
                    return view;
                }
            }
            return null;
        }
        View view2 = oooO0o.OooO0o0(this.DxDJysLV5r, Long.MAX_VALUE).itemView;
        this.DxDJysLV5r += this.BsUTWEAMAI;
        return view2;
    }
}
