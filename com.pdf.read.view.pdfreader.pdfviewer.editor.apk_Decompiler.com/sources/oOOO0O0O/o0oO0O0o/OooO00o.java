package oOOO0O0O.o0Oo0O0O;

import androidx.annotation.Nullable;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OO.R7N8DF4OVS;
import oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk;
import oOOO0O0O.o0Oo0O0.C4562OooO0o0;
import oOOO0O0O.o0Oo0O0.OooO0O0;
import oOOO0O0O.o0Oo0O0.OooO0o;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

public abstract class OooO00o implements OooO0O0 {
    private static final int NUM_INPUT_BUFFERS = 10;
    private static final int NUM_OUTPUT_BUFFERS = 2;
    private final ArrayDeque<C4576SJowARcXwM> availableInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<OooO0o> availableOutputBuffers;
    @Nullable
    private C4576SJowARcXwM dequeuedInputBuffer;
    private long playbackPositionUs;
    private long queuedInputBufferCount;
    private final PriorityQueue<C4576SJowARcXwM> queuedInputBuffers;

    public OooO00o() {
        for (int i = 0; i < 10; i++) {
            this.availableInputBuffers.add(new C4306cWbN6pumKk(1));
        }
        this.availableOutputBuffers = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.availableOutputBuffers.add(new C4574OyIbF7L6XB(new R7N8DF4OVS(this, 25)));
        }
        this.queuedInputBuffers = new PriorityQueue<>();
    }

    public final OooO0o BsUTWEAMAI() {
        return this.availableOutputBuffers.pollFirst();
    }

    /* renamed from: DxDJysLV5r */
    public OooO0o dequeueOutputBuffer() {
        if (this.availableOutputBuffers.isEmpty()) {
            return null;
        }
        while (!this.queuedInputBuffers.isEmpty()) {
            int i = C4650Oooo0o0.HISPj7KHQ7;
            if (this.queuedInputBuffers.peek().o0000OOo > this.playbackPositionUs) {
                break;
            }
            C4576SJowARcXwM poll = this.queuedInputBuffers.poll();
            if (poll.DxDJysLV5r(4)) {
                OooO0o pollFirst = this.availableOutputBuffers.pollFirst();
                pollFirst.HISPj7KHQ7(4);
                poll.Wja3o2vx62();
                this.availableInputBuffers.add(poll);
                return pollFirst;
            }
            eyd3OXAZgV(poll);
            if (cWbN6pumKk()) {
                OooO0O0 Wja3o2vx62 = Wja3o2vx62();
                OooO0o pollFirst2 = this.availableOutputBuffers.pollFirst();
                pollFirst2.cWbN6pumKk(poll.o0000OOo, Wja3o2vx62, Long.MAX_VALUE);
                poll.Wja3o2vx62();
                this.availableInputBuffers.add(poll);
                return pollFirst2;
            }
            poll.Wja3o2vx62();
            this.availableInputBuffers.add(poll);
        }
        return null;
    }

    public final void HISPj7KHQ7(C4562OooO0o0 oooO0o0) {
        C3607eyd3OXAZgV.OooO00o(oooO0o0 == this.dequeuedInputBuffer);
        C4576SJowARcXwM sJowARcXwM = (C4576SJowARcXwM) oooO0o0;
        if (sJowARcXwM.DxDJysLV5r(Integer.MIN_VALUE)) {
            sJowARcXwM.Wja3o2vx62();
            this.availableInputBuffers.add(sJowARcXwM);
        } else {
            long j = this.queuedInputBufferCount;
            this.queuedInputBufferCount = 1 + j;
            sJowARcXwM.queuedInputBufferCount = j;
            this.queuedInputBuffers.add(sJowARcXwM);
        }
        this.dequeuedInputBuffer = null;
    }

    public final long R7N8DF4OVS() {
        return this.playbackPositionUs;
    }

    public final void SJowARcXwM(OooO0o oooO0o) {
        oooO0o.Wja3o2vx62();
        this.availableOutputBuffers.add(oooO0o);
    }

    public abstract OooO0O0 Wja3o2vx62();

    public abstract boolean cWbN6pumKk();

    public final Object dequeueInputBuffer() {
        C3607eyd3OXAZgV.OooO0Oo(this.dequeuedInputBuffer == null);
        if (this.availableInputBuffers.isEmpty()) {
            return null;
        }
        C4576SJowARcXwM pollFirst = this.availableInputBuffers.pollFirst();
        this.dequeuedInputBuffer = pollFirst;
        return pollFirst;
    }

    public abstract void eyd3OXAZgV(C4576SJowARcXwM sJowARcXwM);

    public void flush() {
        this.queuedInputBufferCount = 0;
        this.playbackPositionUs = 0;
        while (!this.queuedInputBuffers.isEmpty()) {
            C4576SJowARcXwM poll = this.queuedInputBuffers.poll();
            int i = C4650Oooo0o0.HISPj7KHQ7;
            poll.Wja3o2vx62();
            this.availableInputBuffers.add(poll);
        }
        C4576SJowARcXwM sJowARcXwM = this.dequeuedInputBuffer;
        if (sJowARcXwM != null) {
            sJowARcXwM.Wja3o2vx62();
            this.availableInputBuffers.add(sJowARcXwM);
            this.dequeuedInputBuffer = null;
        }
    }

    public void release() {
    }

    public final void setPositionUs(long j) {
        this.playbackPositionUs = j;
    }
}
