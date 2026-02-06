package oOOO0O0O.OooooOo;

import androidx.compose.foundation.layout.Wja3o2vx62;
import androidx.compose.ui.unit.LayoutDirection;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000Ooo.C1482DxDJysLV5r;
import oOOO0O0O.o000Ooo.C1491Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OooooOo.OooO0O0  reason: case insensitive filesystem */
public final class C0949OooO0O0 implements C0995cWbN6pumKk {
    private final Function2<Integer, LayoutDirection, Integer> alignment;
    private final boolean rtlMirror = true;
    private final float space;
    private final float spacing;

    public C0949OooO0O0(float f, Function2 function2) {
        this.space = f;
        this.alignment = function2;
        this.spacing = f;
    }

    public final float HISPj7KHQ7() {
        return this.spacing;
    }

    public final void Wja3o2vx62(C1491Wja3o2vx62 wja3o2vx62, int i, int[] iArr, int[] iArr2) {
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(iArr, "sizes");
        C8255OooO0o0.OooOOO0(iArr2, "outPositions");
        eyd3OXAZgV(i, iArr, LayoutDirection.Ltr, wja3o2vx62, iArr2);
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C0949OooO0O0)) {
            return false;
        }
        C0949OooO0O0 oooO0O0 = (C0949OooO0O0) obj;
        return C1482DxDJysLV5r.eyd3OXAZgV(this.space, oooO0O0.space) && this.rtlMirror == oooO0O0.rtlMirror && C8255OooO0o0.OooO0o(this.alignment, oooO0O0.alignment);
    }

    public final void eyd3OXAZgV(int i, int[] iArr, LayoutDirection layoutDirection, C1491Wja3o2vx62 wja3o2vx62, int[] iArr2) {
        int i2;
        int i3;
        C8255OooO0o0.OooOOO0(wja3o2vx62, "<this>");
        C8255OooO0o0.OooOOO0(iArr, "sizes");
        C8255OooO0o0.OooOOO0(layoutDirection, "layoutDirection");
        C8255OooO0o0.OooOOO0(iArr2, "outPositions");
        if (iArr.length != 0) {
            int OooOo00 = wja3o2vx62.OooOo00(this.space);
            boolean z = this.rtlMirror && layoutDirection == LayoutDirection.Rtl;
            int i4 = Wja3o2vx62.HISPj7KHQ7;
            if (!z) {
                int length = iArr.length;
                int i5 = 0;
                i3 = 0;
                i2 = 0;
                int i6 = 0;
                while (i5 < length) {
                    int i7 = iArr[i5];
                    int min = Math.min(i3, i - i7);
                    iArr2[i6] = min;
                    int min2 = Math.min(OooOo00, (i - min) - i7);
                    int i8 = iArr2[i6] + i7 + min2;
                    i5++;
                    i6++;
                    int i9 = i8;
                    i2 = min2;
                    i3 = i9;
                }
            } else {
                int length2 = iArr.length - 1;
                int i10 = 0;
                int i11 = 0;
                while (-1 < length2) {
                    int i12 = iArr[length2];
                    int min3 = Math.min(i3, i - i12);
                    iArr2[length2] = min3;
                    int min4 = Math.min(OooOo00, (i - min3) - i12);
                    length2--;
                    int i13 = iArr2[length2] + i12 + min4;
                    i11 = min4;
                    i10 = i13;
                }
            }
            int i14 = i3 - i2;
            Function2<Integer, LayoutDirection, Integer> function2 = this.alignment;
            if (function2 != null && i14 < i) {
                int intValue = function2.invoke(Integer.valueOf(i - i14), layoutDirection).intValue();
                int length3 = iArr2.length;
                for (int i15 = 0; i15 < length3; i15++) {
                    iArr2[i15] = iArr2[i15] + intValue;
                }
            }
        }
    }

    public final int hashCode() {
        int hashCode = Float.hashCode(this.space) * 31;
        boolean z = this.rtlMirror;
        if (z) {
            z = true;
        }
        int i = (hashCode + (z ? 1 : 0)) * 31;
        Function2<Integer, LayoutDirection, Integer> function2 = this.alignment;
        return i + (function2 == null ? 0 : function2.hashCode());
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(this.rtlMirror ? "" : "Absolute");
        sb.append("Arrangement#spacedAligned(");
        sb.append(C1482DxDJysLV5r.DxDJysLV5r(this.space));
        sb.append(", ");
        sb.append(this.alignment);
        sb.append(')');
        return sb.toString();
    }
}
