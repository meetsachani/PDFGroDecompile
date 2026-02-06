package oOOO0O0O.o0ooO0OO;

/* renamed from: oOOO0O0O.o0ooO0OO.OooO  reason: case insensitive filesystem */
public final class C6694OooO extends C6698OooO0Oo {
    public final /* synthetic */ int Wja3o2vx62;
    public final char eyd3OXAZgV;

    public /* synthetic */ C6694OooO(char c, int i) {
        this.Wja3o2vx62 = i;
        this.eyd3OXAZgV = c;
    }

    public final void HISPj7KHQ7(byte[] bArr) {
        switch (this.Wja3o2vx62) {
            case 0:
                int i = this.HISPj7KHQ7;
                char c = this.eyd3OXAZgV;
                bArr[i] = (byte) ((c >>> 8) & 255);
                bArr[i + 1] = (byte) (c & 255);
                return;
            default:
                bArr[this.HISPj7KHQ7] = (byte) (this.eyd3OXAZgV & 255);
                return;
        }
    }

    public final void Wja3o2vx62(int[] iArr) {
        switch (this.Wja3o2vx62) {
            case 0:
                int i = iArr[0];
                this.HISPj7KHQ7 = i;
                iArr[0] = i + 2;
                return;
            default:
                int i2 = iArr[0];
                this.HISPj7KHQ7 = i2;
                iArr[0] = i2 + 1;
                return;
        }
    }
}
