package androidx.lifecycle;

import androidx.lifecycle.Lifecycle;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.jvm.functions.Function0;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.o00O0O;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class WithLifecycleStateKt {
    public static final <R> Object suspendWithStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, boolean z, eyd3OXAZgV eyd3oxazgv, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv2) {
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(eyd3oxazgv2));
        oooO0O0.OooOO0();
        WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1 = new WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1(state, lifecycle, oooO0O0, function0);
        if (z) {
            eyd3oxazgv.dispatch(EmptyCoroutineContext.INSTANCE, new WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$lambda$2$$inlined$Runnable$1(lifecycle, withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1));
        } else {
            lifecycle.addObserver(withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1);
        }
        oooO0O0.cWbN6pumKk(new WithLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$2(eyd3oxazgv, lifecycle, withLifecycleStateKt$suspendWithStateAtLeastUnchecked$2$observer$1));
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }

    public static final <R> Object withCreated(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.CREATED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    private static final <R> Object withCreated$$forInline(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    public static final <R> Object withResumed(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.RESUMED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    private static final <R> Object withResumed$$forInline(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    public static final <R> Object withStarted(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.STARTED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    private static final <R> Object withStarted$$forInline(Lifecycle lifecycle, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    public static final <R> Object withStateAtLeast(Lifecycle lifecycle, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            int i = C8374OooOooO.HISPj7KHQ7;
            o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
            boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return function0.invoke();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    private static final <R> Object withStateAtLeast$$forInline(Lifecycle lifecycle, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            int i = C8374OooOooO.HISPj7KHQ7;
            C8562OooO0oo.HISPj7KHQ7.getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withStateAtLeastUnchecked(Lifecycle lifecycle, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    private static final <R> Object withStateAtLeastUnchecked$$forInline(Lifecycle lifecycle, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    private static final <R> Object withCreated$$forInline(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    private static final <R> Object withResumed$$forInline(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    private static final <R> Object withStarted$$forInline(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.DESTROYED;
        int i = C8374OooOooO.HISPj7KHQ7;
        C8562OooO0oo.HISPj7KHQ7.getClass();
        throw null;
    }

    private static final <R> Object withStateAtLeast$$forInline(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            int i = C8374OooOooO.HISPj7KHQ7;
            C8562OooO0oo.HISPj7KHQ7.getClass();
            throw null;
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }

    public static final <R> Object withCreated(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.CREATED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    public static final <R> Object withResumed(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.RESUMED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    public static final <R> Object withStarted(LifecycleOwner lifecycleOwner, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        Lifecycle.State state = Lifecycle.State.STARTED;
        int i = C8374OooOooO.HISPj7KHQ7;
        o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
        if (!isDispatchNeeded) {
            if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                throw new LifecycleDestroyedException();
            } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                return function0.invoke();
            }
        }
        return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
    }

    public static final <R> Object withStateAtLeast(LifecycleOwner lifecycleOwner, Lifecycle.State state, Function0<? extends R> function0, C9872eyd3OXAZgV<? super R> eyd3oxazgv) {
        Lifecycle lifecycle = lifecycleOwner.getLifecycle();
        if (state.compareTo(Lifecycle.State.CREATED) >= 0) {
            int i = C8374OooOooO.HISPj7KHQ7;
            o00O0O OooO0O0 = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
            boolean isDispatchNeeded = OooO0O0.isDispatchNeeded(eyd3oxazgv.getContext());
            if (!isDispatchNeeded) {
                if (lifecycle.getCurrentState() == Lifecycle.State.DESTROYED) {
                    throw new LifecycleDestroyedException();
                } else if (lifecycle.getCurrentState().compareTo(state) >= 0) {
                    return function0.invoke();
                }
            }
            return suspendWithStateAtLeastUnchecked(lifecycle, state, isDispatchNeeded, OooO0O0, new WithLifecycleStateKt$withStateAtLeastUnchecked$2(function0), eyd3oxazgv);
        }
        throw new IllegalArgumentException(("target state must be CREATED or greater, found " + state).toString());
    }
}
