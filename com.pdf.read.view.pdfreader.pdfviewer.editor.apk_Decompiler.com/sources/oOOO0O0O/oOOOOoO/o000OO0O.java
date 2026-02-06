package oOOO0O0O.oOOOOoo;

import android.content.Context;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;

public final class o000OO0O implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 actionHandlerRegistryProvider;
    private final C2954HISPj7KHQ7 configurationProvider;
    private final C2954HISPj7KHQ7 contextProvider;
    private final C2954HISPj7KHQ7 coreSettingsStorageProvider;
    private final C2954HISPj7KHQ7 sdkSettingsServiceProvider;
    private final C2954HISPj7KHQ7 serializerProvider;
    private final C2954HISPj7KHQ7 settingsStorageProvider;
    private final C2954HISPj7KHQ7 zendeskLocaleConverterProvider;

    public o000OO0O(C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73, C2954HISPj7KHQ7 hISPj7KHQ74, C2954HISPj7KHQ7 hISPj7KHQ75, C2954HISPj7KHQ7 hISPj7KHQ76, C2954HISPj7KHQ7 hISPj7KHQ77, C2954HISPj7KHQ7 hISPj7KHQ78) {
        this.sdkSettingsServiceProvider = hISPj7KHQ7;
        this.settingsStorageProvider = hISPj7KHQ72;
        this.coreSettingsStorageProvider = hISPj7KHQ73;
        this.actionHandlerRegistryProvider = hISPj7KHQ74;
        this.serializerProvider = hISPj7KHQ75;
        this.zendeskLocaleConverterProvider = hISPj7KHQ76;
        this.configurationProvider = hISPj7KHQ77;
        this.contextProvider = hISPj7KHQ78;
    }

    public final Object get() {
        Object obj = this.sdkSettingsServiceProvider.get();
        Object obj2 = this.settingsStorageProvider.get();
        Object obj3 = this.coreSettingsStorageProvider.get();
        return new C9416o000Oo0O((C9368OoooOo0) obj, (C9374OooooOO) obj2, (C9347OooOoo0) obj3, (C9384cWbN6pumKk) this.actionHandlerRegistryProvider.get(), (C9369OoooOoO) this.serializerProvider.get(), (C9390o00000oo) this.zendeskLocaleConverterProvider.get(), ((C9321OooO0O0) this.configurationProvider.get()).HISPj7KHQ7(), (Context) this.contextProvider.get());
    }
}
