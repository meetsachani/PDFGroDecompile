package oOOO0O0O.o00OoO;

import android.util.SparseArray;
import android.util.SparseIntArray;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class o00000OO implements C2447o00000o0 {
    public final C2423OoooO0O HISPj7KHQ7;
    public final /* synthetic */ C2446o00000Oo Wja3o2vx62;
    private SparseIntArray mGlobalToLocalMapping = new SparseIntArray(1);
    private SparseIntArray mLocalToGlobalMapping = new SparseIntArray(1);

    public o00000OO(C2446o00000Oo o00000oo, C2423OoooO0O ooooO0O) {
        this.Wja3o2vx62 = o00000oo;
        this.HISPj7KHQ7 = ooooO0O;
    }

    public final int HISPj7KHQ7(int i) {
        int indexOfKey = this.mGlobalToLocalMapping.indexOfKey(i);
        if (indexOfKey >= 0) {
            return this.mGlobalToLocalMapping.valueAt(indexOfKey);
        }
        StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "requested global type ", " does not belong to the adapter:");
        OooOO0.append(this.HISPj7KHQ7.HISPj7KHQ7);
        throw new IllegalStateException(OooOO0.toString());
    }

    public final int Wja3o2vx62(int i) {
        int indexOfKey = this.mLocalToGlobalMapping.indexOfKey(i);
        if (indexOfKey > -1) {
            return this.mLocalToGlobalMapping.valueAt(indexOfKey);
        }
        C2446o00000Oo o00000oo = this.Wja3o2vx62;
        int i2 = o00000oo.o0000OO0;
        o00000oo.o0000OO0 = i2 + 1;
        ((SparseArray) o00000oo.o0000OO).put(i2, this.HISPj7KHQ7);
        this.mLocalToGlobalMapping.put(i, i2);
        this.mGlobalToLocalMapping.put(i2, i);
        return i2;
    }

    public final void dispose() {
        SparseArray sparseArray = (SparseArray) this.Wja3o2vx62.o0000OO;
        for (int size = sparseArray.size() - 1; size >= 0; size--) {
            if (((C2423OoooO0O) sparseArray.valueAt(size)) == this.HISPj7KHQ7) {
                sparseArray.removeAt(size);
            }
        }
    }
}
