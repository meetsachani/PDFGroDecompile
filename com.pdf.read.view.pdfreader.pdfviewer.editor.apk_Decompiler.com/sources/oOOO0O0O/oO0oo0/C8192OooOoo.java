package oOOO0O0O.oO0oO0;

import java.util.Arrays;
import java.util.Iterator;
import java.util.RandomAccess;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oO0.OooOoo  reason: case insensitive filesystem */
public final class C8192OooOoo extends cWbN6pumKk implements RandomAccess {
    /* access modifiers changed from: private */
    @NotNull
    public final Object[] buffer;
    /* access modifiers changed from: private */
    public final int capacity;
    private int size;
    /* access modifiers changed from: private */
    public int startIndex;

    public C8192OooOoo(Object[] objArr, int i) {
        this.buffer = objArr;
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "ring buffer filled size should not be negative but it is ").toString());
        } else if (i <= objArr.length) {
            this.capacity = objArr.length;
            this.size = i;
        } else {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "ring buffer filled size: ", " cannot be larger than the buffer size: ");
            OooOO0.append(objArr.length);
            throw new IllegalArgumentException(OooOO0.toString().toString());
        }
    }

    public final void OooO00o(int i) {
        if (i < 0) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "n shouldn't be negative but it is ").toString());
        } else if (i > size()) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "n shouldn't be greater than the buffer size: n = ", ", size = ");
            OooOO0.append(size());
            throw new IllegalArgumentException(OooOO0.toString().toString());
        } else if (i > 0) {
            int i2 = this.startIndex;
            int i3 = this.capacity;
            int i4 = (i2 + i) % i3;
            if (i2 > i4) {
                C8179OooO0oO.o00O0O(i2, i3, (Object) null, this.buffer);
                C8179OooO0oO.o00O0O(0, i4, (Object) null, this.buffer);
            } else {
                C8179OooO0oO.o00O0O(i2, i4, (Object) null, this.buffer);
            }
            this.startIndex = i4;
            this.size = size() - i;
        }
    }

    public final void R7N8DF4OVS(Object obj) {
        if (!SJowARcXwM()) {
            this.buffer[(size() + this.startIndex) % this.capacity] = obj;
            this.size = size() + 1;
            return;
        }
        throw new IllegalStateException("ring buffer is full");
    }

    public final boolean SJowARcXwM() {
        return size() == this.capacity;
    }

    public final C8192OooOoo cWbN6pumKk(int i) {
        Object[] objArr;
        int i2 = this.capacity;
        int i3 = i2 + (i2 >> 1) + 1;
        if (i3 <= i) {
            i = i3;
        }
        if (this.startIndex == 0) {
            objArr = Arrays.copyOf(this.buffer, i);
            C8255OooO0o0.OooOO0o(objArr, "copyOf(...)");
        } else {
            objArr = toArray(new Object[i]);
        }
        return new C8192OooOoo(objArr, size());
    }

    public final Object get(int i) {
        eyd3OXAZgV eyd3oxazgv = cWbN6pumKk.Companion;
        int size2 = size();
        eyd3oxazgv.getClass();
        eyd3OXAZgV.HISPj7KHQ7(i, size2);
        return this.buffer[(this.startIndex + i) % this.capacity];
    }

    public final int getSize() {
        return this.size;
    }

    public final Iterator iterator() {
        return new C8193OooOoo0(this);
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        if (objArr.length < size()) {
            objArr = Arrays.copyOf(objArr, size());
            C8255OooO0o0.OooOO0o(objArr, "copyOf(...)");
        }
        int size2 = size();
        int i = this.startIndex;
        int i2 = 0;
        int i3 = 0;
        while (i3 < size2 && i < this.capacity) {
            objArr[i3] = this.buffer[i];
            i3++;
            i++;
        }
        while (i3 < size2) {
            objArr[i3] = this.buffer[i2];
            i3++;
            i2++;
        }
        C8368OooOo0o.OooooOO(size2, objArr);
        return objArr;
    }

    public final Object[] toArray() {
        return toArray(new Object[size()]);
    }
}
