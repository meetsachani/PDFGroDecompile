package oOOO0O0O.o00O0OO0;

import java.util.Arrays;
import java.util.Random;

/* renamed from: oOOO0O0O.o00O0OO0.OooooOO  reason: case insensitive filesystem */
public final class C2119OooooOO implements C2120OooooOo {
    private final int[] indexInShuffled;
    private final Random random;
    private final int[] shuffled;

    public C2119OooooOO() {
        this(new Random());
    }

    public final int BsUTWEAMAI() {
        int[] iArr = this.shuffled;
        if (iArr.length > 0) {
            return iArr[iArr.length - 1];
        }
        return -1;
    }

    public final int DxDJysLV5r() {
        int[] iArr = this.shuffled;
        if (iArr.length > 0) {
            return iArr[0];
        }
        return -1;
    }

    public final C2119OooooOO HISPj7KHQ7() {
        return new C2119OooooOO(new Random(this.random.nextLong()));
    }

    public final int R7N8DF4OVS() {
        return this.shuffled.length;
    }

    public final int SJowARcXwM(int i) {
        int i2 = this.indexInShuffled[i] - 1;
        if (i2 >= 0) {
            return this.shuffled[i2];
        }
        return -1;
    }

    public final C2119OooooOO Wja3o2vx62(int i) {
        int[] iArr = new int[i];
        int[] iArr2 = new int[i];
        int i2 = 0;
        int i3 = 0;
        while (i3 < i) {
            iArr[i3] = this.random.nextInt(this.shuffled.length + 1);
            int i4 = i3 + 1;
            int nextInt = this.random.nextInt(i4);
            iArr2[i3] = iArr2[nextInt];
            iArr2[nextInt] = i3;
            i3 = i4;
        }
        Arrays.sort(iArr);
        int[] iArr3 = new int[(this.shuffled.length + i)];
        int i5 = 0;
        int i6 = 0;
        while (true) {
            int[] iArr4 = this.shuffled;
            if (i2 >= iArr4.length + i) {
                return new C2119OooooOO(iArr3, new Random(this.random.nextLong()));
            }
            if (i5 >= i || i6 != iArr[i5]) {
                int i7 = i6 + 1;
                int i8 = iArr4[i6];
                iArr3[i2] = i8;
                if (i8 >= 0) {
                    iArr3[i2] = i8 + i;
                }
                i6 = i7;
            } else {
                iArr3[i2] = iArr2[i5];
                i5++;
            }
            i2++;
        }
    }

    public final int cWbN6pumKk(int i) {
        int i2 = this.indexInShuffled[i] + 1;
        int[] iArr = this.shuffled;
        if (i2 < iArr.length) {
            return iArr[i2];
        }
        return -1;
    }

    public final C2119OooooOO eyd3OXAZgV(int i) {
        int[] iArr = new int[(this.shuffled.length - i)];
        int i2 = 0;
        int i3 = 0;
        while (true) {
            int[] iArr2 = this.shuffled;
            if (i2 >= iArr2.length) {
                return new C2119OooooOO(iArr, new Random(this.random.nextLong()));
            }
            int i4 = iArr2[i2];
            if (i4 < 0 || i4 >= i) {
                int i5 = i2 - i3;
                if (i4 >= 0) {
                    i4 -= i;
                }
                iArr[i5] = i4;
            } else {
                i3++;
            }
            i2++;
        }
    }

    public C2119OooooOO(int[] iArr, Random random2) {
        this.shuffled = iArr;
        this.random = random2;
        this.indexInShuffled = new int[iArr.length];
        for (int i = 0; i < iArr.length; i++) {
            this.indexInShuffled[iArr[i]] = i;
        }
    }

    public C2119OooooOO(Random random2) {
        this(new int[0], random2);
    }
}
