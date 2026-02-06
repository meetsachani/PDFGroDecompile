package oOOO0O0O.o0000oOO;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;
import java.util.Arrays;
import java.util.ConcurrentModificationException;
import java.util.Map;
import oOOO0O0O.o0000oOo.C1334BsUTWEAMAI;
import oOOO0O0O.o0000oOo.C1335DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C1333eyd3OXAZgV {
    private int _size = 0;
    private int[] hashes = C1331HISPj7KHQ7.HISPj7KHQ7;
    private Object[] keyValues = C1331HISPj7KHQ7.Wja3o2vx62;

    public final Object DxDJysLV5r(C1334BsUTWEAMAI bsUTWEAMAI, C1335DxDJysLV5r dxDJysLV5r) {
        int i = this._size;
        if (bsUTWEAMAI == null) {
            int eyd3OXAZgV = eyd3OXAZgV();
            if (eyd3OXAZgV >= 0) {
                int i2 = (eyd3OXAZgV << 1) + 1;
                Object[] objArr = this.keyValues;
                Object obj = objArr[i2];
                objArr[i2] = dxDJysLV5r;
                return obj;
            }
            int i3 = ~eyd3OXAZgV;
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
                Object[] copyOf2 = Arrays.copyOf(this.keyValues, i4 << 1);
                C8255OooO0o0.OooOO0o(copyOf2, "copyOf(this, newSize)");
                this.keyValues = copyOf2;
                if (i != this._size) {
                    throw new ConcurrentModificationException();
                }
            }
            if (i3 < i) {
                int[] iArr2 = this.hashes;
                int i5 = i3 + 1;
                C8179OooO0oO.OooooO0(i5, i3, i, iArr2, iArr2);
                Object[] objArr2 = this.keyValues;
                C8179OooO0oO.Oooooo0(objArr2, i5 << 1, objArr2, i3 << 1, this._size << 1);
            }
            int i6 = this._size;
            if (i == i6) {
                int[] iArr3 = this.hashes;
                if (i3 < iArr3.length) {
                    iArr3[i3] = 0;
                    Object[] objArr3 = this.keyValues;
                    int i7 = i3 << 1;
                    objArr3[i7] = bsUTWEAMAI;
                    objArr3[i7 + 1] = dxDJysLV5r;
                    this._size = i6 + 1;
                    return null;
                }
            }
            throw new ConcurrentModificationException();
        }
        throw null;
    }

    public final Object HISPj7KHQ7(Object obj) {
        int eyd3OXAZgV = obj == null ? eyd3OXAZgV() : Wja3o2vx62(obj.hashCode(), obj);
        if (eyd3OXAZgV >= 0) {
            return this.keyValues[(eyd3OXAZgV << 1) + 1];
        }
        return null;
    }

    public final int Wja3o2vx62(int i, Object obj) {
        C8255OooO0o0.OooOOO0(obj, "key");
        int i2 = this._size;
        if (i2 == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C1331HISPj7KHQ7.HISPj7KHQ7(i2, i, this.hashes);
        if (HISPj7KHQ7 < 0 || obj.equals(this.keyValues[HISPj7KHQ7 << 1])) {
            return HISPj7KHQ7;
        }
        int i3 = HISPj7KHQ7 + 1;
        while (i3 < i2 && this.hashes[i3] == i) {
            if (obj.equals(this.keyValues[i3 << 1])) {
                return i3;
            }
            i3++;
        }
        int i4 = HISPj7KHQ7 - 1;
        while (i4 >= 0 && this.hashes[i4] == i) {
            if (obj.equals(this.keyValues[i4 << 1])) {
                return i4;
            }
            i4--;
        }
        return ~i3;
    }

    public final boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }
        try {
            if (obj instanceof C1333eyd3OXAZgV) {
                C1333eyd3OXAZgV eyd3oxazgv = (C1333eyd3OXAZgV) obj;
                int i = this._size;
                if (i != eyd3oxazgv._size) {
                    return false;
                }
                for (int i2 = 0; i2 < i; i2++) {
                    Object[] objArr = this.keyValues;
                    int i3 = i2 << 1;
                    Object obj2 = objArr[i3];
                    Object obj3 = objArr[i3 + 1];
                    Object HISPj7KHQ7 = eyd3oxazgv.HISPj7KHQ7(obj2);
                    if (obj3 == null) {
                        if (HISPj7KHQ7 == null) {
                            if ((obj2 == null ? eyd3oxazgv.eyd3OXAZgV() : eyd3oxazgv.Wja3o2vx62(obj2.hashCode(), obj2)) >= 0) {
                            }
                        }
                        return false;
                    } else if (!obj3.equals(HISPj7KHQ7)) {
                        return false;
                    }
                }
                return true;
            } else if (!(obj instanceof Map) || this._size != ((Map) obj).size()) {
                return false;
            } else {
                int i4 = this._size;
                for (int i5 = 0; i5 < i4; i5++) {
                    Object[] objArr2 = this.keyValues;
                    int i6 = i5 << 1;
                    Object obj4 = objArr2[i6];
                    Object obj5 = objArr2[i6 + 1];
                    Object obj6 = ((Map) obj).get(obj4);
                    if (obj5 == null) {
                        if (obj6 != null || !((Map) obj).containsKey(obj4)) {
                            return false;
                        }
                    } else if (!obj5.equals(obj6)) {
                        return false;
                    }
                }
                return true;
            }
        } catch (ClassCastException | NullPointerException unused) {
        }
        return false;
    }

    public final int eyd3OXAZgV() {
        int i = this._size;
        if (i == 0) {
            return -1;
        }
        int HISPj7KHQ7 = C1331HISPj7KHQ7.HISPj7KHQ7(i, 0, this.hashes);
        if (HISPj7KHQ7 < 0 || this.keyValues[HISPj7KHQ7 << 1] == null) {
            return HISPj7KHQ7;
        }
        int i2 = HISPj7KHQ7 + 1;
        while (i2 < i && this.hashes[i2] == 0) {
            if (this.keyValues[i2 << 1] == null) {
                return i2;
            }
            i2++;
        }
        int i3 = HISPj7KHQ7 - 1;
        while (i3 >= 0 && this.hashes[i3] == 0) {
            if (this.keyValues[i3 << 1] == null) {
                return i3;
            }
            i3--;
        }
        return ~i2;
    }

    public final int hashCode() {
        int[] iArr = this.hashes;
        Object[] objArr = this.keyValues;
        int i = this._size;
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

    public final String toString() {
        int i = this._size;
        if (i <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(i * 28);
        sb.append('{');
        int i2 = this._size;
        for (int i3 = 0; i3 < i2; i3++) {
            if (i3 > 0) {
                sb.append(", ");
            }
            int i4 = i3 << 1;
            Object obj = this.keyValues[i4];
            if (obj != this) {
                sb.append(obj);
            } else {
                sb.append("(this Map)");
            }
            sb.append(dc.T);
            Object obj2 = this.keyValues[i4 + 1];
            if (obj2 != this) {
                sb.append(obj2);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        String sb2 = sb.toString();
        C8255OooO0o0.OooOO0o(sb2, "buffer.toString()");
        return sb2;
    }
}
