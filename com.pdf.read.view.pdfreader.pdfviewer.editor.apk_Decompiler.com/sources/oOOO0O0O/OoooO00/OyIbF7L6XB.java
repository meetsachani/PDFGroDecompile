package oOOO0O0O.OoooO00;

import android.content.Context;
import android.os.Bundle;
import android.os.Parcelable;
import android.util.SparseArray;
import android.view.LayoutInflater;
import android.view.View;
import android.widget.AdapterView;
import androidx.appcompat.view.menu.ExpandedMenuView;

public final class OyIbF7L6XB implements C0749OooOOOo, AdapterView.OnItemClickListener {
    private static final String TAG = "ListMenuPresenter";
    private OooOOOO mCallback;
    private int mId;
    public LayoutInflater o0000OO;
    public Context o0000OO0;
    public C0744OooO0Oo o0000OOO;
    public ExpandedMenuView o0000OOo;
    public SJowARcXwM o0000Oo0;

    public OyIbF7L6XB(Context context) {
        this.o0000OO0 = context;
        this.o0000OO = LayoutInflater.from(context);
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final boolean OooO00o(OooO0o oooO0o) {
        return false;
    }

    public final boolean OooO0O0(C0754OooOo0O oooOo0O) {
        if (!oooOo0O.hasVisibleItems()) {
            return false;
        }
        new C0745OooO0o0(oooOo0O).HISPj7KHQ7();
        OooOOOO oooOOOO = this.mCallback;
        if (oooOOOO == null) {
            return true;
        }
        oooOOOO.BsUTWEAMAI(oooOo0O);
        return true;
    }

    public final void OooO0OO(Context context, C0744OooO0Oo oooO0Oo) {
        if (this.o0000OO0 != null) {
            this.o0000OO0 = context;
            if (this.o0000OO == null) {
                this.o0000OO = LayoutInflater.from(context);
            }
        }
        this.o0000OOO = oooO0Oo;
        SJowARcXwM sJowARcXwM = this.o0000Oo0;
        if (sJowARcXwM != null) {
            sJowARcXwM.notifyDataSetChanged();
        }
    }

    public final Parcelable OyIbF7L6XB() {
        if (this.o0000OOo == null) {
            return null;
        }
        Bundle bundle = new Bundle();
        SparseArray sparseArray = new SparseArray();
        ExpandedMenuView expandedMenuView = this.o0000OOo;
        if (expandedMenuView != null) {
            expandedMenuView.saveHierarchyState(sparseArray);
        }
        bundle.putSparseParcelableArray("android:menu:list", sparseArray);
        return bundle;
    }

    public final void R7N8DF4OVS(OooOOOO oooOOOO) {
        this.mCallback = oooOOOO;
    }

    public final void SJowARcXwM(Parcelable parcelable) {
        SparseArray sparseParcelableArray = ((Bundle) parcelable).getSparseParcelableArray("android:menu:list");
        if (sparseParcelableArray != null) {
            this.o0000OOo.restoreHierarchyState(sparseParcelableArray);
        }
    }

    public final void Wja3o2vx62() {
        SJowARcXwM sJowARcXwM = this.o0000Oo0;
        if (sJowARcXwM != null) {
            sJowARcXwM.notifyDataSetChanged();
        }
    }

    public final boolean cWbN6pumKk(OooO0o oooO0o) {
        return false;
    }

    public final void eyd3OXAZgV(C0744OooO0Oo oooO0Oo, boolean z) {
        OooOOOO oooOOOO = this.mCallback;
        if (oooOOOO != null) {
            oooOOOO.eyd3OXAZgV(oooO0Oo, z);
        }
    }

    public final int getId() {
        return this.mId;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.o0000OOO.OooOOo(this.o0000Oo0.getItem(i), this, 0);
    }
}
