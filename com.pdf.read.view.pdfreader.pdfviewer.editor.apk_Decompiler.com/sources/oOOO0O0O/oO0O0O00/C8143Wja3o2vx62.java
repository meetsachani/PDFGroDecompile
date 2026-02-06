package oOOO0O0O.oO0o0o00;

/* renamed from: oOOO0O0O.oO0o0o00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C8143Wja3o2vx62 {
    private static final int INT_PHI = -1640531527;
    public Object[] DxDJysLV5r;
    public int HISPj7KHQ7;
    public int Wja3o2vx62;
    public int eyd3OXAZgV;

    public final void HISPj7KHQ7(Object obj) {
        Object obj2;
        Object obj3;
        Object[] objArr = this.DxDJysLV5r;
        int i = this.HISPj7KHQ7;
        int hashCode = obj.hashCode() * INT_PHI;
        int i2 = (hashCode ^ (hashCode >>> 16)) & i;
        Object obj4 = objArr[i2];
        if (obj4 != null) {
            if (!obj4.equals(obj)) {
                do {
                    i2 = (i2 + 1) & i;
                    obj3 = objArr[i2];
                    if (obj3 == null) {
                    }
                } while (!obj3.equals(obj));
                return;
            }
            return;
        }
        objArr[i2] = obj;
        int i3 = this.Wja3o2vx62 + 1;
        this.Wja3o2vx62 = i3;
        if (i3 >= this.eyd3OXAZgV) {
            Object[] objArr2 = this.DxDJysLV5r;
            int length = objArr2.length;
            int i4 = length << 1;
            int i5 = i4 - 1;
            Object[] objArr3 = new Object[i4];
            while (true) {
                int i6 = i3 - 1;
                if (i3 != 0) {
                    do {
                        length--;
                        obj2 = objArr2[length];
                    } while (obj2 == null);
                    int hashCode2 = obj2.hashCode() * INT_PHI;
                    int i7 = (hashCode2 ^ (hashCode2 >>> 16)) & i5;
                    if (objArr3[i7] != null) {
                        do {
                            i7 = (i7 + 1) & i5;
                        } while (objArr3[i7] != null);
                    }
                    objArr3[i7] = objArr2[length];
                    i3 = i6;
                } else {
                    this.HISPj7KHQ7 = i5;
                    this.eyd3OXAZgV = (int) (((float) i4) * 0.75f);
                    this.DxDJysLV5r = objArr3;
                    return;
                }
            }
        }
    }

    public final void Wja3o2vx62(Object[] objArr, int i, int i2) {
        int i3;
        Object obj;
        this.Wja3o2vx62--;
        while (true) {
            int i4 = i + 1;
            while (true) {
                i3 = i4 & i2;
                obj = objArr[i3];
                if (obj == null) {
                    objArr[i] = null;
                    return;
                }
                int hashCode = obj.hashCode() * INT_PHI;
                int i5 = (hashCode ^ (hashCode >>> 16)) & i2;
                if (i <= i3) {
                    if (i >= i5 || i5 > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                } else {
                    if (i >= i5 && i5 > i3) {
                        break;
                    }
                    i4 = i3 + 1;
                }
            }
            objArr[i] = obj;
            i = i3;
        }
    }
}
