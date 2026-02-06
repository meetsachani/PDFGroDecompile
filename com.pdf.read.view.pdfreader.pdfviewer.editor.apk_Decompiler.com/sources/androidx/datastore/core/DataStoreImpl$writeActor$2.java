package androidx.datastore.core;

import java.util.concurrent.CancellationException;
import kotlin.Unit;
import kotlin.jvm.functions.Function2;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.o000o0OO.C1614OooO0oO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8345OooO;
import oOOO0O0O.oO0oOoO0.C8354OooOO0;

final class DataStoreImpl$writeActor$2 extends Lambda implements Function2<C1614OooO0oO, Throwable, Unit> {
    public static final DataStoreImpl$writeActor$2 INSTANCE = new DataStoreImpl$writeActor$2();

    public DataStoreImpl$writeActor$2() {
        super(2);
    }

    public /* bridge */ /* synthetic */ Object invoke(Object obj, Object obj2) {
        invoke((C1614OooO0oO) obj, (Throwable) obj2);
        return Unit.INSTANCE;
    }

    public final void invoke(C1614OooO0oO oooO0oO, Throwable th) {
        C8255OooO0o0.OooOOO0(oooO0oO, "msg");
        C8345OooO HISPj7KHQ7 = oooO0oO.HISPj7KHQ7();
        if (th == null) {
            th = new CancellationException("DataStore scope was cancelled before updateData could complete");
        }
        ((C8354OooOO0) HISPj7KHQ7).Ooooooo(th);
    }
}
