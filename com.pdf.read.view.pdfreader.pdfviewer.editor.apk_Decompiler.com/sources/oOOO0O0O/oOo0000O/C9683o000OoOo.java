package oOOO0O0O.oOo0000O;

import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o0OOO0O0.Wja3o2vx62;
import oOOO0O0O.o0OoooOo.C5505OooOOO0;
import oOOO0O0O.oO00ooOo.C7605OooooOO;
import oOOO0O0O.oO00ooOo.C7606OooooOo;
import oOOO0O0O.oO00ooOo.C7609OoooooO;
import oOOO0O0O.oO00ooOo.C7610Ooooooo;

/* renamed from: oOOO0O0O.oOo0000O.o000OoOo  reason: case insensitive filesystem */
public final class C9683o000OoOo extends C7610Ooooooo {
    public final /* synthetic */ C9685o000Ooo0 HISPj7KHQ7;
    private final AtomicBoolean connectionRequested = new AtomicBoolean(false);
    /* access modifiers changed from: private */
    public final C7609OoooooO subchannel;

    public C9683o000OoOo(C9685o000Ooo0 o000ooo0, C7609OoooooO ooooooO) {
        this.HISPj7KHQ7 = o000ooo0;
        C5505OooOOO0.OoooO0O(ooooooO, "subchannel");
        this.subchannel = ooooooO;
    }

    public final C7605OooooOO HISPj7KHQ7(C7606OooooOo oooooOo) {
        if (this.connectionRequested.compareAndSet(false, true)) {
            this.HISPj7KHQ7.helper.DxDJysLV5r().execute(new Wja3o2vx62(this, 24));
        }
        return C7605OooooOO.R7N8DF4OVS();
    }
}
