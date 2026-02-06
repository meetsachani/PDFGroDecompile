package oOOO0O0O.o0OoOo00;

import android.content.Context;
import android.content.res.ColorStateList;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.RippleDrawable;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.LinearLayout;
import com.google.android.material.internal.NavigationMenuView;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import oOOO0O0O.OooOoO0.C0463HISPj7KHQ7;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0749OooOOOo;
import oOOO0O0O.OoooO00.C0750OooOOo;
import oOOO0O0O.OoooO00.C0754OooOo0O;
import oOOO0O0O.OoooO00.OooO0o;
import oOOO0O0O.OoooO00.OooOOOO;
import oOOO0O0O.o000Oooo.C1550OoooOo0;
import oOOO0O0O.o000Oooo.oo0o0Oo;

/* renamed from: oOOO0O0O.o0OoOo00.OooO0o  reason: case insensitive filesystem */
public final class C5107OooO0o implements C0749OooOOOo {
    private static final String STATE_ADAPTER = "android:menu:adapter";
    private static final String STATE_HEADER = "android:menu:header";
    private static final String STATE_HIERARCHY = "android:menu:list";
    private OooOOOO callback;
    private int id;
    /* access modifiers changed from: private */
    public int itemMaxLines;
    private NavigationMenuView menuView;
    public int o000;
    public C0744OooO0Oo o0000OO;
    public LinearLayout o0000OO0;
    public C5125cWbN6pumKk o0000OOO;
    public LayoutInflater o0000OOo;
    public ColorStateList o0000Oo;
    public int o0000Oo0 = 0;
    public int o0000OoO = 0;
    public Drawable o0000o;
    public boolean o0000o0 = true;
    public ColorStateList o0000o0O;
    public ColorStateList o0000o0o;
    public RippleDrawable o0000oO0;
    public int o0000oOO;
    public int o0000oOo;
    public int o0000oo0;
    public int o0000ooO;
    public final C0463HISPj7KHQ7 o000O00 = new C0463HISPj7KHQ7(this, 10);
    public int o000O000;
    public boolean o000O0O = true;
    public int o000O0o;
    public int o000Oo0;
    public int o000OoO;
    public boolean o000Ooo;
    private int overScrollMode = -1;
    private int paddingTopDefault;

