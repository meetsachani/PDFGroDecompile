package androidx.compose.animation.core;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Ooooo00.C0855OooOo0O;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class R7N8DF4OVS {
    /* access modifiers changed from: private */
    public final AtomicReference<C0855OooOo0O> currentMutator = new AtomicReference<>((Object) null);
    /* access modifiers changed from: private */
    public final C8593HISPj7KHQ7 mutex = C8596eyd3OXAZgV.HISPj7KHQ7();

    public static Object DxDJysLV5r(R7N8DF4OVS r7n8df4ovs, Function1 function1, C9872eyd3OXAZgV eyd3oxazgv) {
        MutatePriority mutatePriority = MutatePriority.Default;
        r7n8df4ovs.getClass();
        return C6887OooO0oo.OooOo0O(new MutatorMutex$mutate$2(mutatePriority, r7n8df4ovs, function1, (C9872eyd3OXAZgV<? super MutatorMutex$mutate$2>) null), eyd3oxazgv);
    }

    public static final void eyd3OXAZgV(R7N8DF4OVS r7n8df4ovs, C0855OooOo0O oooOo0O) {
        while (true) {
            C0855OooOo0O oooOo0O2 = r7n8df4ovs.currentMutator.get();
            if (oooOo0O2 == null || oooOo0O.HISPj7KHQ7(oooOo0O2)) {
                AtomicReference<C0855OooOo0O> atomicReference = r7n8df4ovs.currentMutator;
                while (true) {
                    if (atomicReference.compareAndSet(oooOo0O2, oooOo0O)) {
                        if (oooOo0O2 != null) {
                            oooOo0O2.Wja3o2vx62();
                            return;
                        }
                        return;
                    } else if (atomicReference.get() != oooOo0O2) {
                    }
                }
            } else {
                throw new CancellationException("Current mutation had a higher priority");
            }
        }
    }
}
