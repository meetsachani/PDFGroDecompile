package androidx.room.util;

import androidx.room.BsUTWEAMAI;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00Ooo0O.C2619HISPj7KHQ7;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.util.DBUtil__DBUtil_androidKt$performBlocking$1", f = "DBUtil.android.kt", l = {243}, m = "invokeSuspend")
final class DBUtil__DBUtil_androidKt$performBlocking$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function1<C2619HISPj7KHQ7, Object> $block;
    final /* synthetic */ BsUTWEAMAI $db;
    final /* synthetic */ boolean $inTransaction;
    final /* synthetic */ boolean $isReadOnly;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public DBUtil__DBUtil_androidKt$performBlocking$1(BsUTWEAMAI bsUTWEAMAI, boolean z, boolean z2, Function1<? super C2619HISPj7KHQ7, Object> function1, C9872eyd3OXAZgV<? super DBUtil__DBUtil_androidKt$performBlocking$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$db = bsUTWEAMAI;
        this.$isReadOnly = z;
        this.$inTransaction = z2;
        this.$block = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new DBUtil__DBUtil_androidKt$performBlocking$1(this.$db, this.$isReadOnly, this.$inTransaction, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = this.$db;
            boolean z = this.$isReadOnly;
            DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1 = new DBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1(this.$inTransaction, z, bsUTWEAMAI, (C9872eyd3OXAZgV) null, this.$block);
            this.label = 1;
            obj = bsUTWEAMAI.OooOo0O(z, dBUtil__DBUtil_androidKt$performBlocking$1$invokeSuspend$$inlined$internalPerform$1, this);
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

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((DBUtil__DBUtil_androidKt$performBlocking$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
