package androidx.recyclerview.widget;

import java.util.Arrays;
import java.util.List;

/* renamed from: androidx.recyclerview.widget.OooOOOo  reason: case insensitive filesystem */
public final class C0373OooOOOo {
    private static final int MIN_SIZE = 10;
    public int[] HISPj7KHQ7;
    public List Wja3o2vx62;

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0061  */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x006b  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final int BsUTWEAMAI(int r6) {
        /*
            r5 = this;
            int[] r0 = r5.HISPj7KHQ7
            r1 = -1
            if (r0 != 0) goto L_0x0006
            return r1
        L_0x0006:
            int r0 = r0.length
            if (r6 < r0) goto L_0x000a
            return r1
        L_0x000a:
            java.util.List r0 = r5.Wja3o2vx62
            if (r0 != 0) goto L_0x0010
        L_0x000e:
            r0 = r1
            goto L_0x005f
        L_0x0010:
            r2 = 0
            if (r0 != 0) goto L_0x0014
            goto L_0x002d
        L_0x0014:
            int r0 = r0.size()
            int r0 = r0 + -1
        L_0x001a:
            if (r0 < 0) goto L_0x002d
            java.util.List r3 = r5.Wja3o2vx62
            java.lang.Object r3 = r3.get(r0)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r3
            int r4 = r3.o0000OO0
            if (r4 != r6) goto L_0x002a
            r2 = r3
            goto L_0x002d
        L_0x002a:
            int r0 = r0 + -1
            goto L_0x001a
        L_0x002d:
            if (r2 == 0) goto L_0x0034
            java.util.List r0 = r5.Wja3o2vx62
            r0.remove(r2)
        L_0x0034:
            java.util.List r0 = r5.Wja3o2vx62
            int r0 = r0.size()
            r2 = 0
        L_0x003b:
            if (r2 >= r0) goto L_0x004d
            java.util.List r3 = r5.Wja3o2vx62
            java.lang.Object r3 = r3.get(r2)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r3 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r3
            int r3 = r3.o0000OO0
            if (r3 < r6) goto L_0x004a
            goto L_0x004e
        L_0x004a:
            int r2 = r2 + 1
            goto L_0x003b
        L_0x004d:
            r2 = r1
        L_0x004e:
            if (r2 == r1) goto L_0x000e
            java.util.List r0 = r5.Wja3o2vx62
            java.lang.Object r0 = r0.get(r2)
            androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem r0 = (androidx.recyclerview.widget.StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) r0
            java.util.List r3 = r5.Wja3o2vx62
            r3.remove(r2)
            int r0 = r0.o0000OO0
        L_0x005f:
            if (r0 != r1) goto L_0x006b
            int[] r0 = r5.HISPj7KHQ7
            int r2 = r0.length
            java.util.Arrays.fill(r0, r6, r2, r1)
            int[] r6 = r5.HISPj7KHQ7
            int r6 = r6.length
            return r6
        L_0x006b:
            int r0 = r0 + 1
            int[] r2 = r5.HISPj7KHQ7
            int r2 = r2.length
            int r0 = java.lang.Math.min(r0, r2)
            int[] r2 = r5.HISPj7KHQ7
            java.util.Arrays.fill(r2, r6, r0, r1)
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.recyclerview.widget.C0373OooOOOo.BsUTWEAMAI(int):int");
    }

    public final StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem DxDJysLV5r(int i, int i2, int i3) {
        List list = this.Wja3o2vx62;
        if (list == null) {
            return null;
        }
        int size = list.size();
        for (int i4 = 0; i4 < size; i4++) {
            StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.Wja3o2vx62.get(i4);
            int i5 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO0;
            if (i5 >= i2) {
                return null;
            }
            if (i5 >= i && (i3 == 0 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO == i3 || staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OOo)) {
                return staggeredGridLayoutManager$LazySpanLookup$FullSpanItem;
            }
        }
        return null;
    }

    public final void HISPj7KHQ7() {
        int[] iArr = this.HISPj7KHQ7;
        if (iArr != null) {
            Arrays.fill(iArr, -1);
        }
        this.Wja3o2vx62 = null;
    }

    public final void R7N8DF4OVS(int i, int i2) {
        int[] iArr = this.HISPj7KHQ7;
        if (iArr != null && i < iArr.length) {
            int i3 = i + i2;
            Wja3o2vx62(i3);
            int[] iArr2 = this.HISPj7KHQ7;
            System.arraycopy(iArr2, i, iArr2, i3, (iArr2.length - i) - i2);
            Arrays.fill(this.HISPj7KHQ7, i, i3, -1);
            List list = this.Wja3o2vx62;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.Wja3o2vx62.get(size);
                    int i4 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO0;
                    if (i4 >= i) {
                        staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO0 = i4 + i2;
                    }
                }
            }
        }
    }

    public final void Wja3o2vx62(int i) {
        int[] iArr = this.HISPj7KHQ7;
        if (iArr == null) {
            int[] iArr2 = new int[(Math.max(i, 10) + 1)];
            this.HISPj7KHQ7 = iArr2;
            Arrays.fill(iArr2, -1);
        } else if (i >= iArr.length) {
            int length = iArr.length;
            while (length <= i) {
                length *= 2;
            }
            int[] iArr3 = new int[length];
            this.HISPj7KHQ7 = iArr3;
            System.arraycopy(iArr, 0, iArr3, 0, iArr.length);
            int[] iArr4 = this.HISPj7KHQ7;
            Arrays.fill(iArr4, iArr.length, iArr4.length, -1);
        }
    }

    public final void cWbN6pumKk(int i, int i2) {
        int[] iArr = this.HISPj7KHQ7;
        if (iArr != null && i < iArr.length) {
            int i3 = i + i2;
            Wja3o2vx62(i3);
            int[] iArr2 = this.HISPj7KHQ7;
            System.arraycopy(iArr2, i3, iArr2, i, (iArr2.length - i) - i2);
            int[] iArr3 = this.HISPj7KHQ7;
            Arrays.fill(iArr3, iArr3.length - i2, iArr3.length, -1);
            List list = this.Wja3o2vx62;
            if (list != null) {
                for (int size = list.size() - 1; size >= 0; size--) {
                    StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem staggeredGridLayoutManager$LazySpanLookup$FullSpanItem = (StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.Wja3o2vx62.get(size);
                    int i4 = staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO0;
                    if (i4 >= i) {
                        if (i4 < i3) {
                            this.Wja3o2vx62.remove(size);
                        } else {
                            staggeredGridLayoutManager$LazySpanLookup$FullSpanItem.o0000OO0 = i4 - i2;
                        }
                    }
                }
            }
        }
    }

    public final void eyd3OXAZgV(int i) {
        List list = this.Wja3o2vx62;
        if (list != null) {
            for (int size = list.size() - 1; size >= 0; size--) {
                if (((StaggeredGridLayoutManager$LazySpanLookup$FullSpanItem) this.Wja3o2vx62.get(size)).o0000OO0 >= i) {
                    this.Wja3o2vx62.remove(size);
                }
            }
        }
        BsUTWEAMAI(i);
    }
}
