package androidx.recyclerview.widget;

import android.database.Observable;
import android.os.Trace;
import android.view.View;
import android.view.ViewGroup;
import java.util.List;
import oOOO0O0O.o000OoOO.C1459OyIbF7L6XB;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o00OoO.C2425OoooOOO;
import oOOO0O0O.o00OoO.C2426OoooOOo;
import oOOO0O0O.o00OoO.C2427OoooOo0;
import oOOO0O0O.o00OoO.C2435Oooooo;

public abstract class OooO0OO {
    private boolean mHasStableIds = false;
    private final C2426OoooOOo mObservable = new Observable();
    private RecyclerView$Adapter$StateRestorationPolicy mStateRestorationPolicy = RecyclerView$Adapter$StateRestorationPolicy.ALLOW;

    public final void bindViewHolder(C0372OooOO0o oooOO0o, int i) {
        boolean z = oooOO0o.mBindingAdapter == null;
        if (z) {
            oooOO0o.mPosition = i;
            if (hasStableIds()) {
                oooOO0o.mItemId = getItemId(i);
            }
            oooOO0o.setFlags(1, 519);
            int i2 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.beginSection("RV OnBindView");
        }
        oooOO0o.mBindingAdapter = this;
        if (RecyclerView.sDebugAssertionsEnabled) {
            if (oooOO0o.itemView.getParent() == null) {
                View view = oooOO0o.itemView;
                int i3 = C1550OoooOo0.HISPj7KHQ7;
                if (view.isAttachedToWindow() != oooOO0o.isTmpDetached()) {
                    throw new IllegalStateException("Temp-detached state out of sync with reality. holder.isTmpDetached(): " + oooOO0o.isTmpDetached() + ", attached to window: " + oooOO0o.itemView.isAttachedToWindow() + ", holder: " + oooOO0o);
                }
            }
            if (oooOO0o.itemView.getParent() == null) {
                View view2 = oooOO0o.itemView;
                int i4 = C1550OoooOo0.HISPj7KHQ7;
                if (view2.isAttachedToWindow()) {
                    throw new IllegalStateException("Attempting to bind attached holder with no parent (AKA temp detached): " + oooOO0o);
                }
            }
        }
        onBindViewHolder(oooOO0o, i, oooOO0o.getUnmodifiedPayloads());
        if (z) {
            oooOO0o.clearPayload();
            ViewGroup.LayoutParams layoutParams = oooOO0o.itemView.getLayoutParams();
            if (layoutParams instanceof C2435Oooooo) {
                ((C2435Oooooo) layoutParams).eyd3OXAZgV = true;
            }
            int i5 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.endSection();
        }
    }

    public boolean canRestoreState() {
        int i = C2425OoooOOO.HISPj7KHQ7[this.mStateRestorationPolicy.ordinal()];
        if (i == 1) {
            return false;
        }
        if (i != 2) {
            return true;
        }
        return getItemCount() > 0;
    }

    public final C0372OooOO0o createViewHolder(ViewGroup viewGroup, int i) {
        try {
            int i2 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.beginSection("RV CreateView");
            C0372OooOO0o onCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (onCreateViewHolder.itemView.getParent() == null) {
                onCreateViewHolder.mItemViewType = i;
                Trace.endSection();
                return onCreateViewHolder;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } catch (Throwable th) {
            int i3 = C1459OyIbF7L6XB.HISPj7KHQ7;
            Trace.endSection();
            throw th;
        }
    }

    public int findRelativeAdapterPositionIn(OooO0OO oooO0OO, C0372OooOO0o oooOO0o, int i) {
        if (oooO0OO == this) {
            return i;
        }
        return -1;
    }

    public abstract int getItemCount();

    public long getItemId(int i) {
        return -1;
    }

    public int getItemViewType(int i) {
        return 0;
    }

    public final RecyclerView$Adapter$StateRestorationPolicy getStateRestorationPolicy() {
        return this.mStateRestorationPolicy;
    }

    public final boolean hasObservers() {
        return this.mObservable.HISPj7KHQ7();
    }

    public final boolean hasStableIds() {
        return this.mHasStableIds;
    }

    public final void notifyDataSetChanged() {
        this.mObservable.Wja3o2vx62();
    }

    public final void notifyItemChanged(int i) {
        this.mObservable.DxDJysLV5r(i, 1, (Object) null);
    }

    public final void notifyItemInserted(int i) {
        this.mObservable.BsUTWEAMAI(i, 1);
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.eyd3OXAZgV(i, i2);
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.DxDJysLV5r(i, i2, (Object) null);
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.BsUTWEAMAI(i, i2);
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.R7N8DF4OVS(i, i2);
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.R7N8DF4OVS(i, 1);
    }

    public void onAttachedToRecyclerView(RecyclerView recyclerView) {
    }

    public abstract void onBindViewHolder(C0372OooOO0o oooOO0o, int i);

    public void onBindViewHolder(C0372OooOO0o oooOO0o, int i, List<Object> list) {
        onBindViewHolder(oooOO0o, i);
    }

    public abstract C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i);

    public void onDetachedFromRecyclerView(RecyclerView recyclerView) {
    }

    public boolean onFailedToRecycleView(C0372OooOO0o oooOO0o) {
        return false;
    }

    public void onViewAttachedToWindow(C0372OooOO0o oooOO0o) {
    }

    public void onViewDetachedFromWindow(C0372OooOO0o oooOO0o) {
    }

    public void onViewRecycled(C0372OooOO0o oooOO0o) {
    }

    public void registerAdapterDataObserver(C2427OoooOo0 ooooOo0) {
        this.mObservable.registerObserver(ooooOo0);
    }

    public void setHasStableIds(boolean z) {
        if (!hasObservers()) {
            this.mHasStableIds = z;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public void setStateRestorationPolicy(RecyclerView$Adapter$StateRestorationPolicy recyclerView$Adapter$StateRestorationPolicy) {
        this.mStateRestorationPolicy = recyclerView$Adapter$StateRestorationPolicy;
        this.mObservable.cWbN6pumKk();
    }

    public void unregisterAdapterDataObserver(C2427OoooOo0 ooooOo0) {
        this.mObservable.unregisterObserver(ooooOo0);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.DxDJysLV5r(i, 1, obj);
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.DxDJysLV5r(i, i2, obj);
    }
}
