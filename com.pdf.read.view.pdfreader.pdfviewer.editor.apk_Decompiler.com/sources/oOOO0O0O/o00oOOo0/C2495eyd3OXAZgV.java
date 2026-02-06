package oOOO0O0O.o00OoOO0;

import android.content.Context;
import androidx.room.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.coroutines.intrinsics.CoroutineSingletons;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOo00.OooOO0;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OoOO0.eyd3OXAZgV  reason: case insensitive filesystem */
public abstract class C2495eyd3OXAZgV {
    public static final HISPj7KHQ7 HISPj7KHQ7 = new Object();

    public static final OooOo00 HISPj7KHQ7(Context context, Class cls, String str) {
        C8255OooO0o0.OooOOO0(context, "context");
        if (!(!OooOO0.o0000Ooo(str))) {
            throw new IllegalArgumentException("Cannot build a database with null or empty name. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
        } else if (!str.equals(":memory:")) {
            return new OooOo00(context, cls, str);
        } else {
            throw new IllegalArgumentException("Cannot build a database with the special name ':memory:'. If you are trying to create an in memory database, use Room.inMemoryDatabaseBuilder".toString());
        }
    }

    public static final Object Wja3o2vx62(OooOOOO oooOOOO, String str, C9872eyd3OXAZgV eyd3oxazgv) {
        Object Wja3o2vx62 = oooOOOO.Wja3o2vx62(str, new oOOO0O0O.o.HISPj7KHQ7(1), eyd3oxazgv);
        return Wja3o2vx62 == CoroutineSingletons.COROUTINE_SUSPENDED ? Wja3o2vx62 : Unit.INSTANCE;
    }
}
