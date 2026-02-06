package androidx.room;

import kotlin.Wja3o2vx62;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import kotlin.coroutines.jvm.internal.ContinuationImpl;
import oOOO0O0O.oO0oO0Oo.C8241eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

@C8241eyd3OXAZgV(c = "androidx.room.RoomDatabaseKt__RoomDatabaseKt", f = "RoomDatabase.kt", l = {496}, m = "useWriterConnection")
final class RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1<R> extends ContinuationImpl {
    Object L$0;
    int label;
    /* synthetic */ Object result;

    public RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1(C9872eyd3OXAZgV<? super RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1> eyd3oxazgv) {
        super(eyd3oxazgv);
    }

    public final Object invokeSuspend(Object obj) {
        RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1 roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1;
        this.result = obj;
        int i = this.label | Integer.MIN_VALUE;
        this.label = i;
        if ((i & Integer.MIN_VALUE) != 0) {
            this.label = i - Integer.MIN_VALUE;
            roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1 = this;
        } else {
            roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1 = new RoomDatabaseKt__RoomDatabaseKt$useWriterConnection$1(this);
        }
        Object obj2 = roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1.result;
        CoroutineSingletons coroutineSingletons = CoroutineSingletons.COROUTINE_SUSPENDED;
        int i2 = roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1.label;
        if (i2 == 0) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            throw null;
        } else if (i2 == 1) {
            Wja3o2vx62.Wja3o2vx62(obj2);
            ((BsUTWEAMAI) roomDatabaseKt__RoomDatabaseKt$useWriterConnection$1.L$0).OooO0o0().OooO0o();
            return obj2;
        } else {
            throw new IllegalStateException("call to 'resume' before 'invoke' with coroutine");
        }
    }
}
