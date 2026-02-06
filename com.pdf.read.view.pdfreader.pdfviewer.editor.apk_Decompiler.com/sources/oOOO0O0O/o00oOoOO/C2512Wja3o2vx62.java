package oOOO0O0O.o00OoOOo;

import androidx.room.driver.HISPj7KHQ7;
import kotlin.jvm.functions.Function2;
import oOOO0O0O.o00OoOOO.C2506eyd3OXAZgV;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

/* renamed from: oOOO0O0O.o00OoOOo.Wja3o2vx62  reason: case insensitive filesystem */
public final class C2512Wja3o2vx62 implements C2506eyd3OXAZgV {
    private final C2514eyd3OXAZgV supportDriver;

    public C2512Wja3o2vx62(C2514eyd3OXAZgV eyd3oxazgv) {
        this.supportDriver = eyd3oxazgv;
    }

    public final Object SJowARcXwM(boolean z, Function2 function2, C9872eyd3OXAZgV eyd3oxazgv) {
        String databaseName = this.supportDriver.HISPj7KHQ7().getDatabaseName();
        if (databaseName == null) {
            databaseName = ":memory:";
        }
        return function2.invoke(new HISPj7KHQ7(this.supportDriver.Wja3o2vx62(databaseName)), eyd3oxazgv);
    }

    public final C2514eyd3OXAZgV Wja3o2vx62() {
        return this.supportDriver;
    }

    public final void close() {
        this.supportDriver.HISPj7KHQ7().close();
    }
}
