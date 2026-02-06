package oOOO0O0O.o0Oo0Oo0;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00O00oO.C2022OooOO0;
import oOOO0O0O.o0OOo0OO.C4219HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0Oo0Oo0.BsUTWEAMAI  reason: case insensitive filesystem */
public final class C4653BsUTWEAMAI {
    private final CopyOnWriteArrayList<C4654DxDJysLV5r> listeners = new CopyOnWriteArrayList<>();

    public final void HISPj7KHQ7(Handler handler, C4219HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        eyd3OXAZgV(hISPj7KHQ7);
        this.listeners.add(new C4654DxDJysLV5r(handler, hISPj7KHQ7));
    }

    public final void Wja3o2vx62(int i, long j, long j2) {
        Iterator<C4654DxDJysLV5r> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            C4654DxDJysLV5r next = it2.next();
            if (!next.released) {
                next.handler.post(new C2022OooOO0(next, j, j2, i, 3));
            }
        }
    }

    public final void eyd3OXAZgV(C4677R7N8DF4OVS r7n8df4ovs) {
        Iterator<C4654DxDJysLV5r> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            C4654DxDJysLV5r next = it2.next();
            if (next.listener == r7n8df4ovs) {
                next.DxDJysLV5r();
                this.listeners.remove(next);
            }
        }
    }
}
