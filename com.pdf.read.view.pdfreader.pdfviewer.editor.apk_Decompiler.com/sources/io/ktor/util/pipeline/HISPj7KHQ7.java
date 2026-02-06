package io.ktor.util.pipeline;

import java.util.List;
import kotlin.Unit;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0O0oOo.C7730eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;

public final class HISPj7KHQ7 extends C7730eyd3OXAZgV {
    @NotNull
    private final C9869SJowARcXwM coroutineContext;
    private int index;
    @NotNull
    private final List<Function3<C7730eyd3OXAZgV, Object, C9872eyd3OXAZgV<? super Unit>, Object>> interceptors;
    @NotNull
    private Object subject;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public HISPj7KHQ7(Object obj, List list, Object obj2, C9869SJowARcXwM sJowARcXwM) {
        super(obj);
        C8255OooO0o0.OooOOO0(obj, "context");
        C8255OooO0o0.OooOOO0(list, "interceptors");
        C8255OooO0o0.OooOOO0(obj2, "subject");
        this.interceptors = list;
        this.coroutineContext = sJowARcXwM;
        this.subject = obj2;
    }

    public final Object BsUTWEAMAI() {
        return this.subject;
    }

    public final Object HISPj7KHQ7(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        this.index = 0;
        C8255OooO0o0.OooOOO0(obj, "<set-?>");
        this.subject = obj;
        return R7N8DF4OVS(eyd3oxazgv);
    }

    public final Object R7N8DF4OVS(C9872eyd3OXAZgV eyd3oxazgv) {
        int i = this.index;
        if (i < 0) {
            return this.subject;
        }
        if (i < this.interceptors.size()) {
            return SJowARcXwM(eyd3oxazgv);
        }
        this.index = -1;
        return this.subject;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x0033  */
    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x0047 A[SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object SJowARcXwM(oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r8) {
        /*
            r7 = this;
            boolean r0 = r8 instanceof io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1
            if (r0 == 0) goto L_0x0013
            r0 = r8
            io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1 r0 = (io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1 r0 = new io.ktor.util.pipeline.DebugPipelineContext$proceedLoop$1
            r0.<init>(r7, r8)
        L_0x0018:
            java.lang.Object r8 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x0033
            if (r2 != r3) goto L_0x002b
            java.lang.Object r2 = r0.L$0
            io.ktor.util.pipeline.HISPj7KHQ7 r2 = (io.ktor.util.pipeline.HISPj7KHQ7) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0037
        L_0x002b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0033:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            r2 = r7
        L_0x0037:
            int r8 = r2.index
            r4 = -1
            if (r8 != r4) goto L_0x003d
            goto L_0x0047
        L_0x003d:
            java.util.List<kotlin.jvm.functions.Function3<oOOO0O0O.oO0O0oOo.eyd3OXAZgV, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object>> r5 = r2.interceptors
            int r6 = r5.size()
            if (r8 < r6) goto L_0x004a
            r2.index = r4
        L_0x0047:
            java.lang.Object r8 = r2.subject
            return r8
        L_0x004a:
            java.lang.Object r4 = r5.get(r8)
            kotlin.jvm.functions.Function3 r4 = (kotlin.jvm.functions.Function3) r4
            int r8 = r8 + 1
            r2.index = r8
            java.lang.String r8 = "null cannot be cast to non-null type @[ExtensionFunctionType] kotlin.coroutines.SuspendFunction2<io.ktor.util.pipeline.PipelineContext<TSubject of io.ktor.util.pipeline.DebugPipelineContext, TContext of io.ktor.util.pipeline.DebugPipelineContext>, TSubject of io.ktor.util.pipeline.DebugPipelineContext, kotlin.Unit>{ io.ktor.util.pipeline.PipelineKt.PipelineInterceptor<TSubject of io.ktor.util.pipeline.DebugPipelineContext, TContext of io.ktor.util.pipeline.DebugPipelineContext> }"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r4, r8)
            java.lang.Object r8 = r2.subject
            r0.L$0 = r2
            r0.label = r3
            java.lang.Object r8 = r4.invoke(r2, r8, r0)
            if (r8 != r1) goto L_0x0037
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.util.pipeline.HISPj7KHQ7.SJowARcXwM(oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final void Wja3o2vx62() {
        this.index = -1;
    }

    public final Object cWbN6pumKk(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        C8255OooO0o0.OooOOO0(obj, "<set-?>");
        this.subject = obj;
        return R7N8DF4OVS(eyd3oxazgv);
    }

    public final C9869SJowARcXwM getCoroutineContext() {
        return this.coroutineContext;
    }
}
