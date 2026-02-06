package oOOO0O0O.oOo000oo;

/* renamed from: oOOO0O0O.oOo000oo.OooO0Oo  reason: case insensitive filesystem */
public final class C9748OooO0Oo {
    private int persistValue;
    private int persisted;
    private int set;
    private final int[] values = new int[10];

    public final void BsUTWEAMAI(int i, int i2) {
        int[] iArr = this.values;
        if (i < iArr.length) {
            int i3 = 1 << i;
            this.set |= i3;
            this.persistValue &= ~i3;
            this.persisted = (~i3) & this.persisted;
            iArr[i] = i2;
        }
    }

    public final boolean DxDJysLV5r(int i) {
        return ((1 << i) & this.set) != 0;
    }

    public final int HISPj7KHQ7(int i) {
        return this.values[i];
    }

    public final int R7N8DF4OVS() {
        return Integer.bitCount(this.set);
    }

    public final int Wja3o2vx62() {
        if ((this.set & 2) != 0) {
            return this.values[1];
        }
        return -1;
    }

    public final int eyd3OXAZgV(int i) {
        return (this.set & 32) != 0 ? this.values[5] : i;
    }
}
