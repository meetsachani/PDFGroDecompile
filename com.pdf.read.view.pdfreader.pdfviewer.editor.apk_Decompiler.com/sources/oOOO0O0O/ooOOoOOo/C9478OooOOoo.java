package oOOO0O0O.oOOOOooO;

import java.util.Locale;
import oOOO0O0O.o00oO000.C2954HISPj7KHQ7;
import oOOO0O0O.oOOOOoo.C9373OooooO0;
import oOOO0O0O.oOOOOoo.C9390o00000oo;

/* renamed from: oOOO0O0O.oOOOOooO.OooOOoo  reason: case insensitive filesystem */
public final class C9478OooOOoo implements C2954HISPj7KHQ7 {
    private final C2954HISPj7KHQ7 helpCenterLocaleConverterProvider;
    private final C2954HISPj7KHQ7 localeProvider;
    private final OooOOOO module;
    private final C2954HISPj7KHQ7 sdkSettingsProvider;

    public C9478OooOOoo(OooOOOO oooOOOO, C2954HISPj7KHQ7 hISPj7KHQ7, C2954HISPj7KHQ7 hISPj7KHQ72, C2954HISPj7KHQ7 hISPj7KHQ73) {
        this.module = oooOOOO;
        this.sdkSettingsProvider = hISPj7KHQ7;
        this.localeProvider = hISPj7KHQ72;
        this.helpCenterLocaleConverterProvider = hISPj7KHQ73;
    }

    public final Object get() {
        OooOOOO oooOOOO = this.module;
        C9390o00000oo o00000oo = (C9390o00000oo) this.helpCenterLocaleConverterProvider.get();
        oooOOOO.getClass();
        return new C9528o0000OOo((C9373OooooO0) this.sdkSettingsProvider.get(), o00000oo, (Locale) this.localeProvider.get());
    }
}
