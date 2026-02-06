package androidx.lifecycle;

import com.ironsource.e4;
import java.time.Duration;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class CoroutineLiveDataKt {
    public static final long DEFAULT_TIMEOUT = 5000;

    public static final <T> Object addDisposableSource(MediatorLiveData<T> mediatorLiveData, LiveData<T> liveData, C9872eyd3OXAZgV<? super EmittedSource> eyd3oxazgv) {
        int i = C8374OooOooO.HISPj7KHQ7;
        return HISPj7KHQ7.OooO0Oo(C8562OooO0oo.HISPj7KHQ7.OooO0O0(), new CoroutineLiveDataKt$addDisposableSource$2(mediatorLiveData, liveData, (C9872eyd3OXAZgV<? super CoroutineLiveDataKt$addDisposableSource$2>) null), eyd3oxazgv);
    }

    public static final <T> LiveData<T> liveData(Duration duration, Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(duration, e4.f);
        C8255OooO0o0.OooOOO0(function2, "block");
        return liveData$default(duration, (C9869SJowARcXwM) null, (Function2) function2, 2, (Object) null);
    }

    public static /* synthetic */ LiveData liveData$default(C9869SJowARcXwM sJowARcXwM, long j, Function2 function2, int i, Object obj) {
        if ((i & 1) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        if ((i & 2) != 0) {
            j = 5000;
        }
        return liveData(sJowARcXwM, j, function2);
    }

    public static final <T> LiveData<T> liveData(Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(function2, "block");
        return liveData$default((C9869SJowARcXwM) null, 0, (Function2) function2, 3, (Object) null);
    }

    public static final <T> LiveData<T> liveData(C9869SJowARcXwM sJowARcXwM, Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(function2, "block");
        return liveData$default(sJowARcXwM, 0, (Function2) function2, 2, (Object) null);
    }

    public static /* synthetic */ LiveData liveData$default(Duration duration, C9869SJowARcXwM sJowARcXwM, Function2 function2, int i, Object obj) {
        if ((i & 2) != 0) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        return liveData(duration, sJowARcXwM, function2);
    }

    public static final <T> LiveData<T> liveData(C9869SJowARcXwM sJowARcXwM, long j, Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(function2, "block");
        return new CoroutineLiveData(sJowARcXwM, j, function2);
    }

    public static final <T> LiveData<T> liveData(Duration duration, C9869SJowARcXwM sJowARcXwM, Function2<? super LiveDataScope<T>, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2) {
        C8255OooO0o0.OooOOO0(duration, e4.f);
        C8255OooO0o0.OooOOO0(sJowARcXwM, "context");
        C8255OooO0o0.OooOOO0(function2, "block");
        return new CoroutineLiveData(sJowARcXwM, Api26Impl.INSTANCE.toMillis(duration), function2);
    }
}
