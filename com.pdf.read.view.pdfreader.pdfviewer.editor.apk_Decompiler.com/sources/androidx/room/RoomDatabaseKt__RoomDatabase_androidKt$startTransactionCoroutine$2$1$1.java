package androidx.room;

import kotlin.Result;
import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import kotlinx.coroutines.HISPj7KHQ7;
import oOOO0O0O.o00OoOO0.C2487Oooo00o;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oo00O.C8570OooOOo;
import oOOO0O0O.oOo00OoO.C9863BsUTWEAMAI;
import oOOO0O0O.oOo00OoO.C9864DxDJysLV5r;
import oOOO0O0O.oOo00OoO.C9868R7N8DF4OVS;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1", f = "RoomDatabase.android.kt", l = {2017}, m = "invokeSuspend")
final class RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<? super Unit>, Object> {
    final /* synthetic */ C8346OooO00o $continuation;
    final /* synthetic */ BsUTWEAMAI $this_startTransactionCoroutine;
    final /* synthetic */ Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> $transactionBlock;
    private /* synthetic */ Object L$0;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(BsUTWEAMAI bsUTWEAMAI, C8346OooO00o oooO00o, Function2<? super C8365OooOo0, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_startTransactionCoroutine = bsUTWEAMAI;
        this.$continuation = oooO00o;
        this.$transactionBlock = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1 = new RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1(this.$this_startTransactionCoroutine, this.$continuation, this.$transactionBlock, eyd3oxazgv);
        roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1.L$0 = obj;
        return roomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1;
    }

    public final Object invokeSuspend(Object obj) {
        C9872eyd3OXAZgV eyd3oxazgv;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            C9868R7N8DF4OVS r7n8df4ovs = ((C8365OooOo0) this.L$0).getCoroutineContext().get(C9864DxDJysLV5r.o0000OO0);
            C8255OooO0o0.OooOO0(r7n8df4ovs);
            C9863BsUTWEAMAI bsUTWEAMAI = (C9863BsUTWEAMAI) r7n8df4ovs;
            BsUTWEAMAI bsUTWEAMAI2 = this.$this_startTransactionCoroutine;
            C2487Oooo00o oooo00o = new C2487Oooo00o(bsUTWEAMAI);
            C9869SJowARcXwM plus = bsUTWEAMAI.plus(oooo00o).plus(new C8570OooOOo(Integer.valueOf(System.identityHashCode(oooo00o)), bsUTWEAMAI2.OooOO0()));
            C8346OooO00o oooO00o = this.$continuation;
            Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> function2 = this.$transactionBlock;
            this.L$0 = oooO00o;
            this.label = 1;
            obj = HISPj7KHQ7.OooO0Oo(plus, function2, this);
            if (obj == coroutineSingletons) {
                return coroutineSingletons;
            }
            eyd3oxazgv = oooO00o;
        } else if (i == 1) {
            eyd3oxazgv = (C9872eyd3OXAZgV) this.L$0;
            Wja3o2vx62.Wja3o2vx62(obj);
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
        eyd3oxazgv.resumeWith(Result.m4391constructorimpl(obj));
        return Unit.INSTANCE;
    }

    public final Object invoke(C8365OooOo0 oooOo0, C9872eyd3OXAZgV<? super Unit> eyd3oxazgv) {
        return ((RoomDatabaseKt__RoomDatabase_androidKt$startTransactionCoroutine$2$1$1) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
