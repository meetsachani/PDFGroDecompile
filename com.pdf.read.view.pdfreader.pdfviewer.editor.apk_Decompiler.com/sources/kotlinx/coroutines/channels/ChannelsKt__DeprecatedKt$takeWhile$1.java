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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1", f = "Deprecated.kt", l = {299, 300, 301}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$takeWhile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ C8525OooO0oO $this_takeWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$takeWhile$1(C8525OooO0oO oooO0oO, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_takeWhile = oooO0oO;
        this.$predicate = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$takeWhile$1 channelsKt__DeprecatedKt$takeWhile$1 = new ChannelsKt__DeprecatedKt$takeWhile$1(this.$this_takeWhile, this.$predicate, eyd3oxazgv);
        channelsKt__DeprecatedKt$takeWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$takeWhile$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0060  */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0085  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 3
            r3 = 2
            r4 = 1
            if (r1 == 0) goto L_0x003d
            if (r1 == r4) goto L_0x0031
            if (r1 == r3) goto L_0x0023
            if (r1 != r2) goto L_0x001b
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x004b
        L_0x001b:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0023:
            java.lang.Object r1 = r8.L$2
            java.lang.Object r5 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x007a
        L_0x0031:
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r5 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0058
        L_0x003d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r8.$this_takeWhile
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r5 = r9
        L_0x004b:
            r8.L$0 = r5
            r8.L$1 = r1
            r8.label = r4
            java.lang.Object r9 = r1.Wja3o2vx62(r8)
            if (r9 != r0) goto L_0x0058
            return r0
        L_0x0058:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x009b
            java.lang.Object r9 = r1.eyd3OXAZgV()
            kotlin.jvm.functions.Function2 r6 = r8.$predicate
            r8.L$0 = r5
            r8.L$1 = r1
            r8.L$2 = r9
            r8.label = r3
            java.lang.Object r6 = r6.invoke(r9, r8)
            if (r6 != r0) goto L_0x0075
            return r0
        L_0x0075:
            r7 = r1
            r1 = r9
            r9 = r6
            r6 = r5
            r5 = r7
        L_0x007a:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x0085
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x0085:
            r8.L$0 = r6
            r8.L$1 = r5
            r9 = 0
            r8.L$2 = r9
            r8.label = r2
            r9 = r6
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r9 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r9
            java.lang.Object r9 = r9.OooO0Oo(r1, r8)
            if (r9 != r0) goto L_0x0098
            return r0
        L_0x0098:
            r1 = r5
            r5 = r6
            goto L_0x004b
        L_0x009b:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$takeWhile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$takeWhile$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
