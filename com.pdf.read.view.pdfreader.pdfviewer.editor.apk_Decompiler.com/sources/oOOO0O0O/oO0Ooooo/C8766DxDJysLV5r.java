package oOOO0O0O.oO0oooOO;

import java.io.IOException;
import kotlin.Unit;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.oO0oooOO.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8766DxDJysLV5r implements C8797OooOooO {
    public final /* synthetic */ C8797OooOooO o0000OO;
    public final /* synthetic */ C8804R7N8DF4OVS o0000OO0;

    public C8766DxDJysLV5r(C8804R7N8DF4OVS r7n8df4ovs, C8797OooOooO oooOooO) {
        this.o0000OO0 = r7n8df4ovs;
        this.o0000OO = oooOooO;
    }

    public final void close() {
        C8797OooOooO oooOooO = this.o0000OO;
        C8804R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.enter();
        try {
            oooOooO.close();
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

    public final void flush() {
        C8797OooOooO oooOooO = this.o0000OO;
        C8804R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
        r7n8df4ovs.enter();
        try {
            oooOooO.flush();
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

    public final Oooo0 timeout() {
        return this.o0000OO0;
    }

    public final String toString() {
        return "AsyncTimeout.sink(" + this.o0000OO + ')';
    }

    public final void write(C8803OyIbF7L6XB oyIbF7L6XB, long j) {
        C8255OooO0o0.OooOOO0(oyIbF7L6XB, "source");
        C8806Wja3o2vx62.Wja3o2vx62(oyIbF7L6XB.o000oOoO(), 0, j);
        while (true) {
            long j2 = 0;
            if (j > 0) {
                C8796OooOoo0 oooOoo0 = oyIbF7L6XB.o0000OO0;
                C8255OooO0o0.OooOO0(oooOoo0);
                while (true) {
                    if (j2 >= 65536) {
                        break;
                    }
                    j2 += (long) (oooOoo0.eyd3OXAZgV - oooOoo0.Wja3o2vx62);
                    if (j2 >= j) {
                        j2 = j;
                        break;
                    } else {
                        oooOoo0 = oooOoo0.R7N8DF4OVS;
                        C8255OooO0o0.OooOO0(oooOoo0);
                    }
                }
                C8797OooOooO oooOooO = this.o0000OO;
                C8804R7N8DF4OVS r7n8df4ovs = this.o0000OO0;
                r7n8df4ovs.enter();
                try {
                    oooOooO.write(oyIbF7L6XB, j2);
                    Unit unit = Unit.INSTANCE;
                    if (!r7n8df4ovs.exit()) {
                        j -= j2;
                    } else {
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
            } else {
                return;
            }
        }
    }
}
