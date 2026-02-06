package androidx.recyclerview.widget;

import android.view.View;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00OoO.C2430Ooooo00;
import oOOO0O0O.o00OoO.o000oOoO;

/* renamed from: androidx.recyclerview.widget.OooO0Oo  reason: case insensitive filesystem */
public abstract class C0368OooO0Oo {
    private long mAddDuration = 120;
    private long mChangeDuration = 250;
    private ArrayList<Object> mFinishedListeners = new ArrayList<>();
    private C2430Ooooo00 mListener = null;
    private long mMoveDuration = 250;
    private long mRemoveDuration = 120;

    public static void HISPj7KHQ7(C0372OooOO0o oooOO0o) {
        int i = oooOO0o.mFlags;
        if (!oooOO0o.isInvalid() && (i & 4) == 0) {
            oooOO0o.getOldPosition();
            oooOO0o.getAbsoluteAdapterPosition();
        }
    }

    public final void BsUTWEAMAI() {
        if (this.mFinishedListeners.size() <= 0) {
            this.mFinishedListeners.clear();
        } else {
            C2371HISPj7KHQ7.OooOo00(this.mFinishedListeners.get(0));
            throw null;
        }
    }

    public final void DxDJysLV5r(C0372OooOO0o oooOO0o) {
        C2430Ooooo00 ooooo00 = this.mListener;
        if (ooooo00 != null) {
            o000oOoO o000oooo = (o000oOoO) ooooo00;
            o000oooo.getClass();
            oooOO0o.setIsRecyclable(true);
            if (oooOO0o.mShadowedHolder != null && oooOO0o.mShadowingHolder == null) {
                oooOO0o.mShadowedHolder = null;
            }
            oooOO0o.mShadowingHolder = null;
            if (!oooOO0o.shouldBeKeptAsChild()) {
                View view = oooOO0o.itemView;
                RecyclerView recyclerView = o000oooo.HISPj7KHQ7;
                if (!recyclerView.removeAnimatingView(view) && oooOO0o.isTmpDetached()) {
                    recyclerView.removeDetachedView(oooOO0o.itemView, false);
                }
            }
        }
    }

    public final long OooO00o() {
        return this.mChangeDuration;
    }

    public final long OooO0O0() {
        return this.mMoveDuration;
    }

    public final long OooO0OO() {
        return this.mRemoveDuration;
    }

    public abstract boolean OooO0Oo();

    public final void OooO0o(C2430Ooooo00 ooooo00) {
        this.mListener = ooooo00;
    }

    public abstract void OooO0o0();

    public final long OyIbF7L6XB() {
        return this.mAddDuration;
    }

    public void R7N8DF4OVS(C0372OooOO0o oooOO0o) {
        DxDJysLV5r(oooOO0o);
    }

    public abstract void SJowARcXwM();

    public abstract boolean Wja3o2vx62(C0372OooOO0o oooOO0o, List list);

    public abstract void cWbN6pumKk(C0372OooOO0o oooOO0o);

    public void eyd3OXAZgV(C0372OooOO0o oooOO0o) {
        DxDJysLV5r(oooOO0o);
    }
}
