package oOOO0O0O.o0OOoo0O;

import java.nio.ByteBuffer;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;

/* renamed from: oOOO0O0O.o0OOoo0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final class C4482R7N8DF4OVS extends C4306cWbN6pumKk {
    private long lastSampleTimeUs;
    private int maxSampleCount = 32;
    private int sampleCount;

    public C4482R7N8DF4OVS() {
        super(2);
    }

    public final long OooO00o() {
        return this.lastSampleTimeUs;
    }

    public final int OooO0O0() {
        return this.sampleCount;
    }

    public final boolean OooO0OO() {
        return this.sampleCount > 0;
    }

    public final void OooO0Oo(int i) {
        C3607eyd3OXAZgV.OooO00o(i > 0);
        this.maxSampleCount = i;
    }

    public final boolean OyIbF7L6XB(C4306cWbN6pumKk cwbn6pumkk) {
        ByteBuffer byteBuffer;
        C3607eyd3OXAZgV.OooO00o(!cwbn6pumkk.DxDJysLV5r(1073741824));
        C3607eyd3OXAZgV.OooO00o(!cwbn6pumkk.DxDJysLV5r(268435456));
        C3607eyd3OXAZgV.OooO00o(!cwbn6pumkk.DxDJysLV5r(4));
        if (OooO0OO()) {
            if (this.sampleCount >= this.maxSampleCount || cwbn6pumkk.DxDJysLV5r(Integer.MIN_VALUE) != DxDJysLV5r(Integer.MIN_VALUE)) {
                return false;
            }
            ByteBuffer byteBuffer2 = cwbn6pumkk.o0000OO;
            if (!(byteBuffer2 == null || (byteBuffer = this.o0000OO) == null)) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.sampleCount;
        this.sampleCount = i + 1;
        if (i == 0) {
            this.o0000OOo = cwbn6pumkk.o0000OOo;
            if (cwbn6pumkk.DxDJysLV5r(1)) {
                BsUTWEAMAI(1);
            }
        }
        if (cwbn6pumkk.DxDJysLV5r(Integer.MIN_VALUE)) {
            BsUTWEAMAI(Integer.MIN_VALUE);
        }
        ByteBuffer byteBuffer3 = cwbn6pumkk.o0000OO;
        if (byteBuffer3 != null) {
            cWbN6pumKk(byteBuffer3.remaining());
            this.o0000OO.put(byteBuffer3);
        }
        this.lastSampleTimeUs = cwbn6pumkk.o0000OOo;
        return true;
    }

    public final void Wja3o2vx62() {
        super.Wja3o2vx62();
        this.sampleCount = 0;
    }
}
