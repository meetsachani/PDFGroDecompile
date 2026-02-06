package androidx.datastore.core;

import java.util.List;
import oOOO0O0O.o0000o0O.C1303OooOO0o;
import oOOO0O0O.o000o0OO.C1626eyd3OXAZgV;
import oOOO0O0O.o000o0Oo.C1627HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOoO0.C8365OooOo0;
import oOOO0O0O.oO0oOoO0.C8368OooOo0o;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public abstract class Wja3o2vx62 {
    public static R7N8DF4OVS HISPj7KHQ7(androidx.datastore.core.okio.Wja3o2vx62 wja3o2vx62, C1627HISPj7KHQ7 hISPj7KHQ7, List list, C8365OooOo0 oooOo0) {
        C8255OooO0o0.OooOOO0(list, "migrations");
        C8255OooO0o0.OooOOO0(oooOo0, "scope");
        C1626eyd3OXAZgV eyd3oxazgv = hISPj7KHQ7;
        if (hISPj7KHQ7 == null) {
            eyd3oxazgv = new C1303OooOO0o(16);
        }
        return new R7N8DF4OVS(wja3o2vx62, C8368OooOo0o.Oooo0o0(new DataMigrationInitializer$Companion$getInitializer$1(list, (C9872eyd3OXAZgV<? super DataMigrationInitializer$Companion$getInitializer$1>) null)), eyd3oxazgv, oooOo0);
    }
}
