package oOOO0O0O.o00O0OO0;

import android.os.Handler;
import java.util.HashMap;
import oOOO0O0O.o00O000.C1898OoooOO0;
import oOOO0O0O.o00O00O.C1919OooOo0o;
import oOOO0O0O.o00O00OO.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8253OooO0Oo;

public abstract class OooO00o extends HISPj7KHQ7 {
    private final HashMap<Object, OyIbF7L6XB> childSources = new HashMap<>();
    private Handler eventHandler;
    private OooOOO0 mediaTransferListener;

    public final void OooO0o0() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((HISPj7KHQ7) next.HISPj7KHQ7).OooO0Oo(next.Wja3o2vx62);
        }
    }

    public final void OooO0oO() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((HISPj7KHQ7) next.HISPj7KHQ7).OooO0o(next.Wja3o2vx62);
        }
    }

    public void OooOO0O(OooOOO0 oooOOO0) {
        this.mediaTransferListener = oooOOO0;
        this.eventHandler = C1919OooOo0o.OooO0Oo((Handler.Callback) null);
    }

    public void OooOOO() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((HISPj7KHQ7) next.HISPj7KHQ7).OooOOO0(next.Wja3o2vx62);
            C2092OooOoOO oooOoOO = next.HISPj7KHQ7;
            SJowARcXwM sJowARcXwM = next.eyd3OXAZgV;
            ((HISPj7KHQ7) oooOoOO).OooOOOo(sJowARcXwM);
            ((HISPj7KHQ7) oooOoOO).OooOOOO(sJowARcXwM);
        }
        this.childSources.clear();
    }

    public long OooOOo(Object obj, long j) {
        return j;
    }

    public abstract C2091OooOoO0 OooOOo0(Object obj, C2091OooOoO0 oooOoO0);

    public int OooOOoo(Object obj, int i) {
        return i;
    }

    public final void OooOo0(Object obj, C2092OooOoOO oooOoOO) {
        C8253OooO0Oo.OooO0oo(!this.childSources.containsKey(obj));
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this, obj);
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this, obj);
        this.childSources.put(obj, new OyIbF7L6XB(oooOoOO, cwbn6pumkk, sJowARcXwM));
        Handler handler = this.eventHandler;
        handler.getClass();
        HISPj7KHQ7 hISPj7KHQ7 = (HISPj7KHQ7) oooOoOO;
        hISPj7KHQ7.SJowARcXwM(handler, sJowARcXwM);
        Handler handler2 = this.eventHandler;
        handler2.getClass();
        hISPj7KHQ7.cWbN6pumKk(handler2, sJowARcXwM);
        hISPj7KHQ7.OooOO0(cwbn6pumkk, this.mediaTransferListener, OooO0oo());
        if (!OooO()) {
            hISPj7KHQ7.OooO0Oo(cwbn6pumkk);
        }
    }

    public abstract void OooOo00(Object obj, C2092OooOoOO oooOoOO, C1898OoooOO0 ooooOO0);

    public void maybeThrowSourceInfoRefreshError() {
        for (OyIbF7L6XB oyIbF7L6XB : this.childSources.values()) {
            oyIbF7L6XB.HISPj7KHQ7.maybeThrowSourceInfoRefreshError();
        }
    }
}
