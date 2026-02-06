package oOOO0O0O.Oooooo;

import androidx.compose.ui.unit.LayoutDirection;
import java.util.ArrayList;
import java.util.List;

public final class OooOOOO {
    private final int crossAxisSpacing;
    private final int index;
    private final boolean isVertical;
    private final OooOOO0[] items;
    private final LayoutDirection layoutDirection;
    private final int mainAxisSize;
    private final int mainAxisSizeWithSpacings;
    private final int mainAxisSpacing;
    private final int slotsPerLine;
    private final List<C1015eyd3OXAZgV> spans;

    public OooOOOO(int i, OooOOO0[] oooOOO0Arr, List list, boolean z, int i2, LayoutDirection layoutDirection2, int i3, int i4) {
        this.index = i;
        this.items = oooOOO0Arr;
        this.spans = list;
        this.isVertical = z;
        this.slotsPerLine = i2;
        this.layoutDirection = layoutDirection2;
        this.mainAxisSpacing = i3;
        this.crossAxisSpacing = i4;
        int i5 = 0;
        for (OooOOO0 DxDJysLV5r : oooOOO0Arr) {
            i5 = Math.max(i5, DxDJysLV5r.DxDJysLV5r());
        }
        this.mainAxisSize = i5;
        this.mainAxisSizeWithSpacings = i5 + this.mainAxisSpacing;
    }

    public final boolean BsUTWEAMAI() {
        return this.items.length == 0;
    }

    public final int DxDJysLV5r() {
        return this.mainAxisSizeWithSpacings;
    }

    public final int HISPj7KHQ7() {
        return this.index;
    }

    public final ArrayList R7N8DF4OVS(int i, int i2, int i3) {
        OooOOO0[] oooOOO0Arr = this.items;
        ArrayList arrayList = new ArrayList(oooOOO0Arr.length);
        int length = oooOOO0Arr.length;
        int i4 = 0;
        int i5 = 0;
        int i6 = 0;
        int i7 = 0;
        while (i4 < length) {
            OooOOO0 oooOOO0 = oooOOO0Arr[i4];
            int i8 = i5 + 1;
            int HISPj7KHQ7 = (int) this.spans.get(i5).HISPj7KHQ7();
            int i9 = this.layoutDirection == LayoutDirection.Rtl ? (this.slotsPerLine - i6) - HISPj7KHQ7 : i6;
            boolean z = this.isVertical;
            int i10 = z ? this.index : i9;
            if (!z) {
                i9 = this.index;
            }
            OooO0o BsUTWEAMAI = oooOOO0.BsUTWEAMAI(i, i7, i2, i3, i10, i9, this.mainAxisSize);
            i7 += oooOOO0.HISPj7KHQ7() + this.crossAxisSpacing;
            i6 += HISPj7KHQ7;
            arrayList.add(BsUTWEAMAI);
            i4++;
            i5 = i8;
        }
        return arrayList;
    }

    public final OooOOO0[] Wja3o2vx62() {
        return this.items;
    }

    public final int eyd3OXAZgV() {
        return this.mainAxisSize;
    }
}
