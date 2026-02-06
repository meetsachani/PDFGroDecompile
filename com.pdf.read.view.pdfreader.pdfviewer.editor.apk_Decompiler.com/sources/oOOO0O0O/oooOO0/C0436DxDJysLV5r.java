package oOOO0O0O.OooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Set;

/* renamed from: oOOO0O0O.OooOo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C0436DxDJysLV5r implements Collection, Set {
    private static final int BASE_SIZE = 4;
    private static final int CACHE_SIZE = 10;
    private static final boolean DEBUG = false;
    private static final int[] INT = new int[0];
    private static final Object[] OBJECT = new Object[0];
    private static final String TAG = "ArraySet";
    private static Object[] sBaseCache;
    private static int sBaseCacheSize;
    private static Object[] sTwiceBaseCache;
    private static int sTwiceBaseCacheSize;
    private C0442OooO0Oo mCollections;
    private int[] mHashes = INT;
    public int o0000OO = 0;
    public Object[] o0000OO0 = OBJECT;

    public static void Wja3o2vx62(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (C0436DxDJysLV5r.class) {
                try {
                    if (sTwiceBaseCacheSize < 10) {
                        objArr[0] = sTwiceBaseCache;
                        objArr[1] = iArr;
                        while (true) {
                            i--;
                            if (i < 2) {
                                break;
                            }
                            objArr[i] = null;
                        }
                        sTwiceBaseCache = objArr;
                        sTwiceBaseCacheSize++;
                    }
                } catch (Throwable th) {
                    Class<C0436DxDJysLV5r> cls = C0436DxDJysLV5r.class;
                    throw th;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (C0436DxDJysLV5r.class) {
                try {
                    if (sBaseCacheSize < 10) {
                        objArr[0] = sBaseCache;
                        objArr[1] = iArr;
                        while (true) {
                            i--;
                            if (i < 2) {
                                break;
                            }
                            objArr[i] = null;
                        }
                        sBaseCache = objArr;
                        sBaseCacheSize++;
                    }
                } catch (Throwable th2) {
                    Class<C0436DxDJysLV5r> cls2 = C0436DxDJysLV5r.class;
                    throw th2;
                }
            }
        }
    }

    public final int BsUTWEAMAI() {
        int i = this.o0000OO;
        if (i == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C0435BsUTWEAMAI.HISPj7KHQ7(i, 0, this.mHashes);
        if (HISPj7KHQ7 < 0 || this.o0000OO0[HISPj7KHQ7] == null) {
            return HISPj7KHQ7;
        }
        int i2 = HISPj7KHQ7 + 1;
        while (i2 < i && this.mHashes[i2] == 0) {
            if (this.o0000OO0[i2] == null) {
                return i2;
            }
            i2++;
        }
        int i3 = HISPj7KHQ7 - 1;
        while (i3 >= 0 && this.mHashes[i3] == 0) {
            if (this.o0000OO0[i3] == null) {
                return i3;
            }
            i3--;
        }
        return i2;
    }

    public final int DxDJysLV5r(int i, Object obj) {
        int i2 = this.o0000OO;
        if (i2 == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C0435BsUTWEAMAI.HISPj7KHQ7(i2, i, this.mHashes);
        if (HISPj7KHQ7 < 0 || obj.equals(this.o0000OO0[HISPj7KHQ7])) {
            return HISPj7KHQ7;
        }
        int i3 = HISPj7KHQ7 + 1;
        while (i3 < i2 && this.mHashes[i3] == i) {
            if (obj.equals(this.o0000OO0[i3])) {
                return i3;
            }
            i3++;
        }
        int i4 = HISPj7KHQ7 - 1;
        while (i4 >= 0 && this.mHashes[i4] == i) {
            if (obj.equals(this.o0000OO0[i4])) {
                return i4;
            }
            i4--;
        }
        return i3;
    }

    public final void HISPj7KHQ7(int i) {
        if (i == 8) {
            synchronized (C0436DxDJysLV5r.class) {
                try {
                    Object[] objArr = sTwiceBaseCache;
                    if (objArr != null) {
                        this.o0000OO0 = objArr;
                        sTwiceBaseCache = (Object[]) objArr[0];
                        this.mHashes = (int[]) objArr[1];
                        objArr[1] = null;
                        objArr[0] = null;
                        sTwiceBaseCacheSize--;
                        return;
                    }
                } catch (Throwable th) {
                    Class<C0436DxDJysLV5r> cls = C0436DxDJysLV5r.class;
                    throw th;
                }
            }
        } else if (i == 4) {
            synchronized (C0436DxDJysLV5r.class) {
                try {
                    Object[] objArr2 = sBaseCache;
                    if (objArr2 != null) {
                        this.o0000OO0 = objArr2;
                        sBaseCache = (Object[]) objArr2[0];
                        this.mHashes = (int[]) objArr2[1];
                        objArr2[1] = null;
                        objArr2[0] = null;
                        sBaseCacheSize--;
                        return;
                    }
                } catch (Throwable th2) {
                    Class<C0436DxDJysLV5r> cls2 = C0436DxDJysLV5r.class;
                    throw th2;
                }
            }
        }
        this.mHashes = new int[i];
        this.o0000OO0 = new Object[i];
    }

    public final void R7N8DF4OVS(int i) {
        Object[] objArr = this.o0000OO0;
        Object obj = objArr[i];
        int i2 = this.o0000OO;
        if (i2 <= 1) {
            Wja3o2vx62(this.mHashes, objArr, i2);
            this.mHashes = INT;
            this.o0000OO0 = OBJECT;
            this.o0000OO = 0;
            return;
        }
        int[] iArr = this.mHashes;
        int i3 = 8;
        if (iArr.length <= 8 || i2 >= iArr.length / 3) {
            int i4 = i2 - 1;
            this.o0000OO = i4;
            if (i < i4) {
                int i5 = i + 1;
                System.arraycopy(iArr, i5, iArr, i, i4 - i);
                Object[] objArr2 = this.o0000OO0;
                System.arraycopy(objArr2, i5, objArr2, i, this.o0000OO - i);
            }
            this.o0000OO0[this.o0000OO] = null;
            return;
        }
        if (i2 > 8) {
            i3 = i2 + (i2 >> 1);
        }
        HISPj7KHQ7(i3);
        this.o0000OO--;
        if (i > 0) {
            System.arraycopy(iArr, 0, this.mHashes, 0, i);
            System.arraycopy(objArr, 0, this.o0000OO0, 0, i);
        }
        int i6 = this.o0000OO;
        if (i < i6) {
            int i7 = i + 1;
            System.arraycopy(iArr, i7, this.mHashes, i, i6 - i);
            System.arraycopy(objArr, i7, this.o0000OO0, i, this.o0000OO - i);
        }
    }

    public final boolean add(Object obj) {
        int i;
        int i2;
        if (obj == null) {
            i2 = BsUTWEAMAI();
            i = 0;
        } else {
            int hashCode = obj.hashCode();
            i = hashCode;
            i2 = DxDJysLV5r(hashCode, obj);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = this.o0000OO;
        int[] iArr = this.mHashes;
        if (i3 >= iArr.length) {
            int i4 = 8;
            if (i3 >= 8) {
                i4 = (i3 >> 1) + i3;
            } else if (i3 < 4) {
                i4 = 4;
            }
            Object[] objArr = this.o0000OO0;
            HISPj7KHQ7(i4);
            int[] iArr2 = this.mHashes;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.o0000OO0, 0, objArr.length);
            }
            Wja3o2vx62(iArr, objArr, this.o0000OO);
        }
        int i5 = this.o0000OO;
        if (i2 < i5) {
            int[] iArr3 = this.mHashes;
            int i6 = i2 + 1;
            System.arraycopy(iArr3, i2, iArr3, i6, i5 - i2);
            Object[] objArr2 = this.o0000OO0;
            System.arraycopy(objArr2, i2, objArr2, i6, this.o0000OO - i2);
        }
        this.mHashes[i2] = i;
        this.o0000OO0[i2] = obj;
        this.o0000OO++;
        return true;
    }

    public final boolean addAll(Collection collection) {
        int size = collection.size() + this.o0000OO;
        int[] iArr = this.mHashes;
        boolean z = false;
        if (iArr.length < size) {
            Object[] objArr = this.o0000OO0;
            HISPj7KHQ7(size);
            int i = this.o0000OO;
            if (i > 0) {
                System.arraycopy(iArr, 0, this.mHashes, 0, i);
                System.arraycopy(objArr, 0, this.o0000OO0, 0, this.o0000OO);
            }
            Wja3o2vx62(iArr, objArr, this.o0000OO);
        }
        for (Object add : collection) {
            z |= add(add);
        }
        return z;
    }

    public final void clear() {
        int i = this.o0000OO;
        if (i != 0) {
            Wja3o2vx62(this.mHashes, this.o0000OO0, i);
            this.mHashes = INT;
            this.o0000OO0 = OBJECT;
            this.o0000OO = 0;
        }
    }

    public final boolean contains(Object obj) {
        return indexOf(obj) >= 0;
    }

    public final boolean containsAll(Collection collection) {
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
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (this.o0000OO != set.size()) {
                return false;
            }
            int i = 0;
            while (i < this.o0000OO) {
                try {
                    if (!set.contains(this.o0000OO0[i])) {
                        return false;
                    }
                    i++;
                } catch (ClassCastException | NullPointerException unused) {
                }
            }
            return true;
        }
        return false;
    }

    public final int hashCode() {
        int[] iArr = this.mHashes;
        int i = this.o0000OO;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public final int indexOf(Object obj) {
        return obj == null ? BsUTWEAMAI() : DxDJysLV5r(obj.hashCode(), obj);
    }

    public final boolean isEmpty() {
        return this.o0000OO <= 0;
    }

    public final Iterator iterator() {
        if (this.mCollections == null) {
            this.mCollections = new C0452eyd3OXAZgV(this);
        }
        C0442OooO0Oo oooO0Oo = this.mCollections;
        if (oooO0Oo.Wja3o2vx62 == null) {
            oooO0Oo.Wja3o2vx62 = new C0439OooO00o(oooO0Oo, 1);
        }
        return oooO0Oo.Wja3o2vx62.iterator();
    }

    public final boolean remove(Object obj) {
        int indexOf = indexOf(obj);
        if (indexOf < 0) {
            return false;
        }
        R7N8DF4OVS(indexOf);
        return true;
    }

    public final boolean removeAll(Collection collection) {
        boolean z = false;
        for (Object remove : collection) {
            z |= remove(remove);
        }
        return z;
    }

    public final boolean retainAll(Collection collection) {
        boolean z = false;
        for (int i = this.o0000OO - 1; i >= 0; i--) {
            if (!collection.contains(this.o0000OO0[i])) {
                R7N8DF4OVS(i);
                z = true;
            }
        }
        return z;
    }

    public final int size() {
        return this.o0000OO;
    }

    public final Object[] toArray() {
        int i = this.o0000OO;
        Object[] objArr = new Object[i];
        System.arraycopy(this.o0000OO0, 0, objArr, 0, i);
        return objArr;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.o0000OO * 14);
        sb.append('{');
        for (int i = 0; i < this.o0000OO; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object obj = this.o0000OO0[i];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public final Object[] toArray(Object[] objArr) {
        if (objArr.length < this.o0000OO) {
            objArr = (Object[]) Array.newInstance(objArr.getClass().getComponentType(), this.o0000OO);
        }
        System.arraycopy(this.o0000OO0, 0, objArr, 0, this.o0000OO);
        int length = objArr.length;
        int i = this.o0000OO;
        if (length > i) {
            objArr[i] = null;
        }
        return objArr;
    }
}
