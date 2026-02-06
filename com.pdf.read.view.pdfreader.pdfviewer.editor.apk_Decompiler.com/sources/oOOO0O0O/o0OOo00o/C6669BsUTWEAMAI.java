package oOOO0O0O.o0ooO00o;

import com.inmobi.commons.core.configs.AdConfig;

/* renamed from: oOOO0O0O.o0ooO00o.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C6669BsUTWEAMAI implements C6675OooO0Oo {
    private final byte[] getBuffer;
    private long getBufferEnd = -1;
    private long getBufferStart = -1;
    private final C6675OooO0Oo source;

    public C6669BsUTWEAMAI(C6675OooO0Oo oooO0Oo) {
        this.source = oooO0Oo;
        this.getBuffer = new byte[((int) Math.min(Math.max(oooO0Oo.length() / 4, 1), 4096))];
        this.getBufferStart = -1;
        this.getBufferEnd = -1;
    }

    public final int HISPj7KHQ7(long j, byte[] bArr, int i, int i2) {
        return this.source.HISPj7KHQ7(j, bArr, i, i2);
    }

    public final int Wja3o2vx62(long j) {
        if (j < this.getBufferStart || j > this.getBufferEnd) {
            C6675OooO0Oo oooO0Oo = this.source;
            byte[] bArr = this.getBuffer;
            int HISPj7KHQ7 = oooO0Oo.HISPj7KHQ7(j, bArr, 0, bArr.length);
            if (HISPj7KHQ7 == -1) {
                return -1;
            }
            this.getBufferStart = j;
            this.getBufferEnd = (((long) HISPj7KHQ7) + j) - 1;
        }
        return this.getBuffer[(int) (j - this.getBufferStart)] & AdConfig.NETWORK_LOAD_LIMIT_DISABLED;
    }

    public final void close() {
        this.source.close();
        this.getBufferStart = -1;
        this.getBufferEnd = -1;
    }

    public final long length() {
        return this.source.length();
    }
}
