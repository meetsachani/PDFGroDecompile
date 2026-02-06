package oOOO0O0O.o0o0O00;

import oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0O00.Wja3o2vx62  reason: case insensitive filesystem */
public final class C6224Wja3o2vx62 extends C6225cWbN6pumKk {
    private final short binaryShiftByteCount;
    private final short binaryShiftStart;

    public C6224Wja3o2vx62(C6225cWbN6pumKk cwbn6pumkk, int i, int i2) {
        super(cwbn6pumkk);
        this.binaryShiftStart = (short) i;
        this.binaryShiftByteCount = (short) i2;
    }

    public final void HISPj7KHQ7(C6227HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        int i = 0;
        while (true) {
            short s = this.binaryShiftByteCount;
            if (i < s) {
                if (i == 0 || (i == 31 && s <= 62)) {
                    hISPj7KHQ7.eyd3OXAZgV(31, 5);
                    short s2 = this.binaryShiftByteCount;
                    if (s2 > 62) {
                        hISPj7KHQ7.eyd3OXAZgV(s2 - 31, 16);
                    } else if (i == 0) {
                        hISPj7KHQ7.eyd3OXAZgV(Math.min(s2, 31), 5);
                    } else {
                        hISPj7KHQ7.eyd3OXAZgV(s2 - 31, 5);
                    }
                }
                hISPj7KHQ7.eyd3OXAZgV(bArr[this.binaryShiftStart + i], 8);
                i++;
            } else {
                return;
            }
        }
    }

    public final String toString() {
        StringBuilder sb = new StringBuilder("<");
        sb.append(this.binaryShiftStart);
        sb.append("::");
        sb.append((this.binaryShiftStart + this.binaryShiftByteCount) - 1);
        sb.append('>');
        return sb.toString();
    }
}
