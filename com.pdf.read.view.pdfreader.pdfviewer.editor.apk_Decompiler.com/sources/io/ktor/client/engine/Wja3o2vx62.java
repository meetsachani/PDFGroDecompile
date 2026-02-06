package io.ktor.client.engine;

import java.util.Set;
import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.collections.EmptySet;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0O00.HISPj7KHQ7;
import oOOO0O0O.oO0O0O0.R7N8DF4OVS;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8355OooOO0O;
import oOOO0O0O.oO0oOoO0.C8362OooOOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public abstract class Wja3o2vx62 implements HISPj7KHQ7 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater closed$FU = AtomicIntegerFieldUpdater.newUpdater(Wja3o2vx62.class, "closed");
    @NotNull
    private volatile /* synthetic */ int closed = 0;
    @NotNull
    private final C8218SJowARcXwM coroutineContext$delegate = kotlin.HISPj7KHQ7.Wja3o2vx62(new HttpClientEngineBase$coroutineContext$2(this));
    @NotNull
    private final eyd3OXAZgV dispatcher = C8374OooOooO.Wja3o2vx62();
    /* access modifiers changed from: private */
    @NotNull
    public final String engineName = "ktor-android";

    public final eyd3OXAZgV DxDJysLV5r() {
        return this.dispatcher;
    }

    public Set OoooooO() {
        return EmptySet.INSTANCE;
    }

    public final void OyIbF7L6XB(io.ktor.client.HISPj7KHQ7 hISPj7KHQ7) {
        C8255OooO0o0.OooOOO0(hISPj7KHQ7, "client");
        hISPj7KHQ7.OooOo0o().SJowARcXwM(R7N8DF4OVS.Engine, new HttpClientEngine$install$1(hISPj7KHQ7, this, (C9872eyd3OXAZgV<? super HttpClientEngine$install$1>) null));
    }

    public final void close() {
        if (closed$FU.compareAndSet(this, 0, 1)) {
            C9868R7N8DF4OVS r7n8df4ovs = getCoroutineContext().get(C8362OooOOo0.o0000OO);
            C8355OooOO0O oooOO0O = r7n8df4ovs instanceof C8355OooOO0O ? (C8355OooOO0O) r7n8df4ovs : null;
            if (oooOO0O != null) {
                ((C8397Ooooo00) oooOO0O).Ooooooo();
            }
        }
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return (C9869SJowARcXwM) this.coroutineContext$delegate.getValue();
    }
}
