package oOOO0O0O.OooOooO;

import android.content.Context;
import android.supportv1.v7.appcompat.R;
import android.view.LayoutInflater;
import android.view.View;
import android.view.ViewGroup;
import android.widget.AdapterView;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0486BsUTWEAMAI implements C0495OooO0oo, AdapterView.OnItemClickListener {
    private static final String TAG = "ListMenuPresenter";
    private C0494OooO0oO mCallback;
    private int mId;
    public Context o0000OO;
    public C0487DxDJysLV5r o0000OO0;
    public LayoutInflater o0000OOO;
    public final int o0000OOo;
    public C0500cWbN6pumKk o0000Oo0;

    public C0486BsUTWEAMAI(Context context, int i) {
        this.o0000OOo = i;
        this.o0000OO = context;
        this.o0000OOO = LayoutInflater.from(context);
    }

    public final void BsUTWEAMAI(Context context, C0500cWbN6pumKk cwbn6pumkk) {
        if (this.o0000OO != null) {
            this.o0000OO = context;
            if (this.o0000OOO == null) {
                this.o0000OOO = LayoutInflater.from(context);
            }
        }
        this.o0000Oo0 = cwbn6pumkk;
        C0487DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.notifyDataSetChanged();
        }
    }

    public final boolean DxDJysLV5r() {
        return false;
    }

    public final void HISPj7KHQ7(C0500cWbN6pumKk cwbn6pumkk, boolean z) {
        C0494OooO0oO oooO0oO = this.mCallback;
        if (oooO0oO != null) {
            oooO0oO.HISPj7KHQ7(cwbn6pumkk, z);
        }
    }

    public final boolean R7N8DF4OVS(OooOO0O oooOO0O) {
        if (!oooOO0O.hasVisibleItems()) {
            return false;
        }
        new C0498SJowARcXwM(oooOO0O).eyd3OXAZgV();
        C0494OooO0oO oooO0oO = this.mCallback;
        if (oooO0oO == null) {
            return true;
        }
        oooO0oO.Wja3o2vx62(oooOO0O);
        return true;
    }

    public final void SJowARcXwM(C0494OooO0oO oooO0oO) {
        this.mCallback = oooO0oO;
    }

    public final void Wja3o2vx62() {
        C0487DxDJysLV5r dxDJysLV5r = this.o0000OO0;
        if (dxDJysLV5r != null) {
            dxDJysLV5r.notifyDataSetChanged();
        }
    }

    public final void cWbN6pumKk(ViewGroup viewGroup) {
        C2371HISPj7KHQ7.OooOOo(this.o0000OOO.inflate(R.layout.abc_expanded_menu_layout, viewGroup, false));
        if (this.o0000OO0 == null) {
            this.o0000OO0 = new C0487DxDJysLV5r(this);
        }
        throw null;
    }

    public final C0487DxDJysLV5r eyd3OXAZgV() {
        if (this.o0000OO0 == null) {
            this.o0000OO0 = new C0487DxDJysLV5r(this);
        }
        return this.o0000OO0;
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        this.o0000Oo0.OooOOOO(this.o0000OO0.getItem(i), this, 0);
    }
}
