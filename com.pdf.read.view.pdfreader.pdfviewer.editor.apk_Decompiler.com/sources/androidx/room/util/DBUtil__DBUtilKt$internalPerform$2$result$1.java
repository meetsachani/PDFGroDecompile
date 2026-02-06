package androidx.room.util;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2488Oooo0O0;
import oOOO0O0O.o00OoOO0.OooOOOO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.util.DBUtil__DBUtilKt$internalPerform$2$result$1", f = "DBUtil.kt", l = {59}, m = "invokeSuspend")
public final class DBUtil__DBUtilKt$internalPerform$2$result$1 extends SuspendLambda implements Function2<C2488Oooo0O0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function2<OooOOOO, C9872eyd3OXAZgV<Object>, Object> $block;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtilKt$internalPerform$2$result$1(Function2<? super OooOOOO, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super DBUtil__DBUtilKt$internalPerform$2$result$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        DBUtil__DBUtilKt$internalPerform$2$result$1 dBUtil__DBUtilKt$internalPerform$2$result$1 = new DBUtil__DBUtilKt$internalPerform$2$result$1(this.$block, eyd3oxazgv);
        dBUtil__DBUtilKt$internalPerform$2$result$1.L$0 = obj;
        return dBUtil__DBUtilKt$internalPerform$2$result$1;
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            Function2<OooOOOO, C9872eyd3OXAZgV<Object>, Object> function2 = this.$block;
            this.label = 1;
            obj = function2.invoke((C2488Oooo0O0) this.L$0, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        return obj;
    }

    public final Object invokeSuspend$$forInline(Object obj) {
        return this.$block.invoke((C2488Oooo0O0) this.L$0, this);
    }

    public final Object invoke(C2488Oooo0O0 oooo0O0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DBUtil__DBUtilKt$internalPerform$2$result$1) create(oooo0O0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
