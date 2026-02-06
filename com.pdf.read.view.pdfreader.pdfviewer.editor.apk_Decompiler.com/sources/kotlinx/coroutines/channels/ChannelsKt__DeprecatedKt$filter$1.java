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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1", f = "Deprecated.kt", l = {228, 229, 229}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$filter$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function2<Object, C9872eyd3OXAZgV<? super Boolean>, Object> $predicate;
    final /* synthetic */ C8525OooO0oO $this_filter;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$filter$1(C8525OooO0oO oooO0oO, Function2<Object, ? super C9872eyd3OXAZgV<? super Boolean>, ? extends Object> function2, C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$filter$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_filter = oooO0oO;
        this.$predicate = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$filter$1 channelsKt__DeprecatedKt$filter$1 = new ChannelsKt__DeprecatedKt$filter$1(this.$this_filter, this.$predicate, eyd3oxazgv);
        channelsKt__DeprecatedKt$filter$1.L$0 = obj;
        return channelsKt__DeprecatedKt$filter$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0066  */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0087  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r10) {
        /*
            r9 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r9.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0041
            if (r1 == r5) goto L_0x0035
            if (r1 == r4) goto L_0x0024
            if (r1 != r3) goto L_0x001c
            java.lang.Object r1 = r9.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x004f
        L_0x001c:
            java.lang.IllegalStateException r10 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r10.<init>(r0)
            throw r10
        L_0x0024:
            java.lang.Object r1 = r9.L$2
            java.lang.Object r6 = r9.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r7 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r7
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            r8 = r6
            r6 = r1
            r1 = r8
            goto L_0x007f
        L_0x0035:
            java.lang.Object r1 = r9.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            goto L_0x005e
        L_0x0041:
            kotlin.Wja3o2vx62.Wja3o2vx62(r10)
            java.lang.Object r10 = r9.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r10 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r10
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r9.$this_filter
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r6 = r10
        L_0x004f:
            r9.L$0 = r6
            r9.L$1 = r1
            r9.L$2 = r2
            r9.label = r5
            java.lang.Object r10 = r1.Wja3o2vx62(r9)
            if (r10 != r0) goto L_0x005e
            return r0
        L_0x005e:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x009b
            java.lang.Object r10 = r1.eyd3OXAZgV()
            kotlin.jvm.functions.Function2<java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super java.lang.Boolean>, java.lang.Object> r7 = r9.$predicate
            r9.L$0 = r6
            r9.L$1 = r1
            r9.L$2 = r10
            r9.label = r4
            java.lang.Object r7 = r7.invoke(r10, r9)
            if (r7 != r0) goto L_0x007b
            return r0
        L_0x007b:
            r8 = r6
            r6 = r10
            r10 = r7
            r7 = r8
        L_0x007f:
            java.lang.Boolean r10 = (java.lang.Boolean) r10
            boolean r10 = r10.booleanValue()
            if (r10 == 0) goto L_0x0099
            r9.L$0 = r7
            r9.L$1 = r1
            r9.L$2 = r2
            r9.label = r3
            r10 = r7
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r10 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r10
            java.lang.Object r10 = r10.OooO0Oo(r6, r9)
            if (r10 != r0) goto L_0x0099
            return r0
        L_0x0099:
            r6 = r7
            goto L_0x004f
        L_0x009b:
            kotlin.Unit r10 = kotlin.Unit.INSTANCE
            return r10
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$filter$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$filter$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
