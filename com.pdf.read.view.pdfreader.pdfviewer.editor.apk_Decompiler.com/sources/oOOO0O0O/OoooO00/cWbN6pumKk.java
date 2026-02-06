package oOOO0O0O.OoooO00;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Parcelable;
import android.transition.Transition;
import android.util.AttributeSet;
import android.view.Gravity;
import android.view.KeyEvent;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewTreeObserver;
import android.widget.FrameLayout;
import android.widget.HeaderViewListAdapter;
import android.widget.ListAdapter;
import android.widget.PopupWindow;
import android.widget.TextView;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.OooOooo.C0522OooOo0O;
import oOOO0O0O.OoooO0.C0718Oooooo;
import oOOO0O0O.OoooO0.C0738o00oO0o;
import oOOO0O0O.OoooO0.C0740o0ooOO0;
import oOOO0O0O.OoooO0.o00oO0O;
import oOOO0O0O.OoooO0.o0OOO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class cWbN6pumKk extends C0748OooOO0o implements View.OnKeyListener, PopupWindow.OnDismissListener {
    private static final int ITEM_LAYOUT = 2131558411;
    private View mAnchorView;
    private final View.OnAttachStateChangeListener mAttachStateChangeListener = new DxDJysLV5r(this, 0);
    private final Context mContext;
    private int mDropDownGravity;
    private boolean mForceShowIcon;
    private boolean mHasXOffset;
    private boolean mHasYOffset;
    private int mLastPosition;
    private final o00oO0O mMenuItemHoverListener = new eyd3OXAZgV(this, 8);
    private final int mMenuMaxWidth;
    private PopupWindow.OnDismissListener mOnDismissListener;
    private final boolean mOverflowOnly;
    private final List<C0744OooO0Oo> mPendingMenus = new ArrayList();
    private final int mPopupStyleAttr;
    private final int mPopupStyleRes;
    private OooOOOO mPresenterCallback;
    private int mRawDropDownGravity;
    private boolean mShowTitle;
    private int mXOffset;
    private int mYOffset;
    public final ArrayList o0000OO = new ArrayList();
    public final Handler o0000OO0;
    public final C0522OooOo0O o0000OOO = new C0522OooOo0O(this, 3);
    public View o0000OOo;
    public boolean o0000Oo;
    public ViewTreeObserver o0000Oo0;

    public cWbN6pumKk(Context context, View view, int i, int i2, boolean z) {
        int i3 = 0;
        this.mRawDropDownGravity = 0;
        this.mDropDownGravity = 0;
        this.mContext = context;
        this.mAnchorView = view;
        this.mPopupStyleAttr = i;
        this.mPopupStyleRes = i2;
        this.mOverflowOnly = z;
        this.mForceShowIcon = false;
        this.mLastPosition = view.getLayoutDirection() != 1 ? 1 : i3;
        Resources resources = context.getResources();
        this.mMenuMaxWidth = Math.max(resources.getDisplayMetrics().widthPixels / 2, resources.getDimensionPixelSize(R.dimen.abc_config_prefDialogWidth));
        this.o0000OO0 = new Handler();
    }

    public final C0718Oooooo BsUTWEAMAI() {
        ArrayList arrayList = this.o0000OO;
        if (arrayList.isEmpty()) {
            return null;
        }
        return ((R7N8DF4OVS) C2371HISPj7KHQ7.BsUTWEAMAI(1, arrayList)).HISPj7KHQ7.o0000OO0;
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final boolean HISPj7KHQ7() {
        ArrayList arrayList = this.o0000OO;
        return arrayList.size() > 0 && ((R7N8DF4OVS) arrayList.get(0)).HISPj7KHQ7.o0000Oo0.isShowing();
    }

    public final void OooO(boolean z) {
        this.mForceShowIcon = z;
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        Iterator it2 = this.o0000OO.iterator();
        while (it2.hasNext()) {
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) it2.next();
            if (oooOo0O == r7n8df4ovs.Wja3o2vx62) {
                r7n8df4ovs.HISPj7KHQ7.o0000OO0.requestFocus();
                return true;
            }
        }
        if (!oooOo0O.hasVisibleItems()) {
            return false;
        }
        OooO0Oo(oooOo0O);
        OooOOOO oooOOOO = this.mPresenterCallback;
        if (oooOOOO != null) {
            oooOOOO.BsUTWEAMAI(oooOo0O);
        }
        return true;
    }

    public final void OooO0Oo(C0744OooO0Oo oooO0Oo) {
        oooO0Oo.eyd3OXAZgV(this, this.mContext);
        if (HISPj7KHQ7()) {
            OooOOOO(oooO0Oo);
        } else {
            this.mPendingMenus.add(oooO0Oo);
        }
    }

    public final void OooO0oO(View view) {
        if (this.mAnchorView != view) {
            this.mAnchorView = view;
            this.mDropDownGravity = Gravity.getAbsoluteGravity(this.mRawDropDownGravity, view.getLayoutDirection());
        }
    }

    public final void OooOO0(int i) {
        if (this.mRawDropDownGravity != i) {
            this.mRawDropDownGravity = i;
            this.mDropDownGravity = Gravity.getAbsoluteGravity(i, this.mAnchorView.getLayoutDirection());
        }
    }

    public final void OooOO0O(int i) {
        this.mHasXOffset = true;
        this.mXOffset = i;
    }

    public final void OooOO0o(PopupWindow.OnDismissListener onDismissListener) {
        this.mOnDismissListener = onDismissListener;
    }

    public final void OooOOO(int i) {
        this.mHasYOffset = true;
        this.mYOffset = i;
    }

    public final void OooOOO0(boolean z) {
        this.mShowTitle = z;
    }

    /* JADX WARNING: type inference failed for: r7v1, types: [oOOO0O0O.OoooO0.o00oO0o, oOOO0O0O.OoooO0.o0OOO0o] */
    public final void OooOOOO(C0744OooO0Oo oooO0Oo) {
        R7N8DF4OVS r7n8df4ovs;
        View view;
        int i;
        int i2;
        MenuItem menuItem;
        int i3;
        OooO00o oooO00o;
        int firstVisiblePosition;
        boolean z;
        C0744OooO0Oo oooO0Oo2 = oooO0Oo;
        LayoutInflater from = LayoutInflater.from(this.mContext);
        OooO00o oooO00o2 = new OooO00o(oooO0Oo2, from, this.mOverflowOnly, ITEM_LAYOUT);
        if (!HISPj7KHQ7() && this.mForceShowIcon) {
            oooO00o2.eyd3OXAZgV(true);
        } else if (HISPj7KHQ7()) {
            int size = oooO0Oo.size();
            int i4 = 0;
            while (true) {
                if (i4 >= size) {
                    z = false;
                    break;
                }
                MenuItem item = oooO0Oo2.getItem(i4);
                if (item.isVisible() && item.getIcon() != null) {
                    z = true;
                    break;
                }
                i4++;
            }
            oooO00o2.eyd3OXAZgV(z);
        }
        int OooO0o = C0748OooOO0o.OooO0o(oooO00o2, this.mContext, this.mMenuMaxWidth);
        ? o00oo0o = new C0738o00oO0o(this.mContext, (AttributeSet) null, this.mPopupStyleAttr, this.mPopupStyleRes);
        o00oo0o.OooOo00(this.mMenuItemHoverListener);
        o00oo0o.OooOOOo(this);
        o00oo0o.o0000Oo0.setOnDismissListener(this);
        o00oo0o.OooOO0O(this.mAnchorView);
        o00oo0o.OooOOO0(this.mDropDownGravity);
        o00oo0o.OooOOOO();
        o00oo0o.o0000Oo0.setInputMethodMode(2);
        o00oo0o.OooO0o0(oooO00o2);
        o00oo0o.OooOO0o(OooO0o);
        o00oo0o.OooOOO0(this.mDropDownGravity);
        ArrayList arrayList = this.o0000OO;
        if (arrayList.size() > 0) {
            r7n8df4ovs = (R7N8DF4OVS) C2371HISPj7KHQ7.BsUTWEAMAI(1, arrayList);
            C0744OooO0Oo oooO0Oo3 = r7n8df4ovs.Wja3o2vx62;
            int size2 = oooO0Oo3.size();
            int i5 = 0;
            while (true) {
                if (i5 >= size2) {
                    menuItem = null;
                    break;
                }
                menuItem = oooO0Oo3.getItem(i5);
                if (menuItem.hasSubMenu() && oooO0Oo2 == menuItem.getSubMenu()) {
                    break;
                }
                i5++;
            }
            if (menuItem != null) {
                C0718Oooooo oooooo = r7n8df4ovs.HISPj7KHQ7.o0000OO0;
                ListAdapter adapter = oooooo.getAdapter();
                if (adapter instanceof HeaderViewListAdapter) {
                    HeaderViewListAdapter headerViewListAdapter = (HeaderViewListAdapter) adapter;
                    i3 = headerViewListAdapter.getHeadersCount();
                    oooO00o = (OooO00o) headerViewListAdapter.getWrappedAdapter();
                } else {
                    oooO00o = (OooO00o) adapter;
                    i3 = 0;
                }
                int count = oooO00o.getCount();
                int i6 = 0;
                while (true) {
                    if (i6 >= count) {
                        i6 = -1;
                        break;
                    } else if (menuItem == oooO00o.getItem(i6)) {
                        break;
                    } else {
                        i6++;
                    }
                }
                if (i6 != -1 && (firstVisiblePosition = (i6 + i3) - oooooo.getFirstVisiblePosition()) >= 0 && firstVisiblePosition < oooooo.getChildCount()) {
                    view = oooooo.getChildAt(firstVisiblePosition);
                }
            }
            view = null;
        } else {
            view = null;
            r7n8df4ovs = null;
        }
        if (view != null) {
            o00oo0o.OooOo0();
            C0740o0ooOO0.HISPj7KHQ7(o00oo0o.o0000Oo0, (Transition) null);
            C0718Oooooo oooooo2 = ((R7N8DF4OVS) arrayList.get(arrayList.size() - 1)).HISPj7KHQ7.o0000OO0;
            int[] iArr = new int[2];
            oooooo2.getLocationOnScreen(iArr);
            Rect rect = new Rect();
            this.o0000OOo.getWindowVisibleDisplayFrame(rect);
            if (this.mLastPosition == 1) {
                if (oooooo2.getWidth() + iArr[0] + OooO0o > rect.right) {
                    i = 0;
                }
                i = 1;
            } else {
                if (iArr[0] - OooO0o >= 0) {
                    i = 0;
                }
                i = 1;
            }
            boolean z2 = true;
            if (i != 1) {
                z2 = false;
            }
            this.mLastPosition = i;
            o00oo0o.OooOO0O(view);
            if ((this.mDropDownGravity & 5) != 5) {
                i2 = 0;
                OooO0o = z2 ? view.getWidth() : 0 - OooO0o;
            } else if (z2) {
                i2 = 0;
            } else {
                i2 = 0;
                OooO0o = 0 - view.getWidth();
            }
            o00oo0o.eyd3OXAZgV(OooO0o);
            o00oo0o.OooOOo();
            o00oo0o.SJowARcXwM(i2);
        } else {
            if (this.mHasXOffset) {
                o00oo0o.eyd3OXAZgV(this.mXOffset);
            }
            if (this.mHasYOffset) {
                o00oo0o.SJowARcXwM(this.mYOffset);
            }
            o00oo0o.OooOOO(OooO0o0());
        }
        arrayList.add(new R7N8DF4OVS(o00oo0o, oooO0Oo2, this.mLastPosition));
        o00oo0o.show();
        C0718Oooooo oooooo3 = o00oo0o.o0000OO0;
        oooooo3.setOnKeyListener(this);
        if (r7n8df4ovs == null && this.mShowTitle && oooO0Oo2.o0000OO0 != null) {
            FrameLayout frameLayout = (FrameLayout) from.inflate(R.layout.abc_popup_menu_header_item_layout, oooooo3, false);
            frameLayout.setEnabled(false);
            ((TextView) frameLayout.findViewById(16908310)).setText(oooO0Oo2.o0000OO0);
            oooooo3.addHeaderView(frameLayout, (Object) null, false);
            o00oo0o.show();
        }
    }

    public final Parcelable OyIbF7L6XB() {
        return null;
    }

    public final void R7N8DF4OVS(OooOOOO oooOOOO) {
        this.mPresenterCallback = oooOOOO;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
    }

    public final void Wja3o2vx62() {
        Iterator it2 = this.o0000OO.iterator();
        while (it2.hasNext()) {
            ListAdapter adapter = ((R7N8DF4OVS) it2.next()).HISPj7KHQ7.o0000OO0.getAdapter();
            if (adapter instanceof HeaderViewListAdapter) {
                adapter = ((HeaderViewListAdapter) adapter).getWrappedAdapter();
            }
            ((OooO00o) adapter).notifyDataSetChanged();
        }
    }

    public final void dismiss() {
        ArrayList arrayList = this.o0000OO;
        int size = arrayList.size();
        if (size > 0) {
            R7N8DF4OVS[] r7n8df4ovsArr = (R7N8DF4OVS[]) arrayList.toArray(new R7N8DF4OVS[size]);
            for (int i = size - 1; i >= 0; i--) {
                R7N8DF4OVS r7n8df4ovs = r7n8df4ovsArr[i];
                if (r7n8df4ovs.HISPj7KHQ7.o0000Oo0.isShowing()) {
                    r7n8df4ovs.HISPj7KHQ7.dismiss();
                }
            }
        }
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        ArrayList arrayList = this.o0000OO;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                i = -1;
                break;
            } else if (oooO0Oo == ((R7N8DF4OVS) arrayList.get(i)).Wja3o2vx62) {
                break;
            } else {
                i++;
            }
        }
        if (i >= 0) {
            int i2 = i + 1;
            if (i2 < arrayList.size()) {
                ((R7N8DF4OVS) arrayList.get(i2)).Wja3o2vx62.BsUTWEAMAI(false);
            }
            R7N8DF4OVS r7n8df4ovs = (R7N8DF4OVS) arrayList.remove(i);
            r7n8df4ovs.Wja3o2vx62.OooOOoo(this);
            boolean z2 = this.o0000Oo;
            o0OOO0o o0ooo0o = r7n8df4ovs.HISPj7KHQ7;
            if (z2) {
                C0740o0ooOO0.Wja3o2vx62(o0ooo0o.o0000Oo0, (Transition) null);
                o0ooo0o.o0000Oo0.setAnimationStyle(0);
            }
            o0ooo0o.dismiss();
            int size2 = arrayList.size();
            if (size2 > 0) {
                this.mLastPosition = ((R7N8DF4OVS) arrayList.get(size2 - 1)).eyd3OXAZgV;
            } else {
                this.mLastPosition = this.mAnchorView.getLayoutDirection() == 1 ? 0 : 1;
            }
            if (size2 == 0) {
                dismiss();
                OooOOOO oooOOOO = this.mPresenterCallback;
                if (oooOOOO != null) {
                    oooOOOO.eyd3OXAZgV(oooO0Oo, true);
                }
                ViewTreeObserver viewTreeObserver = this.o0000Oo0;
                if (viewTreeObserver != null) {
                    if (viewTreeObserver.isAlive()) {
                        this.o0000Oo0.removeGlobalOnLayoutListener(this.o0000OOO);
                    }
                    this.o0000Oo0 = null;
                }
                this.o0000OOo.removeOnAttachStateChangeListener(this.mAttachStateChangeListener);
                this.mOnDismissListener.onDismiss();
            } else if (z) {
                ((R7N8DF4OVS) arrayList.get(0)).Wja3o2vx62.BsUTWEAMAI(false);
            }
        }
    }

    public final void onDismiss() {
        R7N8DF4OVS r7n8df4ovs;
        ArrayList arrayList = this.o0000OO;
        int size = arrayList.size();
        int i = 0;
        while (true) {
            if (i >= size) {
                r7n8df4ovs = null;
                break;
            }
            r7n8df4ovs = (R7N8DF4OVS) arrayList.get(i);
            if (!r7n8df4ovs.HISPj7KHQ7.o0000Oo0.isShowing()) {
                break;
            }
            i++;
        }
        if (r7n8df4ovs != null) {
            r7n8df4ovs.Wja3o2vx62.BsUTWEAMAI(false);
        }
    }

    public final boolean onKey(View view, int i, KeyEvent keyEvent) {
        if (keyEvent.getAction() != 1 || i != 82) {
            return false;
        }
        dismiss();
        return true;
    }

    public final void show() {
        if (!HISPj7KHQ7()) {
            for (C0744OooO0Oo OooOOOO : this.mPendingMenus) {
                OooOOOO(OooOOOO);
            }
            this.mPendingMenus.clear();
            View view = this.mAnchorView;
            this.o0000OOo = view;
            if (view != null) {
                boolean z = this.o0000Oo0 == null;
                ViewTreeObserver viewTreeObserver = view.getViewTreeObserver();
                this.o0000Oo0 = viewTreeObserver;
                if (z) {
                    viewTreeObserver.addOnGlobalLayoutListener(this.o0000OOO);
                }
                this.o0000OOo.addOnAttachStateChangeListener(this.mAttachStateChangeListener);
            }
        }
    }
}
