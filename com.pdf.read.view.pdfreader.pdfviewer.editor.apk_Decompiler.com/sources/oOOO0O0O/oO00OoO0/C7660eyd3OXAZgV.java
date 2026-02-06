package oOOO0O0O.oO00ooo0;

import java.io.IOException;
import java.net.Socket;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;
import oOOO0O0O.oO0oooOO.C8797OooOooO;
import oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB;
import oOOO0O0O.oO0oooOO.Oooo0;
import oOOO0O0O.oOo0000O.C9716o00O00oO;

/* renamed from: oOOO0O0O.oO00ooo0.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7660eyd3OXAZgV implements C8797OooOooO {
    /* access modifiers changed from: private */
    public final C8803OyIbF7L6XB buffer = new Object();
    private boolean closed = false;
    private boolean controlFramesExceeded;
    private int controlFramesInWrite;
    /* access modifiers changed from: private */
    public boolean flushEnqueued = false;
    /* access modifiers changed from: private */
    public final Object lock = new Object();
    private final int maxQueuedControlFrames;
    /* access modifiers changed from: private */
    public int queuedControlFrames;
    private final C9716o00O00oO serializingExecutor;
    /* access modifiers changed from: private */
    public C8797OooOooO sink;
    /* access modifiers changed from: private */
    public Socket socket;
    /* access modifiers changed from: private */
    public final C7644DxDJysLV5r transportExceptionHandler;
    /* access modifiers changed from: private */
    public boolean writeEnqueued = false;

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public C7660eyd3OXAZgV(C9716o00O00oO o00o00oo, C7644DxDJysLV5r dxDJysLV5r) {
        C5505OooOOO0.OoooO0O(o00o00oo, "executor");
        this.serializingExecutor = o00o00oo;
        C5505OooOOO0.OoooO0O(dxDJysLV5r, "exceptionHandler");
        this.transportExceptionHandler = dxDJysLV5r;
        this.maxQueuedControlFrames = 10000;
    }

    public static /* synthetic */ void OooO0O0(C7660eyd3OXAZgV eyd3oxazgv, int i) {
        eyd3oxazgv.queuedControlFrames -= i;
    }

    public static /* synthetic */ void OooOo0o(C7660eyd3OXAZgV eyd3oxazgv) {
        eyd3oxazgv.controlFramesInWrite++;
    }

    public final void OooOoOO(C8797OooOooO oooOooO, Socket socket2) {
        C5505OooOOO0.OoooOoO(this.sink == null, "AsyncSink's becomeConnected should only be called once.");
        C5505OooOOO0.OoooO0O(oooOooO, "sink");
        this.sink = oooOooO;
        this.socket = socket2;
    }

    public final void close() {
        if (!this.closed) {
            this.closed = true;
            this.serializingExecutor.execute(new Wja3o2vx62(this, 7));
        }
    }

    public final void flush() {
        if (!this.closed) {
            C7767Wja3o2vx62.SJowARcXwM();
            try {
                synchronized (this.lock) {
                    if (this.flushEnqueued) {
                        C7767Wja3o2vx62.cWbN6pumKk();
                        return;
                    }
                    this.flushEnqueued = true;
                    this.serializingExecutor.execute(new C7645HISPj7KHQ7(this, 1));
                    C7767Wja3o2vx62.cWbN6pumKk();
                }
            } catch (Throwable th) {
                try {
                    C7767Wja3o2vx62.cWbN6pumKk();
                } catch (Throwable th2) {
                    th.addSuppressed(th2);
                }
                throw th;
            }
        } else {
            throw new IOException("closed");
        }
    }

    public final Oooo0 timeout() {
        return Oooo0.NONE;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0045, code lost:
        if (r8 == false) goto L_0x005b;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:?, code lost:
        r6.socket.close();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:27:0x004f, code lost:
        r7 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:?, code lost:
        ((oOOO0O0O.oO00ooo0.OooO0o) r6.transportExceptionHandler).Oooo(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        r6.serializingExecutor.execute(new oOOO0O0O.oO00ooo0.C7645HISPj7KHQ7(r6, 0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x0066, code lost:
        oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.cWbN6pumKk();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:35:0x0069, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void write(oOOO0O0O.oO0oooOO.C8803OyIbF7L6XB r7, long r8) {
        /*
            r6 = this;
            java.lang.String r0 = "source"
            oOOO0O0O.o0OoooOo.C5505OooOOO0.OoooO0O(r7, r0)
            boolean r0 = r6.closed
            if (r0 != 0) goto L_0x007a
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.SJowARcXwM()
            java.lang.Object r0 = r6.lock     // Catch:{ all -> 0x004d }
            monitor-enter(r0)     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r1 = r6.buffer     // Catch:{ all -> 0x002b }
            r1.write(r7, r8)     // Catch:{ all -> 0x002b }
            int r7 = r6.queuedControlFrames     // Catch:{ all -> 0x002b }
            int r8 = r6.controlFramesInWrite     // Catch:{ all -> 0x002b }
            int r7 = r7 + r8
            r6.queuedControlFrames = r7     // Catch:{ all -> 0x002b }
            r8 = 0
            r6.controlFramesInWrite = r8     // Catch:{ all -> 0x002b }
            boolean r9 = r6.controlFramesExceeded     // Catch:{ all -> 0x002b }
            r1 = 1
            if (r9 != 0) goto L_0x002d
            int r9 = r6.maxQueuedControlFrames     // Catch:{ all -> 0x002b }
            if (r7 <= r9) goto L_0x002d
            r6.controlFramesExceeded = r1     // Catch:{ all -> 0x002b }
            r8 = r1
            goto L_0x0044
        L_0x002b:
            r7 = move-exception
            goto L_0x006f
        L_0x002d:
            boolean r7 = r6.writeEnqueued     // Catch:{ all -> 0x002b }
            if (r7 != 0) goto L_0x006a
            boolean r7 = r6.flushEnqueued     // Catch:{ all -> 0x002b }
            if (r7 != 0) goto L_0x006a
            oOOO0O0O.oO0oooOO.OyIbF7L6XB r7 = r6.buffer     // Catch:{ all -> 0x002b }
            long r2 = r7.DxDJysLV5r()     // Catch:{ all -> 0x002b }
            r4 = 0
            int r7 = (r2 > r4 ? 1 : (r2 == r4 ? 0 : -1))
            if (r7 > 0) goto L_0x0042
            goto L_0x006a
        L_0x0042:
            r6.writeEnqueued = r1     // Catch:{ all -> 0x002b }
        L_0x0044:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            if (r8 == 0) goto L_0x005b
            java.net.Socket r7 = r6.socket     // Catch:{ IOException -> 0x004f }
            r7.close()     // Catch:{ IOException -> 0x004f }
            goto L_0x0057
        L_0x004d:
            r7 = move-exception
            goto L_0x0071
        L_0x004f:
            r7 = move-exception
            oOOO0O0O.oO00ooo0.DxDJysLV5r r8 = r6.transportExceptionHandler     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO00ooo0.OooO0o r8 = (oOOO0O0O.oO00ooo0.OooO0o) r8     // Catch:{ all -> 0x004d }
            r8.Oooo(r7)     // Catch:{ all -> 0x004d }
        L_0x0057:
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.cWbN6pumKk()
            return
        L_0x005b:
            oOOO0O0O.oOo0000O.o00O00oO r7 = r6.serializingExecutor     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO00ooo0.HISPj7KHQ7 r8 = new oOOO0O0O.oO00ooo0.HISPj7KHQ7     // Catch:{ all -> 0x004d }
            r9 = 0
            r8.<init>((oOOO0O0O.oO00ooo0.C7660eyd3OXAZgV) r6, (int) r9)     // Catch:{ all -> 0x004d }
            r7.execute(r8)     // Catch:{ all -> 0x004d }
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.cWbN6pumKk()
            return
        L_0x006a:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.cWbN6pumKk()
            return
        L_0x006f:
            monitor-exit(r0)     // Catch:{ all -> 0x002b }
            throw r7     // Catch:{ all -> 0x004d }
        L_0x0071:
            oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62.cWbN6pumKk()     // Catch:{ all -> 0x0075 }
            goto L_0x0079
        L_0x0075:
            r8 = move-exception
            r7.addSuppressed(r8)
        L_0x0079:
            throw r7
        L_0x007a:
            java.io.IOException r7 = new java.io.IOException
            java.lang.String r8 = "closed"
            r7.<init>(r8)
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.oO00ooo0.C7660eyd3OXAZgV.write(oOOO0O0O.oO0oooOO.OyIbF7L6XB, long):void");
    }
}
