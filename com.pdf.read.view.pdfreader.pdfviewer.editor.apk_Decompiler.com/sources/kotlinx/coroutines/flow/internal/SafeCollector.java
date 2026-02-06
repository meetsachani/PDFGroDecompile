package kotlinx.coroutines.flow.internal;

import kotlin.Result;
import kotlin.Unit;
import kotlin.coroutines.EmptyCoroutineContext;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.o00O00O.HISPj7KHQ7;
import oOOO0O0O.o00O0O.SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8240Wja3o2vx62;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0O;
import oOOO0O0O.oO0oOoo.OyIbF7L6XB;
import oOOO0O0O.oO0oOoo.R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class SafeCollector<T> extends ContinuationImpl implements C8510cWbN6pumKk {
    @NotNull
    public final C9869SJowARcXwM collectContext;
    public final int collectContextSize;
    @NotNull
    public final C8510cWbN6pumKk collector;
    @Nullable
    private C9872eyd3OXAZgV<? super Unit> completion_;
    @Nullable
    private C9869SJowARcXwM lastEmissionContext;

    public SafeCollector(@NotNull C8510cWbN6pumKk cwbn6pumkk, @NotNull C9869SJowARcXwM sJowARcXwM) {
        super(OyIbF7L6XB.o0000OO0, EmptyCoroutineContext.INSTANCE);
        this.collector = cwbn6pumkk;
        this.collectContext = sJowARcXwM;
        this.collectContextSize = ((Number) sJowARcXwM.fold(0, SafeCollector$collectContextSize$1.INSTANCE)).intValue();
    }

    private final void checkContext(C9869SJowARcXwM sJowARcXwM, C9869SJowARcXwM sJowARcXwM2, T t) {
        if (sJowARcXwM2 instanceof R7N8DF4OVS) {
            exceptionTransparencyViolated((R7N8DF4OVS) sJowARcXwM2, t);
        }
        if (((Number) sJowARcXwM.fold(0, new SafeCollector_commonKt$checkContext$result$1(this))).intValue() != this.collectContextSize) {
            throw new IllegalStateException(("Flow invariant is violated:\n\t\tFlow was collected in " + this.collectContext + ",\n\t\tbut emission happened in " + sJowARcXwM + ".\n\t\tPlease refer to 'flow' documentation or use 'flowOn' instead").toString());
        }
    }

    private final void exceptionTransparencyViolated(R7N8DF4OVS r7n8df4ovs, Object obj) {
        throw new IllegalStateException(OooOO0O.Oooooo0("\n            Flow exception transparency is violated:\n                Previous 'emit' call has thrown exception " + r7n8df4ovs.o0000OO0 + ", but then emission attempt of value '" + obj + "' has been detected.\n                Emissions from 'catch' blocks are prohibited in order to avoid unspecified behaviour, 'Flow.catch' operator can be used instead.\n                For a more detailed explanation, please refer to Flow documentation.\n            ").toString());
    }

    @Nullable
    public Object emit(T t, @NotNull C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        try {
            Object emit = emit(eyd3oxazgv, t);
            CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
            if (emit == coroutineSingletons) {
                HISPj7KHQ7.OooOo(eyd3oxazgv);
            }
            return emit == coroutineSingletons ? emit : Unit.INSTANCE;
        } catch (Throwable th) {
            this.lastEmissionContext = new R7N8DF4OVS(eyd3oxazgv.getContext(), th);
            throw th;
        }
    }

    @Nullable
    public C8240Wja3o2vx62 getCallerFrame() {
        C9872eyd3OXAZgV<? super Unit> eyd3oxazgv = this.completion_;
        if (eyd3oxazgv instanceof C8240Wja3o2vx62) {
            return (C8240Wja3o2vx62) eyd3oxazgv;
        }
        return null;
    }

    @NotNull
    public C9869SJowARcXwM getContext() {
        C9869SJowARcXwM sJowARcXwM = this.lastEmissionContext;
        return sJowARcXwM == null ? EmptyCoroutineContext.INSTANCE : sJowARcXwM;
    }

    @Nullable
    public StackTraceElement getStackTraceElement() {
        return null;
    }

    @NotNull
    public Object invokeSuspend(@NotNull Object obj) {
        Throwable r0 = Result.m4394exceptionOrNullimpl(obj);
        if (r0 != null) {
            this.lastEmissionContext = new R7N8DF4OVS(getContext(), r0);
        }
        C9872eyd3OXAZgV<? super Unit> eyd3oxazgv = this.completion_;
        if (eyd3oxazgv != null) {
            eyd3oxazgv.resumeWith(obj);
        }
        return CoroutineSingletons.COROUTINE_SUSPENDED;
    }

    public void releaseIntercepted() {
        super.releaseIntercepted();
    }

    private final Object emit(C9872eyd3OXAZgV<? super Unit> eyd3oxazgv, T t) {
        C9869SJowARcXwM context = eyd3oxazgv.getContext();
        SJowARcXwM.OooOOO0(context);
        C9869SJowARcXwM sJowARcXwM = this.lastEmissionContext;
        if (sJowARcXwM != context) {
            checkContext(context, sJowARcXwM, t);
            this.lastEmissionContext = context;
        }
        this.completion_ = eyd3oxazgv;
        Function3 HISPj7KHQ7 = OyIbF7L6XB.emitFun;
        C8510cWbN6pumKk cwbn6pumkk = this.collector;
        C8255OooO0o0.OooOO0O(cwbn6pumkk, "null cannot be cast to non-null type kotlinx.coroutines.flow.FlowCollector<kotlin.Any?>");
        Object invoke = HISPj7KHQ7.invoke(cwbn6pumkk, t, this);
        if (!C8255OooO0o0.OooO0o(invoke, CoroutineSingletons.COROUTINE_SUSPENDED)) {
            this.completion_ = null;
        }
        return invoke;
    }
}
