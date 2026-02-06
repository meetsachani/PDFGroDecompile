package oOOO0O0O.o0Ooo;

import java.util.Arrays;
import oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Ooo.o000Oo0o  reason: case insensitive filesystem */
public class C5255o000Oo0o {
    private static final long HASH_MASK = -4294967296L;
    private static final int MAXIMUM_CAPACITY = 1073741824;
    private static final long NEXT_MASK = 4294967295L;
    public transient long[] BsUTWEAMAI;
    public transient int DxDJysLV5r;
    public transient Object[] HISPj7KHQ7;
    public transient int[] Wja3o2vx62;
    public transient int eyd3OXAZgV;
    private transient float loadFactor;
    private transient int[] table;
    private transient int threshold;

    public C5255o000Oo0o(C5255o000Oo0o o000oo0o) {
        cWbN6pumKk(o000oo0o.eyd3OXAZgV);
        int eyd3OXAZgV2 = o000oo0o.eyd3OXAZgV();
        while (eyd3OXAZgV2 != -1) {
            C5505OooOOO0.OoooO0(eyd3OXAZgV2, o000oo0o.eyd3OXAZgV);
            OooO0OO(o000oo0o.BsUTWEAMAI(eyd3OXAZgV2), o000oo0o.HISPj7KHQ7[eyd3OXAZgV2]);
            eyd3OXAZgV2 = o000oo0o.OooO00o(eyd3OXAZgV2);
        }
    }

    public final int BsUTWEAMAI(int i) {
        C5505OooOOO0.OoooO0(i, this.eyd3OXAZgV);
        return this.Wja3o2vx62[i];
    }

    public final int DxDJysLV5r(Object obj) {
        int R7N8DF4OVS = R7N8DF4OVS(obj);
        if (R7N8DF4OVS == -1) {
            return 0;
        }
        return this.Wja3o2vx62[R7N8DF4OVS];
    }

    public void HISPj7KHQ7() {
        this.DxDJysLV5r++;
        Arrays.fill(this.HISPj7KHQ7, 0, this.eyd3OXAZgV, (Object) null);
        Arrays.fill(this.Wja3o2vx62, 0, this.eyd3OXAZgV, 0);
        Arrays.fill(this.table, -1);
        Arrays.fill(this.BsUTWEAMAI, -1);
        this.eyd3OXAZgV = 0;
    }

    public int OooO00o(int i) {
        int i2 = i + 1;
        if (i2 < this.eyd3OXAZgV) {
            return i2;
        }
        return -1;
    }

    public int OooO0O0(int i, int i2) {
        return i - 1;
    }

    public final int OooO0OO(int i, Object obj) {
        C8275HISPj7KHQ7.OooOO0O(i, "count");
        long[] jArr = this.BsUTWEAMAI;
        Object[] objArr = this.HISPj7KHQ7;
        int[] iArr = this.Wja3o2vx62;
        int eyd3OXAZgV2 = C5216Oooooo0.eyd3OXAZgV(obj);
        int[] iArr2 = this.table;
        int length = (iArr2.length - 1) & eyd3OXAZgV2;
        int i2 = this.eyd3OXAZgV;
        int i3 = iArr2[length];
        if (i3 == -1) {
            iArr2[length] = i2;
        } else {
            while (true) {
                long j = jArr[i3];
                if (((int) (j >>> 32)) != eyd3OXAZgV2 || !C4651Wja3o2vx62.OooOo00(obj, objArr[i3])) {
                    int i4 = (int) j;
                    if (i4 == -1) {
                        jArr[i3] = (HASH_MASK & j) | (NEXT_MASK & ((long) i2));
                        break;
                    }
                    i3 = i4;
                } else {
                    int i5 = iArr[i3];
                    iArr[i3] = i;
                    return i5;
                }
            }
        }
        int i6 = Integer.MAX_VALUE;
        if (i2 != Integer.MAX_VALUE) {
            int i7 = i2 + 1;
            int length2 = this.BsUTWEAMAI.length;
            if (i7 > length2) {
                int max = Math.max(1, length2 >>> 1) + length2;
                if (max >= 0) {
                    i6 = max;
                }
                if (i6 != length2) {
                    OooO0o(i6);
                }
            }
            SJowARcXwM(i2, obj, i, eyd3OXAZgV2);
            this.eyd3OXAZgV = i7;
            if (i2 >= this.threshold) {
                OooO0oO(this.table.length * 2);
            }
            this.DxDJysLV5r++;
            return 0;
        }
        throw new IllegalStateException("Cannot contain more than Integer.MAX_VALUE elements!");
    }

    public final int OooO0Oo(Object obj, int i) {
        int[] iArr = this.table;
        int length = (iArr.length - 1) & i;
        int i2 = iArr[length];
        if (i2 == -1) {
            return 0;
        }
        int i3 = -1;
        while (true) {
            if (((int) (this.BsUTWEAMAI[i2] >>> 32)) != i || !C4651Wja3o2vx62.OooOo00(obj, this.HISPj7KHQ7[i2])) {
                int i4 = (int) this.BsUTWEAMAI[i2];
                if (i4 == -1) {
                    return 0;
                }
                int i5 = i4;
                i3 = i2;
                i2 = i5;
            } else {
                int i6 = this.Wja3o2vx62[i2];
                if (i3 == -1) {
                    this.table[length] = (int) this.BsUTWEAMAI[i2];
                } else {
                    long[] jArr = this.BsUTWEAMAI;
                    jArr[i3] = (jArr[i3] & HASH_MASK) | (NEXT_MASK & ((long) ((int) jArr[i2])));
                }
                OyIbF7L6XB(i2);
                this.eyd3OXAZgV--;
                this.DxDJysLV5r++;
                return i6;
            }
        }
    }

