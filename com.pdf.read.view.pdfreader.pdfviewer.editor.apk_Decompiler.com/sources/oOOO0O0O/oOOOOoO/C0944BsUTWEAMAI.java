package oOOO0O0O.OooooOo;

import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.ui.unit.LayoutDirection;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0944BsUTWEAMAI implements C0992R7N8DF4OVS {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C0944BsUTWEAMAI(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final void eyd3OXAZgV(int i, int[] iArr, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62, int[] iArr2) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
                C8255OooO0o0.OooOOO0(iArr, "sizes");
                C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
                C8255OooO0o0.OooOOO0(iArr2, "outPositions");
                if (layoutDirection == LayoutDirection.Ltr) {
                    Wja3o2vx62.OyIbF7L6XB(i, iArr, iArr2, false);
                    return;
                } else {
                    Wja3o2vx62.SJowARcXwM(iArr, iArr2, true);
                    return;
                }
            default:
                C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
                C8255OooO0o0.OooOOO0(iArr, "sizes");
                C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
                C8255OooO0o0.OooOOO0(iArr2, "outPositions");
                if (layoutDirection == LayoutDirection.Ltr) {
                    Wja3o2vx62.SJowARcXwM(iArr, iArr2, false);
                    return;
                } else {
                    Wja3o2vx62.OyIbF7L6XB(i, iArr, iArr2, true);
                    return;
                }
        }
    }

    public final String toString() {
        switch (this.HISPj7KHQ7) {
            case 0:
                return "Arrangement#End";
            default:
                return "Arrangement#Start";
        }
    }
}
