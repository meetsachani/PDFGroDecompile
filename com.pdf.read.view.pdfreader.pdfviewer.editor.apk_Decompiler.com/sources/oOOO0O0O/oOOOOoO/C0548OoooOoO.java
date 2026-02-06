package oOOO0O0O.OooOooo;

import android.database.Observable;
import android.os.Trace;
import android.view.ViewGroup;
import java.util.List;

/* renamed from: oOOO0O0O.OooOooo.OoooOoO  reason: case insensitive filesystem */
public abstract class C0548OoooOoO {
    private boolean mHasStableIds = false;
    private final C0549OoooOoo mObservable = new Observable();

    public final void bindViewHolder(C0570ooOO oooo, int i) {
        oooo.mPosition = i;
        if (hasStableIds()) {
            oooo.mItemId = getItemId(i);
        }
        oooo.setFlags(1, 519);
        Trace.beginSection("RV OnBindView");
        onBindViewHolder(oooo, i, oooo.getUnmodifiedPayloads());
        oooo.clearPayload();
        ViewGroup.LayoutParams layoutParams = oooo.itemView.getLayoutParams();
        if (layoutParams instanceof C0556Oooooo0) {
            ((C0556Oooooo0) layoutParams).getClass();
        }
        Trace.endSection();
    }

    public final C0570ooOO createViewHolder(ViewGroup viewGroup, int i) {
        try {
            Trace.beginSection("RV CreateView");
            C0570ooOO onCreateViewHolder = onCreateViewHolder(viewGroup, i);
            if (onCreateViewHolder.itemView.getParent() == null) {
                onCreateViewHolder.mItemViewType = i;
                return onCreateViewHolder;
            }
            throw new IllegalStateException("ViewHolder views must not be attached when created. Ensure that you are not passing 'true' to the attachToRoot parameter of LayoutInflater.inflate(..., boolean attachToRoot)");
        } finally {
            Trace.endSection();
        }
    }

    public long getItemId(int i) {
        return -1;
    }

    public int getItemViewType(int i) {
        return 0;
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
        this.mObservable.DxDJysLV5r();
    }

    public final void notifyItemInserted(int i) {
        this.mObservable.BsUTWEAMAI();
    }

    public final void notifyItemMoved(int i, int i2) {
        this.mObservable.eyd3OXAZgV();
    }

    public final void notifyItemRangeChanged(int i, int i2) {
        this.mObservable.DxDJysLV5r();
    }

    public final void notifyItemRangeInserted(int i, int i2) {
        this.mObservable.BsUTWEAMAI();
    }

    public final void notifyItemRangeRemoved(int i, int i2) {
        this.mObservable.R7N8DF4OVS();
    }

    public final void notifyItemRemoved(int i) {
        this.mObservable.R7N8DF4OVS();
    }

    public void onAttachedToRecyclerView(o00O0O o00o0o) {
    }

    public abstract void onBindViewHolder(C0570ooOO oooo, int i);

    public void onBindViewHolder(C0570ooOO oooo, int i, List<Object> list) {
        onBindViewHolder(oooo, i);
    }

    public abstract C0570ooOO onCreateViewHolder(ViewGroup viewGroup, int i);

    public void onDetachedFromRecyclerView(o00O0O o00o0o) {
    }

    public boolean onFailedToRecycleView(C0570ooOO oooo) {
        return false;
    }

    public void onViewAttachedToWindow(C0570ooOO oooo) {
    }

    public void onViewDetachedFromWindow(C0570ooOO oooo) {
    }

    public void onViewRecycled(C0570ooOO oooo) {
    }

    public void registerAdapterDataObserver(C0550Ooooo00 ooooo00) {
        this.mObservable.registerObserver(ooooo00);
    }

    public void setHasStableIds(boolean z) {
        if (!hasObservers()) {
            this.mHasStableIds = z;
            return;
        }
        throw new IllegalStateException("Cannot change whether this adapter has stable IDs while the adapter has registered observers.");
    }

    public void unregisterAdapterDataObserver(C0550Ooooo00 ooooo00) {
        this.mObservable.unregisterObserver(ooooo00);
    }

    public final void notifyItemChanged(int i, Object obj) {
        this.mObservable.DxDJysLV5r();
    }

    public final void notifyItemRangeChanged(int i, int i2, Object obj) {
        this.mObservable.DxDJysLV5r();
    }
}
