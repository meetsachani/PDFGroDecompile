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

@C8241eyd3OXAZgV(c = "io.ktor.websocket.PingPongKt$pinger$1$rc$1", f = "PingPong.kt", l = {75, 79}, m = "invokeSuspend")
public final class PingPongKt$pinger$1$rc$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8515BsUTWEAMAI $channel;
    final /* synthetic */ C8526OooO0oo $outgoing;
    final /* synthetic */ String $pingMessage;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public PingPongKt$pinger$1$rc$1(C8526OooO0oo oooO0oo, String str, C8515BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV<? super PingPongKt$pinger$1$rc$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$outgoing = oooO0oo;
        this.$pingMessage = str;
        this.$channel = bsUTWEAMAI;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new PingPongKt$pinger$1$rc$1(this.$outgoing, this.$pingMessage, this.$channel, eyd3oxazgv);
    }

    /* JADX WARNING: Removed duplicated region for block: B:22:0x0094  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x001c
            if (r1 == r3) goto L_0x0018
            if (r1 != r2) goto L_0x0010
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0065
        L_0x0010:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0018:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x005a
        L_0x001c:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r8 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.String r1 = "WebSocket Pinger: sending ping frame"
            r8.trace(r1)
            oOOO0O0O.oO0oOooo.OooO0oo r8 = r7.$outgoing
            oOOO0O0O.oO0OO0O.SJowARcXwM r1 = new oOOO0O0O.oO0OO0O.SJowARcXwM
            java.lang.String r4 = r7.$pingMessage
            java.nio.charset.Charset r5 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.eyd3OXAZgV
            java.nio.charset.Charset r6 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r6)
            if (r6 == 0) goto L_0x003d
            byte[] r4 = oOOO0O0O.oO0oOo00.C8337OooOOo0.ooOO(r4)
            goto L_0x004e
        L_0x003d:
            java.nio.charset.CharsetEncoder r5 = r5.newEncoder()
            java.lang.String r6 = "charset.newEncoder()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
            int r6 = r4.length()
            byte[] r4 = oOOO0O0O.ooOOO00O.C9944HISPj7KHQ7.BsUTWEAMAI(r5, r4, r6)
        L_0x004e:
            r1.<init>(r4)
            r7.label = r3
            java.lang.Object r8 = r8.OooO0Oo(r1, r7)
            if (r8 != r0) goto L_0x005a
            return r0
        L_0x005a:
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r8 = r7.$channel
            r7.label = r2
            java.lang.Object r8 = r8.R7N8DF4OVS(r7)
            if (r8 != r0) goto L_0x0065
            return r0
        L_0x0065:
            oOOO0O0O.oO0OO0O.OyIbF7L6XB r8 = (oOOO0O0O.oO0OO0O.OyIbF7L6XB) r8
            byte[] r1 = r8.HISPj7KHQ7()
            java.nio.charset.Charset r3 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.eyd3OXAZgV
            int r4 = r1.length
            java.lang.String r5 = new java.lang.String
            r6 = 0
            r5.<init>(r1, r6, r4, r3)
            java.lang.String r1 = r7.$pingMessage
            boolean r1 = r5.equals(r1)
            if (r1 == 0) goto L_0x0094
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r0 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "WebSocket Pinger: received valid pong frame "
            r1.<init>(r2)
            r1.append(r8)
            java.lang.String r8 = r1.toString()
            r0.trace(r8)
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        L_0x0094:
            oOOO0O0O.oOOOOo00.HISPj7KHQ7 r1 = oOOO0O0O.oO0OO0O.DxDJysLV5r.DxDJysLV5r()
            java.lang.StringBuilder r3 = new java.lang.StringBuilder
            java.lang.String r4 = "WebSocket Pinger: received invalid pong frame "
            r3.<init>(r4)
            r3.append(r8)
            java.lang.String r8 = ", continue waiting"
            r3.append(r8)
            java.lang.String r8 = r3.toString()
            r1.trace(r8)
            goto L_0x005a
        */
        throw new UnsupportedOperationException("Method not decompiled: io.ktor.websocket.PingPongKt$pinger$1$rc$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((PingPongKt$pinger$1$rc$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
