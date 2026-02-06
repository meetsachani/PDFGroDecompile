package oOOO0O0O.OooOo0;

import com.applovin.impl.sdk.utils.JsonUtils;
import com.ironsource.dc;

/* renamed from: oOOO0O0O.OooOo0.cWbN6pumKk  reason: case insensitive filesystem */
public final class C0451cWbN6pumKk implements Cloneable {
    private static final Object DELETED = new Object();
    private boolean mGarbage = false;
    private long[] mKeys;
    private int mSize;
    private Object[] mValues;

    public C0451cWbN6pumKk() {
        int i;
        int i2 = 4;
        while (true) {
            i = 80;
            if (i2 >= 32) {
                break;
            }
            int i3 = (1 << i2) - 12;
            if (80 <= i3) {
                i = i3;
                break;
            }
            i2++;
        }
        int i4 = i / 8;
        this.mKeys = new long[i4];
        this.mValues = new Object[i4];
        this.mSize = 0;
    }

    public final Object BsUTWEAMAI(long j) {
        return R7N8DF4OVS((Long) null, j);
    }

    public final void DxDJysLV5r() {
        int i = this.mSize;
        long[] jArr = this.mKeys;
        Object[] objArr = this.mValues;
        int i2 = 0;
        for (int i3 = 0; i3 < i; i3++) {
            Object obj = objArr[i3];
            if (obj != DELETED) {
                if (i3 != i2) {
                    jArr[i2] = jArr[i3];
                    objArr[i2] = obj;
                    objArr[i3] = null;
                }
                i2++;
            }
        }
        this.mGarbage = false;
        this.mSize = i2;
    }

    public final void HISPj7KHQ7() {
        int i = this.mSize;
        Object[] objArr = this.mValues;
        for (int i2 = 0; i2 < i; i2++) {
            objArr[i2] = null;
        }
        this.mSize = 0;
        this.mGarbage = false;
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

    public final void OyIbF7L6XB(long j, Object obj) {
        int Wja3o2vx62 = C0435BsUTWEAMAI.Wja3o2vx62(this.mKeys, this.mSize, j);
        if (Wja3o2vx62 >= 0) {
            this.mValues[Wja3o2vx62] = obj;
            return;
        }
        int i = this.mSize;
        if (Wja3o2vx62 < i) {
            Object[] objArr = this.mValues;
            if (objArr[Wja3o2vx62] == DELETED) {
                this.mKeys[Wja3o2vx62] = j;
                objArr[Wja3o2vx62] = obj;
                return;
            }
        }
        if (this.mGarbage && i >= this.mKeys.length) {
            DxDJysLV5r();
            Wja3o2vx62 = C0435BsUTWEAMAI.Wja3o2vx62(this.mKeys, this.mSize, j);
        }
        int i2 = this.mSize;
        if (i2 >= this.mKeys.length) {
            int i3 = (i2 + 1) * 8;
            int i4 = 4;
            while (true) {
                if (i4 >= 32) {
                    break;
                }
                int i5 = (1 << i4) - 12;
                if (i3 <= i5) {
                    i3 = i5;
                    break;
                }
                i4++;
            }
            int i6 = i3 / 8;
            long[] jArr = new long[i6];
            Object[] objArr2 = new Object[i6];
            long[] jArr2 = this.mKeys;
            System.arraycopy(jArr2, 0, jArr, 0, jArr2.length);
            Object[] objArr3 = this.mValues;
            System.arraycopy(objArr3, 0, objArr2, 0, objArr3.length);
            this.mKeys = jArr;
            this.mValues = objArr2;
        }
        int i7 = this.mSize - Wja3o2vx62;
        if (i7 != 0) {
            long[] jArr3 = this.mKeys;
            int i8 = Wja3o2vx62 + 1;
            System.arraycopy(jArr3, Wja3o2vx62, jArr3, i8, i7);
            Object[] objArr4 = this.mValues;
            System.arraycopy(objArr4, Wja3o2vx62, objArr4, i8, this.mSize - Wja3o2vx62);
        }
        this.mKeys[Wja3o2vx62] = j;
        this.mValues[Wja3o2vx62] = obj;
        this.mSize++;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.mValues[r4];
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object R7N8DF4OVS(java.lang.Long r3, long r4) {
        /*
            r2 = this;
            long[] r0 = r2.mKeys
            int r1 = r2.mSize
            int r4 = oOOO0O0O.OooOo0.C0435BsUTWEAMAI.Wja3o2vx62(r0, r1, r4)
            if (r4 < 0) goto L_0x0014
            java.lang.Object[] r5 = r2.mValues
            r4 = r5[r4]
            java.lang.Object r5 = DELETED
            if (r4 != r5) goto L_0x0013
            goto L_0x0014
        L_0x0013:
            return r4
        L_0x0014:
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0451cWbN6pumKk.R7N8DF4OVS(java.lang.Long, long):java.lang.Object");
    }

    public final long SJowARcXwM(int i) {
        if (this.mGarbage) {
            DxDJysLV5r();
        }
        return this.mKeys[i];
    }

    /* renamed from: Wja3o2vx62 */
    public final C0451cWbN6pumKk clone() {
        try {
            C0451cWbN6pumKk cwbn6pumkk = (C0451cWbN6pumKk) super.clone();
            cwbn6pumkk.mKeys = (long[]) this.mKeys.clone();
            cwbn6pumkk.mValues = (Object[]) this.mValues.clone();
            return cwbn6pumkk;
        } catch (CloneNotSupportedException e) {
            throw new AssertionError(e);
        }
    }

    public final int cWbN6pumKk(long j) {
        if (this.mGarbage) {
            DxDJysLV5r();
        }
        return C0435BsUTWEAMAI.Wja3o2vx62(this.mKeys, this.mSize, j);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000a, code lost:
        r4 = r2.mValues;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void eyd3OXAZgV(long r3) {
        /*
            r2 = this;
            long[] r0 = r2.mKeys
            int r1 = r2.mSize
            int r3 = oOOO0O0O.OooOo0.C0435BsUTWEAMAI.Wja3o2vx62(r0, r1, r3)
            if (r3 < 0) goto L_0x0017
            java.lang.Object[] r4 = r2.mValues
            r0 = r4[r3]
            java.lang.Object r1 = DELETED
            if (r0 == r1) goto L_0x0017
            r4[r3] = r1
            r3 = 1
            r2.mGarbage = r3
        L_0x0017:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.OooOo0.C0451cWbN6pumKk.eyd3OXAZgV(long):void");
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
            sb.append(SJowARcXwM(i));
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
}
