package oOOO0O0O.o00O0Oo0;

import android.os.Handler;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00O00o.C1937HISPj7KHQ7;
import oOOO0O0O.o00O00oO.C2022OooOO0;

/* renamed from: oOOO0O0O.o00O0Oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C2146DxDJysLV5r {
    private final CopyOnWriteArrayList<C2166eyd3OXAZgV> listeners = new CopyOnWriteArrayList<>();

    public final void HISPj7KHQ7(Handler handler, C1937HISPj7KHQ7 hISPj7KHQ7) {
        hISPj7KHQ7.getClass();
        eyd3OXAZgV(hISPj7KHQ7);
        this.listeners.add(new C2166eyd3OXAZgV(handler, hISPj7KHQ7));
    }

    public final void Wja3o2vx62(int i, long j, long j2) {
        Iterator<C2166eyd3OXAZgV> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            C2166eyd3OXAZgV next = it2.next();
            if (!next.released) {
                next.handler.post(new C2022OooOO0(next, j, j2, i, 1));
            }
        }
    }

    public final void eyd3OXAZgV(C2145BsUTWEAMAI bsUTWEAMAI) {
        Iterator<C2166eyd3OXAZgV> it2 = this.listeners.iterator();
        while (it2.hasNext()) {
            C2166eyd3OXAZgV next = it2.next();
            if (next.listener == bsUTWEAMAI) {
                next.DxDJysLV5r();
                this.listeners.remove(next);
            }
        }
    }
}
