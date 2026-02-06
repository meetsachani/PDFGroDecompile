package oOOO0O0O.oO00ooo0;

import java.io.IOException;
import oOOO0O0O.o00O000.Oooo000;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oOo0000O.BsUTWEAMAI;

public final class OooOOOO {
    public final /* synthetic */ C7654OooOOo0 HISPj7KHQ7;
    private int allocatedBytes;
    private Runnable noPendingDataRunnable;
    private boolean pendingBufferHasEndOfStream = false;
    private final C8803OyIbF7L6XB pendingWriteBuffer = new Object();
    private final OooOOO stream;
    private final int streamId;
    private int window;

    /* JADX WARNING: type inference failed for: r1v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public OooOOOO(C7654OooOOo0 oooOOo0, int i, int i2, OooOOO oooOOO) {
        this.HISPj7KHQ7 = oooOOo0;
        this.streamId = i;
        this.window = i2;
        this.stream = oooOOO;
    }

    public final boolean BsUTWEAMAI() {
        return this.pendingWriteBuffer.o000oOoO() > 0;
    }

    public final void DxDJysLV5r(int i, boolean z, C8803OyIbF7L6XB oyIbF7L6XB) {
        this.pendingWriteBuffer.write(oyIbF7L6XB, (long) i);
        this.pendingBufferHasEndOfStream |= z;
    }

    public final void HISPj7KHQ7(int i) {
        this.allocatedBytes += i;
    }

    public final void OooO00o(int i, boolean z, C8803OyIbF7L6XB oyIbF7L6XB) {
        do {
            C7654OooOOo0 oooOOo0 = this.HISPj7KHQ7;
            int min = Math.min(i, oooOOo0.frameWriter.maxDataLength());
            int i2 = -min;
            oooOOo0.connectionState.R7N8DF4OVS(i2);
            R7N8DF4OVS(i2);
            try {
                oooOOo0.frameWriter.data(oyIbF7L6XB.o000oOoO() == ((long) min) && z, this.streamId, oyIbF7L6XB, min);
                ((BsUTWEAMAI) this.stream).OooO0OO(min);
                i -= min;
            } catch (IOException e) {
                throw new RuntimeException(e);
            }
        } while (i > 0);
    }

    public final void OooO0O0(int i, Oooo000 oooo000) {
        Runnable runnable;
        int min = Math.min(i, OyIbF7L6XB());
        int i2 = 0;
        while (BsUTWEAMAI() && min > 0) {
            if (((long) min) >= this.pendingWriteBuffer.o000oOoO()) {
                i2 += (int) this.pendingWriteBuffer.o000oOoO();
                C8803OyIbF7L6XB oyIbF7L6XB = this.pendingWriteBuffer;
                OooO00o((int) oyIbF7L6XB.o000oOoO(), this.pendingBufferHasEndOfStream, oyIbF7L6XB);
            } else {
                i2 += min;
                OooO00o(min, false, this.pendingWriteBuffer);
            }
            oooo000.o0000OO0++;
            min = Math.min(i - i2, OyIbF7L6XB());
        }
        if (!BsUTWEAMAI() && (runnable = this.noPendingDataRunnable) != null) {
            runnable.run();
            this.noPendingDataRunnable = null;
        }
    }

    public final int OyIbF7L6XB() {
        return Math.min(this.window, this.HISPj7KHQ7.connectionState.window);
    }

    public final int R7N8DF4OVS(int i) {
        if (i <= 0 || Integer.MAX_VALUE - i >= this.window) {
            int i2 = this.window + i;
            this.window = i2;
            return i2;
        }
        throw new IllegalArgumentException("Window size overflow for stream: " + this.streamId);
    }

    public final int SJowARcXwM() {
        return this.window;
    }

    public final int Wja3o2vx62() {
        return this.allocatedBytes;
    }

    public final int cWbN6pumKk() {
        return Math.max(0, Math.min(this.window, (int) this.pendingWriteBuffer.o000oOoO())) - this.allocatedBytes;
    }

    public final void eyd3OXAZgV() {
        this.allocatedBytes = 0;
    }
}
