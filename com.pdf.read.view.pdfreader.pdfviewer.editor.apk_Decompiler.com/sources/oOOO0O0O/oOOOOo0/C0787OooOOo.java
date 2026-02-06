package oOOO0O0O.OoooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import oOOO0O0O.OoooOoO.C0799HISPj7KHQ7;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.OoooOo0.OooOOo  reason: case insensitive filesystem */
public class C0787OooOOo {
    private Object[] array;
    private int[] hashes;
    private int size;

    public C0787OooOOo() {
        this(0);
    }

    public final int BsUTWEAMAI(int i, Object obj) {
        int i2 = this.size;
        if (i2 == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(i2, i, this.hashes);
        if (HISPj7KHQ7 < 0 || C8255OooO0o0.OooO0o(obj, this.array[HISPj7KHQ7 << 1])) {
            return HISPj7KHQ7;
        }
        int i3 = HISPj7KHQ7 + 1;
        while (i3 < i2 && this.hashes[i3] == i) {
            if (C8255OooO0o0.OooO0o(obj, this.array[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        int i4 = HISPj7KHQ7 - 1;
        while (i4 >= 0 && this.hashes[i4] == i) {
            if (C8255OooO0o0.OooO0o(obj, this.array[i4 << 1])) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public final void DxDJysLV5r(int i) {
        int i2 = this.size;
        int[] iArr = this.hashes;
        if (iArr.length < i) {
            int[] copyOf = Arrays.copyOf(iArr, i);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.hashes = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.array, i * 2);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            this.array = copyOf2;
        }
        if (this.size != i2) {
            throw new ConcurrentModificationException();
        }
    }

    public final int HISPj7KHQ7(Object obj) {
        int i = this.size * 2;
        Object[] objArr = this.array;
        if (obj == null) {
            for (int i2 = 1; i2 < i; i2 += 2) {
                if (objArr[i2] == null) {
                    return i2 >> 1;
                }
            }
            return -1;
        }
        for (int i3 = 1; i3 < i; i3 += 2) {
            if (obj.equals(objArr[i3])) {
                return i3 >> 1;
            }
        }
        return -1;
    }

    public Object OooO00o(int i) {
        int i2;
        if (i < 0 || i >= (i2 = this.size)) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        Object[] objArr = this.array;
        int i3 = i << 1;
        Object obj = objArr[i3 + 1];
        if (i2 <= 1) {
            clear();
        } else {
            int i4 = i2 - 1;
            int[] iArr = this.hashes;
            int i5 = 8;
            if (iArr.length <= 8 || i2 >= iArr.length / 3) {
                if (i < i4) {
                    int i6 = i + 1;
                    C8179OooO0oO.OooooO0(i, i6, i2, iArr, iArr);
                    Object[] objArr2 = this.array;
                    C8179OooO0oO.Oooooo0(objArr2, i3, objArr2, i6 << 1, i2 << 1);
                }
                Object[] objArr3 = this.array;
                int i7 = i4 << 1;
                objArr3[i7] = null;
                objArr3[i7 + 1] = null;
            } else {
                if (i2 > 8) {
                    i5 = i2 + (i2 >> 1);
                }
                int[] copyOf = Arrays.copyOf(iArr, i5);
                C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
                this.hashes = copyOf;
                Object[] copyOf2 = Arrays.copyOf(this.array, i5 << 1);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
                this.array = copyOf2;
                if (i2 == this.size) {
                    if (i > 0) {
                        C8179OooO0oO.OooooO0(0, 0, i, iArr, this.hashes);
                        C8179OooO0oO.Oooooo0(objArr, 0, this.array, 0, i3);
                    }
                    if (i < i4) {
                        int i8 = i + 1;
                        C8179OooO0oO.OooooO0(i, i8, i2, iArr, this.hashes);
                        C8179OooO0oO.Oooooo0(objArr, i3, this.array, i8 << 1, i2 << 1);
                    }
                } else {
                    throw new ConcurrentModificationException();
                }
            }
            if (i2 == this.size) {
                this.size = i4;
            } else {
                throw new ConcurrentModificationException();
            }
        }
        return obj;
    }

    public Object OooO0O0(int i, Object obj) {
        if (i < 0 || i >= this.size) {
            throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
        }
        int i2 = (i << 1) + 1;
        Object[] objArr = this.array;
        Object obj2 = objArr[i2];
        objArr[i2] = obj;
        return obj2;
    }

    public final Object OooO0OO(int i) {
        if (i >= 0 && i < this.size) {
            return this.array[(i << 1) + 1];
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public void OyIbF7L6XB(C0787OooOOo oooOOo) {
        C8255OooO0o0.OooOOO0(oooOOo, "map");
        int i = oooOOo.size;
        DxDJysLV5r(this.size + i);
        if (this.size != 0) {
            for (int i2 = 0; i2 < i; i2++) {
                put(oooOOo.SJowARcXwM(i2), oooOOo.OooO0OO(i2));
            }
        } else if (i > 0) {
            C8179OooO0oO.OooooO0(0, 0, i, oooOOo.hashes, this.hashes);
            C8179OooO0oO.Oooooo0(oooOOo.array, 0, this.array, 0, i << 1);
            this.size = i;
        }
    }

    public final int R7N8DF4OVS(Object obj) {
        return obj == null ? cWbN6pumKk() : BsUTWEAMAI(obj.hashCode(), obj);
    }

    public final Object SJowARcXwM(int i) {
        if (i >= 0 && i < this.size) {
            return this.array[i << 1];
        }
        throw new IllegalArgumentException(C2371HISPj7KHQ7.cWbN6pumKk(i, "Expected index to be within 0..size()-1, but was ").toString());
    }

    public final int cWbN6pumKk() {
        int i = this.size;
        if (i == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C0799HISPj7KHQ7.HISPj7KHQ7(i, 0, this.hashes);
        if (HISPj7KHQ7 < 0 || this.array[HISPj7KHQ7 << 1] == null) {
            return HISPj7KHQ7;
        }
        int i2 = HISPj7KHQ7 + 1;
        while (i2 < i && this.hashes[i2] == 0) {
            if (this.array[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        int i3 = HISPj7KHQ7 - 1;
        while (i3 >= 0 && this.hashes[i3] == 0) {
            if (this.array[i3 << 1] == null) {
                return i3;
            }
            i3--;
        }
        return ~i2;
    }

    public void clear() {
        if (this.size > 0) {
            this.hashes = C0799HISPj7KHQ7.HISPj7KHQ7;
            this.array = C0799HISPj7KHQ7.eyd3OXAZgV;
            this.size = 0;
        }
        if (this.size > 0) {
            throw new ConcurrentModificationException();
        }
    }

    public boolean containsKey(Object obj) {
        return R7N8DF4OVS(obj) >= 0;
    }

    public boolean containsValue(Object obj) {
        return HISPj7KHQ7(obj) >= 0;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C0787OooOOo) {
                int i = this.size;
                if (i != ((C0787OooOOo) obj).size) {
                    return false;
                }
                C0787OooOOo oooOOo = (C0787OooOOo) obj;
                for (int i2 = 0; i2 < i; i2++) {
                    Object SJowARcXwM = SJowARcXwM(i2);
                    Object OooO0OO = OooO0OO(i2);
                    Object obj2 = oooOOo.get(SJowARcXwM);
                    if (OooO0OO == null) {
                        if (obj2 != null || !oooOOo.containsKey(SJowARcXwM)) {
                            return false;
                        }
                    } else if (!OooO0OO.equals(obj2)) {
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof Map) || this.size != ((Map) obj).size()) {
                return false;
            } else {
                int i3 = this.size;
                for (int i4 = 0; i4 < i3; i4++) {
                    Object SJowARcXwM2 = SJowARcXwM(i4);
                    Object OooO0OO2 = OooO0OO(i4);
                    Object obj3 = ((Map) obj).get(SJowARcXwM2);
                    if (OooO0OO2 == null) {
                        if (obj3 != null || !((Map) obj).containsKey(SJowARcXwM2)) {
                            return false;
                        }
                    } else if (!OooO0OO2.equals(obj3)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public Object get(Object obj) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS >= 0) {
            return this.array[(R7N8DF4OVS << 1) + 1];
        }
        return null;
    }

    public final Object getOrDefault(Object obj, Object obj2) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        return R7N8DF4OVS >= 0 ? this.array[(R7N8DF4OVS << 1) + 1] : obj2;
    }

    public int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.array;
        int i = this.size;
        int i2 = 1;
        int i3 = 0;
        int i4 = 0;
        while (i3 < i) {
            Object obj = objArr[i2];
            i4 += (obj != null ? obj.hashCode() : 0) ^ iArr[i3];
            i3++;
            i2 += 2;
        }
        return i4;
    }

    public final boolean isEmpty() {
        return this.size <= 0;
    }

    public Object put(Object obj, Object obj2) {
        int i = this.size;
        int hashCode = obj != null ? obj.hashCode() : 0;
        int BsUTWEAMAI = obj != null ? BsUTWEAMAI(hashCode, obj) : cWbN6pumKk();
        if (BsUTWEAMAI >= 0) {
            int i2 = (BsUTWEAMAI << 1) + 1;
            Object[] objArr = this.array;
            Object obj3 = objArr[i2];
            objArr[i2] = obj2;
            return obj3;
        }
        int i3 = ~BsUTWEAMAI;
        int[] iArr = this.hashes;
        if (i >= iArr.length) {
            int i4 = 8;
            if (i >= 8) {
                i4 = (i >> 1) + i;
            } else if (i < 4) {
                i4 = 4;
            }
            int[] copyOf = Arrays.copyOf(iArr, i4);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.hashes = copyOf;
            Object[] copyOf2 = Arrays.copyOf(this.array, i4 << 1);
            C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
            this.array = copyOf2;
            if (i != this.size) {
                throw new ConcurrentModificationException();
            }
        }
        if (i3 < i) {
            int[] iArr2 = this.hashes;
            int i5 = i3 + 1;
            C8179OooO0oO.OooooO0(i5, i3, i, iArr2, iArr2);
            Object[] objArr2 = this.array;
            C8179OooO0oO.Oooooo0(objArr2, i5 << 1, objArr2, i3 << 1, this.size << 1);
        }
        int i6 = this.size;
        if (i == i6) {
            int[] iArr3 = this.hashes;
            if (i3 < iArr3.length) {
                iArr3[i3] = hashCode;
                Object[] objArr3 = this.array;
                int i7 = i3 << 1;
                objArr3[i7] = obj;
                objArr3[i7 + 1] = obj2;
                this.size = i6 + 1;
                return null;
            }
        }
        throw new ConcurrentModificationException();
    }

    public final Object putIfAbsent(Object obj, Object obj2) {
        Object obj3 = get(obj);
        return obj3 == null ? put(obj, obj2) : obj3;
    }

    public Object remove(Object obj) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS >= 0) {
            return OooO00o(R7N8DF4OVS);
        }
        return null;
    }

    public final Object replace(Object obj, Object obj2) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS >= 0) {
            return OooO0O0(R7N8DF4OVS, obj2);
        }
        return null;
    }

    public final int size() {
        return this.size;
    }

    public final String toString() {
        if (isEmpty()) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.size * 28);
        sb.append('{');
        int i = this.size;
        for (int i2 = 0; i2 < i; i2++) {
            if (i2 > 0) {
                sb.append(", ");
            }
            Object SJowARcXwM = SJowARcXwM(i2);
            if (SJowARcXwM != sb) {
                sb.append(SJowARcXwM);
            } else {
                sb.append("(this Map)");
            }
            sb.append(dc.T);
            Object OooO0OO = OooO0OO(i2);
            if (OooO0OO != sb) {
                sb.append(OooO0OO);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "StringBuilder(capacity).…builderAction).toString()");
        return sb2;
    }

    public C0787OooOOo(int i) {
        int[] iArr;
        Object[] objArr;
        if (i == 0) {
            iArr = C0799HISPj7KHQ7.HISPj7KHQ7;
        } else {
            iArr = new int[i];
        }
        this.hashes = iArr;
        if (i == 0) {
            objArr = C0799HISPj7KHQ7.eyd3OXAZgV;
        } else {
            objArr = new Object[(i << 1)];
        }
        this.array = objArr;
    }

    public final boolean remove(Object obj, Object obj2) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS < 0 || !C8255OooO0o0.OooO0o(obj2, OooO0OO(R7N8DF4OVS))) {
            return false;
        }
        OooO00o(R7N8DF4OVS);
        return true;
    }

    public final boolean replace(Object obj, Object obj2, Object obj3) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS < 0 || !C8255OooO0o0.OooO0o(obj2, OooO0OO(R7N8DF4OVS))) {
            return false;
        }
        OooO0O0(R7N8DF4OVS, obj3);
        return true;
    }

    public C0787OooOOo(C0787OooOOo oooOOo) {
        this(0);
        if (oooOOo != null) {
            OyIbF7L6XB(oooOOo);
        }
    }
}
