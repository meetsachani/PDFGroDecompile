package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0OO0O.OooO0o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.RawWebSocketJvm$1", f = "RawWebSocketJvm.kt", l = {67, 68, 71, 74}, m = "invokeSuspend")
final class RawWebSocketJvm$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ OooO0o this$0;

    public RawWebSocketJvm$1(OooO0o oooO0o, C9872eyd3OXAZgV<? super RawWebSocketJvm$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RawWebSocketJvm$1((OooO0o) null, eyd3oxazgv);
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v1, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v2, resolved type: oOOO0O0O.oO0oOooo.Wja3o2vx62} */
    /* JADX WARNING: Can't wrap try/catch for region: R(6:40|41|42|43|44|45) */
    /* JADX WARNING: Code restructure failed: missing block: B:35:?, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:0x005e, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:38:0x005f, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:0x0067, code lost:
        r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x0069, code lost:
        throw null;
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:13:0x001f, B:21:0x0033, B:34:0x005d] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:34:0x005d */
    /* JADX WARNING: Missing exception handler attribute for start block: B:43:0x0064 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:43:0x0064=Splitter:B:43:0x0064, B:34:0x005d=Splitter:B:34:0x005d} */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r6) {
        /*
            r5 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r5.label
            r2 = 0
            if (r1 == 0) goto L_0x0060
            r3 = 1
            if (r1 == r3) goto L_0x0041
            r4 = 2
            if (r1 == r4) goto L_0x002f
            r0 = 3
            if (r1 == r0) goto L_0x0025
            r0 = 4
            if (r1 == r0) goto L_0x001b
            java.lang.IllegalStateException r6 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r6.<init>(r0)
            throw r6
        L_0x001b:
            java.lang.Object r0 = r5.L$0
            io.ktor.websocket.ProtocolViolationException r0 = (io.ktor.websocket.ProtocolViolationException) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0067 }
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0     // Catch:{ all -> 0x0067 }
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x0025:
            java.lang.Object r0 = r5.L$0
            io.ktor.websocket.FrameTooBigException r0 = (io.ktor.websocket.FrameTooBigException) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ all -> 0x0067 }
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0     // Catch:{ all -> 0x0067 }
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x002f:
            java.lang.Object r1 = r5.L$0
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            r5.L$0 = r1     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            r5.label = r3     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            java.lang.Object r6 = r1.Wja3o2vx62(r5)     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            if (r6 != r0) goto L_0x0049
            return r0
        L_0x0041:
            java.lang.Object r0 = r5.L$0
            r1 = r0
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
        L_0x0049:
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            boolean r6 = r6.booleanValue()     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            if (r6 == 0) goto L_0x005a
            java.lang.Object r6 = r1.eyd3OXAZgV()     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            oOOO0O0O.oO0OO0O.OooO0O0 r6 = (oOOO0O0O.oO0OO0O.OooO0O0) r6     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
            throw r2     // Catch:{ FrameTooBigException -> 0x005f, ProtocolViolationException -> 0x005e, CancellationException -> 0x005d }
        L_0x005a:
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0
            throw r2
        L_0x005d:
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x005e:
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x005f:
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x0060:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            throw r2     // Catch:{ all -> 0x0064 }
        L_0x0064:
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0     // Catch:{ all -> 0x0067 }
            throw r2     // Catch:{ all -> 0x0067 }
        L_0x0067:
            kotlin.reflect.KProperty[] r6 = oOOO0O0O.oO0OO0O.OooO0o.o0000OO0
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketJvm$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RawWebSocketJvm$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
