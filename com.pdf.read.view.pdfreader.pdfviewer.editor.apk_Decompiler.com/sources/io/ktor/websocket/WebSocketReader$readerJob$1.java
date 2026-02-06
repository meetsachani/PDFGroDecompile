package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0OO00.BsUTWEAMAI;
import oOOO0O0O.oO0OO0O.OooOO0O;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.WebSocketReader$readerJob$1", f = "WebSocketReader.kt", l = {40}, m = "invokeSuspend")
final class WebSocketReader$readerJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ BsUTWEAMAI $pool;
    Object L$0;
    int label;
    final /* synthetic */ OooOO0O this$0;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public WebSocketReader$readerJob$1(BsUTWEAMAI bsUTWEAMAI, OooOO0O oooOO0O, C9872eyd3OXAZgV<? super WebSocketReader$readerJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$pool = bsUTWEAMAI;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new WebSocketReader$readerJob$1(this.$pool, (OooOO0O) null, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0033, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0034, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0035, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0036, code lost:
        r3.$pool.o00000O0(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x003b, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x003c, code lost:
        r3.$pool.o00000O0(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:28:0x0041, code lost:
        throw null;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:29:0x0042, code lost:
        r3.$pool.o00000O0(r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0047, code lost:
        throw null;
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.label
            r1 = 1
            r2 = 0
            if (r0 == 0) goto L_0x0021
            if (r0 == r1) goto L_0x0012
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L_0x0012:
            java.lang.Object r0 = r3.L$0
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ ClosedChannelException -> 0x0042, CancellationException -> 0x003c, ChannelIOException -> 0x0035, FrameTooBigException -> 0x0034, ProtocolViolationException -> 0x0033, all -> 0x001f }
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = r3.$pool
            r4.o00000O0(r0)
            throw r2
        L_0x001f:
            r4 = move-exception
            goto L_0x0032
        L_0x0021:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = r3.$pool
            java.lang.Object r4 = r4.OooooO0()
            r0 = r4
            java.nio.ByteBuffer r0 = (java.nio.ByteBuffer) r0
            r3.L$0 = r0     // Catch:{ ClosedChannelException -> 0x0042, CancellationException -> 0x003c, ChannelIOException -> 0x0035, FrameTooBigException -> 0x0034, ProtocolViolationException -> 0x0033, all -> 0x001f }
            r3.label = r1     // Catch:{ ClosedChannelException -> 0x0042, CancellationException -> 0x003c, ChannelIOException -> 0x0035, FrameTooBigException -> 0x0034, ProtocolViolationException -> 0x0033, all -> 0x001f }
            throw r2     // Catch:{ ClosedChannelException -> 0x0042, CancellationException -> 0x003c, ChannelIOException -> 0x0035, FrameTooBigException -> 0x0034, ProtocolViolationException -> 0x0033, all -> 0x001f }
        L_0x0032:
            throw r4     // Catch:{ all -> 0x0036 }
        L_0x0033:
            throw r2     // Catch:{ all -> 0x0036 }
        L_0x0034:
            throw r2     // Catch:{ all -> 0x0036 }
        L_0x0035:
            throw r2     // Catch:{ all -> 0x0036 }
        L_0x0036:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = r3.$pool
            r4.o00000O0(r0)
            throw r2
        L_0x003c:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = r3.$pool
            r4.o00000O0(r0)
            throw r2
        L_0x0042:
            oOOO0O0O.oO0OO00.BsUTWEAMAI r4 = r3.$pool
            r4.o00000O0(r0)
            throw r2
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.WebSocketReader$readerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((WebSocketReader$readerJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
