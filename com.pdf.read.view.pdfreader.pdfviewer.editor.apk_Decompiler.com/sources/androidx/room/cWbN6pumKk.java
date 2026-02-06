package androidx.room;

import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8347OooO0O0;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final class cWbN6pumKk implements Runnable {
    public final /* synthetic */ C8346OooO00o o0000OO;
    public final /* synthetic */ C9869SJowARcXwM o0000OO0;
    public final /* synthetic */ BsUTWEAMAI o0000OOO;
    public final /* synthetic */ Function2 o0000OOo;

    public cWbN6pumKk(C9869SJowARcXwM sJowARcXwM, C8347OooO0O0 oooO0O0, BsUTWEAMAI bsUTWEAMAI, Function2 function2) {
        this.o0000OO0 = sJowARcXwM;
        this.o0000OO = oooO0O0;
        this.o0000OOO = bsUTWEAMAI;
        this.o0000OOo = function2;
    }

    public final void run() {
        C8346OooO00o oooO00o = this.o0000OO;
        try {
            HISPj7KHQ7.OyIbF7L6XB(this.o0000OO0.minusKey(C9864DxDJysLV5r.o0000OO0), new RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(this.o0000OOO, oooO00o, this.o0000OOo, (C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1>) null));
        } catch (Throwable th) {
            oooO00o.DxDJysLV5r(th);
        }
    }
}
