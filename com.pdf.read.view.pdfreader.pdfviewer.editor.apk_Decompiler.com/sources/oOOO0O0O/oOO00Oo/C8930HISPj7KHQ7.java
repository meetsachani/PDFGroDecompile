package oOOO0O0O.oOO00Oo;

/* renamed from: oOOO0O0O.oOO00Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public abstract class C8930HISPj7KHQ7 {
    private static final int BYTE_LENGTH = 64;
    private long byteCount;
    private byte[] xBuf = new byte[4];
    private int xBufOff = 0;

    public void BsUTWEAMAI() {
        this.byteCount = 0;
        this.xBufOff = 0;
        int i = 0;
        while (true) {
            byte[] bArr = this.xBuf;
            if (i < bArr.length) {
                bArr[i] = 0;
                i++;
            } else {
                return;
            }
        }
    }

    public abstract void DxDJysLV5r(int i, byte[] bArr);

    public final void HISPj7KHQ7() {
        long j = this.byteCount << 3;
        byte b2 = Byte.MIN_VALUE;
        while (true) {
            R7N8DF4OVS(b2);
            if (this.xBufOff != 0) {
                b2 = 0;
            } else {
                eyd3OXAZgV(j);
                Wja3o2vx62();
                return;
            }
        }
    }

    public final void R7N8DF4OVS(byte b2) {
        byte[] bArr = this.xBuf;
        int i = this.xBufOff;
        int i2 = i + 1;
        this.xBufOff = i2;
        bArr[i] = b2;
        if (i2 == bArr.length) {
            DxDJysLV5r(0, bArr);
            this.xBufOff = 0;
        }
        this.byteCount++;
    }

    public abstract void Wja3o2vx62();

    public final void cWbN6pumKk(int i, byte[] bArr) {
        int i2 = 0;
        while (this.xBufOff != 0 && i > 0) {
            R7N8DF4OVS(bArr[i2]);
            i2++;
            i--;
        }
        while (i > this.xBuf.length) {
            DxDJysLV5r(i2, bArr);
            byte[] bArr2 = this.xBuf;
            i2 += bArr2.length;
            i -= bArr2.length;
            this.byteCount += (long) bArr2.length;
        }
        while (i > 0) {
            R7N8DF4OVS(bArr[i2]);
            i2++;
            i--;
        }
    }

    public abstract void eyd3OXAZgV(long j);
}
