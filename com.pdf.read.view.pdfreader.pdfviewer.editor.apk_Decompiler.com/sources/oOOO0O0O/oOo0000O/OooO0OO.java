package oOOO0O0O.oOo0000O;

import java.io.InputStream;
import java.util.ArrayDeque;
import java.util.Queue;
import oOOO0O0O.o000OoOo.C1467HISPj7KHQ7;
import oOOO0O0O.o0O0O0Oo.OooOOO0;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oO0Ooo.C4815DxDJysLV5r;
import oOOO0O0O.oO00ooo0.OooO0O0;

public final class OooO0OO implements o000Oo0 {
    private final Queue<InputStream> messageReadQueue = new ArrayDeque();
    /* access modifiers changed from: private */
    public final o000Oo0 storedListener;
    private final OooO0O0 transportExecutor;

    public OooO0OO(o00O0OO o00o0oo, OooO0O0 oooO0O0) {
        this.storedListener = o00o0oo;
        C5505OooOOO0.OoooO0O(oooO0O0, "transportExecutor");
        this.transportExecutor = oooO0O0;
    }

    public final void DxDJysLV5r(boolean z) {
        ((OooO0O0) this.transportExecutor).Oooo000(new OooOOO0(1, this, z));
    }

    public final void HISPj7KHQ7(C9720o00O0Oo0 o00o0oo0) {
        while (true) {
            InputStream next = o00o0oo0.next();
            if (next != null) {
                this.messageReadQueue.add(next);
            } else {
                return;
            }
        }
    }

    public final InputStream R7N8DF4OVS() {
        return this.messageReadQueue.poll();
    }

    public final void Wja3o2vx62(int i) {
        ((OooO0O0) this.transportExecutor).Oooo000(new C1467HISPj7KHQ7(this, i, 5));
    }

    public final void eyd3OXAZgV(Throwable th) {
        ((OooO0O0) this.transportExecutor).Oooo000(new C4815DxDJysLV5r(15, this, th));
    }
}
