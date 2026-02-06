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

@C8241eyd3OXAZgV(c = "io.ktor.websocket.RawWebSocketCommon$readerJob$1", f = "RawWebSocketCommon.kt", l = {88, 92, 95, 99}, m = "invokeSuspend")
final class RawWebSocketCommon$readerJob$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    Object L$0;
    int label;
    final /* synthetic */ C7762OooO0o0 this$0;

    public RawWebSocketCommon$readerJob$1(C7762OooO0o0 oooO0o0, C9872eyd3OXAZgV<? super RawWebSocketCommon$readerJob$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RawWebSocketCommon$readerJob$1((C7762OooO0o0) null, eyd3oxazgv);
    }

    /* JADX WARNING: Missing exception handler attribute for start block: B:33:0x0052 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:41:0x0056 */
    /* JADX WARNING: Unknown top exception splitter block from list: {B:33:0x0052=Splitter:B:33:0x0052, B:41:0x0056=Splitter:B:41:0x0056} */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r4) {
        /*
            r3 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r0 = r3.label
            r1 = 0
            if (r0 == 0) goto L_0x004e
            r2 = 1
            if (r0 == r2) goto L_0x002f
            r2 = 2
            if (r0 == r2) goto L_0x002b
            r2 = 3
            if (r0 == r2) goto L_0x0023
            r2 = 4
            if (r0 == r2) goto L_0x001b
            java.lang.IllegalStateException r4 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r4.<init>(r0)
            throw r4
        L_0x001b:
            java.lang.Object r0 = r3.L$0
            io.ktor.websocket.ProtocolViolationException r0 = (io.ktor.websocket.ProtocolViolationException) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ all -> 0x0059 }
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0023:
            java.lang.Object r0 = r3.L$0
            io.ktor.websocket.FrameTooBigException r0 = (io.ktor.websocket.FrameTooBigException) r0
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ all -> 0x0059 }
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x002b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            goto L_0x0051
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            oOOO0O0O.oO0OO0O.OooO0O0 r4 = (oOOO0O0O.oO0OO0O.OooO0O0) r4     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            io.ktor.websocket.FrameType r0 = r4.eyd3OXAZgV()     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            boolean r0 = r0.getControlFrame()     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            if (r0 != 0) goto L_0x004d
            boolean r0 = r4.Wja3o2vx62()     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            if (r0 == 0) goto L_0x0045
            goto L_0x004c
        L_0x0045:
            io.ktor.websocket.FrameType r4 = r4.eyd3OXAZgV()     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
            r4.getOpcode()     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
        L_0x004c:
            throw r1     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
        L_0x004d:
            throw r1     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
        L_0x004e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r4)
        L_0x0051:
            throw r1     // Catch:{ FrameTooBigException -> 0x0058, ProtocolViolationException -> 0x0057, CancellationException -> 0x0056, EOFException -> 0x0055, ClosedReceiveChannelException -> 0x0054, ChannelIOException -> 0x0053, all -> 0x0052 }
        L_0x0052:
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0053:
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0054:
            throw r1
        L_0x0055:
            throw r1
        L_0x0056:
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0057:
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0058:
            throw r1     // Catch:{ all -> 0x0059 }
        L_0x0059:
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.RawWebSocketCommon$readerJob$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RawWebSocketCommon$readerJob$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
