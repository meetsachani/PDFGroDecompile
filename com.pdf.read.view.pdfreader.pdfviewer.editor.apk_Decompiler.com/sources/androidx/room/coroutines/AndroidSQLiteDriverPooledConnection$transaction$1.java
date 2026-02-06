package androidx.room.coroutines;

import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.o00OoOOO.C2498HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.coroutines.AndroidSQLiteDriverPooledConnection", f = "AndroidSQLiteDriverConnectionPool.android.kt", l = {87}, m = "transaction")
final class AndroidSQLiteDriverPooledConnection$transaction$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    int label;
    /* synthetic */ Object result;
    final /* synthetic */ C2498HISPj7KHQ7 this$0;

    public AndroidSQLiteDriverPooledConnection$transaction$1(C2498HISPj7KHQ7 hISPj7KHQ7, C9872eyd3OXAZgV<? super AndroidSQLiteDriverPooledConnection$transaction$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        this.result = obj;
        this.label |= Integer.MIN_VALUE;
        return this.this$0.BsUTWEAMAI(this);
    }
}
