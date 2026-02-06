package kotlinx.coroutines.flow.internal;

import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.functions.Function3;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoo0.C8507R7N8DF4OVS;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@C8241eyd3OXAZgV(c = "kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2", f = "Combine.kt", l = {51, 73, 76}, m = "invokeSuspend")
final class CombineKt$combineInternal$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ Function0<Object[]> $arrayFactory;
    final /* synthetic */ C8507R7N8DF4OVS[] $flows;
    final /* synthetic */ C8510cWbN6pumKk $this_combineInternal;
    final /* synthetic */ Function3<C8510cWbN6pumKk, Object[], C9872eyd3OXAZgV<? super Unit>, Object> $transform;
    int I$0;
    int I$1;
    private /* synthetic */ Object L$0;
    Object L$1;
    Object L$2;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public CombineKt$combineInternal$2(C8507R7N8DF4OVS[] r7n8df4ovsArr, Function0<Object[]> function0, Function3<? super C8510cWbN6pumKk, ? super Object[], ? super C9872eyd3OXAZgV<? super Unit>, ? extends Object> function3, C8510cWbN6pumKk cwbn6pumkk, C9872eyd3OXAZgV<? super CombineKt$combineInternal$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$flows = r7n8df4ovsArr;
        this.$arrayFactory = function0;
        this.$transform = function3;
        this.$this_combineInternal = cwbn6pumkk;
    }

    @NotNull
    public final C9872eyd3OXAZgV<Unit> create(@Nullable Object obj, @NotNull C9872eyd3OXAZgV<?> eyd3oxazgv) {
        CombineKt$combineInternal$2 combineKt$combineInternal$2 = new CombineKt$combineInternal$2(this.$flows, this.$arrayFactory, this.$transform, this.$this_combineInternal, eyd3oxazgv);
        combineKt$combineInternal$2.L$0 = obj;
        return combineKt$combineInternal$2;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v4, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v5, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v8, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r6v9, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v13, resolved type: byte} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r2v14, resolved type: byte} */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x00c8 A[LOOP:1: B:26:0x00c8->B:32:0x00e9, LOOP_START, PHI: r8 r11 
      PHI: (r8v1 int) = (r8v0 int), (r8v2 int) binds: [B:23:0x00c3, B:32:0x00e9] A[DONT_GENERATE, DONT_INLINE]
      PHI: (r11v2 oOOO0O0O.oO0oO0.OooOOo) = (r11v1 oOOO0O0O.oO0oO0.OooOOo), (r11v14 oOOO0O0O.oO0oO0.OooOOo) binds: [B:23:0x00c3, B:32:0x00e9] A[DONT_GENERATE, DONT_INLINE]] */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(@org.jetbrains.annotations.NotNull java.lang.Object r21) {
        /*
            r20 = this;
            r0 = r20
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            oOOO0O0O.oO0oo00O.OooOOOo r3 = oOOO0O0O.oO0oOoo.C8440Wja3o2vx62.eyd3OXAZgV
            r4 = 1
            r5 = 3
            r6 = 0
            r7 = 2
            if (r2 == 0) goto L_0x0067
            if (r2 == r4) goto L_0x0048
            if (r2 == r7) goto L_0x0031
            if (r2 != r5) goto L_0x0029
            int r2 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$2
            byte[] r9 = (byte[]) r9
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r10 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r10
            java.lang.Object r11 = r0.L$0
            java.lang.Object[] r11 = (java.lang.Object[]) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            r13 = r6
            goto L_0x0044
        L_0x0029:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0031:
            int r2 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$2
            byte[] r9 = (byte[]) r9
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r10 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r10
            java.lang.Object r11 = r0.L$0
            java.lang.Object[] r11 = (java.lang.Object[]) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
        L_0x0044:
            r6 = r2
            r2 = r9
            r9 = r11
            goto L_0x00a8
        L_0x0048:
            int r2 = r0.I$1
            int r8 = r0.I$0
            java.lang.Object r9 = r0.L$2
            byte[] r9 = (byte[]) r9
            java.lang.Object r10 = r0.L$1
            oOOO0O0O.oO0oOooo.BsUTWEAMAI r10 = (oOOO0O0O.oO0oOooo.C8515BsUTWEAMAI) r10
            java.lang.Object r11 = r0.L$0
            java.lang.Object[] r11 = (java.lang.Object[]) r11
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            r12 = r21
            oOOO0O0O.oO0oOooo.OyIbF7L6XB r12 = (oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB) r12
            java.lang.Object r12 = r12.DxDJysLV5r()
            r6 = r2
            r2 = r9
            r9 = r11
            goto L_0x00bd
        L_0x0067:
            kotlin.Wja3o2vx62.Wja3o2vx62(r21)
            java.lang.Object r2 = r0.L$0
            oOOO0O0O.oO0oOoO0.OooOo0 r2 = (oOOO0O0O.oO0oOoO0.C8365OooOo0) r2
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS[] r8 = r0.$flows
            int r8 = r8.length
            if (r8 != 0) goto L_0x0076
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x0076:
            java.lang.Object[] r9 = new java.lang.Object[r8]
            oOOO0O0O.oO0oO0.C8179OooO0oO.o00O0O(r6, r8, r3, r9)
            r10 = 6
            r11 = 0
            kotlinx.coroutines.channels.HISPj7KHQ7 r10 = oOOO0O0O.o0Oo0Oo.C4651Wja3o2vx62.HISPj7KHQ7(r8, r10, r11)
            java.util.concurrent.atomic.AtomicInteger r15 = new java.util.concurrent.atomic.AtomicInteger
            r15.<init>(r8)
            r14 = r6
        L_0x0087:
            if (r14 >= r8) goto L_0x00a5
            kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1 r13 = new kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2$1
            oOOO0O0O.oO0oOoo0.R7N8DF4OVS[] r12 = r0.$flows
            r17 = 0
            r16 = r12
            r12 = r13
            r6 = r13
            r13 = r16
            r18 = r14
            r19 = r15
            r16 = r10
            r12.<init>(r13, r14, r15, r16, r17)
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(r2, r11, r11, r6, r5)
            int r14 = r18 + 1
            r6 = 0
            goto L_0x0087
        L_0x00a5:
            byte[] r2 = new byte[r8]
            r6 = 0
        L_0x00a8:
            int r6 = r6 + r4
            byte r6 = (byte) r6
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r2
            r0.I$0 = r8
            r0.I$1 = r6
            r0.label = r4
            java.lang.Object r12 = r10.OooO0oO(r0)
            if (r12 != r1) goto L_0x00bd
            return r1
        L_0x00bd:
            java.lang.Object r11 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.eyd3OXAZgV(r12)
            oOOO0O0O.oO0oO0.OooOOo r11 = (oOOO0O0O.oO0oO0.C8183OooOOo) r11
            if (r11 != 0) goto L_0x00c8
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        L_0x00c8:
            int r12 = r11.HISPj7KHQ7()
            r13 = r9[r12]
            java.lang.Object r11 = r11.Wja3o2vx62()
            r9[r12] = r11
            if (r13 != r3) goto L_0x00d8
            int r8 = r8 + -1
        L_0x00d8:
            byte r11 = r2[r12]
            if (r11 == r6) goto L_0x00eb
            byte r11 = (byte) r6
            r2[r12] = r11
            java.lang.Object r11 = r10.OooO()
            java.lang.Object r11 = oOOO0O0O.oO0oOooo.C8528OyIbF7L6XB.eyd3OXAZgV(r11)
            oOOO0O0O.oO0oO0.OooOOo r11 = (oOOO0O0O.oO0oO0.C8183OooOOo) r11
            if (r11 != 0) goto L_0x00c8
        L_0x00eb:
            if (r8 != 0) goto L_0x00a8
            kotlin.jvm.functions.Function0<java.lang.Object[]> r11 = r0.$arrayFactory
            java.lang.Object r11 = r11.invoke()
            java.lang.Object[] r11 = (java.lang.Object[]) r11
            if (r11 != 0) goto L_0x010e
            kotlin.jvm.functions.Function3<oOOO0O0O.oO0oOoo0.cWbN6pumKk, java.lang.Object[], oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r11 = r0.$transform
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r12 = r0.$this_combineInternal
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r2
            r0.I$0 = r8
            r0.I$1 = r6
            r0.label = r7
            java.lang.Object r11 = r11.invoke(r12, r9, r0)
            if (r11 != r1) goto L_0x00a8
            return r1
        L_0x010e:
            r12 = 14
            r13 = 0
            oOOO0O0O.oO0oO0.C8179OooO0oO.OoooooO(r9, r13, r11, r13, r12)
            kotlin.jvm.functions.Function3<oOOO0O0O.oO0oOoo0.cWbN6pumKk, java.lang.Object[], oOOO0O0O.oOo00OoO.eyd3OXAZgV<? super kotlin.Unit>, java.lang.Object> r12 = r0.$transform
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r14 = r0.$this_combineInternal
            r0.L$0 = r9
            r0.L$1 = r10
            r0.L$2 = r2
            r0.I$0 = r8
            r0.I$1 = r6
            r0.label = r5
            java.lang.Object r11 = r12.invoke(r14, r11, r0)
            if (r11 != r1) goto L_0x00a8
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.internal.CombineKt$combineInternal$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    @Nullable
    public final Object invoke(@NotNull C8365OooOo0 oooOo0, @Nullable C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((CombineKt$combineInternal$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
