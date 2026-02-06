package oOOO0O0O.o000oOoo;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooOOO0  reason: case insensitive filesystem */
public final class C1686OooOOO0 extends C1739eyd3OXAZgV implements RandomAccess, C1725Ooooo00 {
    private static final C1686OooOOO0 EMPTY_LIST = new C1686OooOOO0(new double[0], 0, false);
    private double[] array;
    private int size;

    public C1686OooOOO0(double[] dArr, int i, boolean z) {
        super(z);
        this.array = dArr;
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
        double doubleValue = ((Double) obj).doubleValue();
        HISPj7KHQ7();
        if (i < 0 || i > (i2 = this.size)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        double[] dArr = this.array;
        if (i2 < dArr.length) {
            System.arraycopy(dArr, i, dArr, i + 1, i2 - i);
        } else {
            double[] dArr2 = new double[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            System.arraycopy(this.array, i, dArr2, i + 1, this.size - i);
            this.array = dArr2;
        }
        this.array[i] = doubleValue;
        this.size++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        HISPj7KHQ7();
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        collection.getClass();
        if (!(collection instanceof C1686OooOOO0)) {
            return super.addAll(collection);
        }
        C1686OooOOO0 oooOOO0 = (C1686OooOOO0) collection;
        int i = oooOOO0.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            double[] dArr = this.array;
            if (i3 > dArr.length) {
                this.array = Arrays.copyOf(dArr, i3);
            }
            System.arraycopy(oooOOO0.array, 0, this.array, this.size, oooOOO0.size);
            this.size = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void addDouble(double d) {
        HISPj7KHQ7();
        int i = this.size;
        double[] dArr = this.array;
        if (i == dArr.length) {
            double[] dArr2 = new double[C0810OooO0o.eyd3OXAZgV(i, 3, 2, 1)];
            System.arraycopy(dArr, 0, dArr2, 0, i);
            this.array = dArr2;
        }
        double[] dArr3 = this.array;
        int i2 = this.size;
        this.size = i2 + 1;
        dArr3[i2] = d;
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1686OooOOO0)) {
            return super.equals(obj);
        }
        C1686OooOOO0 oooOOO0 = (C1686OooOOO0) obj;
        if (this.size != oooOOO0.size) {
            return false;
        }
        double[] dArr = oooOOO0.array;
        for (int i = 0; i < this.size; i++) {
            if (Double.doubleToLongBits(this.array[i]) != Double.doubleToLongBits(dArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return Double.valueOf(getDouble(i));
    }

    public final double getDouble(int i) {
        Wja3o2vx62(i);
        return this.array[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            i = (i * 31) + C1703OooOooo.Wja3o2vx62(Double.doubleToLongBits(this.array[i2]));
        }
        return i;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Double)) {
            return -1;
        }
        double doubleValue = ((Double) obj).doubleValue();
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.array[i2] == doubleValue) {
                return i2;
            }
        }
        return -1;
    }

    public final C1702OooOooO mutableCopyWithCapacity(int i) {
        if (i >= this.size) {
            return new C1686OooOOO0(Arrays.copyOf(this.array, i), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        Wja3o2vx62(i);
        double[] dArr = this.array;
        double d = dArr[i];
        int i2 = this.size;
        if (i < i2 - 1) {
            System.arraycopy(dArr, i + 1, dArr, i, (i2 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return Double.valueOf(d);
    }

    public final void removeRange(int i, int i2) {
        HISPj7KHQ7();
        if (i2 >= i) {
            double[] dArr = this.array;
            System.arraycopy(dArr, i2, dArr, i, this.size - i2);
            this.size -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i, Object obj) {
        double doubleValue = ((Double) obj).doubleValue();
        HISPj7KHQ7();
        Wja3o2vx62(i);
        double[] dArr = this.array;
        double d = dArr[i];
        dArr[i] = doubleValue;
        return Double.valueOf(d);
    }

    public final int size() {
        return this.size;
    }

    public final boolean add(Object obj) {
        addDouble(((Double) obj).doubleValue());
        return true;
    }
}
