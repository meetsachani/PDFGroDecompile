package oOOO0O0O.OooOooO;

import android.view.View;
import android.view.ViewGroup;
import android.widget.BaseAdapter;
import java.util.ArrayList;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.OooOooO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0487DxDJysLV5r extends BaseAdapter {
    private int mExpandedIndex = -1;
    public final /* synthetic */ C0486BsUTWEAMAI o0000OO0;

    public C0487DxDJysLV5r(C0486BsUTWEAMAI bsUTWEAMAI) {
        this.o0000OO0 = bsUTWEAMAI;
        HISPj7KHQ7();
    }

    public final void HISPj7KHQ7() {
        C0486BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        C0496OyIbF7L6XB OooO0Oo = bsUTWEAMAI.o0000Oo0.OooO0Oo();
        if (OooO0Oo != null) {
            ArrayList OooO0oo = bsUTWEAMAI.o0000Oo0.OooO0oo();
            int size = OooO0oo.size();
            for (int i = 0; i < size; i++) {
                if (((C0496OyIbF7L6XB) OooO0oo.get(i)) == OooO0Oo) {
                    this.mExpandedIndex = i;
                    return;
                }
            }
        }
        this.mExpandedIndex = -1;
    }

    /* renamed from: Wja3o2vx62 */
    public final C0496OyIbF7L6XB getItem(int i) {
        C0486BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        ArrayList OooO0oo = bsUTWEAMAI.o0000Oo0.OooO0oo();
        bsUTWEAMAI.getClass();
        int i2 = this.mExpandedIndex;
        if (i2 >= 0 && i >= i2) {
            i++;
        }
        return (C0496OyIbF7L6XB) OooO0oo.get(i);
    }

    public final int getCount() {
        C0486BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
        int size = bsUTWEAMAI.o0000Oo0.OooO0oo().size();
        bsUTWEAMAI.getClass();
        return this.mExpandedIndex < 0 ? size : size - 1;
    }

    public final long getItemId(int i) {
        return (long) i;
    }

    public final View getView(int i, View view, ViewGroup viewGroup) {
        if (view == null) {
            C0486BsUTWEAMAI bsUTWEAMAI = this.o0000OO0;
            view = bsUTWEAMAI.o0000OOO.inflate(bsUTWEAMAI.o0000OOo, viewGroup, false);
        }
        C2371HISPj7KHQ7.OooOOo(view);
        getItem(i);
        throw null;
    }

    public final void notifyDataSetChanged() {
        HISPj7KHQ7();
        super.notifyDataSetChanged();
    }
}
