package oOOO0O0O.oO00Oo;

import java.io.OutputStream;

/* renamed from: oOOO0O0O.oO00Oo.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C7335BsUTWEAMAI extends C7340eyd3OXAZgV {
    public C7338R7N8DF4OVS o0000Oo;
    public OutputStream o0000Oo0;

    public final void Wja3o2vx62(long j) {
        long j2 = this.o0000OOO;
        super.Wja3o2vx62(j);
        long j3 = this.o0000OOO;
        C7338R7N8DF4OVS r7n8df4ovs = this.o0000Oo;
        OutputStream outputStream = this.o0000Oo0;
        r7n8df4ovs.R7N8DF4OVS(outputStream, (int) (j3 - j2), j2);
        r7n8df4ovs.eyd3OXAZgV(j3);
        outputStream.flush();
    }

    public final void close() {
        C7338R7N8DF4OVS r7n8df4ovs = this.o0000Oo;
        long SJowARcXwM = r7n8df4ovs.SJowARcXwM();
        eyd3OXAZgV(SJowARcXwM);
        Wja3o2vx62(SJowARcXwM);
        super.close();
        r7n8df4ovs.Wja3o2vx62();
    }

    public final int read() {
        this.o0000OOo = 0;
        int DxDJysLV5r = this.o0000Oo.DxDJysLV5r(this.o0000OO);
        if (DxDJysLV5r >= 0) {
            this.o0000OO++;
        }
        return DxDJysLV5r;
    }

    public final void write(int i) {
        DxDJysLV5r();
        this.o0000Oo.OyIbF7L6XB(i, this.o0000OO);
        this.o0000OO++;
    }

    public final int read(byte[] bArr, int i, int i2) {
        this.o0000OOo = 0;
        int BsUTWEAMAI = this.o0000Oo.BsUTWEAMAI(this.o0000OO, bArr, i, i2);
        if (BsUTWEAMAI > 0) {
            this.o0000OO += (long) BsUTWEAMAI;
        }
        return BsUTWEAMAI;
    }

    public final void write(byte[] bArr, int i, int i2) {
        DxDJysLV5r();
        this.o0000Oo.OooO00o(this.o0000OO, bArr, i, i2);
        this.o0000OO += (long) i2;
    }
}
