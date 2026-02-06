package oOOO0O0O.oO00ooo0;

import java.io.IOException;
import oOOO0O0O.oO0OO0Oo.C7767Wja3o2vx62;

/* renamed from: oOOO0O0O.oO00ooo0.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C7645HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ int o0000OO;
    public final /* synthetic */ C7660eyd3OXAZgV o0000OO0;
    public final /* synthetic */ C7660eyd3OXAZgV o0000OOO;

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public C7645HISPj7KHQ7(C7660eyd3OXAZgV eyd3oxazgv, int i) {
        this(eyd3oxazgv, (byte) 0);
        this.o0000OO = i;
        switch (i) {
            case 1:
                this.o0000OOO = eyd3oxazgv;
                this(eyd3oxazgv, (byte) 0);
                C7767Wja3o2vx62.R7N8DF4OVS();
                return;
            default:
                this.o0000OOO = eyd3oxazgv;
                C7767Wja3o2vx62.R7N8DF4OVS();
                return;
        }
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r0v6, types: [oOOO0O0O.oO0oooOO.OyIbF7L6XB, java.lang.Object] */
    public final void HISPj7KHQ7() {
        int OyIbF7L6XB;
        switch (this.o0000OO) {
            case 0:
                ? obj = new Object();
                C7767Wja3o2vx62.SJowARcXwM();
                try {
                    C7767Wja3o2vx62.BsUTWEAMAI();
                    synchronized (this.o0000OOO.lock) {
                        obj.write(this.o0000OOO.buffer, this.o0000OOO.buffer.DxDJysLV5r());
                        this.o0000OOO.writeEnqueued = false;
                        OyIbF7L6XB = this.o0000OOO.queuedControlFrames;
                    }
                    this.o0000OOO.sink.write(obj, obj.o000oOoO());
                    synchronized (this.o0000OOO.lock) {
                        C7660eyd3OXAZgV.OooO0O0(this.o0000OOO, OyIbF7L6XB);
                    }
                    C7767Wja3o2vx62.cWbN6pumKk();
                    return;
                } catch (Throwable th) {
                    try {
                        C7767Wja3o2vx62.cWbN6pumKk();
                    } catch (Throwable th2) {
                        th.addSuppressed(th2);
                    }
                    throw th;
                }
            default:
                ? obj2 = new Object();
                C7767Wja3o2vx62.SJowARcXwM();
                try {
                    C7767Wja3o2vx62.BsUTWEAMAI();
                    synchronized (this.o0000OOO.lock) {
                        obj2.write(this.o0000OOO.buffer, this.o0000OOO.buffer.o000oOoO());
                        this.o0000OOO.flushEnqueued = false;
                    }
                    this.o0000OOO.sink.write(obj2, obj2.o000oOoO());
                    this.o0000OOO.sink.flush();
                    C7767Wja3o2vx62.cWbN6pumKk();
                    return;
                } catch (Throwable th3) {
                    th.addSuppressed(th3);
                    break;
                }
        }
        throw th;
    }

    public final void run() {
        C7660eyd3OXAZgV eyd3oxazgv = this.o0000OO0;
        try {
            if (eyd3oxazgv.sink != null) {
                HISPj7KHQ7();
                return;
            }
            throw new IOException("Unable to perform write due to unavailable sink.");
        } catch (Exception e) {
            ((OooO0o) eyd3oxazgv.transportExceptionHandler).Oooo(e);
        }
    }

    public C7645HISPj7KHQ7(C7660eyd3OXAZgV eyd3oxazgv, byte b2) {
        this.o0000OO0 = eyd3oxazgv;
    }
}
