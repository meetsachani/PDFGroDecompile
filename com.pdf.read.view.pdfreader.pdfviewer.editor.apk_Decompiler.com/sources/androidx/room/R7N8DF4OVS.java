package androidx.room;

import com.moloco.sdk.acm.db.eyd3OXAZgV;
import com.moloco.sdk.acm.eventprocessing.k$a;
import java.util.concurrent.RejectedExecutionException;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2487Oooo00o;
import oOOO0O0O.oO0oOOO.C8275HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class R7N8DF4OVS {
    public static final Object HISPj7KHQ7(BsUTWEAMAI bsUTWEAMAI, eyd3OXAZgV eyd3oxazgv, k$a k_a) {
        C9863BsUTWEAMAI bsUTWEAMAI2 = null;
        RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1 = new RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1(new RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2(bsUTWEAMAI, eyd3oxazgv, (C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2>) null), (C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1>) null);
        C2487Oooo00o oooo00o = (C2487Oooo00o) k_a.getContext().get(C2487Oooo00o.o0000OO0);
        if (oooo00o != null) {
            bsUTWEAMAI2 = oooo00o.eyd3OXAZgV();
        }
        if (bsUTWEAMAI2 != null) {
            return HISPj7KHQ7.OooO0Oo(bsUTWEAMAI2, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1, k_a);
        }
        C9869SJowARcXwM context = k_a.getContext();
        C8347OooO0O0 oooO0O0 = new C8347OooO0O0(1, C8275HISPj7KHQ7.Oooo0o0(k_a));
        oooO0O0.OooOO0();
        try {
            bsUTWEAMAI.OooOO0o().execute(new cWbN6pumKk(context, oooO0O0, bsUTWEAMAI, roomDatabaseKt__RoomDatabase_androidKt$withTransactionContext$transactionBlock$1));
        } catch (RejectedExecutionException e) {
            oooO0O0.DxDJysLV5r(new IllegalStateException("Unable to acquire a thread to perform the database transaction.", e));
        }
        Object OooO = oooO0O0.OooO();
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        return OooO;
    }
}
