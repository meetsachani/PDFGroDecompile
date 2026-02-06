package androidx.room.util;

import androidx.room.BsUTWEAMAI;
import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.Unit;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.o00OoOO0.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2", f = "DBUtil.kt", l = {56, 57, 59, 60, 65}, m = "invokeSuspend")
public final class DBUtil__DBUtilKt$internalPerform$2 extends SuspendLambda implements Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function2<OooOOOO, C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    final /* synthetic */ BsUTWEAMAI $this_internalPerform;
    /* synthetic */ Object L$0;
    Object L$1;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtilKt$internalPerform$2(boolean z, boolean z2, BsUTWEAMAI bsUTWEAMAI, Function2<? super OooOOOO, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super DBUtil__DBUtilKt$internalPerform$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$inTransaction = z;
        this.$isReadOnly = z2;
        this.$this_internalPerform = bsUTWEAMAI;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DBUtil__DBUtilKt$internalPerform$2 dBUtil__DBUtilKt$internalPerform$2 = new DBUtil__DBUtilKt$internalPerform$2(this.$inTransaction, this.$isReadOnly, this.$this_internalPerform, this.$block, eyd3oxazgv);
        dBUtil__DBUtilKt$internalPerform$2.L$0 = obj;
        return dBUtil__DBUtilKt$internalPerform$2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:34:0x00a5 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:37:0x00aa  */
    /* JADX WARNING: Removed duplicated region for block: B:43:0x00bf  */
    /* JADX WARNING: Removed duplicated region for block: B:49:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object invokeSuspend(java.lang.Object r9) {
        /*
            r8 = this;
            kotlin.coroutines.intrinsics.CoroutineSingletons r0 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r1 = r8.label
            r2 = 5
            r3 = 4
            r4 = 3
            r5 = 2
            r6 = 1
            if (r1 == 0) goto L_0x004a
            if (r1 == r6) goto L_0x003e
            if (r1 == r5) goto L_0x0032
            if (r1 == r4) goto L_0x0029
            if (r1 == r3) goto L_0x0022
            if (r1 != r2) goto L_0x001a
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00d5
        L_0x001a:
            java.lang.IllegalStateException r9 = new java.lang.IllegalStateException
            java.lang.String r0 = "call to 'resume' before 'invoke' with coroutine"
            r9.<init>(r0)
            throw r9
        L_0x0022:
            java.lang.Object r0 = r8.L$0
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00b7
        L_0x0029:
            java.lang.Object r1 = r8.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r1 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r1
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x00a6
        L_0x0032:
            java.lang.Object r1 = r8.L$1
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor$SQLiteTransactionType) r1
            java.lang.Object r2 = r8.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r2 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x008c
        L_0x003e:
            java.lang.Object r1 = r8.L$1
            androidx.room.Transactor$SQLiteTransactionType r1 = (androidx.room.Transactor$SQLiteTransactionType) r1
            java.lang.Object r2 = r8.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r2 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r2
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            goto L_0x0071
        L_0x004a:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            java.lang.Object r9 = r8.L$0
            oOOO0O0O.o00OoOO0.Oooo0OO r9 = (oOOO0O0O.o00OoOO0.C2489Oooo0OO) r9
            boolean r1 = r8.$inTransaction
            if (r1 == 0) goto L_0x00ca
            boolean r1 = r8.$isReadOnly
            if (r1 == 0) goto L_0x005c
            androidx.room.Transactor$SQLiteTransactionType r2 = androidx.room.Transactor$SQLiteTransactionType.DEFERRED
            goto L_0x005e
        L_0x005c:
            androidx.room.Transactor$SQLiteTransactionType r2 = androidx.room.Transactor$SQLiteTransactionType.IMMEDIATE
        L_0x005e:
            if (r1 != 0) goto L_0x0090
            r8.L$0 = r9
            r8.L$1 = r2
            r8.label = r6
            java.lang.Object r1 = r9.DxDJysLV5r(r8)
            if (r1 != r0) goto L_0x006d
            return r0
        L_0x006d:
            r7 = r2
            r2 = r9
            r9 = r1
            r1 = r7
        L_0x0071:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x008c
            androidx.room.BsUTWEAMAI r9 = r8.$this_internalPerform
            androidx.room.Wja3o2vx62 r9 = r9.OooO0o0()
            r8.L$0 = r2
            r8.L$1 = r1
            r8.label = r5
            java.lang.Object r9 = r9.OooOO0O(r8)
            if (r9 != r0) goto L_0x008c
            return r0
        L_0x008c:
            r7 = r2
            r2 = r1
            r1 = r7
            goto L_0x0091
        L_0x0090:
            r1 = r9
        L_0x0091:
            androidx.room.util.DBUtil__DBUtilKt$internalPerform$2$result$1 r9 = new androidx.room.util.DBUtil__DBUtilKt$internalPerform$2$result$1
            kotlin.jvm.functions.Function2<oOOO0O0O.o00OoOO0.OooOOOO, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r5 = r8.$block
            r6 = 0
            r9.<init>(r5, r6)
            r8.L$0 = r1
            r8.L$1 = r6
            r8.label = r4
            java.lang.Object r9 = r1.HISPj7KHQ7(r2, r9, r8)
            if (r9 != r0) goto L_0x00a6
            return r0
        L_0x00a6:
            boolean r2 = r8.$isReadOnly
            if (r2 != 0) goto L_0x00d5
            r8.L$0 = r9
            r8.label = r3
            java.lang.Object r1 = r1.DxDJysLV5r(r8)
            if (r1 != r0) goto L_0x00b5
            return r0
        L_0x00b5:
            r0 = r9
            r9 = r1
        L_0x00b7:
            java.lang.Boolean r9 = (java.lang.Boolean) r9
            boolean r9 = r9.booleanValue()
            if (r9 != 0) goto L_0x00c8
            androidx.room.BsUTWEAMAI r9 = r8.$this_internalPerform
            androidx.room.Wja3o2vx62 r9 = r9.OooO0o0()
            r9.OooO0o()
        L_0x00c8:
            r9 = r0
            goto L_0x00d5
        L_0x00ca:
            kotlin.jvm.functions.Function2<oOOO0O0O.o00OoOO0.OooOOOO, oOOO0O0O.oOo00OoO.eyd3OXAZgV<java.lang.Object>, java.lang.Object> r1 = r8.$block
            r8.label = r2
            java.lang.Object r9 = r1.invoke(r9, r8)
            if (r9 != r0) goto L_0x00d5
            return r0
        L_0x00d5:
            return r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.util.DBUtil__DBUtilKt$internalPerform$2.invokeSuspend(java.lang.Object):java.lang.Object");
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        C2489Oooo0OO oooo0OO = (C2489Oooo0OO) this.L$0;
        if (!this.$inTransaction) {
            return this.$block.invoke(oooo0OO, this);
        }
        boolean z = this.$isReadOnly;
        Transactor$SQLiteTransactionType transactor$SQLiteTransactionType = z ? Transactor$SQLiteTransactionType.DEFERRED : Transactor$SQLiteTransactionType.IMMEDIATE;
        if (!z && !((Boolean) oooo0OO.DxDJysLV5r(this)).booleanValue()) {
            this.$this_internalPerform.OooO0o0().OooOO0O(this);
        }
        Object HISPj7KHQ7 = oooo0OO.HISPj7KHQ7(transactor$SQLiteTransactionType, new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, (C9872eyd3OXAZgV<? super DBUtil__DBUtilKt$internalPerform$2$result$1>) null), this);
        if (this.$isReadOnly || ((Boolean) oooo0OO.DxDJysLV5r(this)).booleanValue()) {
            return HISPj7KHQ7;
        }
        this.$this_internalPerform.OooO0o0().OooO0o();
        return HISPj7KHQ7;
    }

    public final Object invoke(C2489Oooo0OO oooo0OO, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DBUtil__DBUtilKt$internalPerform$2) create(oooo0OO, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
