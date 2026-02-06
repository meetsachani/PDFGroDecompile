package oOOO0O0O.o0OO0OoO;

import com.fasterxml.jackson.core.JsonFactory;
import com.fasterxml.jackson.core.util.InternCache;
import java.util.Arrays;
import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public final class Wja3o2vx62 {
    private static final int DEFAULT_T_SIZE = 64;
    private static final int MAX_T_SIZE = 65536;
    private static final int MULT = 33;
    private static final int MULT2 = 65599;
    private static final int MULT3 = 31;
    public final boolean BsUTWEAMAI;
    public int DxDJysLV5r;
    public int HISPj7KHQ7;
    public int OooO00o;
    public final AtomicReference OooO0O0;
    public int OooO0OO;
    public int OooO0Oo;
    public int OyIbF7L6XB;
    public int R7N8DF4OVS;
    public final Wja3o2vx62 SJowARcXwM;
    public final boolean Wja3o2vx62;
    private boolean _hashShared;
    private transient boolean _needRehash;
    private final int _seed;
    public String[] cWbN6pumKk;
    public int[] eyd3OXAZgV;

    public Wja3o2vx62(int i) {
        this.SJowARcXwM = null;
        this._seed = i;
        this.BsUTWEAMAI = true;
        this.Wja3o2vx62 = true;
        this.OooO0O0 = new AtomicReference(new HISPj7KHQ7(64, 4, new int[512], new String[128], 448, 512));
    }

    public final void BsUTWEAMAI() {
        if (this.HISPj7KHQ7 > (this.DxDJysLV5r >> 1)) {
            int i = this.OooO00o;
            int eyd3OXAZgV2 = eyd3OXAZgV();
            int i2 = this.HISPj7KHQ7;
            if (((i - eyd3OXAZgV2) >> 2) <= ((i2 + 1) >> 7)) {
                double d = (double) i2;
                double d2 = (double) this.DxDJysLV5r;
                Double.isNaN(d2);
                if (d <= C2371HISPj7KHQ7.HISPj7KHQ7(d2, d2, d2, 0.8d)) {
                    return;
                }
            }
            this._needRehash = true;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0027, code lost:
        r3 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:14:0x002d, code lost:
        if (r10[r8] == r0[r9]) goto L_0x0030;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x002f, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0030, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0033, code lost:
        r8 = r3 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0039, code lost:
        if (r10[r3] == r0[r9]) goto L_0x003c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x003b, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x003c, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x003f, code lost:
        r3 = r8 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0045, code lost:
        if (r10[r8] == r0[r9]) goto L_0x0048;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0047, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0048, code lost:
        r9 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x004b, code lost:
        r8 = r3 + 1;
        r5 = r9 + 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0053, code lost:
        if (r10[r3] == r0[r9]) goto L_0x0056;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:30:0x0055, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0056, code lost:
        r4 = r3 + 2;
        r6 = r9 + 2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:32:0x005e, code lost:
        if (r10[r8] == r0[r5]) goto L_0x0061;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x0060, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0065, code lost:
        if (r10[r4] == r0[r6]) goto L_0x0068;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x0067, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x0070, code lost:
        if (r10[r3 + 3] == r0[r9 + 3]) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0072, code lost:
        return false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0073, code lost:
        return true;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean DxDJysLV5r(int r8, int r9, int[] r10) {
        /*
            r7 = this;
            int[] r0 = r7.eyd3OXAZgV
            r1 = 1
            r2 = 0
            switch(r8) {
                case 4: goto L_0x004a;
                case 5: goto L_0x003e;
                case 6: goto L_0x0032;
                case 7: goto L_0x0026;
                case 8: goto L_0x001b;
                default: goto L_0x0007;
            }
        L_0x0007:
            r0 = r2
        L_0x0008:
            int r3 = r0 + 1
            r0 = r10[r0]
            int[] r4 = r7.eyd3OXAZgV
            r4 = r4[r9]
            if (r0 == r4) goto L_0x0014
            r1 = r2
            goto L_0x0016
        L_0x0014:
            if (r3 < r8) goto L_0x0017
        L_0x0016:
            return r1
        L_0x0017:
            int r9 = r9 + 1
            r0 = r3
            goto L_0x0008
        L_0x001b:
            r8 = r10[r2]
            r3 = r0[r9]
            if (r8 == r3) goto L_0x0022
            return r2
        L_0x0022:
            int r9 = r9 + 1
            r8 = r1
            goto L_0x0027
        L_0x0026:
            r8 = r2
        L_0x0027:
            int r3 = r8 + 1
            r8 = r10[r8]
            r4 = r0[r9]
            if (r8 == r4) goto L_0x0030
            return r2
        L_0x0030:
            int r9 = r9 + r1
            goto L_0x0033
        L_0x0032:
            r3 = r2
        L_0x0033:
            int r8 = r3 + 1
            r3 = r10[r3]
            r4 = r0[r9]
            if (r3 == r4) goto L_0x003c
            return r2
        L_0x003c:
            int r9 = r9 + r1
            goto L_0x003f
        L_0x003e:
            r8 = r2
        L_0x003f:
            int r3 = r8 + 1
            r8 = r10[r8]
            r4 = r0[r9]
            if (r8 == r4) goto L_0x0048
            return r2
        L_0x0048:
            int r9 = r9 + r1
            goto L_0x004b
        L_0x004a:
            r3 = r2
        L_0x004b:
            int r8 = r3 + 1
            r4 = r10[r3]
            int r5 = r9 + 1
            r6 = r0[r9]
            if (r4 == r6) goto L_0x0056
            return r2
        L_0x0056:
            int r4 = r3 + 2
            r8 = r10[r8]
            int r6 = r9 + 2
            r5 = r0[r5]
            if (r8 == r5) goto L_0x0061
            return r2
        L_0x0061:
            r8 = r10[r4]
            r4 = r0[r6]
            if (r8 == r4) goto L_0x0068
            return r2
        L_0x0068:
            int r3 = r3 + 3
            r8 = r10[r3]
            int r9 = r9 + 3
            r9 = r0[r9]
            if (r8 == r9) goto L_0x0073
            return r2
        L_0x0073:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0OoO.Wja3o2vx62.DxDJysLV5r(int, int, int[]):boolean");
    }

    public final int HISPj7KHQ7(int i) {
        return (i & (this.DxDJysLV5r - 1)) << 2;
    }

    public final String OooO00o(int i) {
        int i2 = this._seed ^ i;
        int i3 = i2 + (i2 >>> 16);
        int i4 = i3 ^ (i3 << 3);
        int HISPj7KHQ72 = HISPj7KHQ7(i4 + (i4 >>> 12));
        int[] iArr = this.eyd3OXAZgV;
        int i5 = iArr[HISPj7KHQ72 + 3];
        if (i5 == 1) {
            if (iArr[HISPj7KHQ72] == i) {
                return this.cWbN6pumKk[HISPj7KHQ72 >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        int i6 = this.OyIbF7L6XB + ((HISPj7KHQ72 >> 3) << 2);
        int i7 = iArr[i6 + 3];
        if (i7 == 1) {
            if (iArr[i6] == i) {
                return this.cWbN6pumKk[i6 >> 2];
            }
        } else if (i7 == 0) {
            return null;
        }
        int i8 = this.OooO0Oo;
        int i9 = this.OooO0OO;
        int i10 = i8 + ((HISPj7KHQ72 >> (i9 + 2)) << i9);
        for (int i11 = i10; i11 < (1 << i9) + i10; i11 += 4) {
            int i12 = iArr[i11 + 3];
            if (i == iArr[i11] && 1 == i12) {
                return this.cWbN6pumKk[i11 >> 2];
            }
            if (i12 == 0) {
                return null;
            }
        }
        for (int eyd3OXAZgV2 = eyd3OXAZgV(); eyd3OXAZgV2 < this.OooO00o; eyd3OXAZgV2 += 4) {
            if (i == iArr[eyd3OXAZgV2] && 1 == iArr[eyd3OXAZgV2 + 3]) {
                return this.cWbN6pumKk[eyd3OXAZgV2 >> 2];
            }
        }
        return null;
    }

    public final String OooO0O0(int i, int i2) {
        int HISPj7KHQ72 = HISPj7KHQ7(cWbN6pumKk(i, i2));
        int[] iArr = this.eyd3OXAZgV;
        int i3 = iArr[HISPj7KHQ72 + 3];
        if (i3 == 2) {
            if (i == iArr[HISPj7KHQ72] && i2 == iArr[HISPj7KHQ72 + 1]) {
                return this.cWbN6pumKk[HISPj7KHQ72 >> 2];
            }
        } else if (i3 == 0) {
            return null;
        }
        int i4 = this.OyIbF7L6XB + ((HISPj7KHQ72 >> 3) << 2);
        int i5 = iArr[i4 + 3];
        if (i5 == 2) {
            if (i == iArr[i4] && i2 == iArr[i4 + 1]) {
                return this.cWbN6pumKk[i4 >> 2];
            }
        } else if (i5 == 0) {
            return null;
        }
        int i6 = this.OooO0Oo;
        int i7 = this.OooO0OO;
        int i8 = i6 + ((HISPj7KHQ72 >> (i7 + 2)) << i7);
        for (int i9 = i8; i9 < (1 << i7) + i8; i9 += 4) {
            int i10 = iArr[i9 + 3];
            if (i == iArr[i9] && i2 == iArr[i9 + 1] && 2 == i10) {
                return this.cWbN6pumKk[i9 >> 2];
            }
            if (i10 == 0) {
                return null;
            }
        }
        for (int eyd3OXAZgV2 = eyd3OXAZgV(); eyd3OXAZgV2 < this.OooO00o; eyd3OXAZgV2 += 4) {
            if (i == iArr[eyd3OXAZgV2] && i2 == iArr[eyd3OXAZgV2 + 1] && 2 == iArr[eyd3OXAZgV2 + 3]) {
                return this.cWbN6pumKk[eyd3OXAZgV2 >> 2];
            }
        }
        return null;
    }

    public final String OooO0OO(int i, int i2, int i3) {
        int HISPj7KHQ72 = HISPj7KHQ7(SJowARcXwM(i, i2, i3));
        int[] iArr = this.eyd3OXAZgV;
        int i4 = iArr[HISPj7KHQ72 + 3];
        if (i4 == 3) {
            if (i == iArr[HISPj7KHQ72] && iArr[HISPj7KHQ72 + 1] == i2 && iArr[HISPj7KHQ72 + 2] == i3) {
                return this.cWbN6pumKk[HISPj7KHQ72 >> 2];
            }
        } else if (i4 == 0) {
            return null;
        }
        int i5 = this.OyIbF7L6XB + ((HISPj7KHQ72 >> 3) << 2);
        int i6 = iArr[i5 + 3];
        if (i6 == 3) {
            if (i == iArr[i5] && iArr[i5 + 1] == i2 && iArr[i5 + 2] == i3) {
                return this.cWbN6pumKk[i5 >> 2];
            }
        } else if (i6 == 0) {
            return null;
        }
        int i7 = this.OooO0Oo;
        int i8 = this.OooO0OO;
        int i9 = i7 + ((HISPj7KHQ72 >> (i8 + 2)) << i8);
        for (int i10 = i9; i10 < (1 << i8) + i9; i10 += 4) {
            int i11 = iArr[i10 + 3];
            if (i == iArr[i10] && i2 == iArr[i10 + 1] && i3 == iArr[i10 + 2] && 3 == i11) {
                return this.cWbN6pumKk[i10 >> 2];
            }
            if (i11 == 0) {
                return null;
            }
        }
        for (int eyd3OXAZgV2 = eyd3OXAZgV(); eyd3OXAZgV2 < this.OooO00o; eyd3OXAZgV2 += 4) {
            if (i == iArr[eyd3OXAZgV2] && i2 == iArr[eyd3OXAZgV2 + 1] && i3 == iArr[eyd3OXAZgV2 + 2] && 3 == iArr[eyd3OXAZgV2 + 3]) {
                return this.cWbN6pumKk[eyd3OXAZgV2 >> 2];
            }
        }
        return null;
    }

    public final String OooO0Oo(int i, int[] iArr) {
        if (i < 4) {
            return i == 3 ? OooO0OO(iArr[0], iArr[1], iArr[2]) : i == 2 ? OooO0O0(iArr[0], iArr[1]) : OooO00o(iArr[0]);
        }
        int OyIbF7L6XB2 = OyIbF7L6XB(i, iArr);
        int HISPj7KHQ72 = HISPj7KHQ7(OyIbF7L6XB2);
        int[] iArr2 = this.eyd3OXAZgV;
        int i2 = iArr2[HISPj7KHQ72 + 3];
        if (OyIbF7L6XB2 == iArr2[HISPj7KHQ72] && i2 == i && DxDJysLV5r(i, iArr2[HISPj7KHQ72 + 1], iArr)) {
            return this.cWbN6pumKk[HISPj7KHQ72 >> 2];
        }
        if (i2 == 0) {
            return null;
        }
        int i3 = this.OyIbF7L6XB + ((HISPj7KHQ72 >> 3) << 2);
        int i4 = iArr2[i3 + 3];
        if (OyIbF7L6XB2 == iArr2[i3] && i4 == i && DxDJysLV5r(i, iArr2[i3 + 1], iArr)) {
            return this.cWbN6pumKk[i3 >> 2];
        }
        if (i2 == 0) {
            return null;
        }
        int i5 = this.OooO0Oo;
        int i6 = this.OooO0OO;
        int i7 = i5 + ((HISPj7KHQ72 >> (i6 + 2)) << i6);
        int[] iArr3 = this.eyd3OXAZgV;
        for (int i8 = i7; i8 < (1 << i6) + i7; i8 += 4) {
            int i9 = iArr3[i8 + 3];
            if (OyIbF7L6XB2 == iArr3[i8] && i == i9 && DxDJysLV5r(i, iArr3[i8 + 1], iArr)) {
                return this.cWbN6pumKk[i8 >> 2];
            }
            if (i9 == 0) {
                return null;
            }
        }
        for (int eyd3OXAZgV2 = eyd3OXAZgV(); eyd3OXAZgV2 < this.OooO00o; eyd3OXAZgV2 += 4) {
            if (OyIbF7L6XB2 == iArr3[eyd3OXAZgV2] && i == iArr3[eyd3OXAZgV2 + 3] && DxDJysLV5r(i, iArr3[eyd3OXAZgV2 + 1], iArr)) {
                return this.cWbN6pumKk[eyd3OXAZgV2 >> 2];
            }
        }
        return null;
    }

    public final void OooO0o(boolean z) {
        this.HISPj7KHQ7 = 0;
        this.OooO00o = eyd3OXAZgV();
        this.R7N8DF4OVS = this.DxDJysLV5r << 3;
        if (z) {
            Arrays.fill(this.eyd3OXAZgV, 0);
            Arrays.fill(this.cWbN6pumKk, (Object) null);
        }
    }

    public final Wja3o2vx62 OooO0o0(int i) {
        return new Wja3o2vx62(this, JsonFactory.Feature.INTERN_FIELD_NAMES.enabledIn(i), this._seed, JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW.enabledIn(i), (HISPj7KHQ7) this.OooO0O0.get());
    }

    /* JADX WARNING: Removed duplicated region for block: B:9:0x0035 A[LOOP:0: B:9:0x0035->B:12:0x0040, LOOP_START] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void OooO0oO() {
        /*
            r13 = this;
            oOOO0O0O.o0OO0OoO.Wja3o2vx62 r0 = r13.SJowARcXwM
            if (r0 == 0) goto L_0x0044
            boolean r1 = r13._hashShared
            r2 = 1
            r1 = r1 ^ r2
            if (r1 == 0) goto L_0x0044
            oOOO0O0O.o0OO0OoO.HISPj7KHQ7 r1 = new oOOO0O0O.o0OO0OoO.HISPj7KHQ7
            r1.<init>(r13)
            java.util.concurrent.atomic.AtomicReference r0 = r0.OooO0O0
            java.lang.Object r3 = r0.get()
            oOOO0O0O.o0OO0OoO.HISPj7KHQ7 r3 = (oOOO0O0O.o0OO0OoO.HISPj7KHQ7) r3
            int r4 = r3.HISPj7KHQ7
            int r5 = r1.HISPj7KHQ7
            if (r5 != r4) goto L_0x001e
            goto L_0x0042
        L_0x001e:
            r4 = 6000(0x1770, float:8.408E-42)
            if (r5 <= r4) goto L_0x0035
            oOOO0O0O.o0OO0OoO.HISPj7KHQ7 r1 = new oOOO0O0O.o0OO0OoO.HISPj7KHQ7
            r12 = 512(0x200, float:7.175E-43)
            int[] r9 = new int[r12]
            r4 = 128(0x80, float:1.794E-43)
            java.lang.String[] r10 = new java.lang.String[r4]
            r11 = 448(0x1c0, float:6.28E-43)
            r7 = 64
            r8 = 4
            r6 = r1
            r6.<init>(r7, r8, r9, r10, r11, r12)
        L_0x0035:
            boolean r4 = r0.compareAndSet(r3, r1)
            if (r4 == 0) goto L_0x003c
            goto L_0x0042
        L_0x003c:
            java.lang.Object r4 = r0.get()
            if (r4 == r3) goto L_0x0035
        L_0x0042:
            r13._hashShared = r2
        L_0x0044:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OO0OoO.Wja3o2vx62.OooO0oO():void");
    }

    public final int OyIbF7L6XB(int i, int[] iArr) {
        if (i >= 4) {
            int i2 = iArr[0] ^ this._seed;
            int i3 = i2 + (i2 >>> 9) + iArr[1];
            int i4 = ((i3 + (i3 >>> 15)) * 33) ^ iArr[2];
            int i5 = i4 + (i4 >>> 4);
            for (int i6 = 3; i6 < i; i6++) {
                int i7 = iArr[i6];
                i5 += i7 ^ (i7 >> 21);
            }
            int i8 = i5 * MULT2;
            int i9 = i8 + (i8 >>> 19);
            return (i9 << 5) ^ i9;
        }
        throw new IllegalArgumentException();
    }

    public final String R7N8DF4OVS(String str, int[] iArr, int i) {
        int i2;
        int[] iArr2 = iArr;
        int i3 = i;
        if (this._hashShared) {
            int[] iArr3 = this.eyd3OXAZgV;
            this.eyd3OXAZgV = Arrays.copyOf(iArr3, iArr3.length);
            String[] strArr = this.cWbN6pumKk;
            this.cWbN6pumKk = (String[]) Arrays.copyOf(strArr, strArr.length);
            this._hashShared = false;
            BsUTWEAMAI();
        }
        int i4 = 3;
        if (this._needRehash) {
            this._needRehash = false;
            this._hashShared = false;
            int[] iArr4 = this.eyd3OXAZgV;
            String[] strArr2 = this.cWbN6pumKk;
            int i5 = this.DxDJysLV5r;
            int i6 = this.HISPj7KHQ7;
            int i7 = i5 + i5;
            int i8 = this.OooO00o;
            if (i7 > 65536) {
                OooO0o(true);
            } else {
                this.eyd3OXAZgV = new int[(iArr4.length + (i5 << 3))];
                this.DxDJysLV5r = i7;
                int i9 = i7 << 2;
                this.OyIbF7L6XB = i9;
                this.OooO0Oo = i9 + (i9 >> 1);
                int i10 = i7 >> 2;
                this.OooO0OO = i10 < 64 ? 4 : i10 <= 256 ? 5 : i10 <= 1024 ? 6 : 7;
                this.cWbN6pumKk = new String[(strArr2.length << 1)];
                OooO0o(false);
                int[] iArr5 = new int[16];
                int i11 = 0;
                int i12 = 0;
                while (i11 < i8) {
                    int i13 = iArr4[i11 + 3];
                    if (i13 != 0) {
                        i12++;
                        String str2 = strArr2[i11 >> 2];
                        if (i13 == 1) {
                            iArr5[0] = iArr4[i11];
                            R7N8DF4OVS(str2, iArr5, 1);
                        } else if (i13 == 2) {
                            iArr5[0] = iArr4[i11];
                            iArr5[1] = iArr4[i11 + 1];
                            R7N8DF4OVS(str2, iArr5, 2);
                        } else if (i13 != i4) {
                            if (i13 > iArr5.length) {
                                iArr5 = new int[i13];
                            }
                            System.arraycopy(iArr4, iArr4[i11 + 1], iArr5, 0, i13);
                            R7N8DF4OVS(str2, iArr5, i13);
                        } else {
                            iArr5[0] = iArr4[i11];
                            iArr5[1] = iArr4[i11 + 1];
                            iArr5[2] = iArr4[i11 + 2];
                            R7N8DF4OVS(str2, iArr5, 3);
                        }
                    }
                    i11 += 4;
                    i4 = 3;
                }
                if (i12 != i6) {
                    throw new IllegalStateException("Failed rehash(): old count=" + i6 + ", copyCount=" + i12);
                }
            }
        }
        String intern = this.BsUTWEAMAI ? InternCache.instance.intern(str) : str;
        if (i3 == 1) {
            int i14 = iArr2[0] ^ this._seed;
            int i15 = i14 + (i14 >>> 16);
            int i16 = i15 ^ (i15 << 3);
            i2 = Wja3o2vx62(i16 + (i16 >>> 12));
            int[] iArr6 = this.eyd3OXAZgV;
            iArr6[i2] = iArr2[0];
            iArr6[i2 + 3] = 1;
        } else if (i3 == 2) {
            i2 = Wja3o2vx62(cWbN6pumKk(iArr2[0], iArr2[1]));
            int[] iArr7 = this.eyd3OXAZgV;
            iArr7[i2] = iArr2[0];
            iArr7[i2 + 1] = iArr2[1];
            iArr7[i2 + 3] = 2;
        } else if (i3 != 3) {
            int OyIbF7L6XB2 = OyIbF7L6XB(i3, iArr2);
            i2 = Wja3o2vx62(OyIbF7L6XB2);
            int[] iArr8 = this.eyd3OXAZgV;
            iArr8[i2] = OyIbF7L6XB2;
            int i17 = this.R7N8DF4OVS;
            int i18 = i17 + i3;
            if (i18 > iArr8.length) {
                this.eyd3OXAZgV = Arrays.copyOf(this.eyd3OXAZgV, this.eyd3OXAZgV.length + Math.max(i18 - iArr8.length, Math.min(4096, this.DxDJysLV5r)));
            }
            System.arraycopy(iArr2, 0, this.eyd3OXAZgV, i17, i3);
            this.R7N8DF4OVS += i3;
            int[] iArr9 = this.eyd3OXAZgV;
            iArr9[i2 + 1] = i17;
            iArr9[i2 + 3] = i3;
        } else {
            i2 = Wja3o2vx62(SJowARcXwM(iArr2[0], iArr2[1], iArr2[2]));
            int[] iArr10 = this.eyd3OXAZgV;
            iArr10[i2] = iArr2[0];
            iArr10[i2 + 1] = iArr2[1];
            iArr10[i2 + 2] = iArr2[2];
            iArr10[i2 + 3] = 3;
        }
        this.cWbN6pumKk[i2 >> 2] = intern;
        this.HISPj7KHQ7++;
        BsUTWEAMAI();
        return intern;
    }

    public final int SJowARcXwM(int i, int i2, int i3) {
        int i4 = i ^ this._seed;
        int i5 = (((i4 + (i4 >>> 9)) * 31) + i2) * 33;
        int i6 = (i5 + (i5 >>> 15)) ^ i3;
        int i7 = i6 + (i6 >>> 4);
        int i8 = i7 + (i7 >>> 15);
        return i8 ^ (i8 << 9);
    }

    public final int Wja3o2vx62(int i) {
        int HISPj7KHQ72 = HISPj7KHQ7(i);
        int[] iArr = this.eyd3OXAZgV;
        if (iArr[HISPj7KHQ72 + 3] == 0) {
            return HISPj7KHQ72;
        }
        int i2 = this.OyIbF7L6XB + ((HISPj7KHQ72 >> 3) << 2);
        if (iArr[i2 + 3] == 0) {
            return i2;
        }
        int i3 = this.OooO0Oo;
        int i4 = this.OooO0OO;
        int i5 = i3 + ((HISPj7KHQ72 >> (i4 + 2)) << i4);
        for (int i6 = i5; i6 < (1 << i4) + i5; i6 += 4) {
            if (iArr[i6 + 3] == 0) {
                return i6;
            }
        }
        int i7 = this.OooO00o;
        int i8 = i7 + 4;
        this.OooO00o = i8;
        int i9 = this.DxDJysLV5r;
        if (i8 >= (i9 << 3)) {
            if (!this.Wja3o2vx62 || i9 <= 1024) {
                this._needRehash = true;
            } else {
                throw new IllegalStateException("Spill-over slots in symbol table with " + this.HISPj7KHQ7 + " entries, hash area of " + this.DxDJysLV5r + " slots is now full (all " + (this.DxDJysLV5r >> 3) + " slots -- suspect a DoS attack based on hash collisions. You can disable the check via `JsonFactory.Feature.FAIL_ON_SYMBOL_HASH_OVERFLOW`");
            }
        }
        return i7;
    }

    public final int cWbN6pumKk(int i, int i2) {
        int i3 = i + (i >>> 15);
        int i4 = this._seed ^ ((i2 * 33) + (i3 ^ (i3 >>> 9)));
        int i5 = i4 + (i4 >>> 16);
        int i6 = i5 ^ (i5 >>> 4);
        return i6 + (i6 << 3);
    }

    public final int eyd3OXAZgV() {
        int i = this.DxDJysLV5r;
        return (i << 3) - i;
    }

    public final String toString() {
        int i = this.OyIbF7L6XB;
        int i2 = 0;
        int i3 = 0;
        for (int i4 = 3; i4 < i; i4 += 4) {
            if (this.eyd3OXAZgV[i4] != 0) {
                i3++;
            }
        }
        int i5 = this.OooO0Oo;
        int i6 = 0;
        for (int i7 = this.OyIbF7L6XB + 3; i7 < i5; i7 += 4) {
            if (this.eyd3OXAZgV[i7] != 0) {
                i6++;
            }
        }
        int i8 = this.OooO0Oo + 3;
        int i9 = this.DxDJysLV5r;
        int i10 = 0;
        for (int i11 = i8; i11 < i9 + i8; i11 += 4) {
            if (this.eyd3OXAZgV[i11] != 0) {
                i10++;
            }
        }
        int eyd3OXAZgV2 = (this.OooO00o - eyd3OXAZgV()) >> 2;
        int i12 = this.DxDJysLV5r;
        for (int i13 = 3; i13 < (i12 << 3); i13 += 4) {
            if (this.eyd3OXAZgV[i13] != 0) {
                i2++;
            }
        }
        return String.format("[%s: size=%d, hashSize=%d, %d/%d/%d/%d pri/sec/ter/spill (=%s), total:%d]", new Object[]{Wja3o2vx62.class.getName(), Integer.valueOf(this.HISPj7KHQ7), Integer.valueOf(this.DxDJysLV5r), Integer.valueOf(i3), Integer.valueOf(i6), Integer.valueOf(i10), Integer.valueOf(eyd3OXAZgV2), Integer.valueOf(i2), Integer.valueOf(i3 + i6 + i10 + eyd3OXAZgV2), Integer.valueOf(i2)});
    }

    public Wja3o2vx62(Wja3o2vx62 wja3o2vx62, boolean z, int i, boolean z2, HISPj7KHQ7 hISPj7KHQ7) {
        this.SJowARcXwM = wja3o2vx62;
        this._seed = i;
        this.BsUTWEAMAI = z;
        this.Wja3o2vx62 = z2;
        this.OooO0O0 = null;
        this.HISPj7KHQ7 = hISPj7KHQ7.HISPj7KHQ7;
        int i2 = hISPj7KHQ7.BsUTWEAMAI;
        this.DxDJysLV5r = i2;
        int i3 = i2 << 2;
        this.OyIbF7L6XB = i3;
        this.OooO0Oo = i3 + (i3 >> 1);
        this.OooO0OO = hISPj7KHQ7.cWbN6pumKk;
        this.eyd3OXAZgV = hISPj7KHQ7.eyd3OXAZgV;
        this.cWbN6pumKk = hISPj7KHQ7.DxDJysLV5r;
        this.OooO00o = hISPj7KHQ7.R7N8DF4OVS;
        this.R7N8DF4OVS = hISPj7KHQ7.Wja3o2vx62;
        this._needRehash = false;
        this._hashShared = true;
    }
}
