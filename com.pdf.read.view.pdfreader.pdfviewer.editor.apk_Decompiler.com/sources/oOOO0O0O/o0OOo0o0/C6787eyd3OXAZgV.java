package oOOO0O0O.o0ooO0o0;

/* renamed from: oOOO0O0O.o0ooO0o0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C6787eyd3OXAZgV {
    private byte[] state = new byte[256];
    private int x;
    private int y;

    public final void HISPj7KHQ7(byte[] bArr, int i, int i2, byte[] bArr2) {
        int i3 = i2 + i;
        for (int i4 = i; i4 < i3; i4++) {
            int i5 = (this.x + 1) & 255;
            this.x = i5;
            byte[] bArr3 = this.state;
            byte b2 = bArr3[i5];
            int i6 = (this.y + b2) & 255;
            this.y = i6;
            bArr3[i5] = bArr3[i6];
            bArr3[i6] = b2;
            bArr2[i4 - i] = (byte) (bArr3[(bArr3[i5] + b2) & 255] ^ bArr[i4]);
        }
    }

    public final void Wja3o2vx62(int i, byte[] bArr) {
        for (int i2 = 0; i2 < 256; i2++) {
            this.state[i2] = (byte) i2;
        }
        this.x = 0;
        this.y = 0;
        int i3 = 0;
        int i4 = 0;
        for (int i5 = 0; i5 < 256; i5++) {
            byte b2 = bArr[i3];
            byte[] bArr2 = this.state;
            byte b3 = bArr2[i5];
            i4 = (b2 + b3 + i4) & 255;
            bArr2[i5] = bArr2[i4];
            bArr2[i4] = b3;
            i3 = (i3 + 1) % i;
        }
    }
}
