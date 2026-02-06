package androidx.room;

import kotlin.jvm.internal.Ref$ObjectRef;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;

public final class SJowARcXwM implements C8510cWbN6pumKk {
    public final /* synthetic */ boolean o0000OO;
    public final /* synthetic */ Ref$ObjectRef o0000OO0;
    public final /* synthetic */ C8510cWbN6pumKk o0000OOO;
    public final /* synthetic */ String[] o0000OOo;
    public final /* synthetic */ int[] o0000Oo0;

    public SJowARcXwM(Ref$ObjectRef ref$ObjectRef, boolean z, C8510cWbN6pumKk cwbn6pumkk, String[] strArr, int[] iArr) {
        this.o0000OO0 = ref$ObjectRef;
        this.o0000OO = z;
        this.o0000OOO = cwbn6pumkk;
        this.o0000OOo = strArr;
        this.o0000Oo0 = iArr;
    }

    /* JADX WARNING: Removed duplicated region for block: B:13:0x0042  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0028  */
    /* renamed from: Wja3o2vx62 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object emit(int[] r17, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r18) {
        /*
            r16 = this;
            r0 = r16
            r1 = r17
            r2 = r18
            boolean r3 = r2 instanceof androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
            if (r3 == 0) goto L_0x0019
            r3 = r2
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = (androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1) r3
            int r4 = r3.label
            r5 = -2147483648(0xffffffff80000000, float:-0.0)
            r6 = r4 & r5
            if (r6 == 0) goto L_0x0019
            int r4 = r4 - r5
            r3.label = r4
            goto L_0x001e
        L_0x0019:
            androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1 r3 = new androidx.room.TriggerBasedInvalidationTracker$createFlow$1$2$emit$1
            r3.<init>(r0, r2)
        L_0x001e:
            java.lang.Object r2 = r3.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r4 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r5 = r3.label
            r6 = 2
            r7 = 1
            if (r5 == 0) goto L_0x0042
            if (r5 == r7) goto L_0x0035
            if (r5 != r6) goto L_0x002d
            goto L_0x0035
        L_0x002d:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "call to 'resume' before 'invoke' with coroutine"
            r1.<init>(r2)
            throw r1
        L_0x0035:
            java.lang.Object r1 = r3.L$1
            int[] r1 = (int[]) r1
            java.lang.Object r3 = r3.L$0
            androidx.room.SJowARcXwM r3 = (androidx.room.SJowARcXwM) r3
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            goto L_0x00b0
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r2)
            kotlin.jvm.internal.Ref$ObjectRef r2 = r0.o0000OO0
            T r5 = r2.element
            java.lang.String[] r8 = r0.o0000OOo
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r9 = r0.o0000OOO
            if (r5 != 0) goto L_0x0064
            boolean r2 = r0.o0000OO
            if (r2 == 0) goto L_0x00af
            java.util.Set r2 = oOOO0O0O.oO0oO0.C8179OooO0oO.o00000O0(r8)
            r3.L$0 = r0
            r3.L$1 = r1
            r3.label = r7
            java.lang.Object r2 = r9.emit(r2, r3)
            if (r2 != r4) goto L_0x00af
            return r4
        L_0x0064:
            java.util.ArrayList r5 = new java.util.ArrayList
            r5.<init>()
            int r10 = r8.length
            r11 = 0
            r12 = r11
        L_0x006c:
            if (r11 >= r10) goto L_0x0096
            r13 = r8[r11]
            int r14 = r12 + 1
            T r15 = r2.element
            if (r15 == 0) goto L_0x008a
            int[] r15 = (int[]) r15
            int[] r6 = r0.o0000Oo0
            r6 = r6[r12]
            r12 = r15[r6]
            r6 = r1[r6]
            if (r12 == r6) goto L_0x0085
            r5.add(r13)
        L_0x0085:
            int r11 = r11 + 1
            r12 = r14
            r6 = 2
            goto L_0x006c
        L_0x008a:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.String r2 = "Required value was null."
            java.lang.String r2 = r2.toString()
            r1.<init>(r2)
            throw r1
        L_0x0096:
            boolean r2 = r5.isEmpty()
            r2 = r2 ^ r7
            if (r2 == 0) goto L_0x00af
            java.util.Set r2 = oOOO0O0O.oO0oO0.OooOO0.o000OoO(r5)
            r3.L$0 = r0
            r3.L$1 = r1
            r5 = 2
            r3.label = r5
            java.lang.Object r2 = r9.emit(r2, r3)
            if (r2 != r4) goto L_0x00af
            return r4
        L_0x00af:
            r3 = r0
        L_0x00b0:
            kotlin.jvm.internal.Ref$ObjectRef r2 = r3.o0000OO0
            r2.element = r1
            kotlin.Unit r1 = kotlin.Unit.INSTANCE
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.SJowARcXwM.emit(int[], oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }
}
