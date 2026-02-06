package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import com.moloco.sdk.internal.publisher.C6887OooO0oo;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class RepeatOnLifecycleKt {
    public static final Object repeatOnLifecycle(Lifecycle lifecycle, Lifecycle.State state, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        if (state == Lifecycle.State.INITIALIZED) {
            throw new IllegalArgumentException("repeatOnLifecycle cannot start work with the INITIALIZED lifecycle state.".toString());
        } else if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
            return Unit.INSTANCE;
        } else {
            Object OooOo0O = C6887OooO0oo.OooOo0O(new RepeatOnLifecycleKt$repeatOnLifecycle$3(lifecycle, state, function2, (C9872eyd3OXAZgV<? super RepeatOnLifecycleKt$repeatOnLifecycle$3>) null), eyd3oxazgv);
            if (OooOo0O == CoroutineSingletons.COROUTINE_SUSPENDED) {
                return OooOo0O;
            }
            return Unit.INSTANCE;
        }
    }

    public static final Object repeatOnLifecycle(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object repeatOnLifecycle = repeatOnLifecycle(lifecycleOwner.getLifecycle(), state, function2, eyd3oxazgv);
        if (repeatOnLifecycle == CoroutineSingletons.COROUTINE_SUSPENDED) {
            return repeatOnLifecycle;
        }
        return Unit.INSTANCE;
    }
}
