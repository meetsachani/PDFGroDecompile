package oOOO0O0O.o0Oo0;

import android.os.Handler;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.IOException;
import java.util.Iterator;
import java.util.concurrent.CopyOnWriteArrayList;
import oOOO0O0O.o00O00o0.C1994OoooOOo;
import oOOO0O0O.o00O0OO0.C2087OooOo0;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;

/* renamed from: oOOO0O0O.o0Oo0.OooOoO0  reason: case insensitive filesystem */
public final class C4519OooOoO0 {
    public final int HISPj7KHQ7;
    public final OooOo00 Wja3o2vx62;
    private final CopyOnWriteArrayList<OooOo> listenerAndHandlers;
    private final long mediaTimeOffsetMs;

    public C4519OooOoO0() {
        this(new CopyOnWriteArrayList(), 0, (OooOo00) null);
    }

    public final void BsUTWEAMAI(OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4517OooOo0o(this, next.Wja3o2vx62, oooOO0, oooOo0, 0));
        }
    }

    public final void DxDJysLV5r(OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4517OooOo0o(this, next.Wja3o2vx62, oooOO0, oooOo0, 1));
        }
    }

    /* JADX WARNING: type inference failed for: r1v0, types: [oOOO0O0O.o0Oo0.OooOo, java.lang.Object] */
    public final void HISPj7KHQ7(Handler handler, C4518OooOoO oooOoO) {
        handler.getClass();
        oooOoO.getClass();
        CopyOnWriteArrayList<OooOo> copyOnWriteArrayList = this.listenerAndHandlers;
        ? obj = new Object();
        obj.HISPj7KHQ7 = handler;
        obj.Wja3o2vx62 = oooOoO;
        copyOnWriteArrayList.add(obj);
    }

    public final C4519OooOoO0 OyIbF7L6XB(int i, OooOo00 oooOo00) {
        return new C4519OooOoO0(this.listenerAndHandlers, i, oooOo00);
    }

    public final void R7N8DF4OVS(OooOO0 oooOO0, C2087OooOo0 oooOo0, IOException iOException, boolean z) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C1994OoooOOo(this, next.Wja3o2vx62, oooOO0, oooOo0, iOException, z, 2));
        }
    }

    public final void SJowARcXwM(C4518OooOoO oooOoO) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            if (next.Wja3o2vx62 == oooOoO) {
                this.listenerAndHandlers.remove(next);
            }
        }
    }

    public final long Wja3o2vx62(long j) {
        long OooOoOO = C4650Oooo0o0.OooOoOO(j);
        return OooOoOO == C.TIME_UNSET ? C.TIME_UNSET : this.mediaTimeOffsetMs + OooOoOO;
    }

    public final void cWbN6pumKk(OooOO0 oooOO0, C2087OooOo0 oooOo0) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C4517OooOo0o(this, next.Wja3o2vx62, oooOO0, oooOo0, 2));
        }
    }

    public final void eyd3OXAZgV(C2087OooOo0 oooOo0) {
        Iterator<OooOo> it2 = this.listenerAndHandlers.iterator();
        while (it2.hasNext()) {
            OooOo next = it2.next();
            C4650Oooo0o0.OooOo0o(next.HISPj7KHQ7, new C3429HISPj7KHQ7(this, 13, next.Wja3o2vx62, oooOo0));
        }
    }

    public C4519OooOoO0(CopyOnWriteArrayList copyOnWriteArrayList, int i, OooOo00 oooOo00) {
        this.listenerAndHandlers = copyOnWriteArrayList;
        this.HISPj7KHQ7 = i;
        this.Wja3o2vx62 = oooOo00;
        this.mediaTimeOffsetMs = 0;
    }
}
