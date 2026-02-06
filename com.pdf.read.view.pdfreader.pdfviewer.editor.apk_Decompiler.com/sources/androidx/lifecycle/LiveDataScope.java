package androidx.lifecycle;

import kotlin.Unit;
import oOOO0O0O.oO0oOoO0.C8378Oooo000;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public interface LiveDataScope<T> {
    Object emit(T t, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv);

    Object emitSource(LiveData<T> liveData, C9872eyd3OXAZgV<? super C8378Oooo000> eyd3oxazgv);

    T getLatestValue();
}
