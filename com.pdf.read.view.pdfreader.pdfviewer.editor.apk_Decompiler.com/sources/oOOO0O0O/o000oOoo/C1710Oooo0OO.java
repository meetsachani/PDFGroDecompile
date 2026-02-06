package oOOO0O0O.o000oOoo;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.Oooo0OO  reason: case insensitive filesystem */
public final class C1710Oooo0OO extends C1739eyd3OXAZgV implements RandomAccess, C1725Ooooo00 {
    private static final C1710Oooo0OO EMPTY_LIST = new C1710Oooo0OO(new long[0], 0, false);
    private long[] array;
    private int size;

    public C1710Oooo0OO(long[] jArr, int i, boolean z) {
        super(z);
        this.array = jArr;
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
        long longValue = ((Long) obj).longValue();
        HISPj7KHQ7();
        if (i < 0 || i > (i2 = this.size)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        long[] jArr = this.array;
        if (i2 < jArr.length) {
            System.arraycopy(jArr, i, jArr, i + 1, i2 - i);
        } else {
            long[] jArr2 = new long[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            System.arraycopy(this.array, i, jArr2, i + 1, this.size - i);
            this.array = jArr2;
        }
        this.array[i] = longValue;
        this.size++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        HISPj7KHQ7();
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        collection.getClass();
        if (!(collection instanceof C1710Oooo0OO)) {
            return super.addAll(collection);
        }
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) collection;
        int i = oooo0OO.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            long[] jArr = this.array;
            if (i3 > jArr.length) {
                this.array = Arrays.copyOf(jArr, i3);
            }
            System.arraycopy(oooo0OO.array, 0, this.array, this.size, oooo0OO.size);
            this.size = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void addLong(long j) {
        HISPj7KHQ7();
        int i = this.size;
        long[] jArr = this.array;
        if (i == jArr.length) {
            long[] jArr2 = new long[C0810OooO0o.eyd3OXAZgV(i, 3, 2, 1)];
            System.arraycopy(jArr, 0, jArr2, 0, i);
            this.array = jArr2;
        }
        long[] jArr3 = this.array;
        int i2 = this.size;
        this.size = i2 + 1;
        jArr3[i2] = j;
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1710Oooo0OO)) {
            return super.equals(obj);
        }
        C1710Oooo0OO oooo0OO = (C1710Oooo0OO) obj;
        if (this.size != oooo0OO.size) {
            return false;
        }
        long[] jArr = oooo0OO.array;
        for (int i = 0; i < this.size; i++) {
            if (this.array[i] != jArr[i]) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return Long.valueOf(getLong(i));
    }

    public final long getLong(int i) {
        Wja3o2vx62(i);
        return this.array[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            i = (i * 31) + C1703OooOooo.Wja3o2vx62(this.array[i2]);
        }
        return i;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Long)) {
            return -1;
        }
        long longValue = ((Long) obj).longValue();
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.array[i2] == longValue) {
                return i2;
            }
        }
        return -1;
    }

    public final C1702OooOooO mutableCopyWithCapacity(int i) {
        if (i >= this.size) {
            return new C1710Oooo0OO(Arrays.copyOf(this.array, i), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        Wja3o2vx62(i);
        long[] jArr = this.array;
        long j = jArr[i];
        int i2 = this.size;
        if (i < i2 - 1) {
            System.arraycopy(jArr, i + 1, jArr, i, (i2 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return Long.valueOf(j);
    }

    public final void removeRange(int i, int i2) {
        HISPj7KHQ7();
        if (i2 >= i) {
            long[] jArr = this.array;
            System.arraycopy(jArr, i2, jArr, i, this.size - i2);
            this.size -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i, Object obj) {
        long longValue = ((Long) obj).longValue();
        HISPj7KHQ7();
        Wja3o2vx62(i);
        long[] jArr = this.array;
        long j = jArr[i];
        jArr[i] = longValue;
        return Long.valueOf(j);
    }

    public final int size() {
        return this.size;
    }

    public final boolean add(Object obj) {
        addLong(((Long) obj).longValue());
        return true;
    }
}
