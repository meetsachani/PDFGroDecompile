package androidx.room;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2", f = "RoomDatabase.android.kt", l = {1970}, m = "invokeSuspend")
final class RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2 extends SuspendLambda implements Function1<C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function1<C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ BsUTWEAMAI $this_withTransaction;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2(BsUTWEAMAI bsUTWEAMAI, Function1<? super C9872eyd3OXAZgV<Object>, ? extends Object> function1, C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2> eyd3oxazgv) {
        super(1, eyd3oxazgv);
        this.$this_withTransaction = bsUTWEAMAI;
        this.$block = function1;
    }

    public final C9872eyd3OXAZgV<Unit> create(C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2(this.$this_withTransaction, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            this.$this_withTransaction.R7N8DF4OVS();
            Function1<C9872eyd3OXAZgV<Object>, Object> function1 = this.$block;
            this.label = 1;
            obj = function1.invoke(this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
        } else if (i == 1) {
            try {
                Wja3o2vx62.Wja3o2vx62(obj);
            } catch (Throwable th) {
                this.$this_withTransaction.OooO00o();
                throw th;
            }
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        this.$this_withTransaction.OooOo0();
        this.$this_withTransaction.OooO00o();
        return obj;
    }

    public final Object invoke(C9872eyd3OXAZgV<Object> eyd3oxazgv) {
        return ((RoomDatabaseKt__RoomDatabase_androidKt$withTransaction$2) create(eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
