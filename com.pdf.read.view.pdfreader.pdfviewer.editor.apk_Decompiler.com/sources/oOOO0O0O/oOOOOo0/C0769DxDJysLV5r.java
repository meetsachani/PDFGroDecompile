package oOOO0O0O.OoooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.ConcurrentModificationException;
import java.util.Iterator;
import java.util.Set;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0o.C8272R7N8DF4OVS;
import oOOO0O0O.oO0oOO0o.C8273Wja3o2vx62;

/* renamed from: oOOO0O0O.OoooOo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0769DxDJysLV5r implements Collection, Set, C8273Wja3o2vx62, C8272R7N8DF4OVS {
    private int _size;
    private Object[] array = C0799HISPj7KHQ7.eyd3OXAZgV;
    private int[] hashes = C0799HISPj7KHQ7.HISPj7KHQ7;

    public C0769DxDJysLV5r(int i) {
        if (i > 0) {
            HISPj7KHQ7.OooO0oo(this, i);
        }
    }

    public final int BsUTWEAMAI() {
        return this._size;
    }

    public final int[] DxDJysLV5r() {
        return this.hashes;
    }

    public final Object[] HISPj7KHQ7() {
        return this.array;
    }

    public final Object OooO00o(int i) {
        return this.array[i];
    }

    public final Object R7N8DF4OVS(int i) {
        int i2 = this._size;
        Object[] objArr = this.array;
        Object obj = objArr[i];
        if (i2 <= 1) {
            clear();
        } else {
            int i3 = i2 - 1;
            int[] iArr = this.hashes;
            int i4 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i3) {
                    int i5 = i + 1;
                    C8179OooO0oO.OooooO0(i, i5, i2, iArr, iArr);
                    Object[] objArr2 = this.array;
                    C8179OooO0oO.Oooooo0(objArr2, i, objArr2, i5, i2);
                }
                this.array[i3] = null;
            } else {
                if (i2 > 8) {
                    i4 = i2 + (i2 >> 1);
                }
                HISPj7KHQ7.OooO0oo(this, i4);
                if (i > 0) {
                    C8179OooO0oO.Oooooo(i, 6, iArr, this.hashes);
                    C8179OooO0oO.OoooooO(objArr, 0, this.array, i, 6);
                }
                if (i < i3) {
                    int i6 = i + 1;
                    C8179OooO0oO.OooooO0(i, i6, i2, iArr, this.hashes);
                    C8179OooO0oO.Oooooo0(objArr, i, this.array, i6, i2);
                }
            }
            if (i2 == this._size) {
                this._size = i3;
            } else {
                throw new ConcurrentModificationException();
            }
        }
        return obj;
    }

    public final void SJowARcXwM(int[] iArr) {
        this.hashes = iArr;
    }

    public final boolean add(Object obj) {
        int i;
        int i2;
        int i3 = this._size;
        if (obj == null) {
            i2 = HISPj7KHQ7.OooOOoo(this, (Object) null, 0);
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            i2 = HISPj7KHQ7.OooOOoo(this, obj, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i4 = ~i2;
        int[] iArr = this.hashes;
        if (i3 >= iArr.length) {
            int i5 = 8;
            if (i3 >= 8) {
                i5 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.array;
            HISPj7KHQ7.OooO0oo(this, i5);
            if (i3 == this._size) {
                int[] iArr2 = this.hashes;
                if (!(iArr2.length == 0)) {
                    C8179OooO0oO.Oooooo(iArr.length, 6, iArr, iArr2);
                    C8179OooO0oO.OoooooO(objArr, 0, this.array, objArr.length, 6);
                }
            } else {
                throw new ConcurrentModificationException();
            }
        }
        if (i4 < i3) {
            int[] iArr3 = this.hashes;
            int i6 = i4 + 1;
            C8179OooO0oO.OooooO0(i6, i4, i3, iArr3, iArr3);
            Object[] objArr2 = this.array;
            C8179OooO0oO.Oooooo0(objArr2, i6, objArr2, i4, i3);
        }
        int i7 = this._size;
        if (i3 == i7) {
            int[] iArr4 = this.hashes;
            if (i4 < iArr4.length) {
                iArr4[i4] = i;
                this.array[i4] = obj;
                this._size = i7 + 1;
                return true;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final boolean addAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        int size = collection.size() + this._size;
        int i = this._size;
        int[] iArr = this.hashes;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.array;
            HISPj7KHQ7.OooO0oo(this, size);
            int i2 = this._size;
            if (i2 > 0) {
                C8179OooO0oO.Oooooo(i2, 6, iArr, this.hashes);
                C8179OooO0oO.OoooooO(objArr, 0, this.array, this._size, 6);
            }
        }
        if (this._size == i) {
            for (Object add : collection) {
                z |= add(add);
            }
            return z;
        }
        throw new ConcurrentModificationException();
    }

    public final void cWbN6pumKk(Object[] objArr) {
        this.array = objArr;
    }

    public final void clear() {
        if (this._size != 0) {
            this.hashes = C0799HISPj7KHQ7.HISPj7KHQ7;
            this.array = C0799HISPj7KHQ7.eyd3OXAZgV;
            this._size = 0;
        }
        if (this._size != 0) {
            throw new ConcurrentModificationException();
        }
    }

    public final boolean contains(Object obj) {
        return (obj == null ? HISPj7KHQ7.OooOOoo(this, (Object) null, 0) : HISPj7KHQ7.OooOOoo(this, obj, obj.hashCode())) >= 0;
    }

    public final boolean containsAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if ((obj instanceof Set) && this._size == ((Set) obj).size()) {
            try {
                int i = this._size;
                int i2 = 0;
                while (i2 < i) {
                    if (((Set) obj).contains(this.array[i2])) {
                        i2++;
                    }
                }
                return true;
            } catch (ClassCastException | NullPointerException unused) {
            }
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.hashes;
        int i = this._size;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public final boolean isEmpty() {
        return this._size <= 0;
    }

    public final Iterator iterator() {
        return new C0796Wja3o2vx62(this);
    }

    public final boolean remove(Object obj) {
        int OooOOoo = obj == null ? HISPj7KHQ7.OooOOoo(this, (Object) null, 0) : HISPj7KHQ7.OooOOoo(this, obj, obj.hashCode());
        if (OooOOoo < 0) {
            return false;
        }
        R7N8DF4OVS(OooOOoo);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        boolean z = false;
        for (Object remove : collection) {
            z |= remove(remove);
        }
        return z;
    }

    public final boolean retainAll(Collection collection) {
        C8255OooO0o0.OooOOO0(collection, "elements");
        boolean z = false;
        for (int i = this._size - 1; -1 < i; i--) {
            if (!OooOO0.o00000(collection, this.array[i])) {
                R7N8DF4OVS(i);
                z = true;
            }
        }
        return z;
    }

    public final int size() {
        return this._size;
    }

    public final Object[] toArray() {
        return C8179OooO0oO.ooOO(this.array, 0, this._size);
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this._size * 14);
        sb.append('{');
        int i = this._size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object obj = this.array[i2];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public final Object[] toArray(Object[] objArr) {
        C8255OooO0o0.OooOOO0(objArr, "array");
        int i = this._size;
        if (objArr.length < i) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), i);
        } else if (objArr.length > i) {
            objArr[i] = null;
        }
        C8179OooO0oO.Oooooo0(this.array, 0, objArr, 0, this._size);
        return objArr;
    }
}
