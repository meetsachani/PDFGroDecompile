package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0OO0O.C7762OooO0o0;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.RawWebSocketCommon$writerJob$1", f = "RawWebSocketCommon.kt", l = {58, 60}, m = "invokeSuspend")
final class RawWebSocketCommon$writerJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ C7762OooO0o0 this$0;

    public RawWebSocketCommon$writerJob$1(C7762OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super RawWebSocketCommon$writerJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RawWebSocketCommon$writerJob$1((C7762OooO0o0) null, eyd3oxazgv);
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0039 */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r5) {
        /*
            r4 = this;
            java.lang.String r0 = "unknown message "
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r4.label
            r2 = 0
            if (r1 == 0) goto L_0x0035
            r3 = 1
            if (r1 == r3) goto L_0x001b
            r0 = 2
            if (r1 == r0) goto L_0x0017
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r0)
            throw r5
        L_0x0017:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            throw r2     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
        L_0x001b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            boolean r1 = r5 instanceof oOOO0O0O.oO0OO0O.OooO0O0     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            if (r1 != 0) goto L_0x0034
            java.lang.IllegalArgumentException r1 = new java.lang.IllegalArgumentException     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            r3.<init>(r0)     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            r3.append(r5)     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            java.lang.String r5 = r3.toString()     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            r1.<init>(r5)     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
            throw r1     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
        L_0x0034:
            throw r2     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
        L_0x0035:
            kotlin.Wja3o2vx62.Wja3o2vx62(r5)
            throw r2     // Catch:{ ChannelWriteException -> 0x003a, all -> 0x0039 }
        L_0x0039:
            throw r2     // Catch:{ all -> 0x003b }
        L_0x003a:
            throw r2     // Catch:{ all -> 0x003b }
        L_0x003b:
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$writerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RawWebSocketCommon$writerJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
