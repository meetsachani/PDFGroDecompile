package oOOO0O0O.o0Oo0;

import android.os.Handler;
import androidx.annotation.Nullable;
import java.util.HashMap;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.o0OOo0O.C4204o00000oO;
import oOOO0O0O.o0Oo0Oo.C4650Oooo0o0;
import oOOO0O0O.o0Oo0Oo0.C4676Oooo00o;

public abstract class OooO00o extends C4505HISPj7KHQ7 {
    private final HashMap<Object, OyIbF7L6XB> childSources = new HashMap<>();
    @Nullable
    private Handler eventHandler;
    @Nullable
    private C4676Oooo00o mediaTransferListener;

    public final void OooO0Oo() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooO0OO(next.Wja3o2vx62);
        }
    }

    public final void OooO0o() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooO0o0(next.Wja3o2vx62);
        }
    }

    public void OooOO0(C4676Oooo00o oooo00o) {
        this.mediaTransferListener = oooo00o;
        this.eventHandler = C4650Oooo0o0.OooO0Oo((Handler.Callback) null);
    }

    public void OooOOO0() {
        for (OyIbF7L6XB next : this.childSources.values()) {
            ((C4505HISPj7KHQ7) next.HISPj7KHQ7).OooOO0o(next.Wja3o2vx62);
            C4516OooOo0O oooOo0O = next.HISPj7KHQ7;
            SJowARcXwM sJowARcXwM = next.eyd3OXAZgV;
            ((C4505HISPj7KHQ7) oooOo0O).OooOOOO(sJowARcXwM);
            ((C4505HISPj7KHQ7) oooOo0O).OooOOO(sJowARcXwM);
        }
        this.childSources.clear();
    }

    public abstract OooOo00 OooOOOo(Object obj, OooOo00 oooOo00);

    public int OooOOo(Object obj, int i) {
        return i;
    }

    public long OooOOo0(Object obj, long j) {
        return j;
    }

    public abstract void OooOOoo(Object obj, C4516OooOo0O oooOo0O, C4204o00000oO o00000oo);

    public final void OooOo00(Object obj, C4516OooOo0O oooOo0O) {
        C3607eyd3OXAZgV.OooO00o(!this.childSources.containsKey(obj));
        cWbN6pumKk cwbn6pumkk = new cWbN6pumKk(this, obj);
        SJowARcXwM sJowARcXwM = new SJowARcXwM(this, obj);
        this.childSources.put(obj, new OyIbF7L6XB(oooOo0O, cwbn6pumkk, sJowARcXwM));
        Handler handler = this.eventHandler;
        handler.getClass();
        C4505HISPj7KHQ7 hISPj7KHQ7 = (C4505HISPj7KHQ7) oooOo0O;
        hISPj7KHQ7.cWbN6pumKk(handler, sJowARcXwM);
        Handler handler2 = this.eventHandler;
        handler2.getClass();
        hISPj7KHQ7.R7N8DF4OVS(handler2, sJowARcXwM);
        hISPj7KHQ7.OooO(cwbn6pumkk, this.mediaTransferListener, OooO0oO());
        if (!OooO0oo()) {
            hISPj7KHQ7.OooO0OO(cwbn6pumkk);
        }
    }

    public void maybeThrowSourceInfoRefreshError() {
        for (OyIbF7L6XB oyIbF7L6XB : this.childSources.values()) {
            oyIbF7L6XB.HISPj7KHQ7.maybeThrowSourceInfoRefreshError();
        }
    }
}
