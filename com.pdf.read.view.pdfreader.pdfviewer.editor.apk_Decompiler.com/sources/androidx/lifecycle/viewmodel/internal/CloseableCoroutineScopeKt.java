package androidx.lifecycle.viewmodel.internal;

import kotlin.NotImplementedError;
import kotlin.coroutines.EmptyCoroutineContext;
import oOOO0O0O.o00oo000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8374OooOooO;
import oOOO0O0O.oO0oo00O.C8562OooO0oo;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;

public final class CloseableCoroutineScopeKt {
    public static final String VIEW_MODEL_SCOPE_KEY = "androidx.lifecycle.viewmodel.internal.ViewModelCoroutineScope.JOB_KEY";

    public static final CloseableCoroutineScope asCloseable(C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(oooOo0, "<this>");
        return new CloseableCoroutineScope(oooOo0);
    }

    public static final CloseableCoroutineScope createViewModelScope() {
        C9869SJowARcXwM sJowARcXwM;
        try {
            int i = C8374OooOooO.HISPj7KHQ7;
            sJowARcXwM = C8562OooO0oo.HISPj7KHQ7.OooO0O0();
        } catch (NotImplementedError unused) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        } catch (IllegalStateException unused2) {
            sJowARcXwM = EmptyCoroutineContext.INSTANCE;
        }
        return new CloseableCoroutineScope(sJowARcXwM.plus(OooO0O0.HISPj7KHQ7()));
    }
}
