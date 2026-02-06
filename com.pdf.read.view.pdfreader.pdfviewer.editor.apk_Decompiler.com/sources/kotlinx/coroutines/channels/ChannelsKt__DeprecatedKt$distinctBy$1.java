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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1", f = "Deprecated.kt", l = {417, 418, 420}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$distinctBy$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, C9872eyd3OXAZgV<Object>, Object> $selector;
    final /* synthetic */ C8525OooO0oO $this_distinctBy;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$distinctBy$1(C8525OooO0oO oooO0oO, Function2<Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$distinctBy$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_distinctBy = oooO0oO;
        this.$selector = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$distinctBy$1 channelsKt__DeprecatedKt$distinctBy$1 = new ChannelsKt__DeprecatedKt$distinctBy$1(this.$this_distinctBy, this.$selector, eyd3oxazgv);
        channelsKt__DeprecatedKt$distinctBy$1.L$0 = obj;
        return channelsKt__DeprecatedKt$distinctBy$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x007f  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x00a1  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x004f
            if (r1 == r4) goto L_0x003f
            if (r1 == r3) goto L_0x002a
            if (r1 != r2) goto L_0x0022
            java.lang.Object r1 = r10.L$3
            java.lang.Object r5 = r10.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r10.L$1
            java.util.HashSet r6 = (java.util.HashSet) r6
            java.lang.Object r7 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x00b7
        L_0x0022:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x002a:
            java.lang.Object r1 = r10.L$3
            java.lang.Object r5 = r10.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r10.L$1
            java.util.HashSet r6 = (java.util.HashSet) r6
            java.lang.Object r7 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r9 = r5
            r5 = r1
            r1 = r9
            goto L_0x009b
        L_0x003f:
            java.lang.Object r1 = r10.L$2
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r10.L$1
            java.util.HashSet r5 = (java.util.HashSet) r5
            java.lang.Object r6 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0077
        L_0x004f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r11 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r11
            java.util.HashSet r1 = new java.util.HashSet
            r1.<init>()
            oOOO0O0O.oO0oOooo.OooO0oO r5 = r10.$this_distinctBy
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = r5.iterator()
            r6 = r11
            r9 = r5
            r5 = r1
            r1 = r9
        L_0x0065:
            r10.L$0 = r6
            r10.L$1 = r5
            r10.L$2 = r1
            r11 = 0
            r10.L$3 = r11
            r10.label = r4
            java.lang.Object r11 = r1.Wja3o2vx62(r10)
            if (r11 != r0) goto L_0x0077
            return r0
        L_0x0077:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x00be
            java.lang.Object r11 = r1.eyd3OXAZgV()
            kotlin.jvm.functions.Function2<java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r7 = r10.$selector
            r10.L$0 = r6
            r10.L$1 = r5
            r10.L$2 = r1
            r10.L$3 = r11
            r10.label = r3
            java.lang.Object r7 = r7.invoke(r11, r10)
            if (r7 != r0) goto L_0x0096
            return r0
        L_0x0096:
            r9 = r5
            r5 = r11
            r11 = r7
            r7 = r6
            r6 = r9
        L_0x009b:
            boolean r8 = r6.contains(r11)
            if (r8 != 0) goto L_0x00bb
            r10.L$0 = r7
            r10.L$1 = r6
            r10.L$2 = r1
            r10.L$3 = r11
            r10.label = r2
            r8 = r7
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r8 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r8
            java.lang.Object r5 = r8.OooO0Oo(r5, r10)
            if (r5 != r0) goto L_0x00b5
            return r0
        L_0x00b5:
            r5 = r1
            r1 = r11
        L_0x00b7:
            r6.add(r1)
            r1 = r5
        L_0x00bb:
            r5 = r6
            r6 = r7
            goto L_0x0065
        L_0x00be:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$distinctBy$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$distinctBy$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
