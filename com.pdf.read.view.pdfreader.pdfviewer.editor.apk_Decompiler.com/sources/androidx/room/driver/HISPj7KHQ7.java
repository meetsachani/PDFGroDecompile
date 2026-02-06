package androidx.room.driver;

import androidx.room.Transactor$SQLiteTransactionType;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.o00OoOOO.C2500OooO0O0;
import oOOO0O0O.o00OoOOo.C2509HISPj7KHQ7;
import oOOO0O0O.o00Ooo0O.C2619HISPj7KHQ7;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class HISPj7KHQ7 implements C2489Oooo0OO, C2500OooO0O0 {
    private Transactor$SQLiteTransactionType currentTransactionType;
    private final C2509HISPj7KHQ7 delegate;

    public HISPj7KHQ7(C2509HISPj7KHQ7 hISPj7KHQ7) {
        this.delegate = hISPj7KHQ7;
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x003e  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0092  */
    /* JADX WARNING: Removed duplicated region for block: B:53:0x00b9  */
    /* JADX WARNING: Removed duplicated region for block: B:8:0x0022  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object BsUTWEAMAI(androidx.room.Transactor$SQLiteTransactionType r7, kotlin.jvm.functions.Function2 r8, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r9) {
        /*
            r6 = this;
            boolean r0 = r9 instanceof androidx.room.driver.SupportSQLitePooledConnection$transaction$1
            if (r0 == 0) goto L_0x0013
            r0 = r9
            androidx.room.driver.SupportSQLitePooledConnection$transaction$1 r0 = (androidx.room.driver.SupportSQLitePooledConnection$transaction$1) r0
            int r1 = r0.label
            r2 = -2147483648(0xffffffff80000000, float:-0.0)
            r3 = r1 & r2
            if (r3 == 0) goto L_0x0013
            int r1 = r1 - r2
            r0.label = r1
            goto L_0x0018
        L_0x0013:
            androidx.room.driver.SupportSQLitePooledConnection$transaction$1 r0 = new androidx.room.driver.SupportSQLitePooledConnection$transaction$1
            r0.<init>(r6, r9)
        L_0x0018:
            java.lang.Object r9 = r0.result
            kotlin.coroutines.intrinsics.CoroutineSingletons r1 = kotlin.coroutines.intrinsics.CoroutineSingletons.COROUTINE_SUSPENDED
            int r2 = r0.label
            r3 = 0
            r4 = 1
            if (r2 == 0) goto L_0x003e
            if (r2 != r4) goto L_0x0036
            java.lang.Object r7 = r0.L$1
            oOOO0O0O.o00Ooo0o.Wja3o2vx62 r7 = (oOOO0O0O.o00Ooo0o.C2628Wja3o2vx62) r7
            java.lang.Object r8 = r0.L$0
            androidx.room.driver.HISPj7KHQ7 r8 = (androidx.room.driver.HISPj7KHQ7) r8
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)     // Catch:{ ConnectionPool$RollbackException -> 0x0033 }
            goto L_0x0086
        L_0x0030:
            r9 = move-exception
            goto L_0x00b0
        L_0x0033:
            r9 = move-exception
            goto L_0x00a0
        L_0x0036:
            java.lang.IllegalStateException r7 = new java.lang.IllegalStateException
            java.lang.String r8 = "call to 'resume' before 'invoke' with coroutine"
            r7.<init>(r8)
            throw r7
        L_0x003e:
            kotlin.Wja3o2vx62.Wja3o2vx62(r9)
            oOOO0O0O.o00OoOOo.HISPj7KHQ7 r9 = r6.delegate
            oOOO0O0O.o00Ooo0o.Wja3o2vx62 r9 = r9.Wja3o2vx62()
            boolean r2 = r9.o000OOo()
            if (r2 != 0) goto L_0x004f
            r6.currentTransactionType = r7
        L_0x004f:
            int[] r2 = oOOO0O0O.o00OoOOo.C2507BsUTWEAMAI.HISPj7KHQ7
            int r7 = r7.ordinal()
            r7 = r2[r7]
            if (r7 == r4) goto L_0x006d
            r2 = 2
            if (r7 == r2) goto L_0x0069
            r2 = 3
            if (r7 != r2) goto L_0x0063
            r9.cWbN6pumKk()
            goto L_0x0070
        L_0x0063:
            kotlin.NoWhenBranchMatchedException r7 = new kotlin.NoWhenBranchMatchedException
            r7.<init>()
            throw r7
        L_0x0069:
            r9.OooOo()
            goto L_0x0070
        L_0x006d:
            r9.OooooOo()
        L_0x0070:
            oOOO0O0O.o00OoOOo.DxDJysLV5r r7 = new oOOO0O0O.o00OoOOo.DxDJysLV5r     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            r7.<init>(r6)     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            r0.L$0 = r6     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            r0.L$1 = r9     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            r0.label = r4     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            java.lang.Object r7 = r8.invoke(r7, r0)     // Catch:{ ConnectionPool$RollbackException -> 0x009b, all -> 0x0095 }
            if (r7 != r1) goto L_0x0082
            return r1
        L_0x0082:
            r8 = r6
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x0086:
            r7.OooOo0O()     // Catch:{ ConnectionPool$RollbackException -> 0x0033 }
            r7.OooOooo()
            boolean r7 = r7.o000OOo()
            if (r7 != 0) goto L_0x0094
            r8.currentTransactionType = r3
        L_0x0094:
            return r9
        L_0x0095:
            r7 = move-exception
            r8 = r6
            r5 = r9
            r9 = r7
            r7 = r5
            goto L_0x00b0
        L_0x009b:
            r7 = move-exception
            r8 = r6
            r5 = r9
            r9 = r7
            r7 = r5
        L_0x00a0:
            java.lang.Object r9 = r9.getResult()     // Catch:{ all -> 0x0030 }
            r7.OooOooo()
            boolean r7 = r7.o000OOo()
            if (r7 != 0) goto L_0x00af
            r8.currentTransactionType = r3
        L_0x00af:
            return r9
        L_0x00b0:
            r7.OooOooo()
            boolean r7 = r7.o000OOo()
            if (r7 != 0) goto L_0x00bb
            r8.currentTransactionType = r3
        L_0x00bb:
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.driver.HISPj7KHQ7.BsUTWEAMAI(androidx.room.Transactor$SQLiteTransactionType, kotlin.jvm.functions.Function2, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final Object DxDJysLV5r(C9872eyd3OXAZgV eyd3oxazgv) {
        return Boolean.valueOf(this.delegate.Wja3o2vx62().o000OOo());
    }

    public final Object HISPj7KHQ7(Transactor$SQLiteTransactionType transactor$SQLiteTransactionType, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        return BsUTWEAMAI(transactor$SQLiteTransactionType, function2, eyd3oxazgv);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x0015, code lost:
        throw r3;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0011, code lost:
        r3 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0012, code lost:
        oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r1, r2);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.Object Wja3o2vx62(java.lang.String r1, kotlin.jvm.functions.Function1 r2, oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV r3) {
        /*
            r0 = this;
            oOOO0O0O.o00OoOOo.HISPj7KHQ7 r3 = r0.delegate
            oOOO0O0O.o00OoOOo.SJowARcXwM r1 = r3.o0000(r1)
            java.lang.Object r2 = r2.invoke(r1)     // Catch:{ all -> 0x000f }
            r3 = 0
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r1, r3)
            return r2
        L_0x000f:
            r2 = move-exception
            throw r2     // Catch:{ all -> 0x0011 }
        L_0x0011:
            r3 = move-exception
            oOOO0O0O.o0O000oo.C3607eyd3OXAZgV.OooO0oo(r1, r2)
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: androidx.room.driver.HISPj7KHQ7.Wja3o2vx62(java.lang.String, kotlin.jvm.functions.Function1, oOOO0O0O.oOo00OoO.eyd3OXAZgV):java.lang.Object");
    }

    public final C2619HISPj7KHQ7 eyd3OXAZgV() {
        return this.delegate;
    }
}
