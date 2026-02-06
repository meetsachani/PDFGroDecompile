package oOOO0O0O.o0OOo0o0;

import androidx.annotation.Nullable;
import com.google.android.exoplayer2.decoder.DecoderException;
import com.google.android.exoplayer2.text.SubtitleDecoderException;
import java.util.ArrayDeque;
import oOOO0O0O.o00O00Oo.C1929OyIbF7L6XB;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0Oo0O0.C4562OooO0o0;
import oOOO0O0O.o0Oo0O0.C4565R7N8DF4OVS;
import oOOO0O0O.o0Oo0O0.OyIbF7L6XB;

public abstract class OooO0O0 implements C4301BsUTWEAMAI {
    private int availableInputBufferCount;
    private final C4306cWbN6pumKk[] availableInputBuffers;
    private int availableOutputBufferCount;
    private final OyIbF7L6XB[] availableOutputBuffers;
    private final Thread decodeThread;
    @Nullable
    private C4306cWbN6pumKk dequeuedInputBuffer;
    @Nullable
    private DecoderException exception;
    private boolean flushed;
    private final Object lock = new Object();
    private final ArrayDeque<C4306cWbN6pumKk> queuedInputBuffers = new ArrayDeque<>();
    private final ArrayDeque<OyIbF7L6XB> queuedOutputBuffers = new ArrayDeque<>();
    private boolean released;
    private int skippedOutputBufferCount;

    public OooO0O0(C4306cWbN6pumKk[] cwbn6pumkkArr, OyIbF7L6XB[] oyIbF7L6XBArr) {
        this.availableInputBuffers = cwbn6pumkkArr;
        this.availableInputBufferCount = cwbn6pumkkArr.length;
        for (int i = 0; i < this.availableInputBufferCount; i++) {
            this.availableInputBuffers[i] = new C4306cWbN6pumKk(1);
        }
        this.availableOutputBuffers = oyIbF7L6XBArr;
        this.availableOutputBufferCount = oyIbF7L6XBArr.length;
        for (int i2 = 0; i2 < this.availableOutputBufferCount; i2++) {
            this.availableOutputBuffers[i2] = new C4565R7N8DF4OVS((OyIbF7L6XB) this, 1);
        }
        C1929OyIbF7L6XB oyIbF7L6XB = new C1929OyIbF7L6XB((OyIbF7L6XB) this, 1);
        this.decodeThread = oyIbF7L6XB;
        oyIbF7L6XB.start();
    }

    public final void BsUTWEAMAI() {
        C3607eyd3OXAZgV.OooO0Oo(this.availableInputBufferCount == this.availableInputBuffers.length);
        for (C4306cWbN6pumKk cWbN6pumKk : this.availableInputBuffers) {
            cWbN6pumKk.cWbN6pumKk(1024);
        }
    }

    public final void DxDJysLV5r(OyIbF7L6XB oyIbF7L6XB) {
        synchronized (this.lock) {
            oyIbF7L6XB.Wja3o2vx62();
            OyIbF7L6XB[] oyIbF7L6XBArr = this.availableOutputBuffers;
            int i = this.availableOutputBufferCount;
            this.availableOutputBufferCount = i + 1;
            oyIbF7L6XBArr[i] = oyIbF7L6XB;
            if (!this.queuedInputBuffers.isEmpty() && this.availableOutputBufferCount > 0) {
                this.lock.notify();
            }
        }
    }

