package androidx.lifecycle;

import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class LiveDataScopeImpl<T> implements LiveDataScope<T> {
    private final C9869SJowARcXwM coroutineContext;
    private CoroutineLiveData<T> target;

    public LiveDataScopeImpl(CoroutineLiveData<T> coroutineLiveData, C9869SJowARcXwM sJowARcXwM) {
        C8255OooO0o0.OooOOO0(coroutineLiveData, "target");
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        this.target = coroutineLiveData;
        int i = C8374OooOooO.HISPj7KHQ7;
        this.coroutineContext = sJowARcXwM.plus(C8562OooO0oo.HISPj7KHQ7.OooO0O0());
    }

    public Object emit(T t, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        Object OooO0Oo = HISPj7KHQ7.OooO0Oo(this.coroutineContext, new LiveDataScopeImpl$emit$2(this, t, (C9872eyd3OXAZgV<? super LiveDataScopeImpl$emit$2>) null), eyd3oxazgv);
        return OooO0Oo == CoroutineSingletons.COROUTINE_SUSPENDED ? OooO0Oo : Unit.INSTANCE;
    }

    public Object emitSource(LiveData<T> liveData, C9872eyd3OXAZgV<? super C8378Oooo000> eyd3oxazgv) {
        return HISPj7KHQ7.OooO0Oo(this.coroutineContext, new LiveDataScopeImpl$emitSource$2(this, liveData, (C9872eyd3OXAZgV<? super LiveDataScopeImpl$emitSource$2>) null), eyd3oxazgv);
    }

    public T getLatestValue() {
        return this.target.getValue();
    }

    public final CoroutineLiveData<T> getTarget$lifecycle_livedata_release() {
        return this.target;
    }

    public final void setTarget$lifecycle_livedata_release(CoroutineLiveData<T> coroutineLiveData) {
        C8255OooO0o0.OooOOO0(coroutineLiveData, "<set-?>");
        this.target = coroutineLiveData;
    }
}
