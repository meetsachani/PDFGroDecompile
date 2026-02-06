package io.ktor.utils.io.jvm.javaio;

import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReferenceFieldUpdater;
import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import oOOO0O0O.oO0O.BsUTWEAMAI;
import oOOO0O0O.oO0O.R7N8DF4OVS;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 implements C9872eyd3OXAZgV {
    @NotNull
    private final C9869SJowARcXwM context;
    public final /* synthetic */ Wja3o2vx62 o0000OO0;

    public HISPj7KHQ7(Wja3o2vx62 wja3o2vx62) {
        this.o0000OO0 = wja3o2vx62;
        this.context = wja3o2vx62.R7N8DF4OVS() != null ? R7N8DF4OVS.o0000OO0.plus(wja3o2vx62.R7N8DF4OVS()) : R7N8DF4OVS.o0000OO0;
    }

    public final C9869SJowARcXwM getContext() {
        return this.context;
    }

    public final void resumeWith(Object obj) {
        Object obj2;
        boolean z;
        boolean z2;
        C8395OoooOoO R7N8DF4OVS;
        Throwable r0;
        Object r02 = Result.m4394exceptionOrNullimpl(obj);
        if (r02 == null) {
            r02 = Unit.INSTANCE;
        }
        Wja3o2vx62 wja3o2vx62 = this.o0000OO0;
        do {
            obj2 = wja3o2vx62.state;
            z = obj2 instanceof Thread;
            z2 = true;
            if (z ? true : obj2 instanceof C9872eyd3OXAZgV ? true : C8255OooO0o0.OooO0o(obj2, this)) {
                AtomicReferenceFieldUpdater atomicReferenceFieldUpdater = Wja3o2vx62.HISPj7KHQ7;
                while (true) {
                    if (!atomicReferenceFieldUpdater.compareAndSet(wja3o2vx62, obj2, r02)) {
                        if (atomicReferenceFieldUpdater.get(wja3o2vx62) != obj2) {
                            z2 = false;
                            continue;
                            break;
                        }
                    } else {
                        break;
                    }
                }
            } else {
                return;
            }
        } while (!z2);
        if (z) {
            BsUTWEAMAI.HISPj7KHQ7().Wja3o2vx62(obj2);
        } else if ((obj2 instanceof C9872eyd3OXAZgV) && (r0 = Result.m4394exceptionOrNullimpl(obj)) != null) {
            ((C9872eyd3OXAZgV) obj2).resumeWith(Result.m4391constructorimpl(Wja3o2vx62.HISPj7KHQ7(r0)));
        }
        if (Result.m4397isFailureimpl(obj) && !(Result.m4394exceptionOrNullimpl(obj) instanceof CancellationException) && (R7N8DF4OVS = this.o0000OO0.R7N8DF4OVS()) != null) {
            R7N8DF4OVS.Wja3o2vx62((CancellationException) null);
        }
        C8378Oooo000 HISPj7KHQ7 = this.o0000OO0.disposable;
        if (HISPj7KHQ7 != null) {
            HISPj7KHQ7.dispose();
        }
    }
}
