package io.ktor.websocket;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI;
import oOOO0O0O.oO0oOooo.C8526OooO0oo;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "io.ktor.websocket.PingPongKt$ponger$1", f = "PingPong.kt", l = {119, 32}, m = "invokeSuspend")
final class PingPongKt$ponger$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    final /* synthetic */ C8526OooO0oo $outgoing;
    Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingPongKt$ponger$1(C8515BsUTWEAMAI bsUTWEAMAI, C8526OooO0oo oooO0oo, C9872eyd3OXAZgV<? super PingPongKt$ponger$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$channel = bsUTWEAMAI;
        this.$outgoing = oooO0oo;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PingPongKt$ponger$1(this.$channel, this.$outgoing, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:34:0x008d, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:36:?, code lost:
        kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r4, r10);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:37:0x0091, code lost:
        throw r0;
     */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0051 A[Catch:{ all -> 0x008d }] */
    /* JADX WARNING: Removed duplicated region for block: B:25:0x005c A[Catch:{ all -> 0x008d }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0037
            if (r1 == r3) goto L_0x0027
            if (r1 != r2) goto L_0x001f
            java.lang.Object r1 = r9.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r9.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r4 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r4
            java.lang.Object r5 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r5 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x001d }
        L_0x001b:
            r10 = r5
            goto L_0x0042
        L_0x001d:
            r10 = move-exception
            goto L_0x008c
        L_0x001f:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0027:
            java.lang.Object r1 = r9.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r9.L$1
            oOOO0O0O.oO0oOooo.OooO0oO r4 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r4
            java.lang.Object r5 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0oo r5 = (oOOO0O0O.oO0oOooo.C8526OooO0oo) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)     // Catch:{ all -> 0x001d }
            goto L_0x0054
        L_0x0037:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r4 = r9.$channel     // Catch:{ ClosedSendChannelException -> 0x0092 }
            oOOO0O0O.oO0oOooo.OooO0oo r10 = r9.$outgoing     // Catch:{ ClosedSendChannelException -> 0x0092 }
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r4.iterator()     // Catch:{ all -> 0x001d }
        L_0x0042:
            r9.L$0 = r10     // Catch:{ all -> 0x001d }
            r9.L$1 = r4     // Catch:{ all -> 0x001d }
            r9.L$2 = r1     // Catch:{ all -> 0x001d }
            r9.label = r3     // Catch:{ all -> 0x001d }
            java.lang.Object r5 = r1.Wja3o2vx62(r9)     // Catch:{ all -> 0x001d }
            if (r5 != r0) goto L_0x0051
            return r0
        L_0x0051:
            r8 = r5
            r5 = r10
            r10 = r8
        L_0x0054:
            java.lang.Boolean r10 = (java.lang.Boolean) r10     // Catch:{ all -> 0x001d }
            boolean r10 = r10.booleanValue()     // Catch:{ all -> 0x001d }
            if (r10 == 0) goto L_0x0085
            java.lang.Object r10 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO0OO0O.SJowARcXwM r10 = (oOOO0O0O.oO0OO0O.SJowARcXwM) r10     // Catch:{ all -> 0x001d }
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r6 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()     // Catch:{ all -> 0x001d }
            java.lang.String r7 = "Received ping message, sending pong message"
            r6.trace(r7)     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO0OO0O.OyIbF7L6XB r6 = new oOOO0O0O.oO0OO0O.OyIbF7L6XB     // Catch:{ all -> 0x001d }
            byte[] r10 = r10.HISPj7KHQ7()     // Catch:{ all -> 0x001d }
            oOOO0O0O.oO0OO0O.OooO0Oo r7 = oOOO0O0O.oO0OO0O.C7761OooO0Oo.o0000OO0     // Catch:{ all -> 0x001d }
            r6.<init>(r10, r7)     // Catch:{ all -> 0x001d }
            r9.L$0 = r5     // Catch:{ all -> 0x001d }
            r9.L$1 = r4     // Catch:{ all -> 0x001d }
            r9.L$2 = r1     // Catch:{ all -> 0x001d }
            r9.label = r2     // Catch:{ all -> 0x001d }
            java.lang.Object r10 = r5.OooO0Oo(r6, r9)     // Catch:{ all -> 0x001d }
            if (r10 != r0) goto L_0x001b
            return r0
        L_0x0085:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x001d }
            r10 = 0
            r4.Wja3o2vx62(r10)     // Catch:{ ClosedSendChannelException -> 0x0092 }
            goto L_0x0092
        L_0x008c:
            throw r10     // Catch:{ all -> 0x008d }
        L_0x008d:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r4, r10)     // Catch:{ ClosedSendChannelException -> 0x0092 }
            throw r0     // Catch:{ ClosedSendChannelException -> 0x0092 }
        L_0x0092:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$ponger$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PingPongKt$ponger$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
