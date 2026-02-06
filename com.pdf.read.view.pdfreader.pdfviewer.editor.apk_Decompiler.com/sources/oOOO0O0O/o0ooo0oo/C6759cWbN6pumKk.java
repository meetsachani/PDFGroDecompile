package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6759cWbN6pumKk extends C6698OooO0Oo {
    public final /* synthetic */ int Wja3o2vx62;
    public int eyd3OXAZgV;

    public /* synthetic */ C6759cWbN6pumKk(int i, byte b2) {
        this.Wja3o2vx62 = i;
    }

    public final void HISPj7KHQ7(byte[] bArr) {
        switch (this.Wja3o2vx62) {
            case 0:
                int i = this.HISPj7KHQ7;
                bArr[i] = 29;
                int i2 = this.eyd3OXAZgV;
                bArr[i + 1] = (byte) ((i2 >>> 24) & 255);
                bArr[i + 2] = (byte) ((i2 >>> 16) & 255);
                bArr[i + 3] = (byte) ((i2 >>> 8) & 255);
                bArr[i + 4] = (byte) (i2 & 255);
                return;
            case 1:
                int i3 = this.HISPj7KHQ7;
                int i4 = this.eyd3OXAZgV;
                bArr[i3] = (byte) ((i4 >>> 16) & 255);
                bArr[i3 + 1] = (byte) ((i4 >>> 8) & 255);
                bArr[i3 + 2] = (byte) (i4 & 255);
                return;
            default:
                int i5 = this.HISPj7KHQ7;
                int i6 = this.eyd3OXAZgV;
                bArr[i5] = (byte) ((i6 >>> 24) & 255);
                bArr[i5 + 1] = (byte) ((i6 >>> 16) & 255);
                bArr[i5 + 2] = (byte) ((i6 >>> 8) & 255);
                bArr[i5 + 3] = (byte) (i6 & 255);
                return;
        }
    }

    public final void Wja3o2vx62(int[] iArr) {
        switch (this.Wja3o2vx62) {
            case 0:
                int i = iArr[0];
                this.HISPj7KHQ7 = i;
                iArr[0] = i + 5;
                return;
            case 1:
                int i2 = iArr[0];
                this.HISPj7KHQ7 = i2;
                iArr[0] = i2 + 3;
                return;
            default:
                int i3 = iArr[0];
                this.HISPj7KHQ7 = i3;
                iArr[0] = i3 + 4;
                return;
        }
    }

    public C6759cWbN6pumKk(int i) {
        this.Wja3o2vx62 = 0;
        this.eyd3OXAZgV = i;
    }
}
