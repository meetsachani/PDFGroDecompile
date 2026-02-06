package androidx.lifecycle;

import java.util.concurrent.atomic.AtomicReference;
import kotlinx.coroutines.flow.BsUTWEAMAI;
import kotlinx.coroutines.flow.Wja3o2vx62;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8417o0ooOoO;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class LifecycleKt {
    public static final LifecycleCoroutineScope getCoroutineScope(Lifecycle lifecycle) {
        C8255OooO0o0.OooOOO0(lifecycle, "<this>");
        while (true) {
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl = (LifecycleCoroutineScopeImpl) lifecycle.getInternalScopeRef().get();
            if (lifecycleCoroutineScopeImpl != null) {
                return lifecycleCoroutineScopeImpl;
            }
            C8417o0ooOoO HISPj7KHQ7 = OooO0O0.HISPj7KHQ7();
            int i = C8374OooOooO.HISPj7KHQ7;
            LifecycleCoroutineScopeImpl lifecycleCoroutineScopeImpl2 = new LifecycleCoroutineScopeImpl(lifecycle, HISPj7KHQ7.OooOo0o(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), HISPj7KHQ7));
            AtomicReference<Object> internalScopeRef = lifecycle.getInternalScopeRef();
            while (true) {
                if (internalScopeRef.compareAndSet((Object) null, lifecycleCoroutineScopeImpl2)) {
                    lifecycleCoroutineScopeImpl2.register();
                    return lifecycleCoroutineScopeImpl2;
                } else if (internalScopeRef.get() != null) {
                }
            }
        }
    }

    public static final C8507R7N8DF4OVS getEventFlow(Lifecycle lifecycle) {
        C8255OooO0o0.OooOOO0(lifecycle, "<this>");
        Wja3o2vx62 BsUTWEAMAI = BsUTWEAMAI.BsUTWEAMAI(new LifecycleKt$eventFlow$1(lifecycle, (C9872eyd3OXAZgV<? super LifecycleKt$eventFlow$1>) null));
        int i = C8374OooOooO.HISPj7KHQ7;
        return BsUTWEAMAI.OooO0o0(BsUTWEAMAI, C8562OooO0oo.HISPj7KHQ7.OooO0O0());
    }
}
