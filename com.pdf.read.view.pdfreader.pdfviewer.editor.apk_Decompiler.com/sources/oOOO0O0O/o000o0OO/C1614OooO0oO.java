package oOOO0O0O.o000o0OO;

import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o000o0OO.OooO0oO  reason: case insensitive filesystem */
public final class C1614OooO0oO {
    private final C8345OooO ack;
    private final C9869SJowARcXwM callerContext;
    private final OooOOO0 lastState;
    private final Function2<Object, C9872eyd3OXAZgV<Object>, Object> transform;

    public C1614OooO0oO(Function2 function2, C8354OooOO0 oooOO0, OooOOO0 oooOOO0, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(function2, "transform");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "callerContext");
        this.transform = function2;
        this.ack = oooOO0;
        this.lastState = oooOOO0;
        this.callerContext = sJowARcXwM;
    }

    public final Function2 DxDJysLV5r() {
        return this.transform;
    }

    public final C8345OooO HISPj7KHQ7() {
        return this.ack;
    }

    public final C9869SJowARcXwM Wja3o2vx62() {
        return this.callerContext;
    }

    public final OooOOO0 eyd3OXAZgV() {
        return this.lastState;
    }
}
