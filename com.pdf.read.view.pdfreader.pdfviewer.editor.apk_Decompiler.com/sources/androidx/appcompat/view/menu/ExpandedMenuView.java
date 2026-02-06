package androidx.appcompat.view.menu;

import android.content.Context;
import android.util.AttributeSet;
import android.view.View;
import android.widget.AdapterView;
import android.widget.ListView;
import oOOO0O0O.OoooO0.C0734o0000Ooo;
import oOOO0O0O.OoooO00.C0744OooO0Oo;
import oOOO0O0O.OoooO00.C0749OooOOOo;
import oOOO0O0O.OoooO00.C0750OooOOo;
import oOOO0O0O.OoooO00.OooO0OO;
import oOOO0O0O.OoooO00.OooO0o;

public final class ExpandedMenuView extends ListView implements OooO0OO, C0750OooOOo, AdapterView.OnItemClickListener {
    private static final int[] TINT_ATTRS = {16842964, 16843049};
    private int mAnimations;
    private C0744OooO0Oo mMenu;

    public ExpandedMenuView(Context context, AttributeSet attributeSet) {
        super(context, attributeSet);
        setOnItemClickListener(this);
        C0734o0000Ooo OooOO0O = C0734o0000Ooo.OooOO0O(context, attributeSet, TINT_ATTRS, 16842868, 0);
        if (OooOO0O.OooOO0(0)) {
            setBackgroundDrawable(OooOO0O.cWbN6pumKk(0));
        }
        if (OooOO0O.OooOO0(1)) {
            setDivider(OooOO0O.cWbN6pumKk(1));
        }
        OooOO0O.OooOOO0();
    }

    public final boolean HISPj7KHQ7(OooO0o oooO0o) {
        return this.mMenu.OooOOo(oooO0o, (C0749OooOOOo) null, 0);
    }

    public final void Wja3o2vx62(C0744OooO0Oo oooO0Oo) {
        this.mMenu = oooO0Oo;
    }

    public int getWindowAnimations() {
        return this.mAnimations;
    }

    public final void onDetachedFromWindow() {
        super.onDetachedFromWindow();
        setChildrenDrawingCacheEnabled(false);
    }

    public final void onItemClick(AdapterView adapterView, View view, int i, long j) {
        HISPj7KHQ7((OooO0o) getAdapter().getItem(i));
    }
}
