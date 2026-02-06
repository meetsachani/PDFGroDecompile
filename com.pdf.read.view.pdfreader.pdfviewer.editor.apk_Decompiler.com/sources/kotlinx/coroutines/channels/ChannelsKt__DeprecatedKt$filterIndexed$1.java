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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1", f = "Deprecated.kt", l = {241, 242, 242}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filterIndexed$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function3 $predicate;
    final /* synthetic */ C8525OooO0oO $this_filterIndexed;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$filterIndexed$1(C8525OooO0oO oooO0oO, Function3 function3, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_filterIndexed = oooO0oO;
        this.$predicate = function3;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$filterIndexed$1 channelsKt__DeprecatedKt$filterIndexed$1 = new ChannelsKt__DeprecatedKt$filterIndexed$1(this.$this_filterIndexed, this.$predicate, eyd3oxazgv);
        channelsKt__DeprecatedKt$filterIndexed$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filterIndexed$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0072  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x009c  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0047
            if (r1 == r5) goto L_0x0039
            if (r1 == r4) goto L_0x0026
            if (r1 != r3) goto L_0x001e
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x0059
        L_0x001e:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0026:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$2
            java.lang.Object r7 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r7 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r7
            java.lang.Object r8 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            r11 = r7
            r7 = r6
            r6 = r11
            goto L_0x0094
        L_0x0039:
            int r1 = r12.I$0
            java.lang.Object r6 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            goto L_0x006a
        L_0x0047:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r13 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r13
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r12.$this_filterIndexed
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r6 = 0
            r7 = r13
            r11 = r6
            r6 = r1
            r1 = r11
        L_0x0059:
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r2
            r12.I$0 = r1
            r12.label = r5
            java.lang.Object r13 = r6.Wja3o2vx62(r12)
            if (r13 != r0) goto L_0x006a
            return r0
        L_0x006a:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x00b2
            java.lang.Object r13 = r6.eyd3OXAZgV()
            kotlin.jvm.functions.Function3 r8 = r12.$predicate
            int r9 = r1 + 1
            java.lang.Integer r10 = new java.lang.Integer
            r10.<init>(r1)
            r12.L$0 = r7
            r12.L$1 = r6
            r12.L$2 = r13
            r12.I$0 = r9
            r12.label = r4
            java.lang.Object r1 = r8.invoke(r10, r13, r12)
            if (r1 != r0) goto L_0x0090
            return r0
        L_0x0090:
            r8 = r7
            r7 = r13
            r13 = r1
            r1 = r9
        L_0x0094:
            java.lang.Boolean r13 = (java.lang.Boolean) r13
            boolean r13 = r13.booleanValue()
            if (r13 == 0) goto L_0x00b0
            r12.L$0 = r8
            r12.L$1 = r6
            r12.L$2 = r2
            r12.I$0 = r1
            r12.label = r3
            r13 = r8
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r13 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r13
            java.lang.Object r13 = r13.OooO0Oo(r7, r12)
            if (r13 != r0) goto L_0x00b0
            return r0
        L_0x00b0:
            r7 = r8
            goto L_0x0059
        L_0x00b2:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filterIndexed$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$filterIndexed$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
