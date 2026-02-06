package oOOO0O0O.o0oo0O0o;

import android.util.Log;
import android.view.ViewGroup;
import androidx.recyclerview.widget.C0372OooOO0o;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0oOoOo.C6386DxDJysLV5r;
import oOOO0O0O.o0oo0.C6442BsUTWEAMAI;
import oOOO0O0O.o0oo0O.C6477HISPj7KHQ7;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

/* renamed from: oOOO0O0O.o0oo0O0o.SJowARcXwM  reason: case insensitive filesystem */
public final class C6511SJowARcXwM extends C6442BsUTWEAMAI {
    private static final boolean DEBUG_BYPASS_MOVE_OPERATION_MODE = false;
    private static final boolean LOCAL_LOGD = false;
    private static final boolean LOCAL_LOGI = true;
    private static final boolean LOCAL_LOGV = false;
    private static final int STATE_FLAG_INITIAL_VALUE = -1;
    private static final String TAG = "ARVDraggableWrapper";
    private boolean mCallingDragStarted;
    private OooOO0O mDragDropManager;
    private C6497BsUTWEAMAI mDraggableItemAdapter;
    private C6502OooO0OO mDraggableRange;
    private int mDraggingItemCurrentPosition = -1;
    private C6501OooO0O0 mDraggingItemInfo;
    private int mDraggingItemInitialPosition = -1;
    private C0372OooOO0o mDraggingItemViewHolder;
    private int mItemMoveMode;

    public C6511SJowARcXwM(OooOO0O oooOO0O, C6386DxDJysLV5r dxDJysLV5r) {
        super(dxDJysLV5r);
        if (oooOO0O != null) {
            this.mDragDropManager = oooOO0O;
            return;
        }
        throw new IllegalArgumentException("manager cannot be null");
    }

    public static int OooO00o(int i, int i2, int i3, int i4) {
        if (i2 < 0 || i3 < 0) {
            return i;
        }
        if (i4 == 0) {
            return i2 != i3 ? (i >= i2 || i >= i3) ? (i <= i2 || i <= i3) ? i3 < i2 ? i == i3 ? i2 : i - 1 : i == i3 ? i2 : i + 1 : i : i : i;
        }
        if (i4 == 1) {
            return i == i3 ? i2 : i == i2 ? i3 : i;
        }
        throw new IllegalStateException("unexpected state");
    }

    public static void OooO0oO(C0372OooOO0o oooOO0o, int i) {
        if (oooOO0o instanceof C6513cWbN6pumKk) {
            C6477HISPj7KHQ7 hISPj7KHQ7 = (C6477HISPj7KHQ7) ((C6513cWbN6pumKk) oooOO0o);
            int HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7();
            if (HISPj7KHQ7 == -1 || ((HISPj7KHQ7 ^ i) & Integer.MAX_VALUE) != 0) {
                i |= Integer.MIN_VALUE;
            }
            hISPj7KHQ7.Wja3o2vx62(i);
        }
    }

    public final void BsUTWEAMAI(C0372OooOO0o oooOO0o, int i) {
        if (this.mDraggingItemInfo != null) {
            this.mDragDropManager.OooOO0o(oooOO0o);
            this.mDraggingItemViewHolder = this.mDragDropManager.HISPj7KHQ7;
        }
        super.BsUTWEAMAI(oooOO0o, i);
    }

    public final void OooO(C6501OooO0O0 oooO0O0, C0372OooOO0o oooOO0o, C6502OooO0OO oooO0OO, int i, int i2) {
        if (oooOO0o.getItemId() != -1) {
            C6497BsUTWEAMAI bsUTWEAMAI = (C6497BsUTWEAMAI) Wja3o2vx62.OooOo00(i, this);
            this.mDraggableItemAdapter = bsUTWEAMAI;
            if (bsUTWEAMAI != null) {
                this.mDraggingItemCurrentPosition = i;
                this.mDraggingItemInitialPosition = i;
                this.mDraggingItemInfo = oooO0O0;
                this.mDraggingItemViewHolder = oooOO0o;
                this.mDraggableRange = oooO0OO;
                this.mItemMoveMode = i2;
                return;
            }
            throw new IllegalStateException("DraggableItemAdapter not found!");
        }
        throw new IllegalStateException("dragging target must provides valid ID");
    }

    public final int OooO0O0() {
        return this.mDraggingItemCurrentPosition;
    }

    public final int OooO0OO() {
        return this.mDraggingItemInitialPosition;
    }

