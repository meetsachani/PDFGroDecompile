package oOOO0O0O.o0OOo00O;

import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class OooOO0 implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 configProvider;
    private final C8196HISPj7KHQ7 packageNameProvider;
    private final C8196HISPj7KHQ7 schemaManagerProvider;
    private final C8196HISPj7KHQ7 wallClockProvider;

    public OooOO0(C4217eyd3OXAZgV eyd3oxazgv, C4212BsUTWEAMAI bsUTWEAMAI, C4131OooO0Oo oooO0Oo, C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72) {
        this.wallClockProvider = eyd3oxazgv;
        this.clockProvider = bsUTWEAMAI;
        this.configProvider = oooO0Oo;
        this.schemaManagerProvider = hISPj7KHQ7;
        this.packageNameProvider = hISPj7KHQ72;
    }

    public final Object get() {
        Object obj = this.configProvider.get();
        return new OooO((C4214HISPj7KHQ7) this.wallClockProvider.get(), (C4214HISPj7KHQ7) this.clockProvider.get(), (R7N8DF4OVS) obj, (OooOOO0) this.schemaManagerProvider.get(), this.packageNameProvider);
    }
}
