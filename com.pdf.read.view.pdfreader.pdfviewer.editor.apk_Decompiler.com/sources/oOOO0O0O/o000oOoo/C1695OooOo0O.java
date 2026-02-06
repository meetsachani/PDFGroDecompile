package oOOO0O0O.o000oOoo;

import java.nio.charset.Charset;
import java.util.Arrays;
import java.util.Collection;
import java.util.RandomAccess;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

/* renamed from: oOOO0O0O.o000oOoo.OooOo0O  reason: case insensitive filesystem */
public final class C1695OooOo0O extends C1739eyd3OXAZgV implements RandomAccess, C1725Ooooo00 {
    private static final C1695OooOo0O EMPTY_LIST = new C1695OooOo0O(new float[0], 0, false);
    private float[] array;
    private int size;

    public C1695OooOo0O(float[] fArr, int i, boolean z) {
        super(z);
        this.array = fArr;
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
        float floatValue = ((Float) obj).floatValue();
        HISPj7KHQ7();
        if (i < 0 || i > (i2 = this.size)) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i, "Index:", ", Size:");
            OooOO0.append(this.size);
            throw new IndexOutOfBoundsException(OooOO0.toString());
        }
        float[] fArr = this.array;
        if (i2 < fArr.length) {
            System.arraycopy(fArr, i, fArr, i + 1, i2 - i);
        } else {
            float[] fArr2 = new float[C0810OooO0o.eyd3OXAZgV(i2, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            System.arraycopy(this.array, i, fArr2, i + 1, this.size - i);
            this.array = fArr2;
        }
        this.array[i] = floatValue;
        this.size++;
        this.modCount++;
    }

    public final boolean addAll(Collection collection) {
        HISPj7KHQ7();
        Charset charset = C1703OooOooo.HISPj7KHQ7;
        collection.getClass();
        if (!(collection instanceof C1695OooOo0O)) {
            return super.addAll(collection);
        }
        C1695OooOo0O oooOo0O = (C1695OooOo0O) collection;
        int i = oooOo0O.size;
        if (i == 0) {
            return false;
        }
        int i2 = this.size;
        if (Integer.MAX_VALUE - i2 >= i) {
            int i3 = i2 + i;
            float[] fArr = this.array;
            if (i3 > fArr.length) {
                this.array = Arrays.copyOf(fArr, i3);
            }
            System.arraycopy(oooOo0O.array, 0, this.array, this.size, oooOo0O.size);
            this.size = i3;
            this.modCount++;
            return true;
        }
        throw new OutOfMemoryError();
    }

    public final void addFloat(float f) {
        HISPj7KHQ7();
        int i = this.size;
        float[] fArr = this.array;
        if (i == fArr.length) {
            float[] fArr2 = new float[C0810OooO0o.eyd3OXAZgV(i, 3, 2, 1)];
            System.arraycopy(fArr, 0, fArr2, 0, i);
            this.array = fArr2;
        }
        float[] fArr3 = this.array;
        int i2 = this.size;
        this.size = i2 + 1;
        fArr3[i2] = f;
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) != -1;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (!(obj instanceof C1695OooOo0O)) {
            return super.equals(obj);
        }
        C1695OooOo0O oooOo0O = (C1695OooOo0O) obj;
        if (this.size != oooOo0O.size) {
            return false;
        }
        float[] fArr = oooOo0O.array;
        for (int i = 0; i < this.size; i++) {
            if (Float.floatToIntBits(this.array[i]) != Float.floatToIntBits(fArr[i])) {
                return false;
            }
        }
        return true;
    }

    public final Object get(int i) {
        return Float.valueOf(getFloat(i));
    }

    public final float getFloat(int i) {
        Wja3o2vx62(i);
        return this.array[i];
    }

    public final int hashCode() {
        int i = 1;
        for (int i2 = 0; i2 < this.size; i2++) {
            i = (i * 31) + Float.floatToIntBits(this.array[i2]);
        }
        return i;
    }

    public final int indexOf(Object obj) {
        if (!(obj instanceof Float)) {
            return -1;
        }
        float floatValue = ((Float) obj).floatValue();
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (this.array[i2] == floatValue) {
                return i2;
            }
        }
        return -1;
    }

    public final C1702OooOooO mutableCopyWithCapacity(int i) {
        if (i >= this.size) {
            return new C1695OooOo0O(Arrays.copyOf(this.array, i), this.size, true);
        }
        throw new IllegalArgumentException();
    }

    public final Object remove(int i) {
        HISPj7KHQ7();
        Wja3o2vx62(i);
        float[] fArr = this.array;
        float f = fArr[i];
        int i2 = this.size;
        if (i < i2 - 1) {
            System.arraycopy(fArr, i + 1, fArr, i, (i2 - i) - 1);
        }
        this.size--;
        this.modCount++;
        return Float.valueOf(f);
    }

    public final void removeRange(int i, int i2) {
        HISPj7KHQ7();
        if (i2 >= i) {
            float[] fArr = this.array;
            System.arraycopy(fArr, i2, fArr, i, this.size - i2);
            this.size -= i2 - i;
            this.modCount++;
            return;
        }
        throw new IndexOutOfBoundsException("toIndex < fromIndex");
    }

    public final Object set(int i, Object obj) {
        float floatValue = ((Float) obj).floatValue();
        HISPj7KHQ7();
        Wja3o2vx62(i);
        float[] fArr = this.array;
        float f = fArr[i];
        fArr[i] = floatValue;
        return Float.valueOf(f);
    }

    public final int size() {
        return this.size;
    }

    public final boolean add(Object obj) {
        addFloat(((Float) obj).floatValue());
        return true;
    }
}
