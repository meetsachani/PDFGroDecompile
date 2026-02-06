package androidx.core.os;

import android.content.Context;
import android.os.ProfilingManager;
import android.os.ProfilingResult;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o000OoOO.C1461SJowARcXwM;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.core.os.Profiling$registerForAllProfilingResults$1", f = "Profiling.kt", l = {79}, m = "invokeSuspend")
final class Profiling$registerForAllProfilingResults$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Context $context;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Profiling$registerForAllProfilingResults$1(Context context, C9872eyd3OXAZgV<? super Profiling$registerForAllProfilingResults$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$context = context;
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$0(C8524OooO0o0 oooO0o0, ProfilingResult profilingResult) {
        C8255OooO0o0.OooOO0o(profilingResult, "result");
        ((C8529R7N8DF4OVS) oooO0o0).SJowARcXwM(profilingResult);
    }

    /* access modifiers changed from: private */
    public static final void invokeSuspend$lambda$1(Runnable runnable) {
        runnable.run();
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        Profiling$registerForAllProfilingResults$1 profiling$registerForAllProfilingResults$1 = new Profiling$registerForAllProfilingResults$1(this.$context, eyd3oxazgv);
        profiling$registerForAllProfilingResults$1.L$0 = obj;
        return profiling$registerForAllProfilingResults$1;
    }

    /* JADX WARNING: type inference failed for: r4v1, types: [java.lang.Object, androidx.core.os.eyd3OXAZgV] */
    public final Object invokeSuspend(Object obj) {
        Object obj2 = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C8524OooO0o0 oooO0o0 = (C8524OooO0o0) this.L$0;
            final Wja3o2vx62 wja3o2vx62 = new Wja3o2vx62(oooO0o0);
            final ProfilingManager DxDJysLV5r = C1461SJowARcXwM.DxDJysLV5r(this.$context.getSystemService(C1461SJowARcXwM.BsUTWEAMAI()));
            DxDJysLV5r.registerForAllProfilingResults(new Object(), wja3o2vx62);
            AnonymousClass2 r4 = new Function0<Unit>() {
                public final void invoke() {
                    DxDJysLV5r.unregisterForAllProfilingResults(wja3o2vx62);
                }
            };
            this.label = 1;
            if (kotlinx.coroutines.channels.Wja3o2vx62.eyd3OXAZgV(oooO0o0, r4, this) == obj2) {
                return obj2;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return Unit.INSTANCE;
    }

    public final Object invoke(C8524OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((Profiling$registerForAllProfilingResults$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
