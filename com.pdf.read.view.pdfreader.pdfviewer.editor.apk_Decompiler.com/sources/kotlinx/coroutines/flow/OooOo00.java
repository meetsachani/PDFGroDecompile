package kotlinx.coroutines.flow;

import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.oO0oOoo0.C8510cWbN6pumKk;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class OooOo00 implements C8510cWbN6pumKk {
    public final /* synthetic */ C8510cWbN6pumKk o0000OO;
    public final /* synthetic */ Ref$BooleanRef o0000OO0;

    public OooOo00(Ref$BooleanRef ref$BooleanRef, C8510cWbN6pumKk cwbn6pumkk) {
        this.o0000OO0 = ref$BooleanRef;
        this.o0000OO = cwbn6pumkk;
    }

    /* JADX WARNING: Removed duplicated region for block: B:12:0x002f  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0021  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(int r5, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r6) {
        /*
            r4 = this;
            boolean r0 = r6 instanceof kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1
            if (r0 == 0) goto L_0x0013
            r0 = r6
            kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1 r0 = (kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1 r0 = new kotlinx.coroutines.flow.StartedLazily$command$1$1$emit$1
            r0.<init>(r4, r6)
        L_0x0018:
            java.lang.Object r6 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 1
            if (r2 == 0) goto L_0x002f
            if (r2 != r3) goto L_0x0027
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            goto L_0x0049
        L_0x0027:
            java.lang.IllegalStateException r5 = new java.lang.IllegalStateException
            java.lang.String r6 = "call to 'resume' before 'invoke' with coroutine"
            r5.<init>(r6)
            throw r5
        L_0x002f:
            kotlin.Wja3o2vx62.Wja3o2vx62(r6)
            if (r5 <= 0) goto L_0x004c
            kotlin.jvm.internal.Ref$BooleanRef r5 = r4.o0000OO0
            boolean r6 = r5.element
            if (r6 != 0) goto L_0x004c
            r5.element = r3
            kotlinx.coroutines.flow.SharingCommand r5 = kotlinx.coroutines.flow.SharingCommand.START
            r0.label = r3
            oOOO0O0O.oO0oOoo0.cWbN6pumKk r6 = r4.o0000OO
            java.lang.Object r5 = r6.emit(r5, r0)
            if (r5 != r1) goto L_0x0049
            return r1
        L_0x0049:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        L_0x004c:
            kotlin.Unit r5 = kotlin.Unit.INSTANCE
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: kotlinx.coroutines.flow.OooOo00.Wja3o2vx62(int, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final /* bridge */ /* synthetic */ Object emit(Object obj, C9872eyd3OXAZgV eyd3oxazgv) {
        return Wja3o2vx62(((Number) obj).intValue(), eyd3oxazgv);
    }
}
