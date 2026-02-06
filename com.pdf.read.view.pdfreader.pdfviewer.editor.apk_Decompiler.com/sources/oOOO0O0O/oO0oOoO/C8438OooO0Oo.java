package oOOO0O0O.oO0oOoo;

import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oOoo.OooO0Oo  reason: case insensitive filesystem */
public final class C8438OooO0Oo implements C9872eyd3OXAZgV, C8240Wja3o2vx62 {
    @NotNull
    private final C9869SJowARcXwM context;
    @NotNull
    private final C9872eyd3OXAZgV<Object> uCont;

    public C8438OooO0Oo(C9872eyd3OXAZgV eyd3oxazgv, C9869SJowARcXwM sJowARcXwM) {
        this.uCont = eyd3oxazgv;
        this.context = sJowARcXwM;
    }

    public final C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV<Object> eyd3oxazgv = this.uCont;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final void resumeWith(Object obj) {
        this.uCont.resumeWith(obj);
    }
}
