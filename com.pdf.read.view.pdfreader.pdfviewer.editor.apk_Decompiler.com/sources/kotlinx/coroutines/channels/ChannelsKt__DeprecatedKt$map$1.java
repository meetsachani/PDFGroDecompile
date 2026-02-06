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

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1", f = "Deprecated.kt", l = {517, 363, 363}, m = "invokeSuspend")
final class ChannelsKt__DeprecatedKt$map$1 extends SuspendLambda implements Function2<C8524OooO0o0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8525OooO0oO $this_map;
    final /* synthetic */ Function2<Object, C9872eyd3OXAZgV<Object>, Object> $transform;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public ChannelsKt__DeprecatedKt$map$1(C8525OooO0oO oooO0oO, Function2<Object, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super ChannelsKt__DeprecatedKt$map$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_map = oooO0oO;
        this.$transform = function2;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        ChannelsKt__DeprecatedKt$map$1 channelsKt__DeprecatedKt$map$1 = new ChannelsKt__DeprecatedKt$map$1(this.$this_map, this.$transform, eyd3oxazgv);
        channelsKt__DeprecatedKt$map$1.L$0 = obj;
        return channelsKt__DeprecatedKt$map$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x008f A[Catch:{ all -> 0x0025 }] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00c0  */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r12) {
        /*
            r11 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r11.label
            r2 = 0
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0061
            if (r1 == r5) goto L_0x004d
            if (r1 == r4) goto L_0x0030
            if (r1 != r3) goto L_0x0028
            java.lang.Object r1 = r11.L$3
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r11.L$2
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r11.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0025 }
            r12 = r8
            goto L_0x0073
        L_0x0025:
            r12 = move-exception
            goto L_0x00cd
        L_0x0028:
            java.lang.IllegalStateException r12 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r12.<init>(r0)
            throw r12
        L_0x0030:
            java.lang.Object r1 = r11.L$4
            oOOO0O0O.oO0oOooo.OooO0o0 r1 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r1
            java.lang.Object r6 = r11.L$3
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r6 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r6
            java.lang.Object r7 = r11.L$2
            oOOO0O0O.oO0oOooo.OooO0oO r7 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r7
            java.lang.Object r8 = r11.L$1
            kotlin.jvm.functions.Function2 r8 = (kotlin.jvm.functions.Function2) r8
            java.lang.Object r9 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r9 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r9
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0049 }
            goto L_0x00ab
        L_0x0049:
            r12 = move-exception
            r6 = r7
            goto L_0x00cd
        L_0x004d:
            java.lang.Object r1 = r11.L$3
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r1 = (oOOO0O0O.oO0oOooo.C8531Wja3o2vx62) r1
            java.lang.Object r6 = r11.L$2
            oOOO0O0O.oO0oOooo.OooO0oO r6 = (oOOO0O0O.oO0oOooo.C8525OooO0oO) r6
            java.lang.Object r7 = r11.L$1
            kotlin.jvm.functions.Function2 r7 = (kotlin.jvm.functions.Function2) r7
            java.lang.Object r8 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r8 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)     // Catch:{ all -> 0x0025 }
            goto L_0x0087
        L_0x0061:
            kotlin.Wja3o2vx62.Wja3o2vx62(r12)
            java.lang.Object r12 = r11.L$0
            oOOO0O0O.oO0oOooo.OooO0o0 r12 = (oOOO0O0O.oO0oOooo.C8524OooO0o0) r12
            oOOO0O0O.oO0oOooo.OooO0oO r6 = r11.$this_map
            kotlin.jvm.functions.Function2<java.lang.Object, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r1 = r11.$transform
            oOOO0O0O.oO0oOooo.Wja3o2vx62 r7 = r6.iterator()     // Catch:{ all -> 0x0025 }
            r10 = r7
            r7 = r1
            r1 = r10
        L_0x0073:
            r11.L$0 = r12     // Catch:{ all -> 0x0025 }
            r11.L$1 = r7     // Catch:{ all -> 0x0025 }
            r11.L$2 = r6     // Catch:{ all -> 0x0025 }
            r11.L$3 = r1     // Catch:{ all -> 0x0025 }
            r11.label = r5     // Catch:{ all -> 0x0025 }
            java.lang.Object r8 = r1.Wja3o2vx62(r11)     // Catch:{ all -> 0x0025 }
            if (r8 != r0) goto L_0x0084
            return r0
        L_0x0084:
            r10 = r8
            r8 = r12
            r12 = r10
        L_0x0087:
            java.lang.Boolean r12 = (java.lang.Boolean) r12     // Catch:{ all -> 0x0025 }
            boolean r12 = r12.booleanValue()     // Catch:{ all -> 0x0025 }
            if (r12 == 0) goto L_0x00c5
            java.lang.Object r12 = r1.eyd3OXAZgV()     // Catch:{ all -> 0x0025 }
            r11.L$0 = r8     // Catch:{ all -> 0x0025 }
            r11.L$1 = r7     // Catch:{ all -> 0x0025 }
            r11.L$2 = r6     // Catch:{ all -> 0x0025 }
            r11.L$3 = r1     // Catch:{ all -> 0x0025 }
            r11.L$4 = r8     // Catch:{ all -> 0x0025 }
            r11.label = r4     // Catch:{ all -> 0x0025 }
            java.lang.Object r12 = r7.invoke(r12, r11)     // Catch:{ all -> 0x0025 }
            if (r12 != r0) goto L_0x00a6
            return r0
        L_0x00a6:
            r9 = r8
            r8 = r7
            r7 = r6
            r6 = r1
            r1 = r9
        L_0x00ab:
            r11.L$0 = r9     // Catch:{ all -> 0x0049 }
            r11.L$1 = r8     // Catch:{ all -> 0x0049 }
            r11.L$2 = r7     // Catch:{ all -> 0x0049 }
            r11.L$3 = r6     // Catch:{ all -> 0x0049 }
            r11.L$4 = r2     // Catch:{ all -> 0x0049 }
            r11.label = r3     // Catch:{ all -> 0x0049 }
            oOOO0O0O.oO0oOooo.R7N8DF4OVS r1 = (oOOO0O0O.oO0oOooo.C8529R7N8DF4OVS) r1     // Catch:{ all -> 0x0049 }
            java.lang.Object r12 = r1.OooO0Oo(r12, r11)     // Catch:{ all -> 0x0049 }
            if (r12 != r0) goto L_0x00c0
            return r0
        L_0x00c0:
            r1 = r6
            r6 = r7
            r7 = r8
            r12 = r9
            goto L_0x0073
        L_0x00c5:
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x0025 }
            r6.Wja3o2vx62(r2)
            kotlin.Unit r12 = kotlin.Unit.INSTANCE
            return r12
        L_0x00cd:
            throw r12     // Catch:{ all -> 0x00ce }
        L_0x00ce:
            r0 = move-exception
            kotlinx.coroutines.channels.Wja3o2vx62.DxDJysLV5r(r6, r12)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.channels.ChannelsKt__DeprecatedKt$map$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8524OooO0o0 oooO0o0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((ChannelsKt__DeprecatedKt$map$1) create(oooO0o0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