    public final void HISPj7KHQ7(C4562OooO0o0 oooO0o0) {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException == null) {
                    C3607eyd3OXAZgV.OooO00o(oooO0o0 == this.dequeuedInputBuffer);
                    this.queuedInputBuffers.addLast(oooO0o0);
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

    public abstract SubtitleDecoderException Wja3o2vx62(C4306cWbN6pumKk cwbn6pumkk, OyIbF7L6XB oyIbF7L6XB, boolean z);

    public final Object dequeueInputBuffer() {
        C4306cWbN6pumKk cwbn6pumkk;
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException == null) {
                    C3607eyd3OXAZgV.OooO0Oo(this.dequeuedInputBuffer == null);
                    int i = this.availableInputBufferCount;
                    if (i == 0) {
                        cwbn6pumkk = null;
                    } else {
                        C4306cWbN6pumKk[] cwbn6pumkkArr = this.availableInputBuffers;
                        int i2 = i - 1;
                        this.availableInputBufferCount = i2;
                        cwbn6pumkk = cwbn6pumkkArr[i2];
                    }
                    this.dequeuedInputBuffer = cwbn6pumkk;
                } else {
                    throw decoderException;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return cwbn6pumkk;
    }

    public final Object dequeueOutputBuffer() {
        synchronized (this.lock) {
            try {
                DecoderException decoderException = this.exception;
                if (decoderException != null) {
                    throw decoderException;
                } else if (this.queuedOutputBuffers.isEmpty()) {
                    return null;
                } else {
                    OyIbF7L6XB removeFirst = this.queuedOutputBuffers.removeFirst();
                    return removeFirst;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processExcHandler(RegionMaker.java:1043)
        	at jadx.core.dex.visitors.regions.RegionMaker.processTryCatchBlocks(RegionMaker.java:975)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:52)
        */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x0076  */
    public final boolean eyd3OXAZgV() {
        /*
            r8 = this;
            java.lang.Object r0 = r8.lock
            monitor-enter(r0)
        L_0x0003:
            boolean r1 = r8.released     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x001d
            java.util.ArrayDeque<oOOO0O0O.o0OOo0o0.cWbN6pumKk> r1 = r8.queuedInputBuffers     // Catch:{ all -> 0x001a }
            boolean r1 = r1.isEmpty()     // Catch:{ all -> 0x001a }
            if (r1 != 0) goto L_0x0014
            int r1 = r8.availableOutputBufferCount     // Catch:{ all -> 0x001a }
            if (r1 <= 0) goto L_0x0014
            goto L_0x001d
        L_0x0014:
            java.lang.Object r1 = r8.lock     // Catch:{ all -> 0x001a }
            r1.wait()     // Catch:{ all -> 0x001a }
            goto L_0x0003
        L_0x001a:
            r1 = move-exception
            goto L_0x00b4
        L_0x001d:
            boolean r1 = r8.released     // Catch:{ all -> 0x001a }
            r2 = 0
            if (r1 == 0) goto L_0x0024
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            return r2
        L_0x0024:
            java.util.ArrayDeque<oOOO0O0O.o0OOo0o0.cWbN6pumKk> r1 = r8.queuedInputBuffers     // Catch:{ all -> 0x001a }
            java.lang.Object r1 = r1.removeFirst()     // Catch:{ all -> 0x001a }
            oOOO0O0O.o0OOo0o0.cWbN6pumKk r1 = (oOOO0O0O.o0OOo0o0.C4306cWbN6pumKk) r1     // Catch:{ all -> 0x001a }
            oOOO0O0O.o0OOo0o0.OyIbF7L6XB[] r3 = r8.availableOutputBuffers     // Catch:{ all -> 0x001a }
            int r4 = r8.availableOutputBufferCount     // Catch:{ all -> 0x001a }
            r5 = 1
            int r4 = r4 - r5
            r8.availableOutputBufferCount = r4     // Catch:{ all -> 0x001a }
            r3 = r3[r4]     // Catch:{ all -> 0x001a }
            boolean r4 = r8.flushed     // Catch:{ all -> 0x001a }
            r8.flushed = r2     // Catch:{ all -> 0x001a }
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            r0 = 4
            boolean r6 = r1.DxDJysLV5r(r0)
            r7 = -2147483648(0xffffffff80000000, float:-0.0)
            if (r6 == 0) goto L_0x0048
            r3.HISPj7KHQ7(r0)
            goto L_0x0080
        L_0x0048:
            boolean r0 = r1.DxDJysLV5r(r7)
            if (r0 == 0) goto L_0x0051
            r3.HISPj7KHQ7(r7)
        L_0x0051:
            r0 = 134217728(0x8000000, float:3.85186E-34)
            boolean r6 = r1.DxDJysLV5r(r0)
            if (r6 == 0) goto L_0x005c
            r3.HISPj7KHQ7(r0)
        L_0x005c:
            com.google.android.exoplayer2.text.SubtitleDecoderException r0 = r8.Wja3o2vx62(r1, r3, r4)     // Catch:{ RuntimeException -> 0x006b, OutOfMemoryError -> 0x0061 }
            goto L_0x0074
        L_0x0061:
            r0 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r4 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r6 = "Unexpected decode error"
            r4.<init>(r6, r0)
        L_0x0069:
            r0 = r4
            goto L_0x0074
        L_0x006b:
            r0 = move-exception
            com.google.android.exoplayer2.text.SubtitleDecoderException r4 = new com.google.android.exoplayer2.text.SubtitleDecoderException
            java.lang.String r6 = "Unexpected decode error"
            r4.<init>(r6, r0)
            goto L_0x0069
        L_0x0074:
            if (r0 == 0) goto L_0x0080
            java.lang.Object r4 = r8.lock
            monitor-enter(r4)
            r8.exception = r0     // Catch:{ all -> 0x007d }
            monitor-exit(r4)     // Catch:{ all -> 0x007d }
            return r2
        L_0x007d:
            r0 = move-exception
            monitor-exit(r4)     // Catch:{ all -> 0x007d }
            throw r0
        L_0x0080:
            java.lang.Object r4 = r8.lock
            monitor-enter(r4)
            boolean r0 = r8.flushed     // Catch:{ all -> 0x008b }
            if (r0 == 0) goto L_0x008d
            r3.R7N8DF4OVS()     // Catch:{ all -> 0x008b }
            goto L_0x00a3
        L_0x008b:
            r0 = move-exception
            goto L_0x00b2
        L_0x008d:
            boolean r0 = r3.DxDJysLV5r(r7)     // Catch:{ all -> 0x008b }
            if (r0 == 0) goto L_0x009c
            int r0 = r8.skippedOutputBufferCount     // Catch:{ all -> 0x008b }
            int r0 = r0 + r5
            r8.skippedOutputBufferCount = r0     // Catch:{ all -> 0x008b }
            r3.R7N8DF4OVS()     // Catch:{ all -> 0x008b }
            goto L_0x00a3
        L_0x009c:
            r8.skippedOutputBufferCount = r2     // Catch:{ all -> 0x008b }
            java.util.ArrayDeque<oOOO0O0O.o0OOo0o0.OyIbF7L6XB> r0 = r8.queuedOutputBuffers     // Catch:{ all -> 0x008b }
            r0.addLast(r3)     // Catch:{ all -> 0x008b }
        L_0x00a3:
            r1.Wja3o2vx62()     // Catch:{ all -> 0x008b }
            oOOO0O0O.o0OOo0o0.cWbN6pumKk[] r0 = r8.availableInputBuffers     // Catch:{ all -> 0x008b }
            int r2 = r8.availableInputBufferCount     // Catch:{ all -> 0x008b }
            int r3 = r2 + 1
            r8.availableInputBufferCount = r3     // Catch:{ all -> 0x008b }
            r0[r2] = r1     // Catch:{ all -> 0x008b }
            monitor-exit(r4)     // Catch:{ all -> 0x008b }
            return r5
        L_0x00b2:
            monitor-exit(r4)     // Catch:{ all -> 0x008b }
            throw r0
        L_0x00b4:
            monitor-exit(r0)     // Catch:{ all -> 0x001a }
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0OOo0o0.OooO0O0.eyd3OXAZgV():boolean");
    }

    public final void flush() {
        synchronized (this.lock) {
            try {
                this.flushed = true;
                this.skippedOutputBufferCount = 0;
                C4306cWbN6pumKk cwbn6pumkk = this.dequeuedInputBuffer;
                if (cwbn6pumkk != null) {
                    cwbn6pumkk.Wja3o2vx62();
                    C4306cWbN6pumKk[] cwbn6pumkkArr = this.availableInputBuffers;
                    int i = this.availableInputBufferCount;
                    this.availableInputBufferCount = i + 1;
                    cwbn6pumkkArr[i] = cwbn6pumkk;
                    this.dequeuedInputBuffer = null;
                }
                while (!this.queuedInputBuffers.isEmpty()) {
                    C4306cWbN6pumKk removeFirst = this.queuedInputBuffers.removeFirst();
                    removeFirst.Wja3o2vx62();
                    C4306cWbN6pumKk[] cwbn6pumkkArr2 = this.availableInputBuffers;
                    int i2 = this.availableInputBufferCount;
                    this.availableInputBufferCount = i2 + 1;
                    cwbn6pumkkArr2[i2] = removeFirst;
                }
                while (!this.queuedOutputBuffers.isEmpty()) {
                    this.queuedOutputBuffers.removeFirst().R7N8DF4OVS();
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
