package oOOO0O0O.oO0oooOO;

import java.io.IOException;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C8765BsUTWEAMAI implements Oooo000 {
    public final /* synthetic */ Oooo000 o0000OO;
    public final /* synthetic */ C8804R7N8DF4OVS o0000OO0;

    public C8765BsUTWEAMAI(C8804R7N8DF4OVS r7n8df4ovs, Oooo000 oooo000) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = oooo000;
    }

    public final void close() {
        Oooo000 oooo000 = this.o0000OO;
        C8804R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.enter();
        try {
            oooo000.close();
            Unit unit = Unit.INSTANCE;
            if (r7n8df4ovs.exit()) {
                throw r7n8df4ovs.access$newTimeoutException((IOException) null);
            }
        } catch (IOException e) {
            e = e;
            if (r7n8df4ovs.exit()) {
                e = r7n8df4ovs.access$newTimeoutException(e);
            }
            throw e;
        } finally {
            r7n8df4ovs.exit();
        }
    }

    public final long read(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "sink");
        Oooo000 oooo000 = this.o0000OO;
        C8804R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.enter();
        try {
            long read = oooo000.read(oyIbF7L6XB, j);
            if (!r7n8df4ovs.exit()) {
                return read;
            }
            throw r7n8df4ovs.access$newTimeoutException((IOException) null);
        } catch (IOException e) {
            e = e;
            if (r7n8df4ovs.exit()) {
                e = r7n8df4ovs.access$newTimeoutException(e);
            }
            throw e;
        } finally {
            r7n8df4ovs.exit();
        }
    }

    public final Oooo0 timeout() {
        return this.o0000OO0;
    }

    public final String toString() {
        return "AsyncTimeout.source(" + this.o0000OO + ')';
    }
}
