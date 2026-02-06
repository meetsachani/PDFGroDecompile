package oOOO0O0O.oOOOOooO;

import java.util.Locale;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9373OooooO0;
import oOOO0O0O.oOOOOoo.C9390o00000oo;
import oOOO0O0O.oOOOOoo.C9416o000Oo0O;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;

/* renamed from: oOOO0O0O.oOOOOooO.o0000OOo  reason: case insensitive filesystem */
public final class C9528o0000OOo implements C9539o0ooOoO {
    private final Locale deviceLocale;
    private final C9390o00000oo localeConverter;
    /* access modifiers changed from: private */
    public final C9373OooooO0 sdkSettingsProvider;

    public C9528o0000OOo(C9373OooooO0 oooooO0, C9390o00000oo o00000oo, Locale locale) {
        this.sdkSettingsProvider = oooooO0;
        this.localeConverter = o00000oo;
        this.deviceLocale = locale;
    }

    public static void Wja3o2vx62(C9528o0000OOo o0000ooo, C9474OooOO0o oooOO0o) {
        o0000ooo.getClass();
        if (oooOO0o != null && oooOO0o.Wja3o2vx62() != null) {
            String Wja3o2vx62 = oooOO0o.Wja3o2vx62();
            C9390o00000oo o00000oo = o0000ooo.localeConverter;
            Locale locale = o0000ooo.deviceLocale;
            o00000oo.getClass();
            String HISPj7KHQ7 = C9390o00000oo.HISPj7KHQ7(locale);
            if (!HISPj7KHQ7.equals(Wja3o2vx62)) {
                C7543eyd3OXAZgV.OyIbF7L6XB("ZendeskSettingsProvider", "No support for %s, Help Center is %s in your application settings", HISPj7KHQ7, Boolean.valueOf(oooOO0o.DxDJysLV5r()));
            }
        }
    }

    public final void eyd3OXAZgV(C9741cWbN6pumKk cwbn6pumkk) {
        ((C9416o000Oo0O) this.sdkSettingsProvider).cWbN6pumKk("support", o0ooOOo.class, new o0000OOO(this, cwbn6pumkk));
    }
}
