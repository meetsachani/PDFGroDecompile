package oOOO0O0O.o0o0O00;

import oOOO0O0O.o0o0O00O.C6227HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0o0O00.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6220BsUTWEAMAI extends C6225cWbN6pumKk {
    private final short bitCount;
    private final short value;

    public C6220BsUTWEAMAI(C6225cWbN6pumKk cwbn6pumkk, int i, int i2) {
        super(cwbn6pumkk);
        this.value = (short) i;
        this.bitCount = (short) i2;
    }

    public final void HISPj7KHQ7(C6227HISPj7KHQ7 hISPj7KHQ7, byte[] bArr) {
        hISPj7KHQ7.eyd3OXAZgV(this.value, this.bitCount);
    }

    public final String toString() {
        short s = this.value;
        short s2 = this.bitCount;
        short s3 = (s & ((1 << s2) - 1)) | (1 << s2);
        return "<" + Integer.toBinaryString(s3 | (1 << this.bitCount)).substring(1) + '>';
    }
}
