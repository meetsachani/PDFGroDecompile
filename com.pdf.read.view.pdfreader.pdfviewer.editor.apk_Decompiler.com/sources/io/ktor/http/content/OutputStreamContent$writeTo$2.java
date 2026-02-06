package io.ktor.http.content;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0O0oo0.cWbN6pumKk;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import oOOO0O0O.oOo0oooO.C9938cWbN6pumKk;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.http.content.OutputStreamContent$writeTo$2", f = "OutputStreamContent.kt", l = {28}, m = "invokeSuspend")
final class OutputStreamContent$writeTo$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ cWbN6pumKk $channel;
    Object L$0;
    int label;
    final /* synthetic */ C9938cWbN6pumKk this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public OutputStreamContent$writeTo$2(cWbN6pumKk cwbn6pumkk, C9938cWbN6pumKk cwbn6pumkk2, C9872eyd3OXAZgV<? super OutputStreamContent$writeTo$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$channel = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new OutputStreamContent$writeTo$2(this.$channel, (C9938cWbN6pumKk) null, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0036, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x0037, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x003a, code lost:
        throw r1;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.label
            r1 = 0
            if (r0 == 0) goto L_0x0023
            r2 = 1
            if (r0 != r2) goto L_0x001b
            java.lang.Object r0 = r3.L$0
            java.io.Closeable r0 = (java.io.Closeable) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ all -> 0x0019 }
            kotlin.Unit r4 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0019 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r1)
            kotlin.Unit r4 = kotlin.Unit.INSTANCE
            return r4
        L_0x0019:
            r4 = move-exception
            goto L_0x0035
        L_0x001b:
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L_0x0023:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            oOOO0O0O.oO0O0oo0.cWbN6pumKk r4 = r3.$channel
            int r0 = io.ktor.utils.io.jvm.javaio.eyd3OXAZgV.HISPj7KHQ7
            java.lang.String r0 = "<this>"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            oOOO0O0O.oO0O.eyd3OXAZgV r0 = new oOOO0O0O.oO0O.eyd3OXAZgV
            r0.<init>(r1, r4)
            throw r1     // Catch:{ all -> 0x0019 }
        L_0x0035:
            throw r4     // Catch:{ all -> 0x0036 }
        L_0x0036:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r0, r4)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.http.content.OutputStreamContent$writeTo$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((OutputStreamContent$writeTo$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
