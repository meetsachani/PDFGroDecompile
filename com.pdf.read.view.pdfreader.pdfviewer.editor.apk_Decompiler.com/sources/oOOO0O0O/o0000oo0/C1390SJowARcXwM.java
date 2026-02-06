package oOOO0O0O.o0000oo0;

import oOOO0O0O.o0000O0.DxDJysLV5r;
import oOOO0O0O.oO0oO0.C8179OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0000oo0.SJowARcXwM  reason: case insensitive filesystem */
public final class C1390SJowARcXwM {
    private char[] buffer;
    private int capacity;
    private int gapEnd;
    private int gapStart;

    public C1390SJowARcXwM(char[] cArr, int i, int i2) {
        this.capacity = cArr.length;
        this.buffer = cArr;
        this.gapStart = i;
        this.gapEnd = i2;
    }

    public final void BsUTWEAMAI(int i, int i2, String str) {
        C8255OooO0o0.OooOOO0(str, "text");
        int length = str.length() - (i2 - i);
        if (length > Wja3o2vx62()) {
            int Wja3o2vx62 = length - Wja3o2vx62();
            int i3 = this.capacity;
            do {
                i3 *= 2;
            } while (i3 - this.capacity < Wja3o2vx62);
            char[] cArr = new char[i3];
            C8179OooO0oO.OooooOo(this.buffer, cArr, 0, 0, this.gapStart);
            int i4 = this.capacity;
            int i5 = this.gapEnd;
            int i6 = i4 - i5;
            int i7 = i3 - i6;
            C8179OooO0oO.OooooOo(this.buffer, cArr, i7, i5, i6 + i5);
            this.buffer = cArr;
            this.capacity = i3;
            this.gapEnd = i7;
        }
        int i8 = this.gapStart;
        if (i < i8 && i2 <= i8) {
            int i9 = i8 - i2;
            char[] cArr2 = this.buffer;
            C8179OooO0oO.OooooOo(cArr2, cArr2, this.gapEnd - i9, i2, i8);
            this.gapStart = i;
            this.gapEnd -= i9;
        } else if (i >= i8 || i2 < i8) {
            int Wja3o2vx622 = Wja3o2vx62() + i;
            int Wja3o2vx623 = Wja3o2vx62() + i2;
            int i10 = this.gapEnd;
            char[] cArr3 = this.buffer;
            C8179OooO0oO.OooooOo(cArr3, cArr3, this.gapStart, i10, Wja3o2vx622);
            this.gapStart += Wja3o2vx622 - i10;
            this.gapEnd = Wja3o2vx623;
        } else {
            this.gapEnd = Wja3o2vx62() + i2;
            this.gapStart = i;
        }
        DxDJysLV5r.OooOoo(str, this.buffer, this.gapStart, 0, str.length());
        this.gapStart = str.length() + this.gapStart;
    }

    public final int DxDJysLV5r() {
        return this.capacity - Wja3o2vx62();
    }

    public final void HISPj7KHQ7(StringBuilder sb) {
        sb.append(this.buffer, 0, this.gapStart);
        char[] cArr = this.buffer;
        int i = this.gapEnd;
        sb.append(cArr, i, this.capacity - i);
    }

    public final int Wja3o2vx62() {
        return this.gapEnd - this.gapStart;
    }

    public final char eyd3OXAZgV(int i) {
        int i2 = this.gapStart;
        return i < i2 ? this.buffer[i] : this.buffer[(i - i2) + this.gapEnd];
    }

    public final String toString() {
        return "";
    }
}