    public final void BsUTWEAMAI(oo0o0Oo oo0o0oo) {
        int OooO0Oo = oo0o0oo.OooO0Oo();
        if (this.paddingTopDefault != OooO0Oo) {
            this.paddingTopDefault = OooO0Oo;
            OooOO0();
        }
        NavigationMenuView navigationMenuView = this.menuView;
        navigationMenuView.setPadding(0, navigationMenuView.getPaddingTop(), 0, oo0o0oo.OooO00o());
        C1550OoooOo0.eyd3OXAZgV(this.o0000OO0, oo0o0oo);
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final void OooO(int i) {
        this.overScrollMode = i;
        NavigationMenuView navigationMenuView = this.menuView;
        if (navigationMenuView != null) {
            navigationMenuView.setOverScrollMode(i);
        }
    }

    public final boolean OooO00o(OooO0o oooO0o) {
        return false;
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        return false;
    }

    public final void OooO0OO(Context context, C0744OooO0Oo oooO0Oo) {
        this.o0000OOo = LayoutInflater.from(context);
        this.o0000OO = oooO0Oo;
        this.o000Oo0 = context.getResources().getDimensionPixelOffset(R.dimen.design_navigation_separator_vertical_padding);
    }

    public final int OooO0Oo() {
        return this.itemMaxLines;
    }

    public final View OooO0o(int i) {
        View inflate = this.o0000OOo.inflate(i, this.o0000OO0, false);
        this.o0000OO0.addView(inflate);
        NavigationMenuView navigationMenuView = this.menuView;
        navigationMenuView.setPadding(0, 0, 0, navigationMenuView.getPaddingBottom());
        return inflate;
    }

    public final C0750OooOOo OooO0o0(ViewGroup viewGroup) {
        if (this.menuView == null) {
            NavigationMenuView navigationMenuView = (NavigationMenuView) this.o0000OOo.inflate(R.layout.design_navigation_menu, viewGroup, false);
            this.menuView = navigationMenuView;
            navigationMenuView.setAccessibilityDelegateCompat(new C5105OooO0OO(this, this.menuView));
            if (this.o0000OOO == null) {
                C5125cWbN6pumKk cwbn6pumkk = new C5125cWbN6pumKk(this);
                this.o0000OOO = cwbn6pumkk;
                cwbn6pumkk.setHasStableIds(true);
            }
            int i = this.overScrollMode;
            if (i != -1) {
                this.menuView.setOverScrollMode(i);
            }
            LinearLayout linearLayout = (LinearLayout) this.o0000OOo.inflate(R.layout.design_navigation_item_header, this.menuView, false);
            this.o0000OO0 = linearLayout;
            int i2 = C1550OoooOo0.HISPj7KHQ7;
            linearLayout.setImportantForAccessibility(2);
            this.menuView.setAdapter(this.o0000OOO);
        }
        return this.menuView;
    }

    public final void OooO0oO() {
        this.id = 1;
    }

    public final void OooO0oo(int i) {
        this.itemMaxLines = i;
        Wja3o2vx62();
    }

    public final void OooOO0() {
        int i = (this.o0000OO0.getChildCount() <= 0 && this.o000O0O) ? this.paddingTopDefault : 0;
        NavigationMenuView navigationMenuView = this.menuView;
        navigationMenuView.setPadding(0, i, 0, navigationMenuView.getPaddingBottom());
    }

    public final Parcelable OyIbF7L6XB() {
        Bundle bundle = new Bundle();
        if (this.menuView != null) {
            SparseArray sparseArray = new SparseArray();
            this.menuView.saveHierarchyState(sparseArray);
            bundle.putSparseParcelableArray(STATE_HIERARCHY, sparseArray);
        }
        C5125cWbN6pumKk cwbn6pumkk = this.o0000OOO;
        if (cwbn6pumkk != null) {
            bundle.putBundle(STATE_ADAPTER, cwbn6pumkk.HISPj7KHQ7());
        }
        if (this.o0000OO0 != null) {
            SparseArray sparseArray2 = new SparseArray();
            this.o0000OO0.saveHierarchyState(sparseArray2);
            bundle.putSparseParcelableArray(STATE_HEADER, sparseArray2);
        }
        return bundle;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
        if (parcelable instanceof Bundle) {
            Bundle bundle = (Bundle) parcelable;
            SparseArray sparseParcelableArray = bundle.getSparseParcelableArray(STATE_HIERARCHY);
            if (sparseParcelableArray != null) {
                this.menuView.restoreHierarchyState(sparseParcelableArray);
            }
            Bundle bundle2 = bundle.getBundle(STATE_ADAPTER);
            if (bundle2 != null) {
                this.o0000OOO.BsUTWEAMAI(bundle2);
            }
            SparseArray sparseParcelableArray2 = bundle.getSparseParcelableArray(STATE_HEADER);
            if (sparseParcelableArray2 != null) {
                this.o0000OO0.restoreHierarchyState(sparseParcelableArray2);
            }
        }
    }

    public final void Wja3o2vx62() {
        C5125cWbN6pumKk cwbn6pumkk = this.o0000OOO;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.DxDJysLV5r();
            cwbn6pumkk.notifyDataSetChanged();
        }
    }

    public final boolean cWbN6pumKk(OooO0o oooO0o) {
        return false;
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        OooOOOO oooOOOO = this.callback;
        if (oooOOOO != null) {
            oooOOOO.eyd3OXAZgV(oooO0Oo, z);
        }
    }

    public final int getId() {
        return this.id;
    }
}
