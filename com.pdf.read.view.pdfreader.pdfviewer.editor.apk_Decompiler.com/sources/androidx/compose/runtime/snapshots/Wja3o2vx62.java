package androidx.compose.runtime.snapshots;

import java.util.ArrayList;
import java.util.Iterator;
import oOOO0O0O.o0ooO00o.C6676OooO0o;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0o.C8271HISPj7KHQ7;
import oOOO0O0O.oO0oOOoo.C8315OooO0o0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class Wja3o2vx62 implements Iterable, C8271HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public static final Wja3o2vx62 EMPTY = new Wja3o2vx62(0, 0, 0, (int[]) null);
    /* access modifiers changed from: private */
    public final int[] belowBound;
    /* access modifiers changed from: private */
    public final int lowerBound;
    /* access modifiers changed from: private */
    public final long lowerSet;
    /* access modifiers changed from: private */
    public final long upperSet;

    public Wja3o2vx62(long j, long j2, int i, int[] iArr) {
        this.upperSet = j;
        this.lowerSet = j2;
        this.lowerBound = i;
        this.belowBound = iArr;
    }

    public final Wja3o2vx62 OooO00o(int i) {
        int[] iArr;
        int Oooo000;
        int i2 = i;
        int i3 = this.lowerBound;
        int i4 = i2 - i3;
        if (i4 >= 0 && i4 < 64) {
            long j = 1 << i4;
            long j2 = this.lowerSet;
            if ((j2 & j) != 0) {
                return new Wja3o2vx62(this.upperSet, j2 & (~j), i3, this.belowBound);
            }
        } else if (i4 >= 64 && i4 < 128) {
            long j3 = 1 << (i4 - 64);
            long j4 = this.upperSet;
            if ((j4 & j3) != 0) {
                return new Wja3o2vx62(j4 & (~j3), this.lowerSet, i3, this.belowBound);
            }
        } else if (i4 < 0 && (iArr = this.belowBound) != null && (Oooo000 = C6676OooO0o.Oooo000(i2, iArr)) >= 0) {
            int length = iArr.length;
            int i5 = length - 1;
            if (i5 == 0) {
                return new Wja3o2vx62(this.upperSet, this.lowerSet, this.lowerBound, (int[]) null);
            }
            int[] iArr2 = new int[i5];
            if (Oooo000 > 0) {
                C8179OooO0oO.OooooO0(0, 0, Oooo000, iArr, iArr2);
            }
            if (Oooo000 < i5) {
                C8179OooO0oO.OooooO0(Oooo000, Oooo000 + 1, length, iArr, iArr2);
            }
            return new Wja3o2vx62(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
        }
        return this;
    }

    public final boolean OooO0O0(int i) {
        int[] iArr;
        int i2 = i - this.lowerBound;
        boolean z = true;
        if (i2 >= 0 && i2 < 64) {
            return ((1 << i2) & this.lowerSet) != 0;
        }
        if (i2 >= 64 && i2 < 128) {
            return ((1 << (i2 - 64)) & this.upperSet) != 0;
        }
        if (i2 > 0 || (iArr = this.belowBound) == null) {
            return false;
        }
        if (C6676OooO0o.Oooo000(i, iArr) < 0) {
            z = false;
        }
        return z;
    }

    public final int OooO0OO(int i) {
        int i2;
        int numberOfTrailingZeros;
        int[] iArr = this.belowBound;
        if (iArr != null) {
            return iArr[0];
        }
        long j = this.lowerSet;
        if (j != 0) {
            i2 = this.lowerBound;
            numberOfTrailingZeros = Long.numberOfTrailingZeros(j);
        } else {
            long j2 = this.upperSet;
            if (j2 == 0) {
                return i;
            }
            i2 = this.lowerBound + 64;
            numberOfTrailingZeros = Long.numberOfTrailingZeros(j2);
        }
        return numberOfTrailingZeros + i2;
    }

    public final Wja3o2vx62 OooO0Oo(Wja3o2vx62 wja3o2vx62) {
        Wja3o2vx62 wja3o2vx622;
        int[] iArr;
        Wja3o2vx62 wja3o2vx623 = EMPTY;
        if (wja3o2vx62 == wja3o2vx623) {
            return this;
        }
        if (this == wja3o2vx623) {
            return wja3o2vx62;
        }
        int i = wja3o2vx62.lowerBound;
        int i2 = this.lowerBound;
        if (i == i2 && wja3o2vx62.belowBound == (iArr = this.belowBound)) {
            return new Wja3o2vx62(this.upperSet | wja3o2vx62.upperSet, this.lowerSet | wja3o2vx62.lowerSet, i2, iArr);
        }
        int[] iArr2 = this.belowBound;
        int i3 = 0;
        if (iArr2 == null) {
            if (iArr2 != null) {
                for (int OooO0o0 : iArr2) {
                    wja3o2vx62 = wja3o2vx62.OooO0o0(OooO0o0);
                }
            }
            if (this.lowerSet != 0) {
                for (int i4 = 0; i4 < 64; i4++) {
                    if ((this.lowerSet & (1 << i4)) != 0) {
                        wja3o2vx62 = wja3o2vx62.OooO0o0(this.lowerBound + i4);
                    }
                }
            }
            if (this.upperSet != 0) {
                while (i3 < 64) {
                    if ((this.upperSet & (1 << i3)) != 0) {
                        wja3o2vx62 = wja3o2vx62.OooO0o0(i3 + 64 + this.lowerBound);
                    }
                    i3++;
                }
            }
            return wja3o2vx62;
        }
        int[] iArr3 = wja3o2vx62.belowBound;
        if (iArr3 != null) {
            wja3o2vx622 = this;
            for (int OooO0o02 : iArr3) {
                wja3o2vx622 = wja3o2vx622.OooO0o0(OooO0o02);
            }
        } else {
            wja3o2vx622 = this;
        }
        if (wja3o2vx62.lowerSet != 0) {
            for (int i5 = 0; i5 < 64; i5++) {
                if ((wja3o2vx62.lowerSet & (1 << i5)) != 0) {
                    wja3o2vx622 = wja3o2vx622.OooO0o0(wja3o2vx62.lowerBound + i5);
                }
            }
        }
        if (wja3o2vx62.upperSet != 0) {
            while (i3 < 64) {
                if ((wja3o2vx62.upperSet & (1 << i3)) != 0) {
                    wja3o2vx622 = wja3o2vx622.OooO0o0(i3 + 64 + wja3o2vx62.lowerBound);
                }
                i3++;
            }
        }
        return wja3o2vx622;
    }

    public final Wja3o2vx62 OooO0o0(int i) {
        int i2;
        int i3 = i;
        int i4 = this.lowerBound;
        int i5 = i3 - i4;
        long j = 0;
        if (i5 >= 0 && i5 < 64) {
            long j2 = 1 << i5;
            long j3 = this.lowerSet;
            if ((j3 & j2) == 0) {
                return new Wja3o2vx62(this.upperSet, j3 | j2, i4, this.belowBound);
            }
        } else if (i5 >= 64 && i5 < 128) {
            long j4 = 1 << (i5 - 64);
            long j5 = this.upperSet;
            if ((j5 & j4) == 0) {
                return new Wja3o2vx62(j5 | j4, this.lowerSet, i4, this.belowBound);
            }
        } else if (i5 < 128) {
            int[] iArr = this.belowBound;
            if (iArr == null) {
                return new Wja3o2vx62(this.upperSet, this.lowerSet, i4, new int[]{i});
            }
            int Oooo000 = C6676OooO0o.Oooo000(i3, iArr);
            if (Oooo000 < 0) {
                int i6 = -(Oooo000 + 1);
                int length = iArr.length;
                int[] iArr2 = new int[(length + 1)];
                C8179OooO0oO.OooooO0(0, 0, i6, iArr, iArr2);
                C8179OooO0oO.OooooO0(i6 + 1, i6, length, iArr, iArr2);
                iArr2[i6] = i3;
                return new Wja3o2vx62(this.upperSet, this.lowerSet, this.lowerBound, iArr2);
            }
        } else if (!OooO0O0(i)) {
            long j6 = this.upperSet;
            long j7 = this.lowerSet;
            int i7 = this.lowerBound;
            int i8 = ((i3 + 1) / 64) * 64;
            ArrayList arrayList = null;
            long j8 = j7;
            long j9 = j6;
            while (true) {
                if (i7 >= i8) {
                    i2 = i7;
                    break;
                }
                if (j8 != j) {
                    if (arrayList == null) {
                        arrayList = new ArrayList();
                        int[] iArr3 = this.belowBound;
                        if (iArr3 != null) {
                            for (int valueOf : iArr3) {
                                arrayList.add(Integer.valueOf(valueOf));
                            }
                        }
                    }
                    for (int i9 = 0; i9 < 64; i9++) {
                        if (((1 << i9) & j8) != 0) {
                            arrayList.add(Integer.valueOf(i9 + i7));
                        }
                    }
                    j = 0;
                }
                if (j9 == j) {
                    i2 = i8;
                    j8 = j;
                    break;
                }
                i7 += 64;
                j8 = j9;
                j9 = j;
            }
            return new Wja3o2vx62(j9, j8, i2, arrayList != null ? OooOO0.o0000oOo(arrayList) : this.belowBound).OooO0o0(i3);
        }
        return this;
    }

    public final Wja3o2vx62 SJowARcXwM(Wja3o2vx62 wja3o2vx62) {
        Wja3o2vx62 wja3o2vx622;
        int[] iArr;
        Wja3o2vx62 wja3o2vx623 = EMPTY;
        if (wja3o2vx62 == wja3o2vx623) {
            return this;
        }
        if (this == wja3o2vx623) {
            return wja3o2vx623;
        }
        int i = wja3o2vx62.lowerBound;
        int i2 = this.lowerBound;
        if (i == i2 && wja3o2vx62.belowBound == (iArr = this.belowBound)) {
            return new Wja3o2vx62(this.upperSet & (~wja3o2vx62.upperSet), this.lowerSet & (~wja3o2vx62.lowerSet), i2, iArr);
        }
        int[] iArr2 = wja3o2vx62.belowBound;
        if (iArr2 != null) {
            wja3o2vx622 = this;
            for (int OooO00o : iArr2) {
                wja3o2vx622 = wja3o2vx622.OooO00o(OooO00o);
            }
        } else {
            wja3o2vx622 = this;
        }
        if (wja3o2vx62.lowerSet != 0) {
            for (int i3 = 0; i3 < 64; i3++) {
                if ((wja3o2vx62.lowerSet & (1 << i3)) != 0) {
                    wja3o2vx622 = wja3o2vx622.OooO00o(wja3o2vx62.lowerBound + i3);
                }
            }
        }
        if (wja3o2vx62.upperSet != 0) {
            for (int i4 = 0; i4 < 64; i4++) {
                if ((wja3o2vx62.upperSet & (1 << i4)) != 0) {
                    wja3o2vx622 = wja3o2vx622.OooO00o(i4 + 64 + wja3o2vx62.lowerBound);
                }
            }
        }
        return wja3o2vx622;
    }

    public final Iterator iterator() {
        return C8315OooO0o0.HISPj7KHQ7(new SnapshotIdSet$iterator$1(this, (C9872eyd3OXAZgV<? super SnapshotIdSet$iterator$1>) null));
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder();
        sb.append(super.toString());
        sb.append(" [");
        ArrayList arrayList = new ArrayList(C8181OooOO0o.o0ooOO0(this, 10));
        Iterator it2 = iterator();
        while (it2.hasNext()) {
            arrayList.add(String.valueOf(((Number) it2.next()).intValue()));
        }
        StringBuilder sb2 = new StringBuilder();
        sb2.append("");
        int size = arrayList.size();
        int i = 0;
        for (int i2 = 0; i2 < size; i2++) {
            Object obj = arrayList.get(i2);
            boolean z = true;
            i++;
            if (i > 1) {
                sb2.append(", ");
            }
            if (obj != null) {
                z = obj instanceof CharSequence;
            }
            if (z) {
                sb2.append((CharSequence) obj);
            } else if (obj instanceof Character) {
                sb2.append(((Character) obj).charValue());
            } else {
                sb2.append(String.valueOf(obj));
            }
        }
        sb2.append("");
        sb.append(sb2.toString());
        sb.append(']');
        return sb.toString();
    }
}
