package androidx.lifecycle;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class EmittedSource implements C8378Oooo000 {
    private boolean disposed;
    private final MediatorLiveData<?> mediator;
    private final LiveData<?> source;

    public EmittedSource(LiveData<?> liveData, MediatorLiveData<?> mediatorLiveData) {
        C8255OooO0o0.OooOOO0(liveData, "source");
        C8255OooO0o0.OooOOO0(mediatorLiveData, "mediator");
        this.source = liveData;
        this.mediator = mediatorLiveData;
    }

    /* access modifiers changed from: private */
    public final void removeSource() {
        if (!this.disposed) {
            this.mediator.removeSource(this.source);
            this.disposed = true;
        }
    }

    public void dispose() {
        int i = C8374OooOooO.HISPj7KHQ7;
        HISPj7KHQ7.SJowARcXwM(C6887OooO0oo.HISPj7KHQ7(C8562OooO0oo.HISPj7KHQ7.OooO0O0()), (C9869SJowARcXwM) null, (CoroutineStart) null, new EmittedSource$dispose$1(this, (C9872eyd3OXAZgV<? super EmittedSource$dispose$1>) null), 3);
    }

    public final Object disposeNow(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        int i = C8374OooOooO.HISPj7KHQ7;
        Object OooO0Oo = HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), new EmittedSource$disposeNow$2(this, (C9872eyd3OXAZgV<? super EmittedSource$disposeNow$2>) null), eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }
}