    public void OooO0o(int i) {
        this.HISPj7KHQ7 = Arrays.copyOf(this.HISPj7KHQ7, i);
        this.Wja3o2vx62 = Arrays.copyOf(this.Wja3o2vx62, i);
        long[] jArr = this.BsUTWEAMAI;
        int length = jArr.length;
        long[] copyOf = Arrays.copyOf(jArr, i);
        if (i > length) {
            Arrays.fill(copyOf, length, i, -1);
        }
        this.BsUTWEAMAI = copyOf;
    }

    public final int OooO0o0(int i) {
        return OooO0Oo(this.HISPj7KHQ7[i], (int) (this.BsUTWEAMAI[i] >>> 32));
    }

    public final void OooO0oO(int i) {
        if (this.table.length >= 1073741824) {
            this.threshold = Integer.MAX_VALUE;
            return;
        }
        int i2 = ((int) (((float) i) * this.loadFactor)) + 1;
        int[] iArr = new int[i];
        Arrays.fill(iArr, -1);
        long[] jArr = this.BsUTWEAMAI;
        int i3 = i - 1;
        for (int i4 = 0; i4 < this.eyd3OXAZgV; i4++) {
            int i5 = (int) (jArr[i4] >>> 32);
            int i6 = i5 & i3;
            int i7 = iArr[i6];
            iArr[i6] = i4;
            jArr[i4] = (((long) i5) << 32) | (((long) i7) & NEXT_MASK);
        }
        this.threshold = i2;
        this.table = iArr;
    }

    public void OyIbF7L6XB(int i) {
        int i2 = this.eyd3OXAZgV - 1;
        if (i < i2) {
            Object[] objArr = this.HISPj7KHQ7;
            objArr[i] = objArr[i2];
            int[] iArr = this.Wja3o2vx62;
            iArr[i] = iArr[i2];
            objArr[i2] = null;
            iArr[i2] = 0;
            long[] jArr = this.BsUTWEAMAI;
            long j = jArr[i2];
            jArr[i] = j;
            jArr[i2] = -1;
            int[] iArr2 = this.table;
            int length = ((int) (j >>> 32)) & (iArr2.length - 1);
            int i3 = iArr2[length];
            if (i3 == i2) {
                iArr2[length] = i;
                return;
            }
            while (true) {
                long[] jArr2 = this.BsUTWEAMAI;
                long j2 = jArr2[i3];
                int i4 = (int) j2;
                if (i4 == i2) {
                    jArr2[i3] = (j2 & HASH_MASK) | (NEXT_MASK & ((long) i));
                    return;
                }
                i3 = i4;
            }
        } else {
            this.HISPj7KHQ7[i] = null;
            this.Wja3o2vx62[i] = 0;
            this.BsUTWEAMAI[i] = -1;
        }
    }

    public final int R7N8DF4OVS(Object obj) {
        int eyd3OXAZgV2 = C5216Oooooo0.eyd3OXAZgV(obj);
        int[] iArr = this.table;
        int i = iArr[(iArr.length - 1) & eyd3OXAZgV2];
        while (i != -1) {
            long j = this.BsUTWEAMAI[i];
            if (((int) (j >>> 32)) == eyd3OXAZgV2 && C4651Wja3o2vx62.OooOo00(obj, this.HISPj7KHQ7[i])) {
                return i;
            }
            i = (int) j;
        }
        return -1;
    }

    public void SJowARcXwM(int i, Object obj, int i2, int i3) {
        this.BsUTWEAMAI[i] = (((long) i3) << 32) | NEXT_MASK;
        this.HISPj7KHQ7[i] = obj;
        this.Wja3o2vx62[i] = i2;
    }

    public final void Wja3o2vx62(int i) {
        if (i > this.BsUTWEAMAI.length) {
            OooO0o(i);
        }
        if (i >= this.threshold) {
            OooO0oO(Math.max(2, Integer.highestOneBit(i - 1) << 1));
        }
    }

    public void cWbN6pumKk(int i) {
        C5505OooOOO0.Oooo0oO(i >= 0, "Initial capacity must be non-negative");
        int HISPj7KHQ72 = C5216Oooooo0.HISPj7KHQ7(i, (double) 1.0f);
        int[] iArr = new int[HISPj7KHQ72];
        Arrays.fill(iArr, -1);
        this.table = iArr;
        this.loadFactor = 1.0f;
        this.HISPj7KHQ7 = new Object[i];
        this.Wja3o2vx62 = new int[i];
        long[] jArr = new long[i];
        Arrays.fill(jArr, -1);
        this.BsUTWEAMAI = jArr;
        this.threshold = Math.max(1, (int) (((float) HISPj7KHQ72) * 1.0f));
    }

    public int eyd3OXAZgV() {
        return this.eyd3OXAZgV == 0 ? -1 : 0;
    }

    public C5255o000Oo0o(int i) {
        this(i, 0);
    }

    public C5255o000Oo0o(int i, int i2) {
        cWbN6pumKk(i);
    }
}
