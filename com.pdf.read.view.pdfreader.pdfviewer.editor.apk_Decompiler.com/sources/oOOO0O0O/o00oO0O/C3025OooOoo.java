package oOOO0O0O.o00oO0o;

import java.util.Arrays;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o00oO0o.OooOoo  reason: case insensitive filesystem */
public final class C3025OooOoo {
    private int[] slots = new int[10];
    private int tos;

    public final int BsUTWEAMAI() {
        return this.slots[this.tos - 1];
    }

    public final boolean DxDJysLV5r() {
        return this.tos == 0;
    }

    public final void HISPj7KHQ7() {
        this.tos = 0;
    }

    public final void OooO00o(int i) {
        int i2 = this.tos;
        int[] iArr = this.slots;
        if (i2 >= iArr.length) {
            int[] copyOf = Arrays.copyOf(iArr, iArr.length * 2);
            C8255OooO0o0.OooOO0o(copyOf, "copyOf(this, newSize)");
            this.slots = copyOf;
        }
        int[] iArr2 = this.slots;
        int i3 = this.tos;
        this.tos = i3 + 1;
        iArr2[i3] = i;
    }

    public final int OyIbF7L6XB() {
        int[] iArr = this.slots;
        int i = this.tos - 1;
        this.tos = i;
        return iArr[i];
    }

    public final int R7N8DF4OVS(int i) {
        return this.slots[i];
    }

    public final int SJowARcXwM(int i) {
        return this.tos > 0 ? BsUTWEAMAI() : i;
    }

    public final int Wja3o2vx62() {
        return this.tos;
    }

    public final int cWbN6pumKk() {
        return this.slots[this.tos - 2];
    }

    public final int eyd3OXAZgV(int i) {
        int i2 = this.tos;
        for (int i3 = 0; i3 < i2; i3++) {
            if (this.slots[i3] == i) {
                return i3;
            }
        }
        return -1;
    }
}
