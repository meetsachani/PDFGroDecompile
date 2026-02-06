package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0OO0O.Wja3o2vx62;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.PingPongKt$pinger$1", f = "PingPong.kt", l = {64, 73, 95}, m = "invokeSuspend")
final class PingPongKt$pinger$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    final /* synthetic */ Function2<Wja3o2vx62, C9872eyd3OXAZgV<? super Unit>, Object> $onTimeout;
    final /* synthetic */ C8526OooO0oo $outgoing;
    final /* synthetic */ long $periodMillis;
    final /* synthetic */ long $timeoutMillis;
    Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingPongKt$pinger$1(long j, long j2, Function2<? super Wja3o2vx62, ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function2, C8515BsUTWEAMAI bsUTWEAMAI, C8526OooO0oo oooO0oo, C9872eyd3OXAZgV<? super PingPongKt$pinger$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$periodMillis = j;
        this.$timeoutMillis = j2;
        this.$onTimeout = function2;
        this.$channel = bsUTWEAMAI;
        this.$outgoing = oooO0oo;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PingPongKt$pinger$1(this.$periodMillis, this.$timeoutMillis, this.$onTimeout, this.$channel, this.$outgoing, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:23:0x00bc A[Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }, RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c1 A[Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }] */
    /* JADX WARNING: Removed duplicated region for block: B:28:0x00e1 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x00e2  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x0036
            if (r1 == r4) goto L_0x002a
            if (r1 == r3) goto L_0x001d
            if (r1 != r2) goto L_0x0015
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            goto L_0x00e4
        L_0x0015:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x001d:
            java.lang.Object r1 = r12.L$1
            byte[] r1 = (byte[]) r1
            java.lang.Object r6 = r12.L$0
            kotlin.random.HISPj7KHQ7 r6 = (kotlin.random.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            goto L_0x00bd
        L_0x002a:
            java.lang.Object r1 = r12.L$1
            byte[] r1 = (byte[]) r1
            java.lang.Object r6 = r12.L$0
            kotlin.random.HISPj7KHQ7 r6 = (kotlin.random.HISPj7KHQ7) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            goto L_0x0088
        L_0x0036:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r13 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r6 = "Starting WebSocket pinger coroutine with period "
            r1.<init>(r6)
            long r6 = r12.$periodMillis
            r1.append(r6)
            java.lang.String r6 = " ms and timeout "
            r1.append(r6)
            long r6 = r12.$timeoutMillis
            r1.append(r6)
            java.lang.String r6 = " ms"
            r1.append(r6)
            java.lang.String r1 = r1.toString()
            r13.trace(r1)
            int r13 = oOOO0O0O.oOo0o0oO.C9925HISPj7KHQ7.HISPj7KHQ7
            long r6 = java.lang.System.currentTimeMillis()
            kotlin.random.XorWowRandom r13 = new kotlin.random.XorWowRandom
            int r1 = (int) r6
            r8 = 32
            long r6 = r6 >> r8
            int r6 = (int) r6
            r13.<init>(r1, r6)
            byte[] r1 = new byte[r8]
        L_0x0071:
            long r6 = r12.$periodMillis     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            io.ktor.websocket.PingPongKt$pinger$1$1 r8 = new io.ktor.websocket.PingPongKt$pinger$1$1     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r9 = r12.$channel     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r8.<init>(r9, r5)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$0 = r13     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$1 = r1     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.label = r4     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.Object r6 = kotlinx.coroutines.HISPj7KHQ7.OooO0o(r6, r8, r12)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            if (r6 != r0) goto L_0x0087
            return r0
        L_0x0087:
            r6 = r13
        L_0x0088:
            r6.nextBytes((byte[]) r1)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.StringBuilder r13 = new java.lang.StringBuilder     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r13.<init>()     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r7 = "[ping "
            r13.append(r7)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r7 = oOOO0O0O.oO0O0o0O.R7N8DF4OVS.HISPj7KHQ7(r1)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r13.append(r7)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r7 = " ping]"
            r13.append(r7)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r13 = r13.toString()     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            long r7 = r12.$timeoutMillis     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            io.ktor.websocket.PingPongKt$pinger$1$rc$1 r9 = new io.ktor.websocket.PingPongKt$pinger$1$rc$1     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            oOOO0O0O.oO0oOooo.OooO0oo r10 = r12.$outgoing     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r11 = r12.$channel     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r9.<init>(r10, r13, r11, r5)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$0 = r6     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$1 = r1     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.label = r3     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.Object r13 = kotlinx.coroutines.HISPj7KHQ7.OooO0o(r7, r9, r12)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            if (r13 != r0) goto L_0x00bd
            return r0
        L_0x00bd:
            kotlin.Unit r13 = (kotlin.Unit) r13     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            if (r13 != 0) goto L_0x00e2
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r13 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r1 = "WebSocket pinger has timed out"
            r13.trace(r1)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            kotlin.jvm.functions.Function2<oOOO0O0O.oO0OO0O.Wja3o2vx62, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r13 = r12.$onTimeout     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            oOOO0O0O.oO0OO0O.Wja3o2vx62 r1 = new oOOO0O0O.oO0OO0O.Wja3o2vx62     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            io.ktor.websocket.CloseReason$Codes r3 = io.ktor.websocket.CloseReason$Codes.INTERNAL_ERROR     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.String r4 = "Ping timeout"
            r1.<init>((io.ktor.websocket.CloseReason$Codes) r3, (java.lang.String) r4)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$0 = r5     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.L$1 = r5     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            r12.label = r2     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            java.lang.Object r13 = r13.invoke(r1, r12)     // Catch:{ CancellationException | ClosedReceiveChannelException | ClosedSendChannelException -> 0x00e4 }
            if (r13 != r0) goto L_0x00e4
            return r0
        L_0x00e2:
            r13 = r6
            goto L_0x0071
        L_0x00e4:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PingPongKt$pinger$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
