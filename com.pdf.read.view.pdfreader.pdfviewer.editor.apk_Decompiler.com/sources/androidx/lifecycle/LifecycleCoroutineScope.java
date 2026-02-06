package androidx.lifecycle;

import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.CoroutineStart;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO00o.C8197BsUTWEAMAI;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8395OoooOoO;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class LifecycleCoroutineScope implements C8365OooOo0 {
    public abstract /* synthetic */ C9869SJowARcXwM getCoroutineContext();

    public abstract Lifecycle getLifecycle$lifecycle_common();

    @C8197BsUTWEAMAI
    public final C8395OoooOoO launchWhenCreated(Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(function2, "block");
        return HISPj7KHQ7.SJowARcXwM(this, (C9869SJowARcXwM) null, (CoroutineStart) null, new LifecycleCoroutineScope$launchWhenCreated$1(this, function2, (C9872eyd3OXAZgV<? super LifecycleCoroutineScope$launchWhenCreated$1>) null), 3);
    }

    @C8197BsUTWEAMAI
    public final C8395OoooOoO launchWhenResumed(Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(function2, "block");
        return HISPj7KHQ7.SJowARcXwM(this, (C9869SJowARcXwM) null, (CoroutineStart) null, new LifecycleCoroutineScope$launchWhenResumed$1(this, function2, (C9872eyd3OXAZgV<? super LifecycleCoroutineScope$launchWhenResumed$1>) null), 3);
    }

    @C8197BsUTWEAMAI
    public final C8395OoooOoO launchWhenStarted(Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(function2, "block");
        return HISPj7KHQ7.SJowARcXwM(this, (C9869SJowARcXwM) null, (CoroutineStart) null, new LifecycleCoroutineScope$launchWhenStarted$1(this, function2, (C9872eyd3OXAZgV<? super LifecycleCoroutineScope$launchWhenStarted$1>) null), 3);
    }
}
