package androidx.compose.foundation;

import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import java.util.concurrent.CancellationException;
import java.util.concurrent.atomic.AtomicReference;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.Ooooo0o.OooOO0O;
import oOOO0O0O.oO0oo0OO.C8593HISPj7KHQ7;
import oOOO0O0O.oO0oo0OO.C8596eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooO0O0 {
    /* access modifiers changed from: private */
    public final AtomicReference<OooOO0O> currentMutator = new AtomicReference<>((Object) null);
    /* access modifiers changed from: private */
    public final C8593HISPj7KHQ7 mutex = C8596eyd3OXAZgV.HISPj7KHQ7();

    public static final void eyd3OXAZgV(OooO0O0 oooO0O0, OooOO0O oooOO0O) {
        while (true) {
            OooOO0O oooOO0O2 = oooO0O0.currentMutator.get();
            if (oooOO0O2 == null || oooOO0O.HISPj7KHQ7(oooOO0O2)) {
                AtomicReference<OooOO0O> atomicReference = oooO0O0.currentMutator;
                while (true) {
                    if (atomicReference.compareAndSet(oooOO0O2, oooOO0O)) {
                        if (oooOO0O2 != null) {
                            oooOO0O2.Wja3o2vx62();
                            return;
                        }
                        return;
                    } else if (atomicReference.get() != oooOO0O2) {
                    }
                }
            } else {
                throw new CancellationException("Current mutation had a higher priority");
            }
        }
    }

    public final Object DxDJysLV5r(Object obj, MutatePriority mutatePriority, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        return C6887OooO0oo.OooOo0O(new MutatorMutex$mutateWith$2(mutatePriority, this, function2, obj, (C9872eyd3OXAZgV<? super MutatorMutex$mutateWith$2>) null), eyd3oxazgv);
    }
}
