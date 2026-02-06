package androidx.compose.runtime;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1", f = "SnapshotFlow.kt", l = {146, 150, 172}, m = "invokeSuspend")
final class SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 extends SuspendLambda implements Function2<C8510cWbN6pumKk, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Object> $block;
    int I$0;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    Object L$3;
    Object L$4;
    Object L$5;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(Function0<Object> function0, C9872eyd3OXAZgV<? super SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$block = function0;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1 snapshotStateKt__SnapshotFlowKt$snapshotFlow$1 = new SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1(this.$block, eyd3oxazgv);
        snapshotStateKt__SnapshotFlowKt$snapshotFlow$1.L$0 = obj;
        return snapshotStateKt__SnapshotFlowKt$snapshotFlow$1;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v3, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r12v3, resolved type: java.util.Set} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r4v14, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r11v5, resolved type: oOOO0O0O.oO0oOoo0.cWbN6pumKk} */
    /* JADX WARNING: Code restructure failed: missing block: B:60:0x0157, code lost:
        r16 = 1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:0x015b, code lost:
        if (r2 != 8) goto L_0x0170;
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:101:0x01e3 A[LOOP:0: B:46:0x0107->B:101:0x01e3, LOOP_END] */
    /* JADX WARNING: Removed duplicated region for block: B:116:0x0187 A[EDGE_INSN: B:116:0x0187->B:72:0x0187 ?: BREAK  , SYNTHETIC] */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00fe  */
    /* JADX WARNING: Removed duplicated region for block: B:47:0x0109 A[Catch:{ all -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:68:0x0172 A[Catch:{ all -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:73:0x0189 A[Catch:{ all -> 0x005a }] */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x01d9  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r24) {
        /*
            r23 = this;
            r1 = r23
            r0 = 3
            r2 = 1
            kotlin.coroutines.intrinsics.CoroutineSingletons r3 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r4 = r1.label
            r5 = 2
            r6 = 0
            if (r4 == 0) goto L_0x0078
            if (r4 == r2) goto L_0x005e
            if (r4 == r5) goto L_0x003a
            if (r4 != r0) goto L_0x0032
            java.lang.Object r4 = r1.L$5
            java.lang.Object r7 = r1.L$4
            oOOO0O0O.o000000.BsUTWEAMAI r7 = (oOOO0O0O.o000000.BsUTWEAMAI) r7
            java.lang.Object r8 = r1.L$3
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r8 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r8
            java.lang.Object r9 = r1.L$2
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r1.L$1
            oOOO0O0O.OoooOo0.OooOO0O r10 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r10
            java.lang.Object r11 = r1.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r11 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)     // Catch:{ all -> 0x002f }
            r16 = r2
            goto L_0x01c4
        L_0x002f:
            r0 = move-exception
            goto L_0x01f9
        L_0x0032:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r0.<init>(r2)
            throw r0
        L_0x003a:
            int r4 = r1.I$0
            java.lang.Object r7 = r1.L$5
            java.lang.Object r8 = r1.L$4
            oOOO0O0O.o000000.BsUTWEAMAI r8 = (oOOO0O0O.o000000.BsUTWEAMAI) r8
            java.lang.Object r9 = r1.L$3
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r9 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r9
            java.lang.Object r10 = r1.L$2
            kotlin.jvm.functions.Function1 r10 = (kotlin.jvm.functions.Function1) r10
            java.lang.Object r11 = r1.L$1
            oOOO0O0O.OoooOo0.OooOO0O r11 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r11
            java.lang.Object r12 = r1.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r12 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r12
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)     // Catch:{ all -> 0x005a }
            r13 = r12
            r12 = r24
            goto L_0x0105
        L_0x005a:
            r0 = move-exception
            r7 = r8
            goto L_0x01f9
        L_0x005e:
            java.lang.Object r4 = r1.L$5
            java.lang.Object r7 = r1.L$4
            oOOO0O0O.o000000.BsUTWEAMAI r7 = (oOOO0O0O.o000000.BsUTWEAMAI) r7
            java.lang.Object r8 = r1.L$3
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r8 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r8
            java.lang.Object r9 = r1.L$2
            kotlin.jvm.functions.Function1 r9 = (kotlin.jvm.functions.Function1) r9
            java.lang.Object r10 = r1.L$1
            oOOO0O0O.OoooOo0.OooOO0O r10 = (oOOO0O0O.OoooOo0.C0781OooOO0O) r10
            java.lang.Object r11 = r1.L$0
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r11 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)     // Catch:{ all -> 0x002f }
            goto L_0x00e7
        L_0x0078:
            kotlin.Wja3o2vx62.Wja3o2vx62(r24)
            java.lang.Object r4 = r1.L$0
            r11 = r4
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r11 = (oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk) r11
            oOOO0O0O.OoooOo0.OooOO0O r10 = new oOOO0O0O.OoooOo0.OooOO0O
            r10.<init>()
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1 r9 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$readObserver$1
            r9.<init>(r10)
            r4 = 2147483647(0x7fffffff, float:NaN)
            r7 = 6
            r8 = 0
            kotlinx.coroutines.channels.HISPj7KHQ7 r8 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.HISPj7KHQ7(r4, r7, r8)
            androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1 r4 = new androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1$unregisterApplyObserver$1
            r4.<init>(r8)
            kotlin.jvm.functions.Function1 r7 = androidx.compose.runtime.snapshots.eyd3OXAZgV.emptyLambda
            androidx.compose.runtime.snapshots.eyd3OXAZgV.OooO0oo(r7)
            java.lang.Object r7 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO()
            monitor-enter(r7)
            java.util.List r12 = androidx.compose.runtime.snapshots.eyd3OXAZgV.applyObservers     // Catch:{ all -> 0x01fd }
            java.util.Collection r12 = (java.util.Collection) r12     // Catch:{ all -> 0x01fd }
            java.util.ArrayList r12 = oOOO0O0O.oO0oO0.OooOO0.o0000Oo0(r4, r12)     // Catch:{ all -> 0x01fd }
            androidx.compose.runtime.snapshots.eyd3OXAZgV.applyObservers = r12     // Catch:{ all -> 0x01fd }
            kotlin.Unit r12 = kotlin.Unit.INSTANCE     // Catch:{ all -> 0x01fd }
            monitor-exit(r7)
            oOOO0O0O.o000000.cWbN6pumKk r7 = new oOOO0O0O.o000000.cWbN6pumKk
            r7.<init>(r4)
            oOOO0O0O.o000000.SJowARcXwM r4 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0()     // Catch:{ all -> 0x002f }
            oOOO0O0O.o000000.SJowARcXwM r4 = r4.OooOOOO(r9)     // Catch:{ all -> 0x002f }
            kotlin.jvm.functions.Function0<java.lang.Object> r12 = r1.$block     // Catch:{ all -> 0x002f }
            oOOO0O0O.o000000.SJowARcXwM r13 = r4.OooO0OO()     // Catch:{ all -> 0x01f4 }
            java.lang.Object r12 = r12.invoke()     // Catch:{ all -> 0x01ee }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r13)     // Catch:{ all -> 0x01f4 }
            r4.DxDJysLV5r()     // Catch:{ all -> 0x002f }
            r1.L$0 = r11     // Catch:{ all -> 0x002f }
            r1.L$1 = r10     // Catch:{ all -> 0x002f }
            r1.L$2 = r9     // Catch:{ all -> 0x002f }
            r1.L$3 = r8     // Catch:{ all -> 0x002f }
            r1.L$4 = r7     // Catch:{ all -> 0x002f }
            r1.L$5 = r12     // Catch:{ all -> 0x002f }
            r1.label = r2     // Catch:{ all -> 0x002f }
            java.lang.Object r4 = r11.emit(r12, r1)     // Catch:{ all -> 0x002f }
            if (r4 != r3) goto L_0x00e6
            return r3
        L_0x00e6:
            r4 = r12
        L_0x00e7:
            r1.L$0 = r11     // Catch:{ all -> 0x002f }
            r1.L$1 = r10     // Catch:{ all -> 0x002f }
            r1.L$2 = r9     // Catch:{ all -> 0x002f }
            r1.L$3 = r8     // Catch:{ all -> 0x002f }
            r1.L$4 = r7     // Catch:{ all -> 0x002f }
            r1.L$5 = r4     // Catch:{ all -> 0x002f }
            r1.I$0 = r6     // Catch:{ all -> 0x002f }
            r1.label = r5     // Catch:{ all -> 0x002f }
            java.lang.Object r12 = r8.R7N8DF4OVS(r1)     // Catch:{ all -> 0x002f }
            if (r12 != r3) goto L_0x00fe
            return r3
        L_0x00fe:
            r13 = r11
            r11 = r10
            r10 = r9
            r9 = r8
            r8 = r7
            r7 = r4
            r4 = r6
        L_0x0105:
            java.util.Set r12 = (java.util.Set) r12     // Catch:{ all -> 0x005a }
        L_0x0107:
            if (r4 != 0) goto L_0x0172
            java.lang.Object[] r4 = r11.Wja3o2vx62     // Catch:{ all -> 0x005a }
            long[] r14 = r11.HISPj7KHQ7     // Catch:{ all -> 0x005a }
            int r15 = r14.length     // Catch:{ all -> 0x005a }
            int r15 = r15 - r5
            if (r15 < 0) goto L_0x016a
            r5 = r6
            r24 = r7
        L_0x0114:
            r6 = r14[r5]     // Catch:{ all -> 0x005a }
            r17 = r3
            long r2 = ~r6     // Catch:{ all -> 0x005a }
            r18 = 7
            long r2 = r2 << r18
            long r2 = r2 & r6
            r18 = -9187201950435737472(0x8080808080808080, double:-2.937446524422997E-306)
            long r2 = r2 & r18
            int r2 = (r2 > r18 ? 1 : (r2 == r18 ? 0 : -1))
            if (r2 == 0) goto L_0x015e
            int r2 = r5 - r15
            int r2 = ~r2     // Catch:{ all -> 0x005a }
            int r2 = r2 >>> 31
            r3 = 8
            int r2 = 8 - r2
            r3 = 0
        L_0x0133:
            if (r3 >= r2) goto L_0x0157
            r19 = 255(0xff, double:1.26E-321)
            long r19 = r6 & r19
            r21 = 128(0x80, double:6.32E-322)
            int r19 = (r19 > r21 ? 1 : (r19 == r21 ? 0 : -1))
            if (r19 >= 0) goto L_0x014e
            int r19 = r5 << 3
            int r19 = r19 + r3
            r0 = r4[r19]     // Catch:{ all -> 0x005a }
            boolean r0 = r12.contains(r0)     // Catch:{ all -> 0x005a }
            if (r0 == 0) goto L_0x014e
            r16 = 1
            goto L_0x0178
        L_0x014e:
            r0 = 8
            long r6 = r6 >> r0
            r16 = 1
            int r3 = r3 + 1
            r0 = 3
            goto L_0x0133
        L_0x0157:
            r0 = 8
            r16 = 1
            if (r2 != r0) goto L_0x0170
            goto L_0x0160
        L_0x015e:
            r16 = 1
        L_0x0160:
            if (r5 == r15) goto L_0x0170
            int r5 = r5 + 1
            r2 = r16
            r3 = r17
            r0 = 3
            goto L_0x0114
        L_0x016a:
            r16 = r2
            r17 = r3
            r24 = r7
        L_0x0170:
            r4 = 0
            goto L_0x017a
        L_0x0172:
            r16 = r2
            r17 = r3
            r24 = r7
        L_0x0178:
            r4 = r16
        L_0x017a:
            java.lang.Object r0 = r9.OooO()     // Catch:{ all -> 0x005a }
            java.lang.Object r0 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.eyd3OXAZgV(r0)     // Catch:{ all -> 0x005a }
            r12 = r0
            java.util.Set r12 = (java.util.Set) r12     // Catch:{ all -> 0x005a }
            if (r12 != 0) goto L_0x01e3
            if (r4 == 0) goto L_0x01d9
            r11.BsUTWEAMAI()     // Catch:{ all -> 0x005a }
            oOOO0O0O.o000000.SJowARcXwM r0 = androidx.compose.runtime.snapshots.eyd3OXAZgV.OooOOO0()     // Catch:{ all -> 0x005a }
            oOOO0O0O.o000000.SJowARcXwM r2 = r0.OooOOOO(r10)     // Catch:{ all -> 0x005a }
            kotlin.jvm.functions.Function0<java.lang.Object> r0 = r1.$block     // Catch:{ all -> 0x005a }
            oOOO0O0O.o000000.SJowARcXwM r3 = r2.OooO0OO()     // Catch:{ all -> 0x01d4 }
            java.lang.Object r4 = r0.invoke()     // Catch:{ all -> 0x01ce }
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r3)     // Catch:{ all -> 0x01d4 }
            r2.DxDJysLV5r()     // Catch:{ all -> 0x005a }
            r7 = r24
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r7)     // Catch:{ all -> 0x005a }
            if (r0 != 0) goto L_0x01ca
            r1.L$0 = r13     // Catch:{ all -> 0x005a }
            r1.L$1 = r11     // Catch:{ all -> 0x005a }
            r1.L$2 = r10     // Catch:{ all -> 0x005a }
            r1.L$3 = r9     // Catch:{ all -> 0x005a }
            r1.L$4 = r8     // Catch:{ all -> 0x005a }
            r1.L$5 = r4     // Catch:{ all -> 0x005a }
            r0 = 3
            r1.label = r0     // Catch:{ all -> 0x005a }
            java.lang.Object r2 = r13.emit(r4, r1)     // Catch:{ all -> 0x005a }
            r3 = r17
            if (r2 != r3) goto L_0x01dd
            return r3
        L_0x01c4:
            r2 = r16
            r5 = 2
            r6 = 0
            goto L_0x00e7
        L_0x01ca:
            r3 = r17
            r0 = 3
            goto L_0x01dc
        L_0x01ce:
            r0 = move-exception
            r4 = r0
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r3)     // Catch:{ all -> 0x01d4 }
            throw r4     // Catch:{ all -> 0x01d4 }
        L_0x01d4:
            r0 = move-exception
            r2.DxDJysLV5r()     // Catch:{ all -> 0x005a }
            throw r0     // Catch:{ all -> 0x005a }
        L_0x01d9:
            r7 = r24
            goto L_0x01ca
        L_0x01dc:
            r4 = r7
        L_0x01dd:
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r11
            r11 = r13
            goto L_0x01c4
        L_0x01e3:
            r7 = r24
            r2 = r16
            r3 = r17
            r0 = 3
            r5 = 2
            r6 = 0
            goto L_0x0107
        L_0x01ee:
            r0 = move-exception
            r2 = r0
            oOOO0O0O.o000000.SJowARcXwM.OooOO0(r13)     // Catch:{ all -> 0x01f4 }
            throw r2     // Catch:{ all -> 0x01f4 }
        L_0x01f4:
            r0 = move-exception
            r4.DxDJysLV5r()     // Catch:{ all -> 0x002f }
            throw r0     // Catch:{ all -> 0x002f }
        L_0x01f9:
            r7.dispose()
            throw r0
        L_0x01fd:
            r0 = move-exception
            monitor-exit(r7)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.compose.runtime.SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((SnapshotStateKt__SnapshotFlowKt$snapshotFlow$1) create(cwbn6pumkk, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
