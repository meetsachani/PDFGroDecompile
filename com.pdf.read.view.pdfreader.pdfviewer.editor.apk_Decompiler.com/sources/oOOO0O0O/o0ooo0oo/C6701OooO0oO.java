package oOOO0O0O.o0ooO0OO;

import com.itextpdf.text.ExceptionConverter;

/* renamed from: oOOO0O0O.o0ooO0OO.OooO0oO  reason: case insensitive filesystem */
public final class C6701OooO0oO extends C6698OooO0Oo {
    public final int Wja3o2vx62;
    private o0000 buf;
    public final int eyd3OXAZgV;

    public C6701OooO0oO(o0000 o0000, int i, int i2) {
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = i2;
        this.buf = o0000;
    }

    public final void HISPj7KHQ7(byte[] bArr) {
        try {
            this.buf.OooO00o((long) this.Wja3o2vx62);
            for (int i = this.HISPj7KHQ7; i < this.HISPj7KHQ7 + this.eyd3OXAZgV; i++) {
                bArr[i] = this.buf.readByte();
            }
        } catch (Exception e) {
            throw new ExceptionConverter(e);
        }
    }

    public final void Wja3o2vx62(int[] iArr) {
        int i = iArr[0];
        this.HISPj7KHQ7 = i;
        iArr[0] = i + this.eyd3OXAZgV;
    }
}
