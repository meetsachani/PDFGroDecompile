package oOOO0O0O.o0Ooo000;

import android.view.View;
import android.view.ViewGroup;
import com.google.android.material.sidesheet.SideSheetBehavior;
import oOOO0O0O.o000o0O0.C1604cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8252OooO0OO;

/* renamed from: oOOO0O0O.o0Ooo000.DxDJysLV5r  reason: case insensitive filesystem */
public final class C5320DxDJysLV5r extends C1604cWbN6pumKk {
    public final /* synthetic */ SideSheetBehavior HISPj7KHQ7;

    public C5320DxDJysLV5r(SideSheetBehavior sideSheetBehavior) {
        this.HISPj7KHQ7 = sideSheetBehavior;
    }

    public final int HISPj7KHQ7(int i, View view) {
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        return C8252OooO0OO.OooO0O0(i, sideSheetBehavior.sheetDelegate.cWbN6pumKk(), sideSheetBehavior.sheetDelegate.R7N8DF4OVS());
    }

    public final void OooO00o(View view, float f, float f2) {
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        sideSheetBehavior.Oooo000(view, SideSheetBehavior.OooOo00(sideSheetBehavior, view, f, f2), true);
    }

    public final boolean OooO0O0(int i, View view) {
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        return (sideSheetBehavior.state == 1 || sideSheetBehavior.viewRef == null || sideSheetBehavior.viewRef.get() != view) ? false : true;
    }

    public final void OyIbF7L6XB(int i, View view, int i2) {
        ViewGroup.MarginLayoutParams marginLayoutParams;
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        View OooOo = sideSheetBehavior.OooOo();
        if (!(OooOo == null || (marginLayoutParams = (ViewGroup.MarginLayoutParams) OooOo.getLayoutParams()) == null)) {
            sideSheetBehavior.sheetDelegate.OooO0oO(marginLayoutParams, view.getLeft(), view.getRight());
            OooOo.setLayoutParams(marginLayoutParams);
        }
        SideSheetBehavior.OooOOo(sideSheetBehavior, i);
    }

    public final void SJowARcXwM(int i) {
        if (i == 1) {
            SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
            if (sideSheetBehavior.draggable) {
                sideSheetBehavior.OooOooO(1);
            }
        }
    }

    public final int Wja3o2vx62(int i, View view) {
        return view.getTop();
    }

    public final int eyd3OXAZgV(View view) {
        SideSheetBehavior sideSheetBehavior = this.HISPj7KHQ7;
        return sideSheetBehavior.OooOoO() + sideSheetBehavior.childWidth;
    }
}
