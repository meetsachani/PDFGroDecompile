package oOOO0O0O.OooooOo;

import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o0000OO.C1186OooOoO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooOO0O  reason: case insensitive filesystem */
public final class C0957OooOO0O extends C0959OooOOO {
    public static final C0957OooOO0O BsUTWEAMAI = new C0957OooOO0O(2);
    public static final C0957OooOO0O DxDJysLV5r = new C0957OooOO0O(1);
    public static final C0957OooOO0O eyd3OXAZgV = new C0957OooOO0O(0);
    public final /* synthetic */ int Wja3o2vx62;

    public /* synthetic */ C0957OooOO0O(int i) {
        this.Wja3o2vx62 = i;
    }

    public final int HISPj7KHQ7(int i, LayoutDirection layoutDirection, C1186OooOoO oooOoO) {
        switch (this.Wja3o2vx62) {
            case 0:
                C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
                return i / 2;
            case 1:
                C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
                if (layoutDirection == LayoutDirection.Ltr) {
                    return i;
                }
                return 0;
            default:
                C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
                if (layoutDirection == LayoutDirection.Ltr) {
                    return 0;
                }
                return i;
        }
    }
}
