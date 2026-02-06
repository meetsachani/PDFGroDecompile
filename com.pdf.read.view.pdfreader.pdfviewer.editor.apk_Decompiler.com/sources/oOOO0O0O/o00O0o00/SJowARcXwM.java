package oOOO0O0O.o00O0O00;

import java.nio.ByteBuffer;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public final class SJowARcXwM extends C1930R7N8DF4OVS {
    private long lastSampleTimeUs;
    private int maxSampleCount = 32;
    private int sampleCount;

    public SJowARcXwM() {
        super(2);
    }

    public final int OooO00o() {
        return this.sampleCount;
    }

    public final boolean OooO0O0() {
        return this.sampleCount > 0;
    }

    public final void OooO0OO(int i) {
        C8253OooO0Oo.OooO0oo(i > 0);
        this.maxSampleCount = i;
    }

    public final long OyIbF7L6XB() {
        return this.lastSampleTimeUs;
    }

    public final boolean SJowARcXwM(C1930R7N8DF4OVS r7n8df4ovs) {
        ByteBuffer byteBuffer;
        C8253OooO0Oo.OooO0oo(!r7n8df4ovs.eyd3OXAZgV(1073741824));
        C8253OooO0Oo.OooO0oo(!r7n8df4ovs.eyd3OXAZgV(268435456));
        C8253OooO0Oo.OooO0oo(!r7n8df4ovs.eyd3OXAZgV(4));
        if (OooO0O0()) {
            if (this.sampleCount >= this.maxSampleCount) {
                return false;
            }
            ByteBuffer byteBuffer2 = r7n8df4ovs.o0000OOO;
            if (!(byteBuffer2 == null || (byteBuffer = this.o0000OOO) == null)) {
                if (byteBuffer2.remaining() + byteBuffer.position() > 3072000) {
                    return false;
                }
            }
        }
        int i = this.sampleCount;
        this.sampleCount = i + 1;
        if (i == 0) {
            this.o0000Oo0 = r7n8df4ovs.o0000Oo0;
            if (r7n8df4ovs.eyd3OXAZgV(1)) {
                DxDJysLV5r(1);
            }
        }
        ByteBuffer byteBuffer3 = r7n8df4ovs.o0000OOO;
        if (byteBuffer3 != null) {
            R7N8DF4OVS(byteBuffer3.remaining());
            this.o0000OOO.put(byteBuffer3);
        }
        this.lastSampleTimeUs = r7n8df4ovs.o0000Oo0;
        return true;
    }

    public final void Wja3o2vx62() {
        super.Wja3o2vx62();
        this.sampleCount = 0;
    }
}
