package com.bytedance.adsdk.vDE;

import com.applovin.impl.sdk.utils.JsonUtils;
import java.lang.reflect.Array;
import java.util.Collection;
import java.util.Iterator;
import java.util.Map;
import java.util.Set;

public final class Is<E> implements Collection<E>, Set<E> {
    private static int Da;
    private static final Object[] EM = new Object[0];
    private static final int[] Eq = new int[0];
    private static Object[] bTR;
    private static Object[] eV;
    private static int rJU;
    Object[] Is;
    private int[] VH;
    private sWS<E, E> nO;
    int vDE;

    public Is() {
        this(0);
    }

    private void EM(int i) {
        if (i == 8) {
            synchronized (Is.class) {
                Object[] objArr = bTR;
                if (objArr != null) {
                    this.Is = objArr;
                    bTR = (Object[]) objArr[0];
                    this.VH = (int[]) objArr[1];
                    objArr[1] = null;
                    objArr[0] = null;
                    Da--;
                    return;
                }
            }
        } else if (i == 4) {
            synchronized (Is.class) {
                Object[] objArr2 = eV;
                if (objArr2 != null) {
                    this.Is = objArr2;
                    eV = (Object[]) objArr2[0];
                    this.VH = (int[]) objArr2[1];
                    objArr2[1] = null;
                    objArr2[0] = null;
                    rJU--;
                    return;
                }
            }
        }
        this.VH = new int[i];
        this.Is = new Object[i];
    }

