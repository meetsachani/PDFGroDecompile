package androidx.compose.ui.viewinterop;

import android.view.View;
import android.view.ViewGroup;
import androidx.compose.ui.node.BsUTWEAMAI;
import java.util.List;
import oOOO0O0O.o0000OO.C1179OooOOOo;
import oOOO0O0O.o0000OO.OooOOO;
import oOOO0O0O.o0000OO.OooOOO0;
import oOOO0O0O.o000Ooo.C1483HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class HISPj7KHQ7 implements OooOOO0 {
    public final /* synthetic */ eyd3OXAZgV HISPj7KHQ7;
    public final /* synthetic */ BsUTWEAMAI Wja3o2vx62;

    public HISPj7KHQ7(eyd3OXAZgV eyd3oxazgv, BsUTWEAMAI bsUTWEAMAI) {
        this.HISPj7KHQ7 = eyd3oxazgv;
        this.Wja3o2vx62 = bsUTWEAMAI;
    }

    public final OooOOO BsUTWEAMAI(C1179OooOOOo oooOOOo, List list, long j) {
        C8255OooO0o0.OooOOO0(oooOOOo, "$this$measure");
        int OooO0O0 = C1483HISPj7KHQ7.OooO0O0(j);
        eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        if (OooO0O0 != 0) {
            eyd3oxazgv.getChildAt(0).setMinimumWidth(C1483HISPj7KHQ7.OooO0O0(j));
        }
        if (C1483HISPj7KHQ7.OooO00o(j) != 0) {
            eyd3oxazgv.getChildAt(0).setMinimumHeight(C1483HISPj7KHQ7.OooO00o(j));
        }
        int OooO0O02 = C1483HISPj7KHQ7.OooO0O0(j);
        int OyIbF7L6XB = C1483HISPj7KHQ7.OyIbF7L6XB(j);
        ViewGroup.LayoutParams layoutParams = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams);
        int OooO0OO = eyd3OXAZgV.OooO0OO(eyd3oxazgv, OooO0O02, OyIbF7L6XB, layoutParams.width);
        int OooO00o = C1483HISPj7KHQ7.OooO00o(j);
        int SJowARcXwM = C1483HISPj7KHQ7.SJowARcXwM(j);
        ViewGroup.LayoutParams layoutParams2 = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams2);
        eyd3oxazgv.measure(OooO0OO, eyd3OXAZgV.OooO0OO(eyd3oxazgv, OooO00o, SJowARcXwM, layoutParams2.height));
        return oooOOOo.OooOooo(eyd3oxazgv.getMeasuredWidth(), eyd3oxazgv.getMeasuredHeight(), kotlin.collections.HISPj7KHQ7.BsUTWEAMAI(), new AndroidViewHolder$layoutNode$1$5$measure$1(eyd3oxazgv, this.Wja3o2vx62));
    }

    public final int DxDJysLV5r(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        ViewGroup.LayoutParams layoutParams = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams);
        eyd3oxazgv.measure(makeMeasureSpec, eyd3OXAZgV.OooO0OO(eyd3oxazgv, 0, i, layoutParams.height));
        return eyd3oxazgv.getMeasuredWidth();
    }

    public final int HISPj7KHQ7(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        int makeMeasureSpec = View.MeasureSpec.makeMeasureSpec(0, 0);
        eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        ViewGroup.LayoutParams layoutParams = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams);
        eyd3oxazgv.measure(makeMeasureSpec, eyd3OXAZgV.OooO0OO(eyd3oxazgv, 0, i, layoutParams.height));
        return eyd3oxazgv.getMeasuredWidth();
    }

    public final int Wja3o2vx62(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        ViewGroup.LayoutParams layoutParams = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams);
        eyd3oxazgv.measure(eyd3OXAZgV.OooO0OO(eyd3oxazgv, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return eyd3oxazgv.getMeasuredHeight();
    }

    public final int eyd3OXAZgV(C1179OooOOOo oooOOOo, List list, int i) {
        C8255OooO0o0.OooOOO0(oooOOOo, "<this>");
        eyd3OXAZgV eyd3oxazgv = this.HISPj7KHQ7;
        ViewGroup.LayoutParams layoutParams = eyd3oxazgv.getLayoutParams();
        C8255OooO0o0.OooOO0(layoutParams);
        eyd3oxazgv.measure(eyd3OXAZgV.OooO0OO(eyd3oxazgv, 0, i, layoutParams.width), View.MeasureSpec.makeMeasureSpec(0, 0));
        return eyd3oxazgv.getMeasuredHeight();
    }
}
