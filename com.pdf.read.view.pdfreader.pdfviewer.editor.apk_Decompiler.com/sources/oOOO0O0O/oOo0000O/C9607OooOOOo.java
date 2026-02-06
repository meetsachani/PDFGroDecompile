package oOOO0O0O.oOo0000O;

import java.net.SocketAddress;
import java.util.Collection;
import java.util.concurrent.Executor;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.oO00ooOo.C7612R7N8DF4OVS;
import oOOO0O0O.oO00ooo0.C7657SJowARcXwM;

/* renamed from: oOOO0O0O.oOo0000O.OooOOOo  reason: case insensitive filesystem */
public final class C9607OooOOOo implements C9623Oooo00o {
    /* access modifiers changed from: private */
    public final Executor appExecutor;
    /* access modifiers changed from: private */
    public final C7612R7N8DF4OVS channelCallCredentials = null;
    private final C9623Oooo00o delegate;

    public C9607OooOOOo(C7657SJowARcXwM sJowARcXwM, o0000OOO o0000ooo) {
        this.delegate = sJowARcXwM;
        this.appExecutor = o0000ooo;
    }

    public final ScheduledExecutorService Oooo() {
        return this.delegate.Oooo();
    }

    public final C9627Oooo0o0 Ooooo00(SocketAddress socketAddress, C9622Oooo00O oooo00O, o00000O0 o00000o0) {
        return new OooOOOO(this, this.delegate.Ooooo00(socketAddress, oooo00O, o00000o0), oooo00O.HISPj7KHQ7());
    }

    public final void close() {
        this.delegate.close();
    }

    public final Collection o00000oo() {
        return this.delegate.o00000oo();
    }
}
