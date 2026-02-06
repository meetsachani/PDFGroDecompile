package oOOO0O0O.OooOooo;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.drawable.Drawable;
import android.supportv1.v7.appcompat.R;
import android.util.SparseBooleanArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import java.util.ArrayList;
import oOOO0O0O.OooOo0O.C0455HISPj7KHQ7;
import oOOO0O0O.OooOoo.C0481HISPj7KHQ7;
import oOOO0O0O.OooOooO.C0488HISPj7KHQ7;
import oOOO0O0O.OooOooO.C0496OyIbF7L6XB;
import oOOO0O0O.OooOooO.C0500cWbN6pumKk;
import oOOO0O0O.OooOooO.OooOO0O;

/* renamed from: oOOO0O0O.OooOooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0563cWbN6pumKk extends C0488HISPj7KHQ7 implements C0455HISPj7KHQ7 {
    private static final String TAG = "ActionMenuPresenter";
    private final SparseBooleanArray mActionButtonGroups = new SparseBooleanArray();
    private int mActionItemWidthLimit;
    private boolean mExpandedActionViewsExclusive;
    private int mMaxItems;
    private boolean mMaxItemsSet;
    private int mMinCellSize;
    private Drawable mPendingOverflowIcon;
    private boolean mPendingOverflowIconSet;
    private C0503DxDJysLV5r mPopupCallback;
    private boolean mReserveOverflow;
    private boolean mReserveOverflowSet;
    private View mScrapActionButtonView;
    private boolean mStrictWidthLimit;
    private int mWidthLimit;
    private boolean mWidthLimitSet;
    public C0560R7N8DF4OVS o0000Oo0;

    public C0563cWbN6pumKk(Context context) {
        super(context, R.layout.abc_action_menu_layout, R.layout.abc_action_menu_item_layout);
    }

    public final void BsUTWEAMAI(Context context, C0500cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = context;
        LayoutInflater.from(context);
        this.o0000OO = cwbn6pumkk;
        Resources resources = context.getResources();
        C0481HISPj7KHQ7 HISPj7KHQ7 = C0481HISPj7KHQ7.HISPj7KHQ7(context);
        if (!this.mReserveOverflowSet) {
            this.mReserveOverflow = true;
        }
        if (!this.mWidthLimitSet) {
            this.mWidthLimit = HISPj7KHQ7.Wja3o2vx62();
        }
        if (!this.mMaxItemsSet) {
            this.mMaxItems = HISPj7KHQ7.eyd3OXAZgV();
        }
        int i = this.mWidthLimit;
        if (this.mReserveOverflow) {
            if (this.o0000Oo0 == null) {
                C0560R7N8DF4OVS r7n8df4ovs = new C0560R7N8DF4OVS(this, this.o0000OOO);
                this.o0000Oo0 = r7n8df4ovs;
                if (this.mPendingOverflowIconSet) {
                    r7n8df4ovs.setImageDrawable(this.mPendingOverflowIcon);
                    this.mPendingOverflowIcon = null;
                    this.mPendingOverflowIconSet = false;
                }
                int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
                this.o0000Oo0.measure(makeMeasureSpec, makeMeasureSpec);
            }
            i -= this.o0000Oo0.getMeasuredWidth();
        } else {
            this.o0000Oo0 = null;
        }
        this.mActionItemWidthLimit = i;
        this.mMinCellSize = (int) (resources.getDisplayMetrics().density * 56.0f);
        this.mScrapActionButtonView = null;
    }

    public final boolean DxDJysLV5r() {
        int i;
        ArrayList arrayList;
        boolean z;
        int i2;
        C0500cWbN6pumKk cwbn6pumkk = this.o0000OO;
        if (cwbn6pumkk != null) {
            arrayList = cwbn6pumkk.OooOO0();
            i = arrayList.size();
        } else {
            arrayList = null;
            i = 0;
        }
        int i3 = this.mMaxItems;
        int i4 = this.mActionItemWidthLimit;
        View.MeasureSpec.makeMeasureSpec(0, 0);
        int i5 = 0;
        boolean z2 = false;
        int i6 = 0;
        int i7 = 0;
        while (true) {
            z = true;
            if (i5 >= i) {
                break;
            }
            C0496OyIbF7L6XB oyIbF7L6XB = (C0496OyIbF7L6XB) arrayList.get(i5);
            if (oyIbF7L6XB.OooO0O0()) {
                i6++;
            } else if (oyIbF7L6XB.OooO00o()) {
                i7++;
            } else {
                z2 = true;
            }
            if (this.mExpandedActionViewsExclusive && oyIbF7L6XB.isActionViewExpanded()) {
                i3 = 0;
            }
            i5++;
        }
        if (this.mReserveOverflow && (z2 || i7 + i6 > i3)) {
            i3--;
        }
        int i8 = i3 - i6;
        SparseBooleanArray sparseBooleanArray = this.mActionButtonGroups;
        sparseBooleanArray.clear();
        if (this.mStrictWidthLimit) {
            int i9 = this.mMinCellSize;
            i2 = i4 / i9;
            int i10 = (i4 % i9) / i2;
        } else {
            i2 = 0;
        }
        int i11 = 0;
        while (i11 < i) {
            C0496OyIbF7L6XB oyIbF7L6XB2 = (C0496OyIbF7L6XB) arrayList.get(i11);
            if (!oyIbF7L6XB2.OooO0O0()) {
                if (oyIbF7L6XB2.OooO00o()) {
                    int groupId = oyIbF7L6XB2.getGroupId();
                    boolean z3 = sparseBooleanArray.get(groupId);
                    boolean z4 = ((i8 > 0 || z3) && i4 > 0 && (!this.mStrictWidthLimit || i2 > 0)) ? z : false;
                    if (!z4) {
                        if (z4 && groupId != 0) {
                            sparseBooleanArray.put(groupId, z);
                        } else if (z3) {
                            sparseBooleanArray.put(groupId, false);
                            for (int i12 = 0; i12 < i11; i12++) {
                                C0496OyIbF7L6XB oyIbF7L6XB3 = (C0496OyIbF7L6XB) arrayList.get(i12);
                                if (oyIbF7L6XB3.getGroupId() == groupId) {
                                    if (oyIbF7L6XB3.SJowARcXwM()) {
                                        i8++;
                                    }
                                    oyIbF7L6XB3.OooO0o(false);
                                }
                            }
                        }
                        if (z4) {
                            i8--;
                        }
                        oyIbF7L6XB2.OooO0o(z4);
                    } else {
                        eyd3OXAZgV(oyIbF7L6XB2, this.mScrapActionButtonView);
                        throw null;
                    }
                } else {
                    oyIbF7L6XB2.OooO0o(false);
                }
                i11++;
                z = true;
            } else {
                eyd3OXAZgV(oyIbF7L6XB2, this.mScrapActionButtonView);
                throw null;
            }
        }
        return z;
    }

    public final void OyIbF7L6XB() {
        this.mReserveOverflow = true;
        this.mReserveOverflowSet = true;
    }

    public final boolean R7N8DF4OVS(OooOO0O oooOO0O) {
        if (!oooOO0O.hasVisibleItems()) {
            return false;
        }
        while (oooOO0O.OooOoO() != this.o0000OO) {
            oooOO0O = (OooOO0O) oooOO0O.OooOoO();
        }
        return false;
    }

    public final void SJowARcXwM() {
        if (!this.mMaxItemsSet) {
            this.mMaxItems = C0481HISPj7KHQ7.HISPj7KHQ7(this.o0000OO0).eyd3OXAZgV();
        }
        C0500cWbN6pumKk cwbn6pumkk = this.o0000OO;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.OooOOO(true);
        }
    }

    public final void Wja3o2vx62() {
        throw null;
    }

    public final void cWbN6pumKk(ViewGroup viewGroup) {
        super.cWbN6pumKk(viewGroup);
        throw null;
    }

    public final void eyd3OXAZgV(C0496OyIbF7L6XB oyIbF7L6XB, View view) {
        View actionView = oyIbF7L6XB.getActionView();
        if (actionView == null || oyIbF7L6XB.R7N8DF4OVS()) {
            super.eyd3OXAZgV(oyIbF7L6XB, view);
            throw null;
        }
        actionView.setVisibility(oyIbF7L6XB.isActionViewExpanded() ? 8 : 0);
        actionView.getLayoutParams();
        throw null;
    }
}
