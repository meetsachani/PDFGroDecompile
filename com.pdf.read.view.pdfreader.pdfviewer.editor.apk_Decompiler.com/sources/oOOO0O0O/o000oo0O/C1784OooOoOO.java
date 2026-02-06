package oOOO0O0O.o000oo0o;

import android.util.SparseArray;

/* renamed from: oOOO0O0O.o000oo0o.OooOoOO  reason: case insensitive filesystem */
public final class C1784OooOoOO {
    private final SparseArray<C1784OooOoOO> mChildren;
    private C1788OooOooo mData;

    public C1784OooOoOO(int i) {
        this.mChildren = new SparseArray<>(i);
    }

    public final C1784OooOoOO HISPj7KHQ7(int i) {
        SparseArray<C1784OooOoOO> sparseArray = this.mChildren;
        if (sparseArray == null) {
            return null;
        }
        return sparseArray.get(i);
    }

    public final C1788OooOooo Wja3o2vx62() {
        return this.mData;
    }

    public final void eyd3OXAZgV(C1788OooOooo oooOooo, int i, int i2) {
        C1784OooOoOO HISPj7KHQ7 = HISPj7KHQ7(oooOooo.Wja3o2vx62(i));
        if (HISPj7KHQ7 == null) {
            HISPj7KHQ7 = new C1784OooOoOO(1);
            this.mChildren.put(oooOooo.Wja3o2vx62(i), HISPj7KHQ7);
        }
        if (i2 > i) {
            HISPj7KHQ7.eyd3OXAZgV(oooOooo, i + 1, i2);
        } else {
            HISPj7KHQ7.mData = oooOooo;
        }
    }
}
