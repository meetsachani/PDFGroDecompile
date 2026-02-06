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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2", f = "Deprecated.kt", l = {517, 499, 501}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$zip$2 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8525OooO0oO $other;
    final /* synthetic */ C8525OooO0oO $this_zip;
    final /* synthetic */ Function2<Object, Object, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$zip$2(C8525OooO0oO oooO0oO, C8525OooO0oO oooO0oO2, Function2<Object, Object, Object> function2, C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$zip$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$other = oooO0oO;
        this.$this_zip = oooO0oO2;
        this.$transform = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$zip$2 channelsKt__DeprecatedKt$zip$2 = new ChannelsKt__DeprecatedKt$zip$2(this.$other, this.$this_zip, this.$transform, eyd3oxazgv);
        channelsKt__DeprecatedKt$zip$2.L$0 = obj;
        return channelsKt__DeprecatedKt$zip$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x00a3 A[Catch:{ all -> 0x0028 }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x00cb A[Catch:{ all -> 0x0051 }] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r13) {
        /*
            r12 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r12.label
            r2 = 3
            r3 = 2
            r4 = 1
            r5 = 0
            if (r1 == 0) goto L_0x006d
            if (r1 == r4) goto L_0x0055
            if (r1 == r3) goto L_0x0033
            if (r1 != r2) goto L_0x002b
            java.lang.Object r1 = r12.L$4
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r12.L$3
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r12.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r8 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r8
            java.lang.Object r9 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x0086
        L_0x0028:
            r13 = move-exception
            goto L_0x00f8
        L_0x002b:
            java.lang.IllegalStateException r13 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r13.<init>(r0)
            throw r13
        L_0x0033:
            java.lang.Object r1 = r12.L$5
            java.lang.Object r6 = r12.L$4
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r12.L$3
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r8 = r12.L$2
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r9 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r9
            java.lang.Object r10 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r10 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r10
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x0051 }
            r11 = r6
            r6 = r1
            r1 = r11
            goto L_0x00c3
        L_0x0051:
            r13 = move-exception
            r6 = r7
            goto L_0x00f8
        L_0x0055:
            java.lang.Object r1 = r12.L$4
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r12.L$3
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r12.L$2
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r12.L$1
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r8 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r8
            java.lang.Object r9 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)     // Catch:{ all -> 0x0028 }
            goto L_0x009b
        L_0x006d:
            kotlin.Wja3o2vx62.Wja3o2vx62(r13)
            java.lang.Object r13 = r12.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r13 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r13
            oOOO0O0O.oO0oOooo.OooO0oO r1 = r12.$other
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = r1.iterator()
            oOOO0O0O.oO0oOooo.OooO0oO r6 = r12.$this_zip
            kotlin.jvm.functions.Function2<java.lang.Object, java.lang.Object, java.lang.Object> r7 = r12.$transform
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r8 = r6.iterator()     // Catch:{ all -> 0x0028 }
            r9 = r13
            r11 = r8
            r8 = r1
            r1 = r11
        L_0x0086:
            r12.L$0 = r9     // Catch:{ all -> 0x0028 }
            r12.L$1 = r8     // Catch:{ all -> 0x0028 }
            r12.L$2 = r7     // Catch:{ all -> 0x0028 }
            r12.L$3 = r6     // Catch:{ all -> 0x0028 }
            r12.L$4 = r1     // Catch:{ all -> 0x0028 }
            r12.L$5 = r5     // Catch:{ all -> 0x0028 }
            r12.label = r4     // Catch:{ all -> 0x0028 }
            java.lang.Object r13 = r1.Wja3o2vx62(r12)     // Catch:{ all -> 0x0028 }
            if (r13 != r0) goto L_0x009b
            return r0
        L_0x009b:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ all -> 0x0028 }
            boolean r13 = r13.booleanValue()     // Catch:{ all -> 0x0028 }
            if (r13 == 0) goto L_0x00f0
            java.lang.Object r13 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0028 }
            r12.L$0 = r9     // Catch:{ all -> 0x0028 }
            r12.L$1 = r8     // Catch:{ all -> 0x0028 }
            r12.L$2 = r7     // Catch:{ all -> 0x0028 }
            r12.L$3 = r6     // Catch:{ all -> 0x0028 }
            r12.L$4 = r1     // Catch:{ all -> 0x0028 }
            r12.L$5 = r13     // Catch:{ all -> 0x0028 }
            r12.label = r3     // Catch:{ all -> 0x0028 }
            java.lang.Object r10 = r8.Wja3o2vx62(r12)     // Catch:{ all -> 0x0028 }
            if (r10 != r0) goto L_0x00bc
            return r0
        L_0x00bc:
            r11 = r6
            r6 = r13
            r13 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r11
        L_0x00c3:
            java.lang.Boolean r13 = (java.lang.Boolean) r13     // Catch:{ all -> 0x0051 }
            boolean r13 = r13.booleanValue()     // Catch:{ all -> 0x0051 }
            if (r13 == 0) goto L_0x00eb
            java.lang.Object r13 = r9.eyd3OXAZgV()     // Catch:{ all -> 0x0051 }
            java.lang.Object r13 = r8.invoke(r6, r13)     // Catch:{ all -> 0x0051 }
            r12.L$0 = r10     // Catch:{ all -> 0x0051 }
            r12.L$1 = r9     // Catch:{ all -> 0x0051 }
            r12.L$2 = r8     // Catch:{ all -> 0x0051 }
            r12.L$3 = r7     // Catch:{ all -> 0x0051 }
            r12.L$4 = r1     // Catch:{ all -> 0x0051 }
            r12.L$5 = r5     // Catch:{ all -> 0x0051 }
            r12.label = r2     // Catch:{ all -> 0x0051 }
            r6 = r10
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r6 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r6     // Catch:{ all -> 0x0051 }
            java.lang.Object r13 = r6.OooO0Oo(r13, r12)     // Catch:{ all -> 0x0051 }
            if (r13 != r0) goto L_0x00eb
            return r0
        L_0x00eb:
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            goto L_0x0086
        L_0x00f0:
            kotlin.Unit r13 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0028 }
            r6.Wja3o2vx62(r5)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
            return r13
        L_0x00f8:
            throw r13     // Catch:{ all -> 0x00f9 }
        L_0x00f9:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r6, r13)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$zip$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$zip$2) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
