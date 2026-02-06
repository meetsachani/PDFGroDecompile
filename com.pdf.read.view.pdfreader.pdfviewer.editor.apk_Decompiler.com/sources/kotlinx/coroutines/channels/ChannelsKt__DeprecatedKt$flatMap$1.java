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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1", f = "Deprecated.kt", l = {351, 352, 352}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$flatMap$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C8525OooO0oO $this_flatMap;
    final /* synthetic */ Function2 $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$flatMap$1(C8525OooO0oO oooO0oO, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_flatMap = oooO0oO;
        this.$transform = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$flatMap$1 channelsKt__DeprecatedKt$flatMap$1 = new ChannelsKt__DeprecatedKt$flatMap$1(this.$this_flatMap, this.$transform, eyd3oxazgv);
        channelsKt__DeprecatedKt$flatMap$1.L$0 = obj;
        return channelsKt__DeprecatedKt$flatMap$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x005e  */
    /* JADX WARNING: Removed duplicated region for block: B:21:0x007f A[RETURN] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x003b
            if (r1 == r4) goto L_0x002f
            if (r1 == r3) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0049
        L_0x001b:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0023:
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0071
        L_0x002f:
            java.lang.Object r1 = r7.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0056
        L_0x003b:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r7.$this_flatMap
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r5 = r8
        L_0x0049:
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r8 = r1.Wja3o2vx62(r7)
            if (r8 != r0) goto L_0x0056
            return r0
        L_0x0056:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 == 0) goto L_0x0080
            java.lang.Object r8 = r1.eyd3OXAZgV()
            kotlin.jvm.functions.Function2 r6 = r7.$transform
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r3
            java.lang.Object r8 = r6.invoke(r8, r7)
            if (r8 != r0) goto L_0x0071
            return r0
        L_0x0071:
            oOOO0O0O.oO0oOooo.OooO0oO r8 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r8
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r2
            java.lang.Object r8 = kotlinx.coroutines.channels.Wja3o2vx62.R7N8DF4OVS(r8, r5, r7)
            if (r8 != r0) goto L_0x0049
            return r0
        L_0x0080:
            kotlin.Unit r8 = kotlin.Unit.INSTANCE
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$flatMap$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$flatMap$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
