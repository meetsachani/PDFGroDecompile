package oOOO0O0O.OoooOo0;

import oOOO0O0O.oO0oO0.C8179OooO0oO;

/* renamed from: oOOO0O0O.OoooOo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C0768BsUTWEAMAI {
    private int capacityBitmask;
    private int[] elements;
    private int head;
    private int tail;

    public C0768BsUTWEAMAI() {
        int highestOneBit = Integer.bitCount(8) != 1 ? Integer.highestOneBit(7) << 1 : 8;
        this.capacityBitmask = highestOneBit - 1;
        this.elements = new int[highestOneBit];
    }

    public final int DxDJysLV5r() {
        int i = this.head;
        if (i != this.tail) {
            int i2 = this.elements[i];
            this.head = (i + 1) & this.capacityBitmask;
            return i2;
        }
        throw new ArrayIndexOutOfBoundsException();
    }

    public final void HISPj7KHQ7(int i) {
        int[] iArr = this.elements;
        int i2 = this.tail;
        iArr[i2] = i;
        int i3 = this.capacityBitmask & (i2 + 1);
        this.tail = i3;
        int i4 = this.head;
        if (i3 == i4) {
            int length = iArr.length;
            int i5 = length - i4;
            int i6 = length << 1;
            if (i6 >= 0) {
                int[] iArr2 = new int[i6];
                C8179OooO0oO.OooooO0(0, i4, length, iArr, iArr2);
                C8179OooO0oO.OooooO0(i5, 0, this.head, this.elements, iArr2);
                this.elements = iArr2;
                this.head = 0;
                this.tail = length;
                this.capacityBitmask = i6 - 1;
                return;
            }
            throw new RuntimeException("Max array capacity exceeded");
        }
    }

    public final void Wja3o2vx62() {
        this.tail = this.head;
    }

    public final boolean eyd3OXAZgV() {
        return this.head == this.tail;
    }
}
