package oOOO0O0O.o0OOo000;

import java.util.concurrent.Executor;
import oOOO0O0O.o0OOOoo.C4108Wja3o2vx62;
import oOOO0O0O.o0OOOoo0.BsUTWEAMAI;
import oOOO0O0O.o0OOo00.C4129OooO0o0;
import oOOO0O0O.o0OOo00o.C4137Wja3o2vx62;
import oOOO0O0O.oO0oO00.C8196HISPj7KHQ7;

public final class Wja3o2vx62 implements C4108Wja3o2vx62 {
    private final C8196HISPj7KHQ7 backendRegistryProvider;
    private final C8196HISPj7KHQ7 eventStoreProvider;
    private final C8196HISPj7KHQ7 executorProvider;
    private final C8196HISPj7KHQ7 guardProvider;
    private final C8196HISPj7KHQ7 workSchedulerProvider;

    public Wja3o2vx62(C8196HISPj7KHQ7 hISPj7KHQ7, C8196HISPj7KHQ7 hISPj7KHQ72, BsUTWEAMAI bsUTWEAMAI, C8196HISPj7KHQ7 hISPj7KHQ73, C8196HISPj7KHQ7 hISPj7KHQ74) {
        this.executorProvider = hISPj7KHQ7;
        this.backendRegistryProvider = hISPj7KHQ72;
        this.workSchedulerProvider = bsUTWEAMAI;
        this.eventStoreProvider = hISPj7KHQ73;
        this.guardProvider = hISPj7KHQ74;
    }

    public final Object get() {
        return new HISPj7KHQ7((Executor) this.executorProvider.get(), (BsUTWEAMAI) this.backendRegistryProvider.get(), (C4129OooO0o0) this.workSchedulerProvider.get(), (oOOO0O0O.o0OOo00O.BsUTWEAMAI) this.eventStoreProvider.get(), (C4137Wja3o2vx62) this.guardProvider.get());
    }
}
