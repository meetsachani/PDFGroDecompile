package oOOO0O0O.o0Oo0;

import android.util.SparseArray;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOoOo.C4430OooOo0;
import oOOO0O0O.o0Oo0Oo.cWbN6pumKk;

/* renamed from: oOOO0O0O.o0Oo0.OoooooO  reason: case insensitive filesystem */
public final class C4551OoooooO {
    private int memoizedReadIndex;
    private final cWbN6pumKk removeCallback;
    private final SparseArray<Object> spans = new SparseArray<>();

    public C4551OoooooO(C4430OooOo0 oooOo0) {
        this.removeCallback = oooOo0;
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

    public final void HISPj7KHQ7(int i, o000oOoO o000oooo) {
        boolean z = false;
        if (this.memoizedReadIndex == -1) {
            C3607eyd3OXAZgV.OooO0Oo(this.spans.size() == 0);
            this.memoizedReadIndex = 0;
        }
        if (this.spans.size() > 0) {
            SparseArray<Object> sparseArray = this.spans;
            int keyAt = sparseArray.keyAt(sparseArray.size() - 1);
            if (i >= keyAt) {
                z = true;
            }
            C3607eyd3OXAZgV.OooO00o(z);
            if (keyAt == i) {
                cWbN6pumKk cwbn6pumkk = this.removeCallback;
                SparseArray<Object> sparseArray2 = this.spans;
                cwbn6pumkk.accept(sparseArray2.valueAt(sparseArray2.size() - 1));
            }
        }
        this.spans.append(i, o000oooo);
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
