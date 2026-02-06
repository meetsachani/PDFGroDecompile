package oOOO0O0O.oOo0000O;

import java.util.Objects;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7606OooooOo;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;
import oOOO0O0O.oO00ooOo.o0000OO0;

public final class o000OOoO extends C7610Ooooooo {
    public final /* synthetic */ C9679o000Oo0O HISPj7KHQ7;
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);
    private final C9679o000Oo0O pickFirstLeafLoadBalancer;

    public o000OOoO(C9679o000Oo0O o000oo0o, C9679o000Oo0O o000oo0o2) {
        this.HISPj7KHQ7 = o000oo0o;
        C5505OooOOO0.OoooO0O(o000oo0o2, "pickFirstLeafLoadBalancer");
        this.pickFirstLeafLoadBalancer = o000oo0o2;
    }

    public final C7605OooooOO HISPj7KHQ7(C7606OooooOo oooooOo) {
        if (this.connectionRequested.compareAndSet(false, true)) {
            o0000OO0 DxDJysLV5r = this.HISPj7KHQ7.helper.DxDJysLV5r();
            C9679o000Oo0O o000oo0o = this.pickFirstLeafLoadBalancer;
            Objects.requireNonNull(o000oo0o);
            DxDJysLV5r.execute(new C6600OooOo00((Object) o000oo0o, 24));
        }
        return C7605OooooOO.R7N8DF4OVS();
    }
}
