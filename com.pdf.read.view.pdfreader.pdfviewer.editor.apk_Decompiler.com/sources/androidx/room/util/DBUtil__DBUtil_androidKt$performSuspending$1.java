package androidx.room.util;

import androidx.room.BsUTWEAMAI;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.util.DBUtil__DBUtil_androidKt", f = "DBUtil.android.kt", l = {245, 247, 247}, m = "performSuspending")
final class DBUtil__DBUtil_androidKt$performSuspending$1<R> extends ContinuationImpl {
    Object L$0;
    Object L$1;
    boolean Z$0;
    boolean Z$1;
    int label;
    /* synthetic */ Object result;

    public DBUtil__DBUtil_androidKt$performSuspending$1(C9872eyd3OXAZgV<? super DBUtil__DBUtil_androidKt$performSuspending$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        DBUtil__DBUtil_androidKt$performSuspending$1 dBUtil__DBUtil_androidKt$performSuspending$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            dBUtil__DBUtil_androidKt$performSuspending$1 = this;
        } else {
            dBUtil__DBUtil_androidKt$performSuspending$1 = new DBUtil__DBUtil_androidKt$performSuspending$1(this);
        }
        Object obj2 = dBUtil__DBUtil_androidKt$performSuspending$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = dBUtil__DBUtil_androidKt$performSuspending$1.label;
        if (i2 != 0) {
            if (i2 != 1) {
                if (i2 == 2) {
                    boolean z = dBUtil__DBUtil_androidKt$performSuspending$1.Z$1;
                    BsUTWEAMAI bsUTWEAMAI = (BsUTWEAMAI) dBUtil__DBUtil_androidKt$performSuspending$1.L$0;
                    Wja3o2vx62.Wja3o2vx62(obj2);
                    DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1 = new DBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1((C9872eyd3OXAZgV) null, bsUTWEAMAI, dBUtil__DBUtil_androidKt$performSuspending$1.Z$0, z, (Function1) dBUtil__DBUtil_androidKt$performSuspending$1.L$1);
                    dBUtil__DBUtil_androidKt$performSuspending$1.L$0 = null;
                    dBUtil__DBUtil_androidKt$performSuspending$1.L$1 = null;
                    dBUtil__DBUtil_androidKt$performSuspending$1.label = 3;
                    obj2 = HISPj7KHQ7.OooO0Oo((C9869SJowARcXwM) obj2, dBUtil__DBUtil_androidKt$performSuspending$$inlined$compatCoroutineExecute$DBUtil__DBUtil_androidKt$1, dBUtil__DBUtil_androidKt$performSuspending$1);
                    if (obj2 == coroutineSingletons) {
                        return coroutineSingletons;
                    }
                    return obj2;
                } else if (i2 != 3) {
                    throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
                }
            }
            Wja3o2vx62.Wja3o2vx62(obj2);
            return obj2;
        }
        Wja3o2vx62.Wja3o2vx62(obj2);
        throw null;
    }
}
