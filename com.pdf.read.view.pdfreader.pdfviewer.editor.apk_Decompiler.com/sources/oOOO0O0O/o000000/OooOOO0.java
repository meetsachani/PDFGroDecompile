package oOOO0O0O.o000000;

import java.lang.ref.WeakReference;
import oOOO0O0O.o00oO0o.o0000Ooo;
import oOOO0O0O.oO0oO0.C8179OooO0oO;

public final class OooOOO0 {
    private int[] hashes = new int[16];
    private int size;
    private o0000Ooo[] values = new o0000Ooo[16];

    public final void BsUTWEAMAI(int i) {
        this.size = i;
    }

    public final o0000Ooo[] DxDJysLV5r() {
        return this.values;
    }

    public final void HISPj7KHQ7(Object obj) {
        int i;
        int i2 = this.size;
        int identityHashCode = System.identityHashCode(obj);
        int i3 = -1;
        if (i2 > 0) {
            int i4 = this.size - 1;
            int i5 = 0;
            while (true) {
                if (i5 > i4) {
                    i3 = -(i5 + 1);
                    break;
                }
                int i6 = (i5 + i4) >>> 1;
                int i7 = this.hashes[i6];
                if (i7 < identityHashCode) {
                    i5 = i6 + 1;
                } else if (i7 > identityHashCode) {
                    i4 = i6 - 1;
                } else {
                    o0000Ooo o0000ooo = this.values[i6];
                    if (obj == (o0000ooo != null ? o0000ooo.get() : null)) {
                        i3 = i6;
                    } else {
                        int i8 = i6 - 1;
                        while (true) {
                            if (-1 >= i || this.hashes[i] != identityHashCode) {
                                int i9 = this.size;
                                i = i6 + 1;
                            } else {
                                o0000Ooo o0000ooo2 = this.values[i];
                                if ((o0000ooo2 != null ? o0000ooo2.get() : null) == obj) {
                                    break;
                                }
                                i8 = i - 1;
                            }
                        }
                        int i92 = this.size;
                        i = i6 + 1;
                        while (true) {
                            if (i >= i92) {
                                i = -(this.size + 1);
                                break;
                            } else if (this.hashes[i] != identityHashCode) {
                                i = -(i + 1);
                                break;
                            } else {
                                o0000Ooo o0000ooo3 = this.values[i];
                                if ((o0000ooo3 != null ? o0000ooo3.get() : null) == obj) {
                                    break;
                                }
                                i++;
                            }
                        }
                        i3 = i;
                    }
                }
            }
            if (i3 >= 0) {
                return;
            }
        }
        int i10 = -(i3 + 1);
        o0000Ooo[] o0000oooArr = this.values;
        int length = o0000oooArr.length;
        if (i2 == length) {
            int i11 = length * 2;
            o0000Ooo[] o0000oooArr2 = new o0000Ooo[i11];
            int[] iArr = new int[i11];
            int i12 = i10 + 1;
            C8179OooO0oO.Oooooo0(o0000oooArr, i12, o0000oooArr2, i10, i2);
            C8179OooO0oO.OoooooO(this.values, 0, o0000oooArr2, i10, 6);
            C8179OooO0oO.OooooO0(i12, i10, i2, this.hashes, iArr);
            C8179OooO0oO.Oooooo(i10, 6, this.hashes, iArr);
            this.values = o0000oooArr2;
            this.hashes = iArr;
        } else {
            int i13 = i10 + 1;
            C8179OooO0oO.Oooooo0(o0000oooArr, i13, o0000oooArr, i10, i2);
            int[] iArr2 = this.hashes;
            C8179OooO0oO.OooooO0(i13, i10, i2, iArr2, iArr2);
        }
        this.values[i10] = new WeakReference(obj);
        this.hashes[i10] = identityHashCode;
        this.size++;
    }

    public final int[] Wja3o2vx62() {
        return this.hashes;
    }

    public final int eyd3OXAZgV() {
        return this.size;
    }
}
