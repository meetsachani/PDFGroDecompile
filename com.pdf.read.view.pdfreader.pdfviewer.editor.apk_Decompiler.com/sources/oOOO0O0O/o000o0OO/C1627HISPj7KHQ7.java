package oOOO0O0O.o000o0Oo;

import androidx.datastore.core.CorruptionException;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000o0OO.C1626eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o000o0Oo.HISPj7KHQ7  reason: case insensitive filesystem */
public final class C1627HISPj7KHQ7 implements C1626eyd3OXAZgV {
    private final Function1<CorruptionException, Object> produceNewData;

    public C1627HISPj7KHQ7(Function1 function1) {
        C8255OooO0o0.OooOOO0(function1, "produceNewData");
        this.produceNewData = function1;
    }

    public final Object cWbN6pumKk(CorruptionException corruptionException) {
        return this.produceNewData.invoke(corruptionException);
    }
}