    public final void OooO0Oo(int i, int i2, int i3) {
        int OooO00o = OooO00o(i, this.mDraggingItemInitialPosition, this.mDraggingItemCurrentPosition, this.mItemMoveMode);
        if (OooO00o == this.mDraggingItemInitialPosition) {
            this.mDraggingItemCurrentPosition = i2;
            if (this.mItemMoveMode == 0 && (i3 == 1 || i3 == 0)) {
                notifyItemMoved(i, i2);
            } else {
                notifyDataSetChanged();
            }
        } else {
            StringBuilder sb = new StringBuilder("onMoveItem() - may be a bug or has duplicate IDs  --- mDraggingItemInitialPosition = ");
            sb.append(this.mDraggingItemInitialPosition);
            sb.append(", mDraggingItemCurrentPosition = ");
            OooOOO0.OooOOOo(sb, this.mDraggingItemCurrentPosition, ", origFromPosition = ", OooO00o, ", fromPosition = ");
            sb.append(i);
            sb.append(", toPosition = ");
            sb.append(i2);
            throw new IllegalStateException(sb.toString());
        }
    }

    public final void OooO0o() {
        this.mCallingDragStarted = true;
        ((C6386DxDJysLV5r) this.mDraggableItemAdapter).notifyDataSetChanged();
        this.mCallingDragStarted = false;
    }

    public final void OooO0o0(int i, int i2, boolean z) {
        C6497BsUTWEAMAI bsUTWEAMAI = this.mDraggableItemAdapter;
        this.mDraggingItemInitialPosition = -1;
        this.mDraggingItemCurrentPosition = -1;
        this.mDraggableRange = null;
        this.mDraggingItemInfo = null;
        this.mDraggingItemViewHolder = null;
        this.mDraggableItemAdapter = null;
        if (z && i2 != i) {
            ((C6386DxDJysLV5r) bsUTWEAMAI).Wja3o2vx62(i, i2);
        }
        ((C6386DxDJysLV5r) bsUTWEAMAI).notifyDataSetChanged();
    }

    public final boolean OooO0oo() {
        return this.mDraggingItemInfo != null && !this.mCallingDragStarted;
    }

    public final void OyIbF7L6XB() {
        OooOO0O oooOO0O = this.mDragDropManager;
        if (oooOO0O != null) {
            oooOO0O.eyd3OXAZgV(false);
        }
    }

    public final void SJowARcXwM() {
        this.mDraggableItemAdapter.getClass();
    }

    public final long getItemId(int i) {
        return this.mDraggingItemInfo != null ? super.getItemId(OooO00o(i, this.mDraggingItemInitialPosition, this.mDraggingItemCurrentPosition, this.mItemMoveMode)) : super.getItemId(i);
    }

    public final int getItemViewType(int i) {
        return this.mDraggingItemInfo != null ? super.getItemViewType(OooO00o(i, this.mDraggingItemInitialPosition, this.mDraggingItemCurrentPosition, this.mItemMoveMode)) : super.getItemViewType(i);
    }

    public final void onBindViewHolder(C0372OooOO0o oooOO0o, int i, List list) {
        C6501OooO0O0 oooO0O0 = this.mDraggingItemInfo;
        if (oooO0O0 != null) {
            long j = oooO0O0.eyd3OXAZgV;
            long itemId = oooOO0o.getItemId();
            int OooO00o = OooO00o(i, this.mDraggingItemInitialPosition, this.mDraggingItemCurrentPosition, this.mItemMoveMode);
            int i2 = (itemId > j ? 1 : (itemId == j ? 0 : -1));
            if (i2 == 0 && oooOO0o != this.mDraggingItemViewHolder) {
                Log.i(TAG, "a new view holder object for the currently dragging item is assigned");
                this.mDraggingItemViewHolder = oooOO0o;
                this.mDragDropManager.OooOOO0(oooOO0o);
            }
            int i3 = i2 == 0 ? 3 : 1;
            if (this.mDraggableRange.HISPj7KHQ7(i)) {
                i3 |= 4;
            }
            OooO0oO(oooOO0o, i3);
            super.onBindViewHolder(oooOO0o, OooO00o, list);
            return;
        }
        OooO0oO(oooOO0o, 0);
        super.onBindViewHolder(oooOO0o, i, list);
    }

    public final C0372OooOO0o onCreateViewHolder(ViewGroup viewGroup, int i) {
        C0372OooOO0o onCreateViewHolder = super.onCreateViewHolder(viewGroup, i);
        if (onCreateViewHolder instanceof C6513cWbN6pumKk) {
            ((C6477HISPj7KHQ7) ((C6513cWbN6pumKk) onCreateViewHolder)).Wja3o2vx62(-1);
        }
        return onCreateViewHolder;
    }
}
