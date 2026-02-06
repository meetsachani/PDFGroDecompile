package oOOO0O0O.oO0O0oOo;

import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO00o implements C8240Wja3o2vx62, C9872eyd3OXAZgV {
    public static final OooO00o o0000OO0 = new Object();

    public final C8240Wja3o2vx62 getCallerFrame() {
        return null;
    }

    public final C9869SJowARcXwM getContext() {
        return EmptyCoroutineContext.INSTANCE;
    }

    public final void resumeWith(Object obj) {
        throw new IllegalStateException("Failed to capture stack frame. This is usually happens when a coroutine is running so the frame stack is changing quickly and the coroutine debug agent is unable to capture it concurrently. You may retry running your test to see this particular trace.".toString());
    }
}
