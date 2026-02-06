package oOOO0O0O.o0OOo00O;

import android.content.Context;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class OooOOO implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 contextProvider;
    private final C8196HISPj7KHQ7 dbNameProvider;
    private final C8196HISPj7KHQ7 schemaVersionProvider;

    public OooOOO(C8196HISPj7KHQ7 hISPj7KHQ7, SJowARcXwM sJowARcXwM, OooO0O0 oooO0O0) {
        this.contextProvider = hISPj7KHQ7;
        this.dbNameProvider = sJowARcXwM;
        this.schemaVersionProvider = oooO0O0;
    }

    public final Object get() {
        return new OooOOO0((Context) this.contextProvider.get(), (String) this.dbNameProvider.get(), ((Integer) this.schemaVersionProvider.get()).intValue());
    }
}
