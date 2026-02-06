package oOOO0O0O.OooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;

/* renamed from: oOOO0O0O.OooOo0.OooO  reason: case insensitive filesystem */
public final class C0438OooO implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage;
    private int[] mKeys;
    private int mSize;
    private Object[] mValues;

    public C0438OooO() {
        this(10);
    }

    public final Object BsUTWEAMAI(int i) {
        return R7N8DF4OVS(i, (Integer) null);
    }

    public final void DxDJysLV5r() {
        int i = this.mSize;
        int[] iArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    iArr[i2] = iArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.mGarbage = false;
        this.mSize = i2;
    }

    public final void HISPj7KHQ7(int i, Object obj) {
        int i2 = this.mSize;
        if (i2 == 0 || i > this.mKeys[i2 - 1]) {
            if (this.mGarbage && i2 >= this.mKeys.length) {
                DxDJysLV5r();
            }
            int i3 = this.mSize;
            if (i3 >= this.mKeys.length) {
                int i4 = (i3 + 1) * 4;
                int i5 = 4;
                while (true) {
                    if (i5 >= 32) {
                        break;
                    }
                    int i6 = (1 << i5) - 12;
                    if (i4 <= i6) {
                        i4 = i6;
                        break;
                    }
                    i5++;
                }
                int i7 = i4 / 4;
                int[] iArr = new int[i7];
                Object[] objArr = new Object[i7];
                int[] iArr2 = this.mKeys;
                System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
                Object[] objArr2 = this.mValues;
                System.arraycopy(objArr2, 0, objArr, 0, objArr2.length);
                this.mKeys = iArr;
                this.mValues = objArr;
            }
            this.mKeys[i3] = i;
            this.mValues[i3] = obj;
            this.mSize = i3 + 1;
            return;
        }
        SJowARcXwM(i, obj);
    }

    public final int OooO00o() {
        if (this.mGarbage) {
            DxDJysLV5r();
        }
        return this.mSize;
    }

    public final Object OooO0O0(int i) {
        if (this.mGarbage) {
            DxDJysLV5r();
        }
        return this.mValues[i];
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r0 = r3.mValues;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OyIbF7L6XB(int r4) {
        /*
            r3 = this;
            int[] r0 = r3.mKeys
            int r1 = r3.mSize
            int r4 = oOOO0O0O.OooOo0.C0435BsUTWEAMAI.HISPj7KHQ7(r1, r4, r0)
            if (r4 < 0) goto L_0x0017
            java.lang.Object[] r0 = r3.mValues
            r1 = r0[r4]
            java.lang.Object r2 = DELETED
            if (r1 == r2) goto L_0x0017
            r0[r4] = r2
            r4 = 1
            r3.mGarbage = r4
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0438OooO.OyIbF7L6XB(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r3 = r2.mValues[r3];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(int r3, java.lang.Integer r4) {
        /*
            r2 = this;
            int[] r0 = r2.mKeys
            int r1 = r2.mSize
            int r3 = oOOO0O0O.OooOo0.C0435BsUTWEAMAI.HISPj7KHQ7(r1, r3, r0)
            if (r3 < 0) goto L_0x0014
            java.lang.Object[] r0 = r2.mValues
            r3 = r0[r3]
            java.lang.Object r0 = DELETED
            if (r3 != r0) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            return r3
        L_0x0014:
            return r4
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0438OooO.R7N8DF4OVS(int, java.lang.Integer):java.lang.Object");
    }

    public final void SJowARcXwM(int i, Object obj) {
        int HISPj7KHQ7 = C0435BsUTWEAMAI.HISPj7KHQ7(this.mSize, i, this.mKeys);
        if (HISPj7KHQ7 >= 0) {
            this.mValues[HISPj7KHQ7] = obj;
            return;
        }
        int i2 = this.mSize;
        if (HISPj7KHQ7 < i2) {
            Object[] objArr = this.mValues;
            if (objArr[HISPj7KHQ7] == DELETED) {
                this.mKeys[HISPj7KHQ7] = i;
                objArr[HISPj7KHQ7] = obj;
                return;
            }
        }
        if (this.mGarbage && i2 >= this.mKeys.length) {
            DxDJysLV5r();
            HISPj7KHQ7 = C0435BsUTWEAMAI.HISPj7KHQ7(this.mSize, i, this.mKeys);
        }
        int i3 = this.mSize;
        if (i3 >= this.mKeys.length) {
            int i4 = (i3 + 1) * 4;
            int i5 = 4;
            while (true) {
                if (i5 >= 32) {
                    break;
                }
                int i6 = (1 << i5) - 12;
                if (i4 <= i6) {
                    i4 = i6;
                    break;
                }
                i5++;
            }
            int i7 = i4 / 4;
            int[] iArr = new int[i7];
            Object[] objArr2 = new Object[i7];
            int[] iArr2 = this.mKeys;
            System.arraycopy(iArr2, 0, iArr, 0, iArr2.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = iArr;
            this.mValues = objArr2;
        }
        int i8 = this.mSize - HISPj7KHQ7;
        if (i8 != 0) {
            int[] iArr3 = this.mKeys;
            int i9 = HISPj7KHQ7 + 1;
            System.arraycopy(iArr3, HISPj7KHQ7, iArr3, i9, i8);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, HISPj7KHQ7, objArr4, i9, this.mSize - HISPj7KHQ7);
        }
        this.mKeys[HISPj7KHQ7] = i;
        this.mValues[HISPj7KHQ7] = obj;
        this.mSize++;
    }

    public final void Wja3o2vx62() {
        int i = this.mSize;
        Object[] objArr = this.mValues;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.mSize = 0;
        this.mGarbage = false;
    }

    public final int cWbN6pumKk(int i) {
        if (this.mGarbage) {
            DxDJysLV5r();
        }
        return this.mKeys[i];
    }

    /* renamed from: eyd3OXAZgV */
    public final C0438OooO clone() {
        try {
            C0438OooO oooO = (C0438OooO) super.clone();
            oooO.mKeys = (int[]) this.mKeys.clone();
            oooO.mValues = (Object[]) this.mValues.clone();
            return oooO;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final String toString() {
        if (OooO00o() <= 0) {
            return JsonUtils.EMPTY_JSON;
        }
        StringBuilder sb = new StringBuilder(this.mSize * 28);
        sb.append('{');
        for (int i = 0; i < this.mSize; i++) {
            if (i > 0) {
                sb.append(", ");
            }
            sb.append(cWbN6pumKk(i));
            sb.append(dc.T);
            Object OooO0O0 = OooO0O0(i);
            if (OooO0O0 != this) {
                sb.append(OooO0O0);
            } else {
                sb.append("(this Map)");
            }
        }
        sb.append('}');
        return sb.toString();
    }

    public C0438OooO(int i) {
        this.mGarbage = false;
        if (i == 0) {
            this.mKeys = C0435BsUTWEAMAI.HISPj7KHQ7;
            this.mValues = C0435BsUTWEAMAI.Wja3o2vx62;
        } else {
            int i2 = i * 4;
            int i3 = 4;
            while (true) {
                if (i3 >= 32) {
                    break;
                }
                int i4 = (1 << i3) - 12;
                if (i2 <= i4) {
                    i2 = i4;
                    break;
                }
                i3++;
            }
            int i5 = i2 / 4;
            this.mKeys = new int[i5];
            this.mValues = new Object[i5];
        }
        this.mSize = 0;
    }
}
