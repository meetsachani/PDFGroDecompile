package oOOO0O0O.oO00O;

import java.util.AbstractMap;
import java.util.Set;
import oOOO0O0O.OoooOo0.C0770HISPj7KHQ7;

/* renamed from: oOOO0O0O.oO00O.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7275eyd3OXAZgV extends AbstractMap implements Cloneable {
    private Object[] data;
    public int o0000OO0;

    /* JADX WARNING: type inference failed for: r0v0, types: [java.util.AbstractMap, oOOO0O0O.oO00O.eyd3OXAZgV] */
    public static C7275eyd3OXAZgV DxDJysLV5r() {
        return new AbstractMap();
    }

    public final int BsUTWEAMAI(Object obj) {
        int i = this.o0000OO0;
        Object[] objArr = this.data;
        int i2 = 0;
        while (i2 < (i << 1)) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 != null) {
                    i2 += 2;
                }
            } else if (!obj.equals(obj2)) {
                i2 += 2;
            }
            return i2;
        }
        return -2;
    }

    /* renamed from: HISPj7KHQ7 */
    public final C7275eyd3OXAZgV clone() {
        try {
            C7275eyd3OXAZgV eyd3oxazgv = (C7275eyd3OXAZgV) super.clone();
            Object[] objArr = this.data;
            if (objArr != null) {
                int length = objArr.length;
                Object[] objArr2 = new Object[length];
                eyd3oxazgv.data = objArr2;
                System.arraycopy(objArr, 0, objArr2, 0, length);
            }
            return eyd3oxazgv;
        } catch (CloneNotSupportedException unused) {
            return null;
        }
    }

    public final Object OyIbF7L6XB(int i, Object obj) {
        int i2 = this.o0000OO0;
        if (i < 0 || i >= i2) {
            throw new IndexOutOfBoundsException();
        }
        int i3 = (i << 1) + 1;
        Object obj2 = i3 < 0 ? null : this.data[i3];
        this.data[i3] = obj;
        return obj2;
    }

    public final Object R7N8DF4OVS(int i) {
        if (i < 0 || i >= this.o0000OO0) {
            return null;
        }
        return this.data[i << 1];
    }

    public final Object SJowARcXwM(int i) {
        int i2 = this.o0000OO0 << 1;
        if (i < 0 || i >= i2) {
            return null;
        }
        int i3 = i + 1;
        Object obj = i3 < 0 ? null : this.data[i3];
        Object[] objArr = this.data;
        int i4 = (i2 - i) - 2;
        if (i4 != 0) {
            System.arraycopy(objArr, i + 2, objArr, i, i4);
        }
        this.o0000OO0--;
        Object[] objArr2 = this.data;
        objArr2[i2 - 2] = null;
        objArr2[i2 - 1] = null;
        return obj;
    }

    public final Object cWbN6pumKk(int i) {
        int i2;
        if (i < 0 || i >= this.o0000OO0 || (i2 = (i << 1) + 1) < 0) {
            return null;
        }
        return this.data[i2];
    }

    public final void clear() {
        this.o0000OO0 = 0;
        this.data = null;
    }

    public final boolean containsKey(Object obj) {
        return -2 != BsUTWEAMAI(obj);
    }

    public final boolean containsValue(Object obj) {
        int i = this.o0000OO0;
        Object[] objArr = this.data;
        int i2 = 1;
        while (i2 < (i << 1)) {
            Object obj2 = objArr[i2];
            if (obj == null) {
                if (obj2 != null) {
                    i2 += 2;
                }
            } else if (!obj.equals(obj2)) {
                i2 += 2;
            }
            return true;
        }
        return false;
    }

    public final Set entrySet() {
        return new C0770HISPj7KHQ7(this, 1);
    }

    public final Object get(Object obj) {
        int BsUTWEAMAI = BsUTWEAMAI(obj) + 1;
        if (BsUTWEAMAI < 0) {
            return null;
        }
        return this.data[BsUTWEAMAI];
    }

    public final Object put(Object obj, Object obj2) {
        int BsUTWEAMAI = BsUTWEAMAI(obj) >> 1;
        if (BsUTWEAMAI == -1) {
            BsUTWEAMAI = this.o0000OO0;
        }
        if (BsUTWEAMAI >= 0) {
            int i = BsUTWEAMAI + 1;
            if (i >= 0) {
                Object[] objArr = this.data;
                int i2 = i << 1;
                int length = objArr == null ? 0 : objArr.length;
                Object obj3 = null;
                if (i2 > length) {
                    int i3 = (length / 2) * 3;
                    int i4 = i3 + 1;
                    if (i4 % 2 != 0) {
                        i4 = i3 + 2;
                    }
                    if (i4 >= i2) {
                        i2 = i4;
                    }
                    if (i2 == 0) {
                        this.data = null;
                    } else {
                        int i5 = this.o0000OO0;
                        if (i5 == 0 || i2 != objArr.length) {
                            Object[] objArr2 = new Object[i2];
                            this.data = objArr2;
                            if (i5 != 0) {
                                System.arraycopy(objArr, 0, objArr2, 0, i5 << 1);
                            }
                        }
                    }
                }
                int i6 = BsUTWEAMAI << 1;
                int i7 = i6 + 1;
                if (i7 >= 0) {
                    obj3 = this.data[i7];
                }
                Object[] objArr3 = this.data;
                objArr3[i6] = obj;
                objArr3[i7] = obj2;
                if (i > this.o0000OO0) {
                    this.o0000OO0 = i;
                }
                return obj3;
            }
            throw new IndexOutOfBoundsException();
        }
        throw new IndexOutOfBoundsException();
    }

    public final Object remove(Object obj) {
        return SJowARcXwM(BsUTWEAMAI(obj));
    }

    public final int size() {
        return this.o0000OO0;
    }
}
