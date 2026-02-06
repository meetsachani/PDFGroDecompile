package oOOO0O0O.o0oo0;

import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import androidx.recyclerview.widget.OooO0OO;
import androidx.recyclerview.widget.RecyclerView;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.o00OoO.C2446o00000Oo;
import oOOO0O0O.o0oOoOo.C6386DxDJysLV5r;
import oOOO0O0O.o0oo0O0o.C6511SJowARcXwM;

/* renamed from: oOOO0O0O.o0oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public abstract class C6442BsUTWEAMAI extends OooO0OO implements C6445R7N8DF4OVS, C6447eyd3OXAZgV {
    public static final List HISPj7KHQ7 = Collections.emptyList();
    private static final boolean LOCAL_LOGD = false;
    private static final String TAG = "ARVSimpleWAdapter";
    private C6443DxDJysLV5r mBridgeObserver;
    private OooO0OO mWrappedAdapter;

    public C6442BsUTWEAMAI(C6386DxDJysLV5r dxDJysLV5r) {
        this.mWrappedAdapter = dxDJysLV5r;
        C6443DxDJysLV5r dxDJysLV5r2 = new C6443DxDJysLV5r((C6511SJowARcXwM) this, dxDJysLV5r);
        this.mBridgeObserver = dxDJysLV5r2;
        this.mWrappedAdapter.registerAdapterDataObserver(dxDJysLV5r2);
        super.setHasStableIds(this.mWrappedAdapter.hasStableIds());
    }

    public void BsUTWEAMAI(C0372OooOO0o oooOO0o, int i) {
        if (HISPj7KHQ7()) {
            OooO0OO oooO0OO = this.mWrappedAdapter;
            if (oooO0OO instanceof C6445R7N8DF4OVS) {
                ((C6511SJowARcXwM) ((C6445R7N8DF4OVS) oooO0OO)).BsUTWEAMAI(oooOO0o, i);
            } else {
                oooO0OO.onViewRecycled(oooOO0o);
            }
        }
    }

    public final void DxDJysLV5r(C0372OooOO0o oooOO0o, int i) {
        if (HISPj7KHQ7()) {
            OooO0OO oooO0OO = this.mWrappedAdapter;
            if (oooO0OO instanceof C6445R7N8DF4OVS) {
                ((C6442BsUTWEAMAI) ((C6445R7N8DF4OVS) oooO0OO)).DxDJysLV5r(oooOO0o, i);
            } else {
                oooO0OO.onViewDetachedFromWindow(oooOO0o);
            }
        }
    }

    public final boolean HISPj7KHQ7() {
        return this.mWrappedAdapter != null;
    }

    public final void R7N8DF4OVS(C2446o00000Oo o00000oo, int i) {
        o00000oo.o0000OO = this.mWrappedAdapter;
        o00000oo.o0000OO0 = i;
    }

    public final boolean Wja3o2vx62(C0372OooOO0o oooOO0o, int i) {
        boolean z;
        if (HISPj7KHQ7()) {
            OooO0OO oooO0OO = this.mWrappedAdapter;
            z = oooO0OO instanceof C6445R7N8DF4OVS ? ((C6442BsUTWEAMAI) ((C6445R7N8DF4OVS) oooO0OO)).Wja3o2vx62(oooOO0o, i) : oooO0OO.onFailedToRecycleView(oooOO0o);
        } else {
            z = false;
        }
        if (z) {
            return true;
        }
        return super.onFailedToRecycleView(oooOO0o);
    }

    public final int cWbN6pumKk(C6446Wja3o2vx62 wja3o2vx62, int i) {
        if (wja3o2vx62.HISPj7KHQ7 == this.mWrappedAdapter) {
            return i;
        }
        return -1;
    }

    public final void eyd3OXAZgV(C0372OooOO0o oooOO0o, int i) {
        if (HISPj7KHQ7()) {
            OooO0OO oooO0OO = this.mWrappedAdapter;
            if (oooO0OO instanceof C6445R7N8DF4OVS) {
                ((C6442BsUTWEAMAI) ((C6445R7N8DF4OVS) oooO0OO)).eyd3OXAZgV(oooOO0o, i);
            } else {
                oooO0OO.onViewAttachedToWindow(oooOO0o);
            }
        }
    }

    public final int getItemCount() {
        if (HISPj7KHQ7()) {
            return this.mWrappedAdapter.getItemCount();
        }
        return 0;
    }

    public long getItemId(int i) {
        return this.mWrappedAdapter.getItemId(i);
    }

    public int getItemViewType(int i) {
        return this.mWrappedAdapter.getItemViewType(i);
    }

    public final void onAttachedToRecyclerView(RecyclerView recyclerView) {
        if (HISPj7KHQ7()) {
            this.mWrappedAdapter.onAttachedToRecyclerView(recyclerView);
        }
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i) {
        onBindViewHolder(oooOO0o, i, HISPj7KHQ7);
    }

    public C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        return this.mWrappedAdapter.onCreateViewHolder(viewGroup, i);
    }

    public final void onDetachedFromRecyclerView(RecyclerView recyclerView) {
        if (HISPj7KHQ7()) {
            this.mWrappedAdapter.onDetachedFromRecyclerView(recyclerView);
        }
    }

    public final boolean onFailedToRecycleView(C0372OooOO0o oooOO0o) {
        return Wja3o2vx62(oooOO0o, oooOO0o.getItemViewType());
    }

    public final void onViewAttachedToWindow(C0372OooOO0o oooOO0o) {
        eyd3OXAZgV(oooOO0o, oooOO0o.getItemViewType());
    }

    public final void onViewDetachedFromWindow(C0372OooOO0o oooOO0o) {
        DxDJysLV5r(oooOO0o, oooOO0o.getItemViewType());
    }

    public final void onViewRecycled(C0372OooOO0o oooOO0o) {
        BsUTWEAMAI(oooOO0o, oooOO0o.getItemViewType());
    }

    public final void setHasStableIds(boolean z) {
        super.setHasStableIds(z);
        if (HISPj7KHQ7()) {
            this.mWrappedAdapter.setHasStableIds(z);
        }
    }

    public void onBindViewHolder(C0372OooOO0o oooOO0o, int i, List list) {
        if (HISPj7KHQ7()) {
            this.mWrappedAdapter.onBindViewHolder(oooOO0o, i, list);
        }
    }
}
