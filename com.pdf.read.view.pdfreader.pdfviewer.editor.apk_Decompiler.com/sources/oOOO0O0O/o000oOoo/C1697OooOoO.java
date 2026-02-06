package oOOO0O0O.o000oOoo;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooOoO  reason: case insensitive filesystem */
public final class C1697OooOoO extends C1739eyd3OXAZgV implements RandomAccess, C1725Ooooo00 {
    private static final C1697OooOoO EMPTY_LIST = new C1697OooOoO(new int[0], 0, false);
    private int[] array;
    private int size;

    public C1697OooOoO(int[] iArr, int i, boolean z) {
        super(z);
        this.array = iArr;
        this.size = i;
    }

    public final void Wja3o2vx62(int i) {
        if (i < 0 || i >= this.size) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
    }

    public final void add(int i, Object obj) {
        int i2;
        int intValue = ((Integer) obj).intValue();
        HISPj7KHQ7();
        if (i < 0 || i > (i2 = this.size)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        int[] iArr = this.array;
        if (i2 < iArr.length) {
            System.arraycopy(iArr, i, iArr, i + 1, i2 - i);
        } else {
            int[] iArr2 = new int[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i);
            System.arraycopy(this.array, i, iArr2, i + 1, this.size - i);
            this.array = iArr2;
        }
        this.array[i] = intValue;
        this.size++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        HISPj7KHQ7();
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        collection.getClass();
        if (!(collection instanceof C1697OooOoO)) {
            return super.addAll(collection);
        }
        C1697OooOoO oooOoO = (C1697OooOoO) collection;
        int i = oooOoO.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            int[] iArr = this.array;
            if (i3 > iArr.length) {
                this.array = Arrays.copyOf(iArr, i3);
            }
            System.arraycopy(oooOoO.array, 0, this.array, this.size, oooOoO.size);
            this.size = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void addInt(int i) {
        HISPj7KHQ7();
        int i2 = this.size;
        int[] iArr = this.array;
        if (i2 == iArr.length) {
            int[] iArr2 = new int[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(iArr, 0, iArr2, 0, i2);
            this.array = iArr2;
        }
        int[] iArr3 = this.array;
        int i3 = this.size;
        this.size = i3 + 1;
        iArr3[i3] = i;
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1697OooOoO)) {
            return super.equals(obj);
        }
        C1697OooOoO oooOoO = (C1697OooOoO) obj;
        if (this.size != oooOoO.size) {
            return false;
        }
        int[] iArr = oooOoO.array;
        for (int i = 0; i < this.size; i++) {
            if (this.array[i] != iArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return Integer.valueOf(getInt(i));
    }

    public final int getInt(int i) {
        Wja3o2vx62(i);
        return this.array[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            i = (i * 31) + this.array[i2];
        }
        return i;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Integer)) {
            return -1;
        }
        int intValue = ((Integer) obj).intValue();
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.array[i2] == intValue) {
                return i2;
            }
        }
        return -1;
    }

    public final C1702OooOooO mutableCopyWithCapacity(int i) {
        if (i >= this.size) {
            return new C1697OooOoO(Arrays.copyOf(this.array, i), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        Wja3o2vx62(i);
        int[] iArr = this.array;
        int i2 = iArr[i];
        int i3 = this.size;
        if (i < i3 - 1) {
            System.arraycopy(iArr, i + 1, iArr, i, (i3 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return Integer.valueOf(i2);
    }

    public final void removeRange(int i, int i2) {
        HISPj7KHQ7();
        if (i2 >= i) {
            int[] iArr = this.array;
            System.arraycopy(iArr, i2, iArr, i, this.size - i2);
            this.size -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i, Object obj) {
        int intValue = ((Integer) obj).intValue();
        HISPj7KHQ7();
        Wja3o2vx62(i);
        int[] iArr = this.array;
        int i2 = iArr[i];
        iArr[i] = intValue;
        return Integer.valueOf(i2);
    }

    public final int size() {
        return this.size;
    }

    public final boolean add(Object obj) {
        addInt(((Integer) obj).intValue());
        return true;
    }
}
