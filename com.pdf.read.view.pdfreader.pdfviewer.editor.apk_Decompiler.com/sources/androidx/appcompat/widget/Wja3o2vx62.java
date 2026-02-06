package androidx.appcompat.widget;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.os.Parcelable;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.MenuItem;
import android.view.View;
import android.view.ViewGroup;
import androidx.appcompat.view.menu.ActionMenuItemView;
import androidx.appcompat.view.menu.HISPj7KHQ7;
import com.moloco.sdk.acm.eventprocessing.eyd3OXAZgV;
import java.util.ArrayList;
import oOOO0O0O.Oooo.C0573HISPj7KHQ7;
import oOOO0O0O.OoooO0.C0664OooO00o;
import oOOO0O0O.OoooO0.C0666OooO0OO;
import oOOO0O0O.OoooO0.C0667OooO0Oo;
import oOOO0O0O.OoooO0.C0668OooO0o;
import oOOO0O0O.OoooO0.C0722OyIbF7L6XB;
import oOOO0O0O.OoooO0.C0724SJowARcXwM;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0750OooOOo;
import oOOO0O0O.OoooO00.C0751OooOOo0;
import oOOO0O0O.OoooO00.C0754OooOo0O;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.o000Oooo.C1507BsUTWEAMAI;
import oOOO0O0O.o000Oooo.C1567eyd3OXAZgV;

public final class Wja3o2vx62 extends HISPj7KHQ7 implements C1567eyd3OXAZgV {
    private static final String TAG = "ActionMenuPresenter";
    private final SparseBooleanArray mActionButtonGroups = new SparseBooleanArray();
    private int mActionItemWidthLimit;
    private boolean mExpandedActionViewsExclusive;
    private int mMaxItems;
    private boolean mMaxItemsSet;
    private int mMinCellSize;
    private Drawable mPendingOverflowIcon;
    private boolean mPendingOverflowIconSet;
    private C0722OyIbF7L6XB mPopupCallback;
    private boolean mReserveOverflow;
    private boolean mReserveOverflowSet;
    private boolean mStrictWidthLimit;
    private int mWidthLimit;
    private boolean mWidthLimitSet;
    public C0666OooO0OO o0000Oo;
    public C0667OooO0Oo o0000OoO;
    public int o0000o;
    public C0724SJowARcXwM o0000o0;
    public C0664OooO00o o0000o0O;
    public final eyd3OXAZgV o0000o0o = new eyd3OXAZgV(this, 6);

    public Wja3o2vx62(Context context) {
        super(context);
    }

