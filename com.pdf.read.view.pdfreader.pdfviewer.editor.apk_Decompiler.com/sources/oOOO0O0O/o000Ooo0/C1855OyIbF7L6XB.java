package oOOO0O0O.o000ooo0;

import java.util.concurrent.atomic.AtomicReference;
import oOOO0O0O.Oooo0.DxDJysLV5r;
import oOOO0O0O.Oooo0O0.C0613Wja3o2vx62;

/* renamed from: oOOO0O0O.o000ooo0.OyIbF7L6XB  reason: case insensitive filesystem */
public final class C1855OyIbF7L6XB extends DxDJysLV5r {
    public final /* synthetic */ AtomicReference HISPj7KHQ7;
    public final /* synthetic */ C0613Wja3o2vx62 Wja3o2vx62;

    public C1855OyIbF7L6XB(AtomicReference atomicReference, C0613Wja3o2vx62 wja3o2vx62) {
        this.HISPj7KHQ7 = atomicReference;
        this.Wja3o2vx62 = wja3o2vx62;
    }

    public final C0613Wja3o2vx62 HISPj7KHQ7() {
        return this.Wja3o2vx62;
    }

    public final void Wja3o2vx62(Object obj) {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.HISPj7KHQ7.get();
        if (dxDJysLV5r != null) {
            dxDJysLV5r.Wja3o2vx62(obj);
            return;
        }
        throw new IllegalStateException("Operation cannot be started before fragment is in created state");
    }

    public final void eyd3OXAZgV() {
        DxDJysLV5r dxDJysLV5r = (DxDJysLV5r) this.HISPj7KHQ7.getAndSet((Object) null);
        if (dxDJysLV5r != null) {
            dxDJysLV5r.eyd3OXAZgV();
        }
    }
}
