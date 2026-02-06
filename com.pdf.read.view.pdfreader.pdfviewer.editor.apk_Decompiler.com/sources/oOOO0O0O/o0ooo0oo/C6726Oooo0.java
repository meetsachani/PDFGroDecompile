package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.Oooo0  reason: case insensitive filesystem */
public final class C6726Oooo0 implements Cloneable {
    private transient int count;
    private float loadFactor = 0.75f;
    private transient C6729Oooo00o[] table = new C6729Oooo00o[150];
    private int threshold = ((int) (((float) 150) * 0.75f));

    public final long HISPj7KHQ7(long j) {
        C6729Oooo00o[] oooo00oArr = this.table;
        int i = (int) ((j >>> 32) ^ j);
        for (C6729Oooo00o oooo00o = oooo00oArr[(Integer.MAX_VALUE & i) % oooo00oArr.length]; oooo00o != null; oooo00o = oooo00o.DxDJysLV5r) {
            if (oooo00o.HISPj7KHQ7 == i && oooo00o.Wja3o2vx62 == j) {
                return oooo00o.eyd3OXAZgV;
            }
        }
        return 0;
    }

    public final long[] Wja3o2vx62() {
        int i;
        long[] jArr = new long[this.count];
        int length = this.table.length;
        int i2 = 0;
        C6729Oooo00o oooo00o = null;
        while (true) {
            if (oooo00o == null) {
                while (true) {
                    i = length - 1;
                    if (length <= 0 || (oooo00o = this.table[i]) != null) {
                        length = i;
                    } else {
                        length = i;
                    }
                }
                length = i;
            }
            if (oooo00o == null) {
                return jArr;
            }
            C6729Oooo00o oooo00o2 = oooo00o.DxDJysLV5r;
            jArr[i2] = oooo00o.Wja3o2vx62;
            oooo00o = oooo00o2;
            i2++;
        }
    }

    public final Object clone() {
        try {
            C6726Oooo0 oooo0 = (C6726Oooo0) super.clone();
            oooo0.table = new C6729Oooo00o[this.table.length];
            int length = this.table.length;
            while (true) {
                int i = length - 1;
                if (length <= 0) {
                    return oooo0;
                }
                C6729Oooo00o[] oooo00oArr = oooo0.table;
                C6729Oooo00o oooo00o = this.table[i];
                oooo00oArr[i] = oooo00o != null ? (C6729Oooo00o) oooo00o.clone() : null;
                length = i;
            }
        } catch (CloneNotSupportedException unused) {
            throw new InternalError();
        }
    }

    public final void eyd3OXAZgV(long j, long j2) {
        C6729Oooo00o[] oooo00oArr = this.table;
        int i = (int) ((j >>> 32) ^ j);
        int i2 = i & Integer.MAX_VALUE;
        int length = i2 % oooo00oArr.length;
        for (C6729Oooo00o oooo00o = oooo00oArr[length]; oooo00o != null; oooo00o = oooo00o.DxDJysLV5r) {
            if (oooo00o.HISPj7KHQ7 == i && oooo00o.Wja3o2vx62 == j) {
                oooo00o.eyd3OXAZgV = j2;
                return;
            }
        }
        if (this.count >= this.threshold) {
            C6729Oooo00o[] oooo00oArr2 = this.table;
            int length2 = oooo00oArr2.length;
            int i3 = (length2 * 2) + 1;
            C6729Oooo00o[] oooo00oArr3 = new C6729Oooo00o[i3];
            this.threshold = (int) (((float) i3) * this.loadFactor);
            this.table = oooo00oArr3;
            while (true) {
                int i4 = length2 - 1;
                if (length2 <= 0) {
                    break;
                }
                C6729Oooo00o oooo00o2 = oooo00oArr2[i4];
                while (oooo00o2 != null) {
                    C6729Oooo00o oooo00o3 = oooo00o2.DxDJysLV5r;
                    int i5 = (oooo00o2.HISPj7KHQ7 & Integer.MAX_VALUE) % i3;
                    oooo00o2.DxDJysLV5r = oooo00oArr3[i5];
                    oooo00oArr3[i5] = oooo00o2;
                    oooo00o2 = oooo00o3;
                }
                length2 = i4;
            }
            oooo00oArr = this.table;
            length = i2 % oooo00oArr.length;
        }
        int i6 = length;
        oooo00oArr[i6] = new C6729Oooo00o(i, j, j2, oooo00oArr[i6]);
        this.count++;
    }
}
