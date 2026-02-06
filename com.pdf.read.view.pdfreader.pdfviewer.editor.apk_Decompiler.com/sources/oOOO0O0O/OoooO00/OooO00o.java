package oOOO0O0O.OoooO00;

import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import java.util.ArrayList;

public final class OooO00o extends BaseAdapter {
    private int mExpandedIndex = -1;
    private boolean mForceShowIcon;
    private final LayoutInflater mInflater;
    private final int mItemLayoutRes;
    private final boolean mOverflowOnly;
    public final C0744OooO0Oo o0000OO0;

    public OooO00o(C0744OooO0Oo oooO0Oo, LayoutInflater layoutInflater, boolean z, int i) {
        this.mOverflowOnly = z;
        this.mInflater = layoutInflater;
        this.o0000OO0 = oooO0Oo;
        this.mItemLayoutRes = i;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        C0744OooO0Oo oooO0Oo = this.o0000OO0;
        OooO0o OooO0o = oooO0Oo.OooO0o();
        if (OooO0o != null) {
            ArrayList OooO0oO = oooO0Oo.OooO0oO();
            int size = OooO0oO.size();
            for (int i = 0; i < size; i++) {
                if (((OooO0o) OooO0oO.get(i)) == OooO0o) {
                    this.mExpandedIndex = i;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    /* renamed from: Wja3o2vx62 */
    public final OooO0o getItem(int i) {
        boolean z = this.mOverflowOnly;
        C0744OooO0Oo oooO0Oo = this.o0000OO0;
        ArrayList OooO0oO = z ? oooO0Oo.OooO0oO() : oooO0Oo.OooOO0();
        int i2 = this.mExpandedIndex;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (OooO0o) OooO0oO.get(i);
    }

    public final void eyd3OXAZgV(boolean z) {
        this.mForceShowIcon = z;
    }

    public final int getCount() {
        boolean z = this.mOverflowOnly;
        C0744OooO0Oo oooO0Oo = this.o0000OO0;
        ArrayList OooO0oO = z ? oooO0Oo.OooO0oO() : oooO0Oo.OooOO0();
        return this.mExpandedIndex < 0 ? OooO0oO.size() : OooO0oO.size() - 1;
    }

    public final long getItemId(int i) {
        return (long) i;
    }

    public final View getView(int i, View view, ViewGroup viewGroup) {
        boolean z = false;
        if (view == null) {
            view = this.mInflater.inflate(this.mItemLayoutRes, viewGroup, false);
        }
        int groupId = getItem(i).getGroupId();
        int i2 = i - 1;
        int groupId2 = i2 >= 0 ? getItem(i2).getGroupId() : groupId;
        ListMenuItemView listMenuItemView = (ListMenuItemView) view;
        if (this.o0000OO0.OooOO0o() && groupId != groupId2) {
            z = true;
        }
        listMenuItemView.setGroupDividerEnabled(z);
        C0751OooOOo0 oooOOo0 = (C0751OooOOo0) view;
        if (this.mForceShowIcon) {
            listMenuItemView.setForceShowIcon(true);
        }
        oooOOo0.eyd3OXAZgV(getItem(i));
        return view;
    }

    public final void notifyDataSetChanged() {
        HISPj7KHQ7();
        super.notifyDataSetChanged();
    }
}
