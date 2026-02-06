package oOOO0O0O.oOOOOoo;

import java.util.concurrent.ExecutorService;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class o000O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 applicationConfigurationProvider;
    private final C2954HISPj7KHQ7 blipsServiceProvider;
    private final C2954HISPj7KHQ7 coreSettingsStorageProvider;
    private final C2954HISPj7KHQ7 deviceInfoProvider;
    private final C2954HISPj7KHQ7 executorProvider;
    private final C2954HISPj7KHQ7 identityManagerProvider;
    private final C2954HISPj7KHQ7 serializerProvider;

    public o000O(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77) {
        this.blipsServiceProvider = hISPj7KHQ7;
        this.deviceInfoProvider = hISPj7KHQ72;
        this.serializerProvider = hISPj7KHQ73;
        this.identityManagerProvider = hISPj7KHQ74;
        this.applicationConfigurationProvider = hISPj7KHQ75;
        this.coreSettingsStorageProvider = hISPj7KHQ76;
        this.executorProvider = hISPj7KHQ77;
    }

    public final Object get() {
        Object obj = this.blipsServiceProvider.get();
        Object obj2 = this.deviceInfoProvider.get();
        Object obj3 = this.serializerProvider.get();
        Object obj4 = this.identityManagerProvider.get();
        C9332OooOOO0 oooOOO0 = (C9332OooOOO0) obj;
        C9349OooOooo oooOooo = (C9349OooOooo) obj2;
        C9369OoooOoO ooooOoO = (C9369OoooOoO) obj3;
        C9354Oooo00o oooo00o = (C9354Oooo00o) obj4;
        C9347OooOoo0 oooOoo0 = (C9347OooOoo0) this.coreSettingsStorageProvider.get();
        return new o00000O(oooOOO0, oooOooo, ooooOoO, oooo00o, ((C9321OooO0O0) this.applicationConfigurationProvider.get()).HISPj7KHQ7(), oooOoo0, (ExecutorService) this.executorProvider.get());
    }
}
