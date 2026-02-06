package kotlinx.coroutines.channels;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOooo.C8524OooO0o0;
import oOOO0O0O.oO0oOooo.C8525OooO0oO;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1", f = "Deprecated.kt", l = {374, 375, 375}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$mapIndexed$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8525OooO0oO $this_mapIndexed;
    final /* synthetic */ Function3<Integer, Object, C9872eyd3OXAZgV<Object>, Object> $transform;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$mapIndexed$1(C8525OooO0oO oooO0oO, Function3<? super Integer, Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function3, C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$mapIndexed$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_mapIndexed = oooO0oO;
        this.$transform = function3;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$mapIndexed$1 channelsKt__DeprecatedKt$mapIndexed$1 = new ChannelsKt__DeprecatedKt$mapIndexed$1(this.$this_mapIndexed, this.$transform, eyd3oxazgv);
        channelsKt__DeprecatedKt$mapIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$mapIndexed$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:17:0x0071  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x00a7  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x0046
            if (r1 == r4) goto L_0x0038
            if (r1 == r3) goto L_0x0026
            if (r1 != r2) goto L_0x001e
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r12 = r6
            goto L_0x0057
        L_0x001e:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0026:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$2
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            java.lang.Object r6 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0093
        L_0x0038:
            int r1 = r11.I$0
            java.lang.Object r5 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x0069
        L_0x0046:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r12 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r12
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r11.$this_mapIndexed
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r5 = 0
            r10 = r5
            r5 = r1
            r1 = r10
        L_0x0057:
            r11.L$0 = r12
            r11.L$1 = r5
            r11.I$0 = r1
            r11.label = r4
            java.lang.Object r6 = r5.Wja3o2vx62(r11)
            if (r6 != r0) goto L_0x0066
            return r0
        L_0x0066:
            r10 = r6
            r6 = r12
            r12 = r10
        L_0x0069:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00aa
            java.lang.Object r12 = r5.eyd3OXAZgV()
            kotlin.jvm.functions.Function3<java.lang.Integer, java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r7 = r11.$transform
            int r8 = r1 + 1
            java.lang.Integer r9 = new java.lang.Integer
            r9.<init>(r1)
            r11.L$0 = r6
            r11.L$1 = r5
            r11.L$2 = r6
            r11.I$0 = r8
            r11.label = r3
            java.lang.Object r12 = r7.invoke(r9, r12, r11)
            if (r12 != r0) goto L_0x008f
            return r0
        L_0x008f:
            r7 = r6
            r1 = r8
            r6 = r5
            r5 = r7
        L_0x0093:
            r11.L$0 = r7
            r11.L$1 = r6
            r8 = 0
            r11.L$2 = r8
            r11.I$0 = r1
            r11.label = r2
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r5 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r5
            java.lang.Object r12 = r5.OooO0Oo(r12, r11)
            if (r12 != r0) goto L_0x00a7
            return r0
        L_0x00a7:
            r5 = r6
            r12 = r7
            goto L_0x0057
        L_0x00aa:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$mapIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$mapIndexed$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
