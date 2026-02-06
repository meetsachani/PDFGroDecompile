package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.Oooo0  reason: case insensitive filesystem */
public final class C0979Oooo0 {
    private static final C0977OooOooo BottomSideCalculator = new Object();
    public static final /* synthetic */ C0979Oooo0 HISPj7KHQ7 = new Object();
    private static final C0980Oooo000 LeftSideCalculator = new Object();
    private static final C0981Oooo00O RightSideCalculator = new Object();
    private static final C0982Oooo00o TopSideCalculator = new Object();

    public static C0983Oooo0O0 HISPj7KHQ7(int i, LayoutDirection layoutDirection) {
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.Left)) {
            return LeftSideCalculator;
        }
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.Top)) {
            return TopSideCalculator;
        }
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.Right)) {
            return RightSideCalculator;
        }
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.Bottom)) {
            return BottomSideCalculator;
        }
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.Start)) {
            return layoutDirection == LayoutDirection.Ltr ? LeftSideCalculator : RightSideCalculator;
        }
        if (C0989OoooO0.cWbN6pumKk(i, C0989OoooO0.End)) {
            return layoutDirection == LayoutDirection.Ltr ? RightSideCalculator : LeftSideCalculator;
        }
        throw new IllegalStateException("Only Left, Top, Right, Bottom, Start and End are allowed".toString());
    }
}
