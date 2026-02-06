package androidx.lifecycle.viewmodel.internal;

import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class CloseableCoroutineScope implements AutoCloseable, C8365OooOo0 {
    private final C9869SJowARcXwM coroutineContext;

    public CloseableCoroutineScope(C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "coroutineContext");
        this.coroutineContext = sJowARcXwM;
    }

    public void close() {
        SJowARcXwM.OooO0o(getCoroutineContext());
    }

    public C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public CloseableCoroutineScope(C8365OooOo0 oooOo0) {
        this(oooOo0.getCoroutineContext());
        C8255OooO0o0.OooOOO0(oooOo0, "coroutineScope");
    }
}
