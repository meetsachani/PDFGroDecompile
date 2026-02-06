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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1", f = "Deprecated.kt", l = {211, 212, 213, 217, 218}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$dropWhile$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ Function2 $predicate;
    final /* synthetic */ C8525OooO0oO $this_dropWhile;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$dropWhile$1(C8525OooO0oO oooO0oO, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_dropWhile = oooO0oO;
        this.$predicate = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$dropWhile$1 channelsKt__DeprecatedKt$dropWhile$1 = new ChannelsKt__DeprecatedKt$dropWhile$1(this.$this_dropWhile, this.$predicate, eyd3oxazgv);
        channelsKt__DeprecatedKt$dropWhile$1.L$0 = obj;
        return channelsKt__DeprecatedKt$dropWhile$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:20:0x007f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x0088  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be  */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00d2 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:38:0x00d3  */
    /* JADX WARNING: Removed duplicated region for block: B:41:0x00df  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            r7 = 0
            if (r1 == 0) goto L_0x0063
            if (r1 == r6) goto L_0x0054
            if (r1 == r5) goto L_0x0043
            if (r1 == r4) goto L_0x003a
            if (r1 == r3) goto L_0x002d
            if (r1 != r2) goto L_0x0025
            java.lang.Object r1 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
        L_0x0021:
            r12 = r1
            r1 = r4
            goto L_0x00c6
        L_0x0025:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x002d:
            java.lang.Object r1 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00d7
        L_0x003a:
            java.lang.Object r1 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            goto L_0x00c0
        L_0x0043:
            java.lang.Object r1 = r11.L$2
            java.lang.Object r8 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r8 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r8
            java.lang.Object r9 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            r10 = r8
            r8 = r1
        L_0x0052:
            r1 = r10
            goto L_0x00a2
        L_0x0054:
            java.lang.Object r1 = r11.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r8 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
        L_0x005f:
            r10 = r8
            r8 = r1
            r1 = r10
            goto L_0x0080
        L_0x0063:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r12 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r12
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r11.$this_dropWhile
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r8 = r12
        L_0x0071:
            r11.L$0 = r8
            r11.L$1 = r1
            r11.L$2 = r7
            r11.label = r6
            java.lang.Object r12 = r1.Wja3o2vx62(r11)
            if (r12 != r0) goto L_0x005f
            return r0
        L_0x0080:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00c0
            java.lang.Object r12 = r8.eyd3OXAZgV()
            kotlin.jvm.functions.Function2 r9 = r11.$predicate
            r11.L$0 = r1
            r11.L$1 = r8
            r11.L$2 = r12
            r11.label = r5
            java.lang.Object r9 = r9.invoke(r12, r11)
            if (r9 != r0) goto L_0x009d
            return r0
        L_0x009d:
            r10 = r8
            r8 = r12
            r12 = r9
            r9 = r1
            goto L_0x0052
        L_0x00a2:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 != 0) goto L_0x00be
            r11.L$0 = r9
            r11.L$1 = r7
            r11.L$2 = r7
            r11.label = r4
            r12 = r9
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r12 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r12
            java.lang.Object r12 = r12.OooO0Oo(r8, r11)
            if (r12 != r0) goto L_0x00bc
            return r0
        L_0x00bc:
            r1 = r9
            goto L_0x00c0
        L_0x00be:
            r8 = r9
            goto L_0x0071
        L_0x00c0:
            oOOO0O0O.oO0oOooo.OooO0oO r12 = r11.$this_dropWhile
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r12 = r12.iterator()
        L_0x00c6:
            r11.L$0 = r1
            r11.L$1 = r12
            r11.label = r3
            java.lang.Object r4 = r12.Wja3o2vx62(r11)
            if (r4 != r0) goto L_0x00d3
            return r0
        L_0x00d3:
            r10 = r1
            r1 = r12
            r12 = r4
            r4 = r10
        L_0x00d7:
            java.lang.Boolean r12 = (java.lang.Boolean) r12
            boolean r12 = r12.booleanValue()
            if (r12 == 0) goto L_0x00f3
            java.lang.Object r12 = r1.eyd3OXAZgV()
            r11.L$0 = r4
            r11.L$1 = r1
            r11.label = r2
            r5 = r4
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r5 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r5
            java.lang.Object r12 = r5.OooO0Oo(r12, r11)
            if (r12 != r0) goto L_0x0021
            return r0
        L_0x00f3:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$dropWhile$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$dropWhile$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
