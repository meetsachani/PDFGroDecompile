package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class PausingDispatcherKt {
    @C8197BsUTWEAMAI
    public static final <T> Object whenCreated(LifecycleOwner lifecycleOwner, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenCreated(lifecycleOwner.getLifecycle(), function2, eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenResumed(LifecycleOwner lifecycleOwner, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenResumed(lifecycleOwner.getLifecycle(), function2, eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenStarted(LifecycleOwner lifecycleOwner, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenStarted(lifecycleOwner.getLifecycle(), function2, eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        int i = C8374OooOooO.HISPj7KHQ7;
        return HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), new PausingDispatcherKt$whenStateAtLeast$2(lifecycle, state, function2, (C9872eyd3OXAZgV<? super PausingDispatcherKt$whenStateAtLeast$2>) null), eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenCreated(Lifecycle lifecycle, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.CREATED, function2, eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenResumed(Lifecycle lifecycle, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.RESUMED, function2, eyd3oxazgv);
    }

    @C8197BsUTWEAMAI
    public static final <T> Object whenStarted(Lifecycle lifecycle, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super T>, ? extends Object> function2, C9872eyd3OXAZgV<? super T> eyd3oxazgv) {
        return whenStateAtLeast(lifecycle, Lifecycle.State.STARTED, function2, eyd3oxazgv);
    }
}
