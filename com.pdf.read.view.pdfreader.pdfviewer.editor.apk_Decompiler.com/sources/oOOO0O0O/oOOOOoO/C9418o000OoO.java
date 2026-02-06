package oOOO0O0O.oOOOOoo;

import android.content.Context;
import java.util.concurrent.ScheduledExecutorService;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

/* renamed from: oOOO0O0O.oOOOOoo.o000OoO  reason: case insensitive filesystem */
public final class C9418o000OoO implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 actionHandlerRegistryProvider;
    private final C2954HISPj7KHQ7 authenticationProvider;
    private final C2954HISPj7KHQ7 blipsProvider;
    private final C2954HISPj7KHQ7 contextProvider;
    private final C2954HISPj7KHQ7 executorProvider;
    private final C2954HISPj7KHQ7 memoryCacheProvider;
    private final C2954HISPj7KHQ7 networkInfoProvider;
    private final C2954HISPj7KHQ7 pushRegistrationProvider;
    private final C2954HISPj7KHQ7 restServiceProvider;
    private final C2954HISPj7KHQ7 sessionStorageProvider;
    private final C2954HISPj7KHQ7 settingsProvider;
    private final C2954HISPj7KHQ7 zendeskConfigurationProvider;

    public C9418o000OoO(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77, C2954HISPj7KHQ7 hISPj7KHQ78, C2954HISPj7KHQ7 hISPj7KHQ79, C2954HISPj7KHQ7 hISPj7KHQ710, C2954HISPj7KHQ7 hISPj7KHQ711, C2954HISPj7KHQ7 hISPj7KHQ712) {
        this.settingsProvider = hISPj7KHQ7;
        this.restServiceProvider = hISPj7KHQ72;
        this.blipsProvider = hISPj7KHQ73;
        this.sessionStorageProvider = hISPj7KHQ74;
        this.networkInfoProvider = hISPj7KHQ75;
        this.memoryCacheProvider = hISPj7KHQ76;
        this.actionHandlerRegistryProvider = hISPj7KHQ77;
        this.executorProvider = hISPj7KHQ78;
        this.contextProvider = hISPj7KHQ79;
        this.authenticationProvider = hISPj7KHQ710;
        this.zendeskConfigurationProvider = hISPj7KHQ711;
        this.pushRegistrationProvider = hISPj7KHQ712;
    }

    public final Object get() {
        C9384cWbN6pumKk cwbn6pumkk = (C9384cWbN6pumKk) this.actionHandlerRegistryProvider.get();
        return new C9334OooOOOo((C9373OooooO0) this.settingsProvider.get(), (C9437o000oOoO) this.restServiceProvider.get(), (C9319OooO) this.blipsProvider.get(), (C9370OoooOoo) this.sessionStorageProvider.get(), (C9360Oooo0oo) this.networkInfoProvider.get(), (Context) this.contextProvider.get(), cwbn6pumkk, (C9357Oooo0o) this.memoryCacheProvider.get(), (ScheduledExecutorService) this.executorProvider.get(), (C9322OooO0OO) this.authenticationProvider.get(), (C9321OooO0O0) this.zendeskConfigurationProvider.get(), (C9361OoooO) this.pushRegistrationProvider.get());
    }
}
