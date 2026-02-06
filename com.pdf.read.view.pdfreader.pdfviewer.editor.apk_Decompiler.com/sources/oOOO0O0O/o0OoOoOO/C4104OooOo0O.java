package oOOO0O0O.o0OOOoOo;

import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo00.OooO00o;
import oOOO0O0O.o0OOo00.OooO0OO;
import oOOO0O0O.o0OOo000.eyd3OXAZgV;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0OOOoOo.OooOo0O  reason: case insensitive filesystem */
public final class C4104OooOo0O implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 eventClockProvider;
    private final C8196HISPj7KHQ7 initializerProvider;
    private final C8196HISPj7KHQ7 schedulerProvider;
    private final C8196HISPj7KHQ7 uploaderProvider;
    private final C8196HISPj7KHQ7 uptimeClockProvider;

    public C4104OooOo0O(C4217eyd3OXAZgV eyd3oxazgv, C4212BsUTWEAMAI bsUTWEAMAI, C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73) {
        this.eventClockProvider = eyd3oxazgv;
        this.uptimeClockProvider = bsUTWEAMAI;
        this.schedulerProvider = hISPj7KHQ7;
        this.uploaderProvider = hISPj7KHQ72;
        this.initializerProvider = hISPj7KHQ73;
    }

    public final Object get() {
        return new OooOo00((C4214HISPj7KHQ7) this.eventClockProvider.get(), (C4214HISPj7KHQ7) this.uptimeClockProvider.get(), (eyd3OXAZgV) this.schedulerProvider.get(), (OooO00o) this.uploaderProvider.get(), (OooO0OO) this.initializerProvider.get());
    }
}
