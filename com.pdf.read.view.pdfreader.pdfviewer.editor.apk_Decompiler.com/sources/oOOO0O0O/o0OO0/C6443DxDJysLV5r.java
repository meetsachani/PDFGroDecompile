package oOOO0O0O.o0oo0;

import androidx.recyclerview.widget.OooO0OO;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00OoO.C2427OoooOo0;
import oOOO0O0O.o0oOoOo.C6386DxDJysLV5r;
import oOOO0O0O.o0oo0O0o.C6511SJowARcXwM;

/* renamed from: oOOO0O0O.o0oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C6443DxDJysLV5r extends C2427OoooOo0 {
    private final WeakReference<OooO0OO> mRefSourceHolder;
    private final WeakReference<C6447eyd3OXAZgV> mRefSubscriber;
    private final Object mTag = null;

    public C6443DxDJysLV5r(C6511SJowARcXwM sJowARcXwM, C6386DxDJysLV5r dxDJysLV5r) {
        this.mRefSubscriber = new WeakReference<>(sJowARcXwM);
        this.mRefSourceHolder = new WeakReference<>(dxDJysLV5r);
    }

    public final void onChanged() {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            C6511SJowARcXwM sJowARcXwM = (C6511SJowARcXwM) ((C6442BsUTWEAMAI) eyd3oxazgv);
            if (sJowARcXwM.OooO0oo()) {
                sJowARcXwM.OyIbF7L6XB();
            } else {
                sJowARcXwM.notifyDataSetChanged();
            }
        }
    }

    public final void onItemRangeChanged(int i, int i2) {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            C6511SJowARcXwM sJowARcXwM = (C6511SJowARcXwM) ((C6442BsUTWEAMAI) eyd3oxazgv);
            if (sJowARcXwM.OooO0oo()) {
                sJowARcXwM.OyIbF7L6XB();
            } else {
                sJowARcXwM.notifyItemRangeChanged(i, i2);
            }
        }
    }

    public final void onItemRangeInserted(int i, int i2) {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            C6511SJowARcXwM sJowARcXwM = (C6511SJowARcXwM) ((C6442BsUTWEAMAI) eyd3oxazgv);
            if (sJowARcXwM.OooO0oo()) {
                sJowARcXwM.OyIbF7L6XB();
            } else {
                sJowARcXwM.notifyItemRangeInserted(i, i2);
            }
        }
    }

    public final void onItemRangeMoved(int i, int i2, int i3) {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            C6511SJowARcXwM sJowARcXwM = (C6511SJowARcXwM) ((C6442BsUTWEAMAI) eyd3oxazgv);
            if (sJowARcXwM.OooO0oo()) {
                sJowARcXwM.OyIbF7L6XB();
            } else {
                sJowARcXwM.notifyItemMoved(i, i2);
            }
        }
    }

    public final void onItemRangeRemoved(int i, int i2) {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            C6511SJowARcXwM sJowARcXwM = (C6511SJowARcXwM) ((C6442BsUTWEAMAI) eyd3oxazgv);
            if (sJowARcXwM.OooO0oo()) {
                sJowARcXwM.OyIbF7L6XB();
            } else {
                sJowARcXwM.notifyItemRangeRemoved(i, i2);
            }
        }
    }

    public final void onItemRangeChanged(int i, int i2, Object obj) {
        C6447eyd3OXAZgV eyd3oxazgv = this.mRefSubscriber.get();
        OooO0OO oooO0OO = this.mRefSourceHolder.get();
        if (eyd3oxazgv != null && oooO0OO != null) {
            ((C6442BsUTWEAMAI) eyd3oxazgv).notifyItemRangeChanged(i, i2, obj);
        }
    }
}
