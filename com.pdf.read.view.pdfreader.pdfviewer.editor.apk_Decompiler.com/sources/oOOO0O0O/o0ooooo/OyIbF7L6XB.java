package oOOO0O0O.o0ooOoO;

import java.util.NoSuchElementException;
import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class OyIbF7L6XB extends C3478HISPj7KHQ7 {
    private int height;
    private boolean isInRightEdge;
    private Object[] path;

    public OyIbF7L6XB(Object[] objArr, int i, int i2, int i3) {
        super(i, i2);
        this.height = i3;
        Object[] objArr2 = new Object[i3];
        this.path = objArr2;
        boolean z = i == i2;
        this.isInRightEdge = z;
        objArr2[0] = objArr;
        SJowARcXwM(i - (z ? 1 : 0), 1);
    }

    public final void OooO00o(int i) {
        int i2 = 0;
        while (DxDJysLV5r.OooOOOO(HISPj7KHQ7(), i2) == i) {
            i2 += 5;
        }
        if (i2 > 0) {
            SJowARcXwM(HISPj7KHQ7(), ((this.height - 1) - (i2 / 5)) + 1);
        }
    }

    public final void OooO0O0(Object[] objArr, int i, int i2, int i3) {
        BsUTWEAMAI(i);
        R7N8DF4OVS(i2);
        this.height = i3;
        if (this.path.length < i3) {
            this.path = new Object[i3];
        }
        boolean z = false;
        this.path[0] = objArr;
        if (i == i2) {
            z = true;
        }
        this.isInRightEdge = z;
        SJowARcXwM(i - (z ? 1 : 0), 1);
    }

    public final void SJowARcXwM(int i, int i2) {
        int i3 = (this.height - i2) * 5;
        while (i2 < this.height) {
            Object[] objArr = this.path;
            Object[] objArr2 = objArr[i2 - 1];
            C8255OooO0o0.OooOO0O(objArr2, "null cannot be cast to non-null type kotlin.Array<kotlin.Any?>");
            objArr[i2] = objArr2[DxDJysLV5r.OooOOOO(i, i3)];
            i3 -= 5;
            i2++;
        }
    }

    public final Object cWbN6pumKk() {
        Object obj = this.path[this.height - 1];
        C8255OooO0o0.OooOO0O(obj, "null cannot be cast to non-null type kotlin.Array<E of androidx.compose.runtime.external.kotlinx.collections.immutable.implementations.immutableList.TrieIterator>");
        return ((Object[]) obj)[HISPj7KHQ7() & 31];
    }

    public final Object next() {
        if (hasNext()) {
            Object cWbN6pumKk = cWbN6pumKk();
            BsUTWEAMAI(HISPj7KHQ7() + 1);
            if (HISPj7KHQ7() == DxDJysLV5r()) {
                this.isInRightEdge = true;
                return cWbN6pumKk;
            }
            OooO00o(0);
            return cWbN6pumKk;
        }
        throw new NoSuchElementException();
    }

    public final Object previous() {
        if (hasPrevious()) {
            BsUTWEAMAI(HISPj7KHQ7() - 1);
            if (this.isInRightEdge) {
                this.isInRightEdge = false;
                return cWbN6pumKk();
            }
            OooO00o(31);
            return cWbN6pumKk();
        }
        throw new NoSuchElementException();
    }
}
