package oOOO0O0O.o00O00Oo;

import androidx.media3.decoder.DecoderException;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.util.ArrayDeque;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

/* renamed from: oOOO0O0O.o00O00Oo.OooO00o  reason: case insensitive filesystem */
public abstract class C1928OooO00o implements C1925BsUTWEAMAI {
    private int availableInputBufferCount;
    private final C1930R7N8DF4OVS[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final C1931SJowARcXwM[] availableOutputBuffers;
    private final Thread decodeThread;
    private C1930R7N8DF4OVS dequeuedInputBuffer;
    private DecoderException exception;
    private boolean flushed;
    private final Object lock = new Object();
    private long outputStartTimeUs = C.TIME_UNSET;
    private final ArrayDeque<C1930R7N8DF4OVS> queuedInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<C1931SJowARcXwM> queuedOutputBuffers = new ArrayDeque<>();
    private boolean released;
    private int skippedOutputBufferCount;

    public C1928OooO00o(C1930R7N8DF4OVS[] r7n8df4ovsArr, C1931SJowARcXwM[] sJowARcXwMArr) {
        this.availableInputBuffers = r7n8df4ovsArr;
        this.availableInputBufferCount = r7n8df4ovsArr.length;
        for (int i = 0; i < this.availableInputBufferCount; i++) {
            this.availableInputBuffers[i] = eyd3OXAZgV();
        }
        this.availableOutputBuffers = sJowARcXwMArr;
        this.availableOutputBufferCount = sJowARcXwMArr.length;
        for (int i2 = 0; i2 < this.availableOutputBufferCount; i2++) {
            this.availableOutputBuffers[i2] = DxDJysLV5r();
        }
        C1929OyIbF7L6XB oyIbF7L6XB = new C1929OyIbF7L6XB(this, 0);
        this.decodeThread = oyIbF7L6XB;
        oyIbF7L6XB.start();
    }

    public abstract DecoderException BsUTWEAMAI(Throwable th);

    public abstract C1931SJowARcXwM DxDJysLV5r();

    public final void HISPj7KHQ7(long j) {
        boolean z;
        synchronized (this.lock) {
            try {
                if (this.availableInputBufferCount != this.availableInputBuffers.length) {
                    if (!this.flushed) {
                        z = false;
                        C8253OooO0Oo.OooOOO0(z);
                        this.outputStartTimeUs = j;
                    }
                }
                z = true;
                C8253OooO0Oo.OooOOO0(z);
                this.outputStartTimeUs = j;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public final void OooO00o(C1931SJowARcXwM sJowARcXwM) {
        synchronized (this.lock) {
            sJowARcXwM.Wja3o2vx62();
            C1931SJowARcXwM[] sJowARcXwMArr = this.availableOutputBuffers;
            int i = this.availableOutputBufferCount;
            this.availableOutputBufferCount = i + 1;
            sJowARcXwMArr[i] = sJowARcXwM;
            if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                this.lock.notify();
            }
        }
    }

    public final void OooO0O0() {
        C8253OooO0Oo.OooOOO0(this.availableInputBufferCount == this.availableInputBuffers.length);
        for (C1930R7N8DF4OVS R7N8DF4OVS : this.availableInputBuffers) {
            R7N8DF4OVS.R7N8DF4OVS(1024);
        }
    }

    /* renamed from: OyIbF7L6XB */
    public final void Wja3o2vx62(C1930R7N8DF4OVS r7n8df4ovs) {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException == null) {
                    C8253OooO0Oo.OooO0oo(r7n8df4ovs == this.dequeuedInputBuffer);
                    this.queuedInputBuffers.addLast(r7n8df4ovs);
                    if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                        this.lock.notify();
                    }
                    this.dequeuedInputBuffer = null;
                } else {
                    throw decoderException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public abstract DecoderException R7N8DF4OVS(C1930R7N8DF4OVS r7n8df4ovs, C1931SJowARcXwM sJowARcXwM, boolean z);

    /* renamed from: SJowARcXwM */
    public final C1931SJowARcXwM dequeueOutputBuffer() {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException != null) {
                    throw decoderException;
                } else if (this.queuedOutputBuffers.isEmpty()) {
                    return null;
                } else {
                    C1931SJowARcXwM removeFirst = this.queuedOutputBuffers.removeFirst();
                    return removeFirst;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0040, code lost:
        if (r1.eyd3OXAZgV(4) == false) goto L_0x0046;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0042, code lost:
        r3.HISPj7KHQ7(4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0046, code lost:
        r3.o0000OO0 = r1.o0000Oo0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0050, code lost:
        if (r1.eyd3OXAZgV(134217728) == false) goto L_0x0055;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0052, code lost:
        r3.HISPj7KHQ7(134217728);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0055, code lost:
        r6 = r1.o0000Oo0;
        r8 = r13.lock;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0059, code lost:
        monitor-enter(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:?, code lost:
        r9 = r13.outputStartTimeUs;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0063, code lost:
        if (r9 == com.mbridge.msdk.playercommon.exoplayer2.C.TIME_UNSET) goto L_0x006c;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0067, code lost:
        if (r6 < r9) goto L_0x006a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x006a, code lost:
        r0 = false;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x006c, code lost:
        r0 = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x006d, code lost:
        monitor-exit(r8);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x006e, code lost:
        if (r0 != false) goto L_0x0072;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0070, code lost:
        r3.o0000OO = true;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:?, code lost:
        r0 = R7N8DF4OVS(r1, r3, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:40:0x0077, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0078, code lost:
        r0 = BsUTWEAMAI(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x007d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x007e, code lost:
        r0 = BsUTWEAMAI(r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean cWbN6pumKk() {
        /*
            r13 = this;
            java.lang.Object r0 = r13.lock
            monitor-enter(r0)
        L_0x0003:
            boolean r1 = r13.released     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x001d
            java.util.ArrayDeque<oOOO0O0O.o00O00Oo.R7N8DF4OVS> r1 = r13.queuedInputBuffers     // Catch:{ all -> 0x001a }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x0014
            int r1 = r13.availableOutputBufferCount     // Catch:{ all -> 0x001a }
            if (r1 <= 0) goto L_0x0014
            goto L_0x001d
        L_0x0014:
            java.lang.Object r1 = r13.lock     // Catch:{ all -> 0x001a }
            r1.wait()     // Catch:{ all -> 0x001a }
            goto L_0x0003
        L_0x001a:
            r1 = move-exception
            goto L_0x00c3
        L_0x001d:
            boolean r1 = r13.released     // Catch:{ all -> 0x001a }
            r2 = 0
            if (r1 == 0) goto L_0x0024
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r2
        L_0x0024:
            java.util.ArrayDeque<oOOO0O0O.o00O00Oo.R7N8DF4OVS> r1 = r13.queuedInputBuffers     // Catch:{ all -> 0x001a }
            java.lang.Object r1 = r1.removeFirst()     // Catch:{ all -> 0x001a }
            oOOO0O0O.o00O00Oo.R7N8DF4OVS r1 = (oOOO0O0O.o00O00Oo.C1930R7N8DF4OVS) r1     // Catch:{ all -> 0x001a }
            oOOO0O0O.o00O00Oo.SJowARcXwM[] r3 = r13.availableOutputBuffers     // Catch:{ all -> 0x001a }
            int r4 = r13.availableOutputBufferCount     // Catch:{ all -> 0x001a }
            r5 = 1
            int r4 = r4 - r5
            r13.availableOutputBufferCount = r4     // Catch:{ all -> 0x001a }
            r3 = r3[r4]     // Catch:{ all -> 0x001a }
            boolean r4 = r13.flushed     // Catch:{ all -> 0x001a }
            r13.flushed = r2     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            r0 = 4
            boolean r6 = r1.eyd3OXAZgV(r0)
            if (r6 == 0) goto L_0x0046
            r3.HISPj7KHQ7(r0)
            goto L_0x008e
        L_0x0046:
            long r6 = r1.o0000Oo0
            r3.o0000OO0 = r6
            r0 = 134217728(0x8000000, float:3.85186E-34)
            boolean r6 = r1.eyd3OXAZgV(r0)
            if (r6 == 0) goto L_0x0055
            r3.HISPj7KHQ7(r0)
        L_0x0055:
            long r6 = r1.o0000Oo0
            java.lang.Object r8 = r13.lock
            monitor-enter(r8)
            long r9 = r13.outputStartTimeUs     // Catch:{ all -> 0x00c0 }
            r11 = -9223372036854775807(0x8000000000000001, double:-4.9E-324)
            int r0 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r0 == 0) goto L_0x006c
            int r0 = (r6 > r9 ? 1 : (r6 == r9 ? 0 : -1))
            if (r0 < 0) goto L_0x006a
            goto L_0x006c
        L_0x006a:
            r0 = r2
            goto L_0x006d
        L_0x006c:
            r0 = r5
        L_0x006d:
            monitor-exit(r8)     // Catch:{ all -> 0x00c0 }
            if (r0 != 0) goto L_0x0072
            r3.o0000OO = r5
        L_0x0072:
            androidx.media3.decoder.DecoderException r0 = r13.R7N8DF4OVS(r1, r3, r4)     // Catch:{ RuntimeException -> 0x007d, OutOfMemoryError -> 0x0077 }
            goto L_0x0082
        L_0x0077:
            r0 = move-exception
            androidx.media3.decoder.DecoderException r0 = r13.BsUTWEAMAI(r0)
            goto L_0x0082
        L_0x007d:
            r0 = move-exception
            androidx.media3.decoder.DecoderException r0 = r13.BsUTWEAMAI(r0)
        L_0x0082:
            if (r0 == 0) goto L_0x008e
            java.lang.Object r4 = r13.lock
            monitor-enter(r4)
            r13.exception = r0     // Catch:{ all -> 0x008b }
            monitor-exit(r4)     // Catch:{ all -> 0x008b }
            return r2
        L_0x008b:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x008b }
            throw r0
        L_0x008e:
            java.lang.Object r0 = r13.lock
            monitor-enter(r0)
            boolean r4 = r13.flushed     // Catch:{ all -> 0x0099 }
            if (r4 == 0) goto L_0x009b
            r3.BsUTWEAMAI()     // Catch:{ all -> 0x0099 }
            goto L_0x00af
        L_0x0099:
            r1 = move-exception
            goto L_0x00be
        L_0x009b:
            boolean r4 = r3.o0000OO     // Catch:{ all -> 0x0099 }
            if (r4 == 0) goto L_0x00a8
            int r2 = r13.skippedOutputBufferCount     // Catch:{ all -> 0x0099 }
            int r2 = r2 + r5
            r13.skippedOutputBufferCount = r2     // Catch:{ all -> 0x0099 }
            r3.BsUTWEAMAI()     // Catch:{ all -> 0x0099 }
            goto L_0x00af
        L_0x00a8:
            r13.skippedOutputBufferCount = r2     // Catch:{ all -> 0x0099 }
            java.util.ArrayDeque<oOOO0O0O.o00O00Oo.SJowARcXwM> r2 = r13.queuedOutputBuffers     // Catch:{ all -> 0x0099 }
            r2.addLast(r3)     // Catch:{ all -> 0x0099 }
        L_0x00af:
            r1.Wja3o2vx62()     // Catch:{ all -> 0x0099 }
            oOOO0O0O.o00O00Oo.R7N8DF4OVS[] r2 = r13.availableInputBuffers     // Catch:{ all -> 0x0099 }
            int r3 = r13.availableInputBufferCount     // Catch:{ all -> 0x0099 }
            int r4 = r3 + 1
            r13.availableInputBufferCount = r4     // Catch:{ all -> 0x0099 }
            r2[r3] = r1     // Catch:{ all -> 0x0099 }
            monitor-exit(r0)     // Catch:{ all -> 0x0099 }
            return r5
        L_0x00be:
            monitor-exit(r0)     // Catch:{ all -> 0x0099 }
            throw r1
        L_0x00c0:
            r0 = move-exception
            monitor-exit(r8)     // Catch:{ all -> 0x00c0 }
            throw r0
        L_0x00c3:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o00O00Oo.C1928OooO00o.cWbN6pumKk():boolean");
    }

    public final Object dequeueInputBuffer() {
        C1930R7N8DF4OVS r7n8df4ovs;
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException == null) {
                    C8253OooO0Oo.OooOOO0(this.dequeuedInputBuffer == null);
                    int i = this.availableInputBufferCount;
                    if (i == 0) {
                        r7n8df4ovs = null;
                    } else {
                        C1930R7N8DF4OVS[] r7n8df4ovsArr = this.availableInputBuffers;
                        int i2 = i - 1;
                        this.availableInputBufferCount = i2;
                        r7n8df4ovs = r7n8df4ovsArr[i2];
                    }
                    this.dequeuedInputBuffer = r7n8df4ovs;
                } else {
                    throw decoderException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return r7n8df4ovs;
    }

    public abstract C1930R7N8DF4OVS eyd3OXAZgV();

    public final void flush() {
        synchronized (this.lock) {
            try {
                this.flushed = true;
                this.skippedOutputBufferCount = 0;
                C1930R7N8DF4OVS r7n8df4ovs = this.dequeuedInputBuffer;
                if (r7n8df4ovs != null) {
                    r7n8df4ovs.Wja3o2vx62();
                    C1930R7N8DF4OVS[] r7n8df4ovsArr = this.availableInputBuffers;
                    int i = this.availableInputBufferCount;
                    this.availableInputBufferCount = i + 1;
                    r7n8df4ovsArr[i] = r7n8df4ovs;
                    this.dequeuedInputBuffer = null;
                }
                while (!this.queuedInputBuffers.isEmpty()) {
                    C1930R7N8DF4OVS removeFirst = this.queuedInputBuffers.removeFirst();
                    removeFirst.Wja3o2vx62();
                    C1930R7N8DF4OVS[] r7n8df4ovsArr2 = this.availableInputBuffers;
                    int i2 = this.availableInputBufferCount;
                    this.availableInputBufferCount = i2 + 1;
                    r7n8df4ovsArr2[i2] = removeFirst;
                }
                while (!this.queuedOutputBuffers.isEmpty()) {
                    this.queuedOutputBuffers.removeFirst().BsUTWEAMAI();
                }
            } finally {
            }
        }
    }

    public final void release() {
        synchronized (this.lock) {
            this.released = true;
            this.lock.notify();
        }
        try {
            this.decodeThread.join();
        } catch (InterruptedException unused) {
            Thread.currentThread().interrupt();
        }
    }
}
