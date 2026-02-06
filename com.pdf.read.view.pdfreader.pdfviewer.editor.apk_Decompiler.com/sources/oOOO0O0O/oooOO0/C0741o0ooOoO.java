package oOOO0O0O.OoooO0;

import android.content.Context;
import android.graphics.drawable.Drawable;
import android.view.KeyEvent;
import android.view.MenuItem;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import androidx.appcompat.view.menu.ListMenuItemView;
import oOOO0O0O.OoooO00.OooO00o;

/* renamed from: oOOO0O0O.OoooO0.o0ooOoO  reason: case insensitive filesystem */
public final class C0741o0ooOoO extends C0718Oooooo {
    private o00oO0O mHoverListener;
    private MenuItem mHoveredMenuItem;
    public final int o0000OO;
    public final int o0000OOO;

    public C0741o0ooOoO(Context context, boolean z) {
        super(context, z);
        if (1 == context.getResources().getConfiguration().getLayoutDirection()) {
            this.o0000OO = 21;
            this.o0000OOO = 22;
            return;
        }
        this.o0000OO = 22;
        this.o0000OOO = 21;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0035, code lost:
        r2 = (r2 = pointToPosition((int) r5.getX(), (int) r5.getY())) - r1;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean onHoverEvent(android.view.MotionEvent r5) {
        /*
            r4 = this;
            oOOO0O0O.OoooO0.o00oO0O r0 = r4.mHoverListener
            if (r0 == 0) goto L_0x005a
            android.widget.ListAdapter r0 = r4.getAdapter()
            boolean r1 = r0 instanceof android.widget.HeaderViewListAdapter
            if (r1 == 0) goto L_0x0019
            android.widget.HeaderViewListAdapter r0 = (android.widget.HeaderViewListAdapter) r0
            int r1 = r0.getHeadersCount()
            android.widget.ListAdapter r0 = r0.getWrappedAdapter()
            oOOO0O0O.OoooO00.OooO00o r0 = (oOOO0O0O.OoooO00.OooO00o) r0
            goto L_0x001c
        L_0x0019:
            oOOO0O0O.OoooO00.OooO00o r0 = (oOOO0O0O.OoooO00.OooO00o) r0
            r1 = 0
        L_0x001c:
            int r2 = r5.getAction()
            r3 = 10
            if (r2 == r3) goto L_0x0043
            float r2 = r5.getX()
            int r2 = (int) r2
            float r3 = r5.getY()
            int r3 = (int) r3
            int r2 = r4.pointToPosition(r2, r3)
            r3 = -1
            if (r2 == r3) goto L_0x0043
            int r2 = r2 - r1
            if (r2 < 0) goto L_0x0043
            int r1 = r0.getCount()
            if (r2 >= r1) goto L_0x0043
            oOOO0O0O.OoooO00.OooO0o r1 = r0.getItem(r2)
            goto L_0x0044
        L_0x0043:
            r1 = 0
        L_0x0044:
            android.view.MenuItem r2 = r4.mHoveredMenuItem
            if (r2 == r1) goto L_0x005a
            oOOO0O0O.OoooO00.OooO0Oo r0 = r0.o0000OO0
            if (r2 == 0) goto L_0x0051
            oOOO0O0O.OoooO0.o00oO0O r3 = r4.mHoverListener
            r3.OooO0Oo(r0, r2)
        L_0x0051:
            r4.mHoveredMenuItem = r1
            if (r1 == 0) goto L_0x005a
            oOOO0O0O.OoooO0.o00oO0O r2 = r4.mHoverListener
            r2.OooO00o(r0, r1)
        L_0x005a:
            boolean r5 = super.onHoverEvent(r5)
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OoooO0.C0741o0ooOoO.onHoverEvent(android.view.MotionEvent):boolean");
    }

    public final boolean onKeyDown(int i, KeyEvent keyEvent) {
        ListMenuItemView listMenuItemView = (ListMenuItemView) getSelectedView();
        if (listMenuItemView != null && i == this.o0000OO) {
            if (listMenuItemView.isEnabled() && listMenuItemView.getItemData().hasSubMenu()) {
                performItemClick(listMenuItemView, getSelectedItemPosition(), getSelectedItemId());
            }
            return true;
        } else if (listMenuItemView == null || i != this.o0000OOO) {
            return super.onKeyDown(i, keyEvent);
        } else {
            setSelection(-1);
            ListAdapter adapter = getAdapter();
            (adapter instanceof HeaderViewListAdapter ? (OooO00o) ((HeaderViewListAdapter) adapter).getWrappedAdapter() : (OooO00o) adapter).o0000OO0.BsUTWEAMAI(false);
            return true;
        }
    }

    public void setHoverListener(o00oO0O o00oo0o) {
        this.mHoverListener = o00oo0o;
    }

    public /* bridge */ /* synthetic */ void setSelector(Drawable drawable) {
        super.setSelector(drawable);
    }
}
