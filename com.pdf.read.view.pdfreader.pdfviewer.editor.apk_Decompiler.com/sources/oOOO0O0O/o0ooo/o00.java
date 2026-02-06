package oOOO0O0O.o0Ooo;

import java.math.RoundingMode;
import java.util.Arrays;
import java.util.Collections;
import java.util.Comparator;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o0OoooO.C5464DxDJysLV5r;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0oOO0O.C8258OooOO0;

public final class o00 {
    private final Object[] buffer;
    private int bufferSize;
    private final Comparator<Object> comparator;
    private final int k;
    private Object threshold;

    public o00(Comparator comparator2, int i) {
        C5505OooOOO0.OoooO0O(comparator2, "comparator");
        this.comparator = comparator2;
        this.k = i;
        boolean z = true;
        C5505OooOOO0.Oooo0OO(i, "k (%s) must be >= 0", i >= 0);
        C5505OooOOO0.Oooo0OO(i, "k (%s) must be <= Integer.MAX_VALUE / 2", i <= 1073741823);
        long j = ((long) i) * ((long) 2);
        int i2 = (int) j;
        C8258OooOO0.OooO0oO(i, 2, "checkedMultiply", j != ((long) i2) ? false : z);
        this.buffer = new Object[i2];
        this.bufferSize = 0;
        this.threshold = null;
    }

    public final void HISPj7KHQ7(Iterator it2) {
        while (it2.hasNext()) {
            Object next = it2.next();
            int i = this.k;
            if (i != 0) {
                int i2 = this.bufferSize;
                int i3 = 0;
                if (i2 == 0) {
                    this.buffer[0] = next;
                    this.threshold = next;
                    this.bufferSize = 1;
                } else if (i2 < i) {
                    Object[] objArr = this.buffer;
                    this.bufferSize = i2 + 1;
                    objArr[i2] = next;
                    if (this.comparator.compare(next, this.threshold) > 0) {
                        this.threshold = next;
                    }
                } else if (this.comparator.compare(next, this.threshold) < 0) {
                    Object[] objArr2 = this.buffer;
                    int i4 = this.bufferSize;
                    int i5 = i4 + 1;
                    this.bufferSize = i5;
                    objArr2[i4] = next;
                    int i6 = this.k * 2;
                    if (i5 == i6) {
                        int i7 = i6 - 1;
                        int eyd3OXAZgV = C5464DxDJysLV5r.eyd3OXAZgV(i7, RoundingMode.CEILING) * 3;
                        int i8 = 0;
                        int i9 = 0;
                        while (true) {
                            if (i3 >= i7) {
                                break;
                            }
                            int i10 = ((i3 + i7) + 1) >>> 1;
                            Object[] objArr3 = this.buffer;
                            Object obj = objArr3[i10];
                            objArr3[i10] = objArr3[i7];
                            int i11 = i3;
                            int i12 = i11;
                            while (i11 < i7) {
                                if (this.comparator.compare(this.buffer[i11], obj) < 0) {
                                    Object[] objArr4 = this.buffer;
                                    Object obj2 = objArr4[i12];
                                    objArr4[i12] = objArr4[i11];
                                    objArr4[i11] = obj2;
                                    i12++;
                                }
                                i11++;
                            }
                            Object[] objArr5 = this.buffer;
                            objArr5[i7] = objArr5[i12];
                            objArr5[i12] = obj;
                            int i13 = this.k;
                            if (i12 <= i13) {
                                if (i12 >= i13) {
                                    break;
                                }
                                i3 = Math.max(i12, i3 + 1);
                                i9 = i12;
                            } else {
                                i7 = i12 - 1;
                            }
                            i8++;
                            if (i8 >= eyd3OXAZgV) {
                                Arrays.sort(this.buffer, i3, i7 + 1, this.comparator);
                                break;
                            }
                        }
                        this.bufferSize = this.k;
                        this.threshold = this.buffer[i9];
                        while (true) {
                            i9++;
                            if (i9 >= this.k) {
                                break;
                            } else if (this.comparator.compare(this.buffer[i9], this.threshold) > 0) {
                                this.threshold = this.buffer[i9];
                            }
                        }
                    }
                }
            }
        }
    }

    public final List Wja3o2vx62() {
        Object[] objArr = this.buffer;
        Arrays.sort(objArr, 0, this.bufferSize, this.comparator);
        int i = this.bufferSize;
        int i2 = this.k;
        if (i > i2) {
            Object[] objArr2 = this.buffer;
            Arrays.fill(objArr2, i2, objArr2.length, (Object) null);
            int i3 = this.k;
            this.bufferSize = i3;
            this.threshold = this.buffer[i3 - 1];
        }
        return Collections.unmodifiableList(Arrays.asList(Arrays.copyOf(objArr, this.bufferSize)));
    }
}
