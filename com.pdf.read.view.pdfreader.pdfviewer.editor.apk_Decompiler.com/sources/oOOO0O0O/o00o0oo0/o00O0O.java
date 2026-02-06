package oOOO0O0O.o00O0OO0;

import android.util.SparseArray;
import oOOO0O0O.o00O00O.R7N8DF4OVS;
import oOOO0O0O.o00O00o.C1956SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class o00O0O {
    private int memoizedReadIndex;
    private final R7N8DF4OVS removeCallback;
    private final SparseArray<Object> spans = new SparseArray<>();

    public o00O0O(C1956SJowARcXwM sJowARcXwM) {
        this.removeCallback = sJowARcXwM;
        this.memoizedReadIndex = -1;
    }

    public final Object BsUTWEAMAI(int i) {
        if (this.memoizedReadIndex == -1) {
            this.memoizedReadIndex = 0;
        }
        while (true) {
            int i2 = this.memoizedReadIndex;
            if (i2 > 0 && i < this.spans.keyAt(i2)) {
                this.memoizedReadIndex--;
            }
        }
        while (this.memoizedReadIndex < this.spans.size() - 1 && i >= this.spans.keyAt(this.memoizedReadIndex + 1)) {
            this.memoizedReadIndex++;
        }
        return this.spans.valueAt(this.memoizedReadIndex);
    }

    public final void DxDJysLV5r(int i) {
        int i2 = 0;
        while (i2 < this.spans.size() - 1) {
            int i3 = i2 + 1;
            if (i >= this.spans.keyAt(i3)) {
                this.removeCallback.accept(this.spans.valueAt(i2));
                this.spans.removeAt(i2);
                int i4 = this.memoizedReadIndex;
                if (i4 > 0) {
                    this.memoizedReadIndex = i4 - 1;
                }
                i2 = i3;
            } else {
                return;
            }
        }
    }

    public final void HISPj7KHQ7(int i, C2114OoooOoO ooooOoO) {
        boolean z = false;
        if (this.memoizedReadIndex == -1) {
            C8253OooO0Oo.OooOOO0(this.spans.size() == 0);
            this.memoizedReadIndex = 0;
        }
        if (this.spans.size() > 0) {
            SparseArray<Object> sparseArray = this.spans;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i >= keyAt) {
                z = true;
            }
            C8253OooO0Oo.OooO0oo(z);
            if (keyAt == i) {
                R7N8DF4OVS r7n8df4ovs = this.removeCallback;
                SparseArray<Object> sparseArray2 = this.spans;
                r7n8df4ovs.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.spans.append(i, ooooOoO);
    }

    public final Object R7N8DF4OVS() {
        SparseArray<Object> sparseArray = this.spans;
        return sparseArray.valueAt(sparseArray.size() - 1);
    }

    public final void Wja3o2vx62() {
        for (int i = 0; i < this.spans.size(); i++) {
            this.removeCallback.accept(this.spans.valueAt(i));
        }
        this.memoizedReadIndex = -1;
        this.spans.clear();
    }

    public final boolean cWbN6pumKk() {
        return this.spans.size() == 0;
    }

    public final void eyd3OXAZgV(int i) {
        int size = this.spans.size() - 1;
        while (size >= 0 && i < this.spans.keyAt(size)) {
            this.removeCallback.accept(this.spans.valueAt(size));
            this.spans.removeAt(size);
            size--;
        }
        this.memoizedReadIndex = this.spans.size() > 0 ? Math.min(this.memoizedReadIndex, this.spans.size() - 1) : -1;
    }
}
