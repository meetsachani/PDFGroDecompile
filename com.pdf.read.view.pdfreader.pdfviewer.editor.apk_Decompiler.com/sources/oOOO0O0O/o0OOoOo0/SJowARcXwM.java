package oOOO0O0O.o0OOOoo0;

import android.content.Context;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOOoo.C4109eyd3OXAZgV;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class SJowARcXwM implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 applicationContextProvider;
    private final C8196HISPj7KHQ7 monotonicClockProvider;
    private final C8196HISPj7KHQ7 wallClockProvider;

    public SJowARcXwM(C4109eyd3OXAZgV eyd3oxazgv, C4217eyd3OXAZgV eyd3oxazgv2, C4212BsUTWEAMAI bsUTWEAMAI) {
        this.applicationContextProvider = eyd3oxazgv;
        this.wallClockProvider = eyd3oxazgv2;
        this.monotonicClockProvider = bsUTWEAMAI;
    }

    public final Object get() {
        return new cWbN6pumKk((Context) this.applicationContextProvider.get(), (C4214HISPj7KHQ7) this.wallClockProvider.get(), (C4214HISPj7KHQ7) this.monotonicClockProvider.get());
    }
}