    public final boolean DxDJysLV5r() {
        int i;
        ArrayList arrayList;
        int i2;
        int i3;
        int i4;
        boolean z;
        Wja3o2vx62 wja3o2vx62 = this;
        C0744OooO0Oo oooO0Oo = wja3o2vx62.o0000OOO;
        View view = null;
        boolean z2 = false;
        if (oooO0Oo != null) {
            arrayList = oooO0Oo.OooOO0();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i5 = wja3o2vx62.mMaxItems;
        int i6 = wja3o2vx62.mActionItemWidthLimit;
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        ViewGroup viewGroup = (ViewGroup) wja3o2vx62.o0000Oo0;
        boolean z3 = false;
        int i7 = 0;
        int i8 = 0;
        for (int i9 = 0; i9 < i; i9++) {
            OooO0o oooO0o = (OooO0o) arrayList.get(i9);
            if (oooO0o.OooO0o0()) {
                i7++;
            } else if (oooO0o.OooO0Oo()) {
                i8++;
            } else {
                z3 = true;
            }
            if (wja3o2vx62.mExpandedActionViewsExclusive && oooO0o.isActionViewExpanded()) {
                i5 = 0;
            }
        }
        if (wja3o2vx62.mReserveOverflow && (z3 || i8 + i7 > i5)) {
            i5--;
        }
        int i10 = i5 - i7;
        SparseBooleanArray sparseBooleanArray = wja3o2vx62.mActionButtonGroups;
        sparseBooleanArray.clear();
        if (wja3o2vx62.mStrictWidthLimit) {
            int i11 = wja3o2vx62.mMinCellSize;
            i3 = i6 / i11;
            i2 = ((i6 % i11) / i3) + i11;
        } else {
            i3 = 0;
            i2 = 0;
        }
        int i12 = 0;
        int i13 = 0;
        while (i12 < i) {
            OooO0o oooO0o2 = (OooO0o) arrayList.get(i12);
            if (oooO0o2.OooO0o0()) {
                View OooO0Oo = wja3o2vx62.OooO0Oo(oooO0o2, view, viewGroup);
                if (wja3o2vx62.mStrictWidthLimit) {
                    i3 -= ActionMenuView.OooOO0(OooO0Oo, i2, i3, makeMeasureSpec, z2 ? 1 : 0);
                } else {
                    OooO0Oo.measure(makeMeasureSpec, makeMeasureSpec);
                }
                int measuredWidth = OooO0Oo.getMeasuredWidth();
                i6 -= measuredWidth;
                if (i13 == 0) {
                    i13 = measuredWidth;
                }
                int groupId = oooO0o2.getGroupId();
                if (groupId != 0) {
                    sparseBooleanArray.put(groupId, true);
                }
                oooO0o2.OooO(true);
                z = z2;
                i4 = i;
            } else if (oooO0o2.OooO0Oo()) {
                int groupId2 = oooO0o2.getGroupId();
                boolean z4 = sparseBooleanArray.get(groupId2);
                boolean z5 = (i10 > 0 || z4) && i6 > 0 && (!wja3o2vx62.mStrictWidthLimit || i3 > 0);
                boolean z6 = z5;
                i4 = i;
                if (z5) {
                    View OooO0Oo2 = wja3o2vx62.OooO0Oo(oooO0o2, (View) null, viewGroup);
                    if (wja3o2vx62.mStrictWidthLimit) {
                        int OooOO0 = ActionMenuView.OooOO0(OooO0Oo2, i2, i3, makeMeasureSpec, 0);
                        i3 -= OooOO0;
                        if (OooOO0 == 0) {
                            z6 = false;
                        }
                    } else {
                        OooO0Oo2.measure(makeMeasureSpec, makeMeasureSpec);
                    }
                    boolean z7 = z6;
                    int measuredWidth2 = OooO0Oo2.getMeasuredWidth();
                    i6 -= measuredWidth2;
                    if (i13 == 0) {
                        i13 = measuredWidth2;
                    }
                    z5 = z7 & (!wja3o2vx62.mStrictWidthLimit ? i6 + i13 > 0 : i6 >= 0);
                }
                if (z5 && groupId2 != 0) {
                    sparseBooleanArray.put(groupId2, true);
                } else if (z4) {
                    sparseBooleanArray.put(groupId2, false);
                    int i14 = 0;
                    while (i14 < i12) {
                        OooO0o oooO0o3 = (OooO0o) arrayList.get(i14);
                        if (oooO0o3.getGroupId() == groupId2) {
                            if (oooO0o3.OooO0O0()) {
                                i10++;
                            }
                            oooO0o3.OooO(false);
                        }
                        i14++;
                    }
                }
                if (z5) {
                    i10--;
                }
                oooO0o2.OooO(z5);
                z = false;
            } else {
                z = z2;
                i4 = i;
                oooO0o2.OooO(z);
            }
            i12++;
            z2 = z;
            i = i4;
            view = null;
            wja3o2vx62 = this;
        }
        return true;
    }

    public final void HISPj7KHQ7(OooO0o oooO0o, C0751OooOOo0 oooOOo0) {
        oooOOo0.eyd3OXAZgV(oooO0o);
        ActionMenuItemView actionMenuItemView = (ActionMenuItemView) oooOOo0;
        actionMenuItemView.setItemInvoker((ActionMenuView) this.o0000Oo0);
        if (this.mPopupCallback == null) {
            this.mPopupCallback = new C0722OyIbF7L6XB(this);
        }
        actionMenuItemView.setPopupCallback(this.mPopupCallback);
    }

    public final boolean OooO() {
        C0667OooO0Oo oooO0Oo = this.o0000OoO;
        return oooO0Oo != null && oooO0Oo.eyd3OXAZgV();
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        boolean z = false;
        if (!oooOo0O.hasVisibleItems()) {
            return false;
        }
        C0754OooOo0O oooOo0O2 = oooOo0O;
        while (oooOo0O2.OooOooo() != this.o0000OOO) {
            oooOo0O2 = (C0754OooOo0O) oooOo0O2.OooOooo();
        }
        MenuItem item = oooOo0O2.getItem();
        ViewGroup viewGroup = (ViewGroup) this.o0000Oo0;
        View view = null;
        if (viewGroup != null) {
            int childCount = viewGroup.getChildCount();
            int i = 0;
            while (true) {
                if (i >= childCount) {
                    break;
                }
                View childAt = viewGroup.getChildAt(i);
                if ((childAt instanceof C0751OooOOo0) && ((C0751OooOOo0) childAt).getItemData() == item) {
                    view = childAt;
                    break;
                }
                i++;
            }
        }
        if (view == null) {
            return false;
        }
        this.o0000o = ((OooO0o) oooOo0O.getItem()).getItemId();
        int size = oooOo0O.size();
        int i2 = 0;
        while (true) {
            if (i2 >= size) {
                break;
            }
            MenuItem item2 = oooOo0O.getItem(i2);
            if (item2.isVisible() && item2.getIcon() != null) {
                z = true;
                break;
            }
            i2++;
        }
        C0724SJowARcXwM sJowARcXwM = new C0724SJowARcXwM(this, this.o0000OO, oooOo0O, view);
        this.o0000o0 = sJowARcXwM;
        sJowARcXwM.R7N8DF4OVS(z);
        if (this.o0000o0.OooO0O0()) {
            super.OooO0O0(oooOo0O);
            return true;
        }
        throw new IllegalStateException("MenuPopupHelper cannot be used without an anchor");
    }

    public final void OooO0OO(Context context, C0744OooO0Oo oooO0Oo) {
        this.o0000OO = context;
        LayoutInflater.from(context);
        this.o0000OOO = oooO0Oo;
        Resources resources = context.getResources();
        C0573HISPj7KHQ7 Wja3o2vx62 = C0573HISPj7KHQ7.Wja3o2vx62(context);
        if (!this.mReserveOverflowSet) {
            this.mReserveOverflow = true;
        }
        if (!this.mWidthLimitSet) {
            this.mWidthLimit = Wja3o2vx62.eyd3OXAZgV();
        }
        if (!this.mMaxItemsSet) {
            this.mMaxItems = Wja3o2vx62.DxDJysLV5r();
        }
        int i = this.mWidthLimit;
        if (this.mReserveOverflow) {
            if (this.o0000Oo == null) {
                C0666OooO0OO oooO0OO = new C0666OooO0OO(this, this.o0000OO0);
                this.o0000Oo = oooO0OO;
                if (this.mPendingOverflowIconSet) {
                    oooO0OO.setImageDrawable(this.mPendingOverflowIcon);
                    this.mPendingOverflowIcon = null;
                    this.mPendingOverflowIconSet = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.o0000Oo.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.o0000Oo.getMeasuredWidth();
        } else {
            this.o0000Oo = null;
        }
        this.mActionItemWidthLimit = i;
        this.mMinCellSize = (int) (resources.getDisplayMetrics().density * 56.0f);
    }

    public final View OooO0Oo(OooO0o oooO0o, View view, ViewGroup viewGroup) {
        View actionView = oooO0o.getActionView();
        if (actionView == null || oooO0o.OyIbF7L6XB()) {
            actionView = super.OooO0Oo(oooO0o, view, viewGroup);
        }
        actionView.setVisibility(oooO0o.isActionViewExpanded() ? 8 : 0);
        ViewGroup.LayoutParams layoutParams = actionView.getLayoutParams();
        ((ActionMenuView) viewGroup).getClass();
        if (!(layoutParams instanceof C0668OooO0o)) {
            actionView.setLayoutParams(ActionMenuView.OooO0Oo(layoutParams));
        }
        return actionView;
    }

    public final C0750OooOOo OooO0o0(ViewGroup viewGroup) {
        C0750OooOOo oooOOo = this.o0000Oo0;
        C0750OooOOo OooO0o0 = super.OooO0o0(viewGroup);
        if (oooOOo != OooO0o0) {
            ((ActionMenuView) OooO0o0).setPresenter(this);
        }
        return OooO0o0;
    }

    public final Drawable OooO0oO() {
        C0666OooO0OO oooO0OO = this.o0000Oo;
        if (oooO0OO != null) {
            return oooO0OO.getDrawable();
        }
        if (this.mPendingOverflowIconSet) {
            return this.mPendingOverflowIcon;
        }
        return null;
    }

    public final boolean OooO0oo() {
        C0750OooOOo oooOOo;
        C0664OooO00o oooO00o = this.o0000o0O;
        if (oooO00o == null || (oooOOo = this.o0000Oo0) == null) {
            C0667OooO0Oo oooO0Oo = this.o0000OoO;
            if (oooO0Oo == null) {
                return false;
            }
            oooO0Oo.HISPj7KHQ7();
            return true;
        }
        ((View) oooOOo).removeCallbacks(oooO00o);
        this.o0000o0O = null;
        return true;
    }

    public final void OooOO0() {
        if (!this.mMaxItemsSet) {
            this.mMaxItems = C0573HISPj7KHQ7.Wja3o2vx62(this.o0000OO).DxDJysLV5r();
        }
        C0744OooO0Oo oooO0Oo = this.o0000OOO;
        if (oooO0Oo != null) {
            oooO0Oo.OooOOo0(true);
        }
    }

    public final void OooOO0O(boolean z) {
        this.mExpandedActionViewsExclusive = z;
    }

    public final void OooOO0o(Drawable drawable) {
        C0666OooO0OO oooO0OO = this.o0000Oo;
        if (oooO0OO != null) {
            oooO0OO.setImageDrawable(drawable);
            return;
        }
        this.mPendingOverflowIconSet = true;
        this.mPendingOverflowIcon = drawable;
    }

    public final boolean OooOOO() {
        C0744OooO0Oo oooO0Oo;
        if (!this.mReserveOverflow || OooO() || (oooO0Oo = this.o0000OOO) == null || this.o0000Oo0 == null || this.o0000o0O != null || oooO0Oo.OooO0oO().isEmpty()) {
            return false;
        }
        C0664OooO00o oooO00o = new C0664OooO00o(this, new C0667OooO0Oo(this, this.o0000OO, this.o0000OOO, this.o0000Oo));
        this.o0000o0O = oooO00o;
        ((View) this.o0000Oo0).post(oooO00o);
        return true;
    }

    public final void OooOOO0() {
        this.mReserveOverflow = true;
        this.mReserveOverflowSet = true;
    }

    /* JADX WARNING: type inference failed for: r0v0, types: [android.os.Parcelable, java.lang.Object, androidx.appcompat.widget.ActionMenuPresenter$SavedState] */
    public final Parcelable OyIbF7L6XB() {
        ? obj = new Object();
        obj.o0000OO0 = this.o0000o;
        return obj;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
        int i;
        MenuItem findItem;
        if ((parcelable instanceof ActionMenuPresenter$SavedState) && (i = ((ActionMenuPresenter$SavedState) parcelable).o0000OO0) > 0 && (findItem = this.o0000OOO.findItem(i)) != null) {
            OooO0O0((C0754OooOo0O) findItem.getSubMenu());
        }
    }

    public final void Wja3o2vx62() {
        C0750OooOOo oooOOo;
        int i;
        ViewGroup viewGroup = (ViewGroup) this.o0000Oo0;
        ArrayList arrayList = null;
        boolean z = false;
        if (viewGroup != null) {
            C0744OooO0Oo oooO0Oo = this.o0000OOO;
            if (oooO0Oo != null) {
                oooO0Oo.OooO0O0();
                ArrayList OooOO0 = this.o0000OOO.OooOO0();
                int size = OooOO0.size();
                i = 0;
                for (int i2 = 0; i2 < size; i2++) {
                    OooO0o oooO0o = (OooO0o) OooOO0.get(i2);
                    if (oooO0o.OooO0O0()) {
                        View childAt = viewGroup.getChildAt(i);
                        OooO0o itemData = childAt instanceof C0751OooOOo0 ? ((C0751OooOOo0) childAt).getItemData() : null;
                        View OooO0Oo = OooO0Oo(oooO0o, childAt, viewGroup);
                        if (oooO0o != itemData) {
                            OooO0Oo.setPressed(false);
                            OooO0Oo.jumpDrawablesToCurrentState();
                        }
                        if (OooO0Oo != childAt) {
                            ViewGroup viewGroup2 = (ViewGroup) OooO0Oo.getParent();
                            if (viewGroup2 != null) {
                                viewGroup2.removeView(OooO0Oo);
                            }
                            ((ViewGroup) this.o0000Oo0).addView(OooO0Oo, i);
                        }
                        i++;
                    }
                }
            } else {
                i = 0;
            }
            while (i < viewGroup.getChildCount()) {
                if (viewGroup.getChildAt(i) == this.o0000Oo) {
                    i++;
                } else {
                    viewGroup.removeViewAt(i);
                }
            }
        }
        ((View) this.o0000Oo0).requestLayout();
        C0744OooO0Oo oooO0Oo2 = this.o0000OOO;
        if (oooO0Oo2 != null) {
            ArrayList OooO0OO = oooO0Oo2.OooO0OO();
            int size2 = OooO0OO.size();
            for (int i3 = 0; i3 < size2; i3++) {
                C1507BsUTWEAMAI HISPj7KHQ7 = ((OooO0o) OooO0OO.get(i3)).HISPj7KHQ7();
                if (HISPj7KHQ7 != null) {
                    HISPj7KHQ7.SJowARcXwM(this);
                }
            }
        }
        C0744OooO0Oo oooO0Oo3 = this.o0000OOO;
        if (oooO0Oo3 != null) {
            arrayList = oooO0Oo3.OooO0oO();
        }
        if (this.mReserveOverflow && arrayList != null) {
            int size3 = arrayList.size();
            if (size3 == 1) {
                z = !((OooO0o) arrayList.get(0)).isActionViewExpanded();
            } else if (size3 > 0) {
                z = true;
            }
        }
        if (z) {
            if (this.o0000Oo == null) {
                this.o0000Oo = new C0666OooO0OO(this, this.o0000OO0);
            }
            ViewGroup viewGroup3 = (ViewGroup) this.o0000Oo.getParent();
            if (viewGroup3 != this.o0000Oo0) {
                if (viewGroup3 != null) {
                    viewGroup3.removeView(this.o0000Oo);
                }
                ActionMenuView actionMenuView = (ActionMenuView) this.o0000Oo0;
                C0666OooO0OO oooO0OO = this.o0000Oo;
                actionMenuView.getClass();
                C0668OooO0o OooO0OO2 = ActionMenuView.OooO0OO();
                OooO0OO2.HISPj7KHQ7 = true;
                actionMenuView.addView(oooO0OO, OooO0OO2);
            }
        } else {
            C0666OooO0OO oooO0OO2 = this.o0000Oo;
            if (oooO0OO2 != null && oooO0OO2.getParent() == (oooOOo = this.o0000Oo0)) {
                ((ViewGroup) oooOOo).removeView(this.o0000Oo);
            }
        }
        ((ActionMenuView) this.o0000Oo0).setOverflowReserved(this.mReserveOverflow);
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        OooO0oo();
        C0724SJowARcXwM sJowARcXwM = this.o0000o0;
        if (sJowARcXwM != null) {
            sJowARcXwM.HISPj7KHQ7();
        }
        super.eyd3OXAZgV(oooO0Oo, z);
    }
}
