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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1", f = "Deprecated.kt", l = {194, 199, 200}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$drop$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ int $n;
    final /* synthetic */ C8525OooO0oO $this_drop;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$drop$1(int i, C8525OooO0oO oooO0oO, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$n = i;
        this.$this_drop = oooO0oO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$drop$1 channelsKt__DeprecatedKt$drop$1 = new ChannelsKt__DeprecatedKt$drop$1(this.$n, this.$this_drop, eyd3oxazgv);
        channelsKt__DeprecatedKt$drop$1.L$0 = obj;
        return channelsKt__DeprecatedKt$drop$1;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0073, code lost:
        if (r1 == 0) goto L_0x0075;
     */
    /* JADX WARNING: Removed duplicated region for block: B:23:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:29:0x0088 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x0089  */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x0094  */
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
            if (r1 == 0) goto L_0x003e
            if (r1 == r4) goto L_0x0030
            if (r1 == r3) goto L_0x0024
            if (r1 != r2) goto L_0x001c
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
        L_0x001a:
            r9 = r4
            goto L_0x007c
        L_0x001c:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0024:
            java.lang.Object r1 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r4 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r4 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x008c
        L_0x0030:
            int r1 = r8.I$0
            java.lang.Object r5 = r8.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r5
            java.lang.Object r6 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r6 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r6
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0066
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            int r1 = r8.$n
            if (r1 < 0) goto L_0x004b
            r5 = r4
            goto L_0x004c
        L_0x004b:
            r5 = 0
        L_0x004c:
            if (r5 == 0) goto L_0x00ab
            if (r1 <= 0) goto L_0x0076
            oOOO0O0O.oO0oOooo.OooO0oO r5 = r8.$this_drop
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r5 = r5.iterator()
            r6 = r9
        L_0x0057:
            r8.L$0 = r6
            r8.L$1 = r5
            r8.I$0 = r1
            r8.label = r4
            java.lang.Object r9 = r5.Wja3o2vx62(r8)
            if (r9 != r0) goto L_0x0066
            return r0
        L_0x0066:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x0075
            r5.eyd3OXAZgV()
            int r1 = r1 + -1
            if (r1 != 0) goto L_0x0057
        L_0x0075:
            r9 = r6
        L_0x0076:
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r8.$this_drop
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
        L_0x007c:
            r8.L$0 = r9
            r8.L$1 = r1
            r8.label = r3
            java.lang.Object r4 = r1.Wja3o2vx62(r8)
            if (r4 != r0) goto L_0x0089
            return r0
        L_0x0089:
            r7 = r4
            r4 = r9
            r9 = r7
        L_0x008c:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 == 0) goto L_0x00a8
            java.lang.Object r9 = r1.eyd3OXAZgV()
            r8.L$0 = r4
            r8.L$1 = r1
            r8.label = r2
            r5 = r4
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r5 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r5
            java.lang.Object r9 = r5.OooO0Oo(r9, r8)
            if (r9 != r0) goto L_0x001a
            return r0
        L_0x00a8:
            kotlin.Unit r9 = kotlin.Unit.INSTANCE
            return r9
        L_0x00ab:
            java.lang.String r9 = "Requested element count "
            java.lang.String r0 = " is less than zero."
            java.lang.String r9 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r9, r1, r0)
            java.lang.IllegalArgumentException r0 = new java.lang.IllegalArgumentException
            java.lang.String r9 = r9.toString()
            r0.<init>(r9)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$drop$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$drop$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