    private int Is(Object obj, int i) {
        int i2 = this.vDE;
        if (i2 == 0) {
            return -1;
        }
        int Is2 = vDE.Is(this.VH, i2, i);
        if (Is2 < 0 || obj.equals(this.Is[Is2])) {
            return Is2;
        }
        int i3 = Is2 + 1;
        while (i3 < i2 && this.VH[i3] == i) {
            if (obj.equals(this.Is[i3])) {
                return i3;
            }
            i3++;
        }
        int i4 = Is2 - 1;
        while (i4 >= 0 && this.VH[i4] == i) {
            if (obj.equals(this.Is[i4])) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public E Eq(int i) {
        E[] eArr = this.Is;
        E e = eArr[i];
        int i2 = this.vDE;
        if (i2 <= 1) {
            Is(this.VH, eArr, i2);
            this.VH = Eq;
            this.Is = EM;
            this.vDE = 0;
        } else {
            int[] iArr = this.VH;
            int i3 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                int i4 = i2 - 1;
                this.vDE = i4;
                if (i < i4) {
                    int i5 = i + 1;
                    System.arraycopy(iArr, i5, iArr, i, i4 - i);
                    Object[] objArr = this.Is;
                    System.arraycopy(objArr, i5, objArr, i, this.vDE - i);
                }
                this.Is[this.vDE] = null;
            } else {
                if (i2 > 8) {
                    i3 = i2 + (i2 >> 1);
                }
                EM(i3);
                this.vDE--;
                if (i > 0) {
                    System.arraycopy(iArr, 0, this.VH, 0, i);
                    System.arraycopy(eArr, 0, this.Is, 0, i);
                }
                int i6 = this.vDE;
                if (i < i6) {
                    int i7 = i + 1;
                    System.arraycopy(iArr, i7, this.VH, i, i6 - i);
                    System.arraycopy(eArr, i7, this.Is, i, this.vDE - i);
                }
            }
        }
        return e;
    }

    public boolean add(E e) {
        int i;
        int i2;
        if (e == null) {
            i2 = Is();
            i = 0;
        } else {
            int hashCode = e.hashCode();
            i = hashCode;
            i2 = Is(e, hashCode);
        }
        if (i2 >= 0) {
            return false;
        }
        int i3 = ~i2;
        int i4 = this.vDE;
        int[] iArr = this.VH;
        if (i4 >= iArr.length) {
            int i5 = 8;
            if (i4 >= 8) {
                i5 = (i4 >> 1) + i4;
            } else if (i4 < 4) {
                i5 = 4;
            }
            Object[] objArr = this.Is;
            EM(i5);
            int[] iArr2 = this.VH;
            if (iArr2.length > 0) {
                System.arraycopy(iArr, 0, iArr2, 0, iArr.length);
                System.arraycopy(objArr, 0, this.Is, 0, objArr.length);
            }
            Is(iArr, objArr, this.vDE);
        }
        int i6 = this.vDE;
        if (i3 < i6) {
            int[] iArr3 = this.VH;
            int i7 = i3 + 1;
            System.arraycopy(iArr3, i3, iArr3, i7, i6 - i3);
            Object[] objArr2 = this.Is;
            System.arraycopy(objArr2, i3, objArr2, i7, this.vDE - i3);
        }
        this.VH[i3] = i;
        this.Is[i3] = e;
        this.vDE++;
        return true;
    }

    public boolean addAll(Collection<? extends E> collection) {
        Is(collection.size() + this.vDE);
        boolean z = false;
        for (Object add : collection) {
            z |= add(add);
        }
        return z;
    }

    public void clear() {
        int i = this.vDE;
        if (i != 0) {
            Is(this.VH, this.Is, i);
            this.VH = Eq;
            this.Is = EM;
            this.vDE = 0;
        }
    }

    public boolean contains(Object obj) {
        return Is(obj) >= 0;
    }

    public boolean containsAll(Collection<?> collection) {
        for (Object contains : collection) {
            if (!contains(contains)) {
                return false;
            }
        }
        return true;
    }

    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        if (obj instanceof Set) {
            Set set = (Set) obj;
            if (size() != set.size()) {
                return false;
            }
            int i = 0;
            while (i < this.vDE) {
                try {
                    if (!set.contains(vDE(i))) {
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

    public int hashCode() {
        int[] iArr = this.VH;
        int i = this.vDE;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            i2 += iArr[i3];
        }
        return i2;
    }

    public boolean isEmpty() {
        return this.vDE <= 0;
    }

    public Iterator<E> iterator() {
        return vDE().EM().iterator();
    }

    public boolean remove(Object obj) {
        int Is2 = Is(obj);
        if (Is2 < 0) {
            return false;
        }
        Eq(Is2);
        return true;
    }

    public boolean removeAll(Collection<?> collection) {
        boolean z = false;
        for (Object remove : collection) {
            z |= remove(remove);
        }
        return z;
    }

    public boolean retainAll(Collection<?> collection) {
        boolean z = false;
        for (int i = this.vDE - 1; i >= 0; i--) {
            if (!collection.contains(this.Is[i])) {
                Eq(i);
                z = true;
            }
        }
        return z;
    }

    public int size() {
        return this.vDE;
    }

    public Object[] toArray() {
        int i = this.vDE;
        Object[] objArr = new Object[i];
        System.arraycopy(this.Is, 0, objArr, 0, i);
        return objArr;
    }

    public String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.vDE * 14);
        sb.append('{');
        for (int i = 0; i < this.vDE; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            Object vDE2 = vDE(i);
            if (vDE2 != this) {
                sb.append(vDE2);
            } else {
                sb.append("(this Set)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public E vDE(int i) {
        return this.Is[i];
    }

    public Is(int i) {
        if (i == 0) {
            this.VH = Eq;
            this.Is = EM;
        } else {
            EM(i);
        }
        this.vDE = 0;
    }

    private sWS<E, E> vDE() {
        if (this.nO == null) {
            this.nO = new sWS<E, E>() {
                public void Eq() {
                    Is.this.clear();
                }

                public int Is() {
                    return Is.this.vDE;
                }

                public Map<E, E> vDE() {
                    throw new UnsupportedOperationException("not a map");
                }

                public Object Is(int i, int i2) {
                    return Is.this.Is[i];
                }

                public int Is(Object obj) {
                    return Is.this.Is(obj);
                }

                public void Is(int i) {
                    Is.this.Eq(i);
                }
            };
        }
        return this.nO;
    }

    public <T> T[] toArray(T[] tArr) {
        if (tArr.length < this.vDE) {
            tArr = (Object[]) Array.newInstance(tArr.getClass().getComponentType(), this.vDE);
        }
        System.arraycopy(this.Is, 0, tArr, 0, this.vDE);
        int length = tArr.length;
        int i = this.vDE;
        if (length > i) {
            tArr[i] = null;
        }
        return tArr;
    }

    private int Is() {
        int i = this.vDE;
        if (i == 0) {
            return -1;
        }
        int Is2 = vDE.Is(this.VH, i, 0);
        if (Is2 < 0 || this.Is[Is2] == null) {
            return Is2;
        }
        int i2 = Is2 + 1;
        while (i2 < i && this.VH[i2] == 0) {
            if (this.Is[i2] == null) {
                return i2;
            }
            i2++;
        }
        int i3 = Is2 - 1;
        while (i3 >= 0 && this.VH[i3] == 0) {
            if (this.Is[i3] == null) {
                return i3;
            }
            i3--;
        }
        return ~i2;
    }

    private static void Is(int[] iArr, Object[] objArr, int i) {
        if (iArr.length == 8) {
            synchronized (Is.class) {
                try {
                    if (Da < 10) {
                        objArr[0] = bTR;
                        objArr[1] = iArr;
                        for (int i2 = i - 1; i2 >= 2; i2--) {
                            objArr[i2] = null;
                        }
                        bTR = objArr;
                        Da++;
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        } else if (iArr.length == 4) {
            synchronized (Is.class) {
                try {
                    if (rJU < 10) {
                        objArr[0] = eV;
                        objArr[1] = iArr;
                        for (int i3 = i - 1; i3 >= 2; i3--) {
                            objArr[i3] = null;
                        }
                        eV = objArr;
                        rJU++;
                    }
                } catch (Throwable th2) {
                    throw th2;
                }
            }
        }
    }

    public void Is(int i) {
        int[] iArr = this.VH;
        if (iArr.length < i) {
            Object[] objArr = this.Is;
            EM(i);
            int i2 = this.vDE;
            if (i2 > 0) {
                System.arraycopy(iArr, 0, this.VH, 0, i2);
                System.arraycopy(objArr, 0, this.Is, 0, this.vDE);
            }
            Is(iArr, objArr, this.vDE);
        }
    }

    public int Is(Object obj) {
        return obj == null ? Is() : Is(obj, obj.hashCode());
    }
}
