package androidx.room;

import kotlin.Unit;
import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.SuspendLambda;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOO0.C2489Oooo0OO;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2", f = "RoomDatabase.kt", l = {496}, m = "invokeSuspend")
final class RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2 extends SuspendLambda implements Function2<C8365OooOo0, C9872eyd3OXAZgV<Object>, Object> {
    final /* synthetic */ Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> $block;
    final /* synthetic */ BsUTWEAMAI $this_useWriterConnection;
    int label;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2(BsUTWEAMAI bsUTWEAMAI, Function2<? super C2489Oooo0OO, ? super C9872eyd3OXAZgV<Object>, ? extends Object> function2, C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2> eyd3oxazgv) {
        super(2, eyd3oxazgv);
        this.$this_useWriterConnection = bsUTWEAMAI;
        this.$block = function2;
    }

    public final C9872eyd3OXAZgV<Unit> create(Object obj, C9872eyd3OXAZgV<?> eyd3oxazgv) {
        return new RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2(this.$this_useWriterConnection, this.$block, eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i = this.label;
        if (i == 0) {
            Wja3o2vx62.Wja3o2vx62(obj);
            BsUTWEAMAI bsUTWEAMAI = this.$this_useWriterConnection;
            Function2<C2489Oooo0OO, C9872eyd3OXAZgV<Object>, Object> function2 = this.$block;
            this.label = 1;
            obj = bsUTWEAMAI.OooOo0O(false, function2, this);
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
        return ((RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$2) create(oooOo0, eyd3oxazgv)).invokeSuspend(Unit.INSTANCE);
    }
}
