package oOOO0O0O.o000oOoo;

import java.util.Arrays;
import java.util.RandomAccess;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooooO0  reason: case insensitive filesystem */
public final class C1727OooooO0 extends C1739eyd3OXAZgV implements RandomAccess {
    private static final C1727OooooO0 EMPTY_LIST = new C1727OooooO0(new Object[0], 0, false);
    private Object[] array;
    private int size;

    public C1727OooooO0(Object[] objArr, int i, boolean z) {
        super(z);
        this.array = objArr;
        this.size = i;
    }

    public static C1727OooooO0 Wja3o2vx62() {
        return EMPTY_LIST;
    }

    public final void DxDJysLV5r(int i) {
        if (i < 0 || i >= this.size) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
    }

    public final boolean add(Object obj) {
        HISPj7KHQ7();
        int i = this.size;
        Object[] objArr = this.array;
        if (i == objArr.length) {
            this.array = Arrays.copyOf(objArr, ((i * 3) / 2) + 1);
        }
        Object[] objArr2 = this.array;
        int i2 = this.size;
        this.size = i2 + 1;
        objArr2[i2] = obj;
        this.modCount++;
        return true;
    }

    public final Object get(int i) {
        DxDJysLV5r(i);
        return this.array[i];
    }

    public final C1702OooOooO mutableCopyWithCapacity(int i) {
        if (i >= this.size) {
            return new C1727OooooO0(Arrays.copyOf(this.array, i), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        DxDJysLV5r(i);
        Object[] objArr = this.array;
        Object obj = objArr[i];
        int i2 = this.size;
        if (i < i2 - 1) {
            System.arraycopy(objArr, i + 1, objArr, i, (i2 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return obj;
    }

    public final Object set(int i, Object obj) {
        HISPj7KHQ7();
        DxDJysLV5r(i);
        Object[] objArr = this.array;
        Object obj2 = objArr[i];
        objArr[i] = obj;
        this.modCount++;
        return obj2;
    }

    public final int size() {
        return this.size;
    }

    public final void add(int i, Object obj) {
        int i2;
        HISPj7KHQ7();
        if (i < 0 || i > (i2 = this.size)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        Object[] objArr = this.array;
        if (i2 < objArr.length) {
            System.arraycopy(objArr, i, objArr, i + 1, i2 - i);
        } else {
            Object[] objArr2 = new Object[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(objArr, 0, objArr2, 0, i);
            System.arraycopy(this.array, i, objArr2, i + 1, this.size - i);
            this.array = objArr2;
        }
        this.array[i] = obj;
        this.size++;
        this.modCount++;
    }
}
