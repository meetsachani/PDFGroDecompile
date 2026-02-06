package kotlinx.coroutines;

import java.util.concurrent.atomic.AtomicIntegerFieldUpdater;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8358OooOOO0;
import oOOO0O0O.oO0oOoO0.C8405Ooooooo;
import oOOO0O0O.oO0oo00O.C8567OooOOO0;
import oOOO0O0O.oO0oo00O.C8576OyIbF7L6XB;
import oOOO0O0O.oOOO0OO0.Wja3o2vx62;

public final class BsUTWEAMAI extends C8567OooOOO0 {
    private static final /* synthetic */ AtomicIntegerFieldUpdater _decision$volatile$FU = AtomicIntegerFieldUpdater.newUpdater(BsUTWEAMAI.class, "_decision$volatile");
    private volatile /* synthetic */ int _decision$volatile;

    public final void OooOOO0(Object obj) {
        OooOOOO(obj);
    }

    public final void OooOOOO(Object obj) {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decision$volatile$FU;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 1) {
                    C8576OyIbF7L6XB.Wja3o2vx62(Wja3o2vx62.Oooo(obj), C8275HISPj7KHQ7.Oooo0o0(this.o0000OO), (Function1) null);
                    return;
                }
                throw new IllegalStateException("Already resumed".toString());
            }
        } while (!_decision$volatile$FU.compareAndSet(this, 0, 2));
    }

    public final Object ooOO() {
        AtomicIntegerFieldUpdater atomicIntegerFieldUpdater = _decision$volatile$FU;
        do {
            int i = atomicIntegerFieldUpdater.get(this);
            if (i != 0) {
                if (i == 2) {
                    Object cWbN6pumKk = C8405Ooooooo.cWbN6pumKk(Oooo0oo());
                    if (!(cWbN6pumKk instanceof C8358OooOOO0)) {
                        return cWbN6pumKk;
                    }
                    throw ((C8358OooOOO0) cWbN6pumKk).HISPj7KHQ7;
                }
                throw new IllegalStateException("Already suspended".toString());
            }
        } while (!_decision$volatile$FU.compareAndSet(this, 0, 1));
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }
}
