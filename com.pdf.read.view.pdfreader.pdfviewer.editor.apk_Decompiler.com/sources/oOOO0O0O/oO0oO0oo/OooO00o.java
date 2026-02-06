package oOOO0O0O.oO0OO0oO;

import com.facebook.internal.OooOO0;
import java.util.concurrent.Callable;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import oOOO0O0O.oOo00oO0.C9893OooO00o;

public final class OooO00o {
    private OooO00o() {
    }

    /* access modifiers changed from: private */
    public final <T> Callable<T> getWrappedCallableWithFallback(Callable<T> callable, Function0<Unit> function0) {
        return new OooOO0(callable, function0);
    }

    /* access modifiers changed from: private */
    /* renamed from: getWrappedCallableWithFallback$lambda-0  reason: not valid java name */
    public static final Object m4419getWrappedCallableWithFallback$lambda0(Callable callable, Function0 function0) {
        C8255OooO0o0.OooOOO0(callable, "$command");
        C8255OooO0o0.OooOOO0(function0, "$failFallback");
        try {
            return callable.call();
        } catch (OutOfMemoryError unused) {
            function0.invoke();
            return null;
        }
    }

    /* access modifiers changed from: private */
    public final OooO0O0 getWrappedRunnableWithFail(Runnable runnable, Runnable runnable2) {
        return runnable instanceof C9893OooO00o ? new SJowARcXwM(runnable, runnable2) : new OyIbF7L6XB(runnable, runnable2);
    }

    /* access modifiers changed from: private */
    public final void wrapRunnableWithFail(Runnable runnable, Runnable runnable2) {
        try {
            runnable.run();
        } catch (OutOfMemoryError unused) {
            runnable2.run();
        }
    }

    public /* synthetic */ OooO00o(C8263OyIbF7L6XB oyIbF7L6XB) {
        this();
    }
}
