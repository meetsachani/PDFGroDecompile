package androidx.room.util;

import androidx.room.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1", f = "DBUtil.android.kt", l = {56, 57, 59, 60}, m = "invokeSuspend")
public final class DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 extends SuspendLambda implements Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function1 $block$inlined;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    final /* synthetic */ BsUTWEAMAI $this_internalPerform;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(boolean z, boolean z2, BsUTWEAMAI bsUTWEAMAI, C9872eyd3OXAZgV eyd3oxazgv, Function1 function1) {
        super(2, eyd3oxazgv);
        this.$inTransaction = z;
        this.$isReadOnly = z2;
        this.$this_internalPerform = bsUTWEAMAI;
        this.$block$inlined = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, eyd3oxazgv, this.$block$inlined);
        dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1.L$0 = obj;
        return dBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x009f A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00a4  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:47:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r8) {
        /*
            r7 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r7.label
            r2 = 4
            r3 = 3
            r4 = 2
            r5 = 1
            if (r1 == 0) goto L_0x0042
            if (r1 == r5) goto L_0x0036
            if (r1 == r4) goto L_0x002a
            if (r1 == r3) goto L_0x0021
            if (r1 != r2) goto L_0x0019
            java.lang.Object r0 = r7.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x00b1
        L_0x0019:
            java.lang.IllegalStateException r8 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r8.<init>(r0)
            throw r8
        L_0x0021:
            java.lang.Object r1 = r7.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x00a0
        L_0x002a:
            java.lang.Object r1 = r7.L$1
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor$SQLiteTransactionType) r1
            java.lang.Object r4 = r7.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r4 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r4
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0084
        L_0x0036:
            java.lang.Object r1 = r7.L$1
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor$SQLiteTransactionType) r1
            java.lang.Object r5 = r7.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r5 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r5
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            goto L_0x0068
        L_0x0042:
            kotlin.Wja3o2vx62.Wja3o2vx62(r8)
            java.lang.Object r8 = r7.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r8 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r8
            boolean r1 = r7.$inTransaction
            if (r1 == 0) goto L_0x00c4
            boolean r1 = r7.$isReadOnly
            if (r1 == 0) goto L_0x0054
            androidx.room.Transactor$SQLiteTransactionType r6 = androidx.room.Transactor$SQLiteTransactionType.DEFERRED
            goto L_0x0056
        L_0x0054:
            androidx.room.Transactor$SQLiteTransactionType r6 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE
        L_0x0056:
            if (r1 != 0) goto L_0x008a
            r7.L$0 = r8
            r7.L$1 = r6
            r7.label = r5
            java.lang.Object r1 = r8.DxDJysLV5r(r7)
            if (r1 != r0) goto L_0x0065
            return r0
        L_0x0065:
            r5 = r8
            r8 = r1
            r1 = r6
        L_0x0068:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x0087
            androidx.room.BsUTWEAMAI r8 = r7.$this_internalPerform
            androidx.room.Wja3o2vx62 r8 = r8.OooO0o0()
            r7.L$0 = r5
            r7.L$1 = r1
            r7.label = r4
            java.lang.Object r8 = r8.OooOO0O(r7)
            if (r8 != r0) goto L_0x0083
            return r0
        L_0x0083:
            r4 = r5
        L_0x0084:
            r6 = r1
            r1 = r4
            goto L_0x008b
        L_0x0087:
            r6 = r1
            r1 = r5
            goto L_0x008b
        L_0x008a:
            r1 = r8
        L_0x008b:
            androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1 r8 = new androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1$1
            kotlin.jvm.functions.Function1 r4 = r7.$block$inlined
            r5 = 0
            r8.<init>(r5, r4)
            r7.L$0 = r1
            r7.L$1 = r5
            r7.label = r3
            java.lang.Object r8 = r1.HISPj7KHQ7(r6, r8, r7)
            if (r8 != r0) goto L_0x00a0
            return r0
        L_0x00a0:
            boolean r3 = r7.$isReadOnly
            if (r3 != 0) goto L_0x00d5
            r7.L$0 = r8
            r7.label = r2
            java.lang.Object r1 = r1.DxDJysLV5r(r7)
            if (r1 != r0) goto L_0x00af
            return r0
        L_0x00af:
            r0 = r8
            r8 = r1
        L_0x00b1:
            java.lang.Boolean r8 = (java.lang.Boolean) r8
            boolean r8 = r8.booleanValue()
            if (r8 != 0) goto L_0x00c2
            androidx.room.BsUTWEAMAI r8 = r7.$this_internalPerform
            androidx.room.Wja3o2vx62 r8 = r8.OooO0o0()
            r8.OooO0o()
        L_0x00c2:
            r8 = r0
            goto L_0x00d5
        L_0x00c4:
            java.lang.String r0 = "null cannot be cast to non-null type androidx.room.coroutines.RawConnectionAccessor"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r8, r0)
            oOOO0O0O.o00OoOOO.OooO0O0 r8 = (oOOO0O0O.o00OoOOO.C2500OooO0O0) r8
            oOOO0O0O.o00Ooo0O.HISPj7KHQ7 r8 = r8.eyd3OXAZgV()
            kotlin.jvm.functions.Function1 r0 = r7.$block$inlined
            java.lang.Object r8 = r0.invoke(r8)
        L_0x00d5:
            return r8
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invoke(C2489Oooo0OO oooo0OO, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DBUtil__DBUtil_androidKt$performSuspending$lambda$1$$inlined$internalPerform$1) create(oooo0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
