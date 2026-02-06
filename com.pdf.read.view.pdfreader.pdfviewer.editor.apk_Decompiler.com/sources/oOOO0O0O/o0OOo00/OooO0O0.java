package oOOO0O0O.o0OOo00;

import android.content.Context;
import java.util.concurrent.Executor;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOo000.BsUTWEAMAI;
import oOOO0O0O.o0OOo00O.DxDJysLV5r;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;
import oOOO0O0O.o0OOo0O0.C4212BsUTWEAMAI;
import oOOO0O0O.o0OOo0O0.C4214HISPj7KHQ7;
import oOOO0O0O.o0OOo0O0.C4217eyd3OXAZgV;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class OooO0O0 implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 backendRegistryProvider;
    private final C8196HISPj7KHQ7 clientHealthMetricsStoreProvider;
    private final C8196HISPj7KHQ7 clockProvider;
    private final C8196HISPj7KHQ7 contextProvider;
    private final C8196HISPj7KHQ7 eventStoreProvider;
    private final C8196HISPj7KHQ7 executorProvider;
    private final C8196HISPj7KHQ7 guardProvider;
    private final C8196HISPj7KHQ7 uptimeClockProvider;
    private final C8196HISPj7KHQ7 workSchedulerProvider;

    public OooO0O0(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, C8196HISPj7KHQ7 hISPj7KHQ73, BsUTWEAMAI bsUTWEAMAI, C8196HISPj7KHQ7 hISPj7KHQ74, C8196HISPj7KHQ7 hISPj7KHQ75, C4217eyd3OXAZgV eyd3oxazgv, C4212BsUTWEAMAI bsUTWEAMAI2, C8196HISPj7KHQ7 hISPj7KHQ76) {
        this.contextProvider = hISPj7KHQ7;
        this.backendRegistryProvider = hISPj7KHQ72;
        this.eventStoreProvider = hISPj7KHQ73;
        this.workSchedulerProvider = bsUTWEAMAI;
        this.executorProvider = hISPj7KHQ74;
        this.guardProvider = hISPj7KHQ75;
        this.clockProvider = eyd3oxazgv;
        this.uptimeClockProvider = bsUTWEAMAI2;
        this.clientHealthMetricsStoreProvider = hISPj7KHQ76;
    }

    public final Object get() {
        return new OooO00o((Context) this.contextProvider.get(), (oOOO0O0O.o0OOOoo0.BsUTWEAMAI) this.backendRegistryProvider.get(), (oOOO0O0O.o0OOo00O.BsUTWEAMAI) this.eventStoreProvider.get(), (C4129OooO0o0) this.workSchedulerProvider.get(), (Executor) this.executorProvider.get(), (C4137Wja3o2vx62) this.guardProvider.get(), (C4214HISPj7KHQ7) this.clockProvider.get(), (C4214HISPj7KHQ7) this.uptimeClockProvider.get(), (DxDJysLV5r) this.clientHealthMetricsStoreProvider.get());
    }
}
