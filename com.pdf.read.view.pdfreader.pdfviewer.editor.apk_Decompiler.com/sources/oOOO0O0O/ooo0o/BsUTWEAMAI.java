package oOOO0O0O.ooo0o;

import io.ktor.utils.io.HISPj7KHQ7;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oO0oOoO0.C8397Ooooo00;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class BsUTWEAMAI {
    private static final /* synthetic */ AtomicReferenceFieldUpdater _closeWaitJob$FU = AtomicReferenceFieldUpdater.newUpdater(BsUTWEAMAI.class, Object.class, "_closeWaitJob");
    @NotNull
    private volatile /* synthetic */ Object _closeWaitJob;
    @NotNull
    private volatile /* synthetic */ int closed;
    private final boolean delegateClose;
    @NotNull
    private final HISPj7KHQ7 delegatedTo;

    public final HISPj7KHQ7 DxDJysLV5r() {
        return this.delegatedTo;
    }

    public final Object HISPj7KHQ7(C9872eyd3OXAZgV eyd3oxazgv) {
        C8397Ooooo00 ooooo00;
        if (this.closed == 1) {
            return Unit.INSTANCE;
        }
        while (true) {
            C8395OoooOoO ooooOoO = (C8395OoooOoO) this._closeWaitJob;
            if (ooooOoO != null) {
                ooooo00 = ooooOoO;
                break;
            }
            C8397Ooooo00 eyd3OXAZgV = SJowARcXwM.eyd3OXAZgV();
            AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = _closeWaitJob$FU;
            while (true) {
                if (atomicReferenceFieldUpdater.compareAndSet(this, (Object) null, eyd3OXAZgV)) {
                    ooooo00 = eyd3OXAZgV;
                    if (this.closed == 1) {
                        eyd3OXAZgV.Wja3o2vx62((CancellationException) null);
                        ooooo00 = eyd3OXAZgV;
                    }
                } else if (atomicReferenceFieldUpdater.get(this) != null) {
                }
            }
        }
        Object OoooOoO = ooooo00.OoooOoO(eyd3oxazgv);
        return OoooOoO == CoroutineSingletons.COROUTINE_SUSPENDED ? OoooOoO : Unit.INSTANCE;
    }

    public final void Wja3o2vx62() {
        this.closed = 1;
        C8395OoooOoO ooooOoO = (C8395OoooOoO) _closeWaitJob$FU.getAndSet(this, (Object) null);
        if (ooooOoO != null) {
            ooooOoO.Wja3o2vx62((CancellationException) null);
        }
    }

    public final boolean eyd3OXAZgV() {
        return this.delegateClose;
    }
}
