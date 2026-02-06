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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1", f = "Deprecated.kt", l = {400, 401}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$withIndex$1 extends SuspendLambda implements Function2 {
    final /* synthetic */ C8525OooO0oO $this_withIndex;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$withIndex$1(C8525OooO0oO oooO0oO, C9872eyd3OXAZgV eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_withIndex = oooO0oO;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$withIndex$1 channelsKt__DeprecatedKt$withIndex$1 = new ChannelsKt__DeprecatedKt$withIndex$1(this.$this_withIndex, eyd3oxazgv);
        channelsKt__DeprecatedKt$withIndex$1.L$0 = obj;
        return channelsKt__DeprecatedKt$withIndex$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x005f  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r11) {
        /*
            r10 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r10.label
            r2 = 2
            r3 = 1
            if (r1 == 0) goto L_0x0034
            if (r1 == r3) goto L_0x0026
            if (r1 != r2) goto L_0x001e
            int r1 = r10.I$0
            java.lang.Object r4 = r10.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r4 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r4
            java.lang.Object r5 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            r11 = r5
            r8 = r4
            r4 = r1
            r1 = r8
            goto L_0x0042
        L_0x001e:
            java.lang.IllegalStateException r11 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r11.<init>(r0)
            throw r11
        L_0x0026:
            int r1 = r10.I$0
            java.lang.Object r4 = r10.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r4 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r4
            java.lang.Object r5 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r5 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            goto L_0x0057
        L_0x0034:
            kotlin.Wja3o2vx62.Wja3o2vx62(r11)
            java.lang.Object r11 = r10.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r11 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r11
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r10.$this_withIndex
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            r4 = 0
        L_0x0042:
            r10.L$0 = r11
            r10.L$1 = r1
            r10.I$0 = r4
            r10.label = r3
            java.lang.Object r5 = r1.Wja3o2vx62(r10)
            if (r5 != r0) goto L_0x0051
            return r0
        L_0x0051:
            r8 = r5
            r5 = r11
            r11 = r8
            r9 = r4
            r4 = r1
            r1 = r9
        L_0x0057:
            java.lang.Boolean r11 = (java.lang.Boolean) r11
            boolean r11 = r11.booleanValue()
            if (r11 == 0) goto L_0x0080
            java.lang.Object r11 = r4.eyd3OXAZgV()
            oOOO0O0O.oO0oO0.OooOOo r6 = new oOOO0O0O.oO0oO0.OooOOo
            int r7 = r1 + 1
            r6.<init>(r1, r11)
            r10.L$0 = r5
            r10.L$1 = r4
            r10.I$0 = r7
            r10.label = r2
            r11 = r5
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r11 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r11
            java.lang.Object r11 = r11.OooO0Oo(r6, r10)
            if (r11 != r0) goto L_0x007c
            return r0
        L_0x007c:
            r1 = r4
            r11 = r5
            r4 = r7
            goto L_0x0042
        L_0x0080:
            kotlin.Unit r11 = kotlin.Unit.INSTANCE
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$withIndex$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$withIndex$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
