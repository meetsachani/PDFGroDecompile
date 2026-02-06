package oOOO0O0O.oO0oo0;

import java.util.concurrent.Executor;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlinx.coroutines.cWbN6pumKk;
import kotlinx.coroutines.eyd3OXAZgV;
import oOOO0O0O.oO0oo00O.C8553HISPj7KHQ7;
import oOOO0O0O.oO0oo00O.C8571OooOOo0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import org.jetbrains.annotations.NotNull;

/* renamed from: oOOO0O0O.oO0oo0.DxDJysLV5r  reason: case insensitive filesystem */
public final class C8537DxDJysLV5r extends cWbN6pumKk implements Executor {
    @NotNull

    /* renamed from: default  reason: not valid java name */
    private static final eyd3OXAZgV f3148default;
    public static final C8537DxDJysLV5r o0000OO0 = new eyd3OXAZgV();

    /* JADX WARNING: type inference failed for: r0v0, types: [oOOO0O0O.oO0oo0.DxDJysLV5r, kotlinx.coroutines.eyd3OXAZgV] */
    static {
        C8542OooO0Oo oooO0Oo = C8542OooO0Oo.o0000OO0;
        int HISPj7KHQ7 = C8571OooOOo0.HISPj7KHQ7();
        if (64 >= HISPj7KHQ7) {
            HISPj7KHQ7 = 64;
        }
        f3148default = oooO0Oo.limitedParallelism(C8553HISPj7KHQ7.cWbN6pumKk("kotlinx.coroutines.io.parallelism", HISPj7KHQ7, 0, 0, 12));
    }

    public final Executor OooO0O0() {
        return this;
    }

    public final void close() {
        throw new IllegalStateException("Cannot be invoked on Dispatchers.IO".toString());
    }

    public final void dispatch(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        f3148default.dispatch(sJowARcXwM, runnable);
    }

    public final void dispatchYield(C9869SJowARcXwM sJowARcXwM, Runnable runnable) {
        f3148default.dispatchYield(sJowARcXwM, runnable);
    }

    public final void execute(Runnable runnable) {
        dispatch(EmptyCoroutineContext.INSTANCE, runnable);
    }

    public final eyd3OXAZgV limitedParallelism(int i) {
        return C8542OooO0Oo.o0000OO0.limitedParallelism(i);
    }

    public final String toString() {
        return "Dispatchers.IO";
    }
}
