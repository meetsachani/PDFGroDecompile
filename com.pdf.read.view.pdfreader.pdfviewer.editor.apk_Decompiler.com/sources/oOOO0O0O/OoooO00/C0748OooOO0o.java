package oOOO0O0O.OoooO00;

import android.content.Context;
import android.graphics.Rect;
import android.view.MenuItem;
import android.view.View;
import android.widget.AdapterView;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;

/* renamed from: oOOO0O0O.OoooO00.OooOO0o  reason: case insensitive filesystem */
public abstract class C0748OooOO0o implements OooOo00, C0749OooOOOo, AdapterView.OnItemClickListener {
    private Rect mEpicenterBounds;

    public static int OooO0o(ListAdapter listAdapter, Context context, int i) {
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        int makeMeasureSpec2 = View.MeasureSpec.makeMeasureSpec(0, 0);
        int count = listAdapter.getCount();
        int i2 = 0;
        int i3 = 0;
        FrameLayout frameLayout = null;
        View view = null;
        for (int i4 = 0; i4 < count; i4++) {
            int itemViewType = listAdapter.getItemViewType(i4);
            if (itemViewType != i3) {
                view = null;
                i3 = itemViewType;
            }
            if (frameLayout == null) {
                frameLayout = new FrameLayout(context);
            }
            view = listAdapter.getView(i4, view, frameLayout);
            view.measure(makeMeasureSpec, makeMeasureSpec2);
            int measuredWidth = view.getMeasuredWidth();
            if (measuredWidth >= i) {
                return i;
            }
            if (measuredWidth > i2) {
                i2 = measuredWidth;
            }
        }
        return i2;
    }

    public abstract void OooO(boolean z);

    public final boolean OooO00o(OooO0o oooO0o) {
        return false;
    }

    public final void OooO0OO(Context context, C0744OooO0Oo oooO0Oo) {
    }

    public abstract void OooO0Oo(C0744OooO0Oo oooO0Oo);

    public final Rect OooO0o0() {
        return this.mEpicenterBounds;
    }

    public abstract void OooO0oO(View view);

    public final void OooO0oo(Rect rect) {
        this.mEpicenterBounds = rect;
    }

    public abstract void OooOO0(int i);

    public abstract void OooOO0O(int i);

    public abstract void OooOO0o(PopupWindow.OnDismissListener onDismissListener);

    public abstract void OooOOO(int i);

    public abstract void OooOOO0(boolean z);

    public final boolean cWbN6pumKk(OooO0o oooO0o) {
        return false;
    }

    public final int getId() {
        return 0;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        ListAdapter listAdapter = (ListAdapter) adapterView.getAdapter();
        (listAdapter instanceof HeaderViewListAdapter ? (OooO00o) ((HeaderViewListAdapter) listAdapter).getWrappedAdapter() : (OooO00o) listAdapter).o0000OO0.OooOOo((MenuItem) listAdapter.getItem(i), this, (this instanceof cWbN6pumKk) ^ true ? 0 : 4);
    }
}
