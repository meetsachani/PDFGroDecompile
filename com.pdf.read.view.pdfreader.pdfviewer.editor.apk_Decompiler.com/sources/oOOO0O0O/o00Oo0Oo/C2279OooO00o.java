package oOOO0O0O.o00OO0oO;

import com.facebook.gamingservices.Wja3o2vx62;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import java.util.PriorityQueue;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS;
import oOOO0O0O.o00OO0o.C2261OooO0OO;
import oOOO0O0O.o00OO0o.C2262OooO0Oo;
import oOOO0O0O.o00OO0o.C2269OyIbF7L6XB;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00OO0oO.OooO00o  reason: case insensitive filesystem */
public abstract class C2279OooO00o implements C2269OyIbF7L6XB {
    private static final int NUM_INPUT_BUFFERS = 10;
    private static final int NUM_OUTPUT_BUFFERS = 2;
    private final ArrayDeque<C2283SJowARcXwM> availableInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<C2262OooO0Oo> availableOutputBuffers;
    private C2283SJowARcXwM dequeuedInputBuffer;
    private long outputStartTimeUs;
    private long playbackPositionUs;
    private long queuedInputBufferCount;
    private final PriorityQueue<C2283SJowARcXwM> queuedInputBuffers;

    public C2279OooO00o() {
        for (int i = 0; i < 10; i++) {
            this.availableInputBuffers.add(new C1930R7N8DF4OVS(1));
        }
        this.availableOutputBuffers = new ArrayDeque<>();
        for (int i2 = 0; i2 < 2; i2++) {
            this.availableOutputBuffers.add(new C2281OyIbF7L6XB(new Wja3o2vx62(this, 21)));
        }
        this.queuedInputBuffers = new PriorityQueue<>();
        this.outputStartTimeUs = C.TIME_UNSET;
    }

    /* renamed from: BsUTWEAMAI */
    public C2262OooO0Oo dequeueOutputBuffer() {
        if (this.availableOutputBuffers.isEmpty()) {
            return null;
        }
        while (!this.queuedInputBuffers.isEmpty()) {
            int i = C1919OooOo0o.HISPj7KHQ7;
            if (this.queuedInputBuffers.peek().o0000Oo0 > this.playbackPositionUs) {
                break;
            }
            C2283SJowARcXwM poll = this.queuedInputBuffers.poll();
            if (poll.eyd3OXAZgV(4)) {
                C2262OooO0Oo pollFirst = this.availableOutputBuffers.pollFirst();
                pollFirst.HISPj7KHQ7(4);
                poll.Wja3o2vx62();
                this.availableInputBuffers.add(poll);
                return pollFirst;
            }
            DxDJysLV5r(poll);
            if (SJowARcXwM()) {
                C2280OooO0O0 eyd3OXAZgV = eyd3OXAZgV();
                C2262OooO0Oo pollFirst2 = this.availableOutputBuffers.pollFirst();
                pollFirst2.R7N8DF4OVS(poll.o0000Oo0, eyd3OXAZgV, Long.MAX_VALUE);
                poll.Wja3o2vx62();
                this.availableInputBuffers.add(poll);
                return pollFirst2;
            }
            poll.Wja3o2vx62();
            this.availableInputBuffers.add(poll);
        }
        return null;
    }

    public abstract void DxDJysLV5r(C2283SJowARcXwM sJowARcXwM);

    public final void HISPj7KHQ7(long j) {
        this.outputStartTimeUs = j;
    }

    public final void OyIbF7L6XB(C2262OooO0Oo oooO0Oo) {
        oooO0Oo.Wja3o2vx62();
        this.availableOutputBuffers.add(oooO0Oo);
    }

    public final C2262OooO0Oo R7N8DF4OVS() {
        return this.availableOutputBuffers.pollFirst();
    }

    public abstract boolean SJowARcXwM();

    public final void Wja3o2vx62(C2261OooO0OO oooO0OO) {
        C8253OooO0Oo.OooO0oo(oooO0OO == this.dequeuedInputBuffer);
        C2283SJowARcXwM sJowARcXwM = (C2283SJowARcXwM) oooO0OO;
        long j = this.outputStartTimeUs;
        if (j == C.TIME_UNSET || sJowARcXwM.o0000Oo0 >= j) {
            long j2 = this.queuedInputBufferCount;
            this.queuedInputBufferCount = 1 + j2;
            sJowARcXwM.queuedInputBufferCount = j2;
            this.queuedInputBuffers.add(sJowARcXwM);
        } else {
            sJowARcXwM.Wja3o2vx62();
            this.availableInputBuffers.add(sJowARcXwM);
        }
        this.dequeuedInputBuffer = null;
    }

    public final long cWbN6pumKk() {
        return this.playbackPositionUs;
    }

    public final Object dequeueInputBuffer() {
        C8253OooO0Oo.OooOOO0(this.dequeuedInputBuffer == null);
        if (this.availableInputBuffers.isEmpty()) {
            return null;
        }
        C2283SJowARcXwM pollFirst = this.availableInputBuffers.pollFirst();
        this.dequeuedInputBuffer = pollFirst;
        return pollFirst;
    }

    public abstract C2280OooO0O0 eyd3OXAZgV();

    public void flush() {
        this.queuedInputBufferCount = 0;
        this.playbackPositionUs = 0;
        while (!this.queuedInputBuffers.isEmpty()) {
            C2283SJowARcXwM poll = this.queuedInputBuffers.poll();
            int i = C1919OooOo0o.HISPj7KHQ7;
            poll.Wja3o2vx62();
            this.availableInputBuffers.add(poll);
        }
        C2283SJowARcXwM sJowARcXwM = this.dequeuedInputBuffer;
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
