package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.BroadcastKt$broadcast$2", f = "Broadcast.kt", l = {52, 53}, m = "invokeSuspend")
final class BroadcastKt$broadcast$2 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8525OooO0oO $channel;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public BroadcastKt$broadcast$2(C8525OooO0oO oooO0oO, C9872eyd3OXAZgV<? super BroadcastKt$broadcast$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$channel = oooO0oO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        BroadcastKt$broadcast$2 broadcastKt$broadcast$2 = new BroadcastKt$broadcast$2(this.$channel, eyd3oxazgv);
        broadcastKt$broadcast$2.L$0 = obj;
        return broadcastKt$broadcast$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0047  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0052  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x002d
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
        L_0x0017:
            r8 = r4
            goto L_0x003a
        L_0x0019:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0021:
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x004a
        L_0x002d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r7.$channel
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
        L_0x003a:
            r7.L$0 = r8
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r4 = r1.Wja3o2vx62(r7)
            if (r4 != r0) goto L_0x0047
            return r0
        L_0x0047:
            r6 = r4
            r4 = r8
            r8 = r6
        L_0x004a:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0066
            java.lang.Object r8 = r1.eyd3OXAZgV()
            r7.L$0 = r4
            r7.L$1 = r1
            r7.label = r2
            r5 = r4
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r5 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r5
            java.lang.Object r8 = r5.OooO0Oo(r8, r7)
            if (r8 != r0) goto L_0x0017
            return r0
        L_0x0066:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.BroadcastKt$broadcast$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((BroadcastKt$broadcast$2) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
