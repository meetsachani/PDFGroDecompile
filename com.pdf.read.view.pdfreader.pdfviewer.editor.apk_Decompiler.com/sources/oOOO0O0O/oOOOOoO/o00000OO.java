package oOOO0O0O.oOOOOoo;

import java.util.Date;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;

public final class o00000OO implements C9347OooOoo0 {
    public static final C9331OooOOO HISPj7KHQ7 = new C9331OooOOO(new C9327OooO0oo());
    public static final C9345OooOoOO Wja3o2vx62 = new C9345OooOoOO(new Date(0));
    private final C9374OooooOO settingsStorage;

    public o00000OO(C9374OooooOO oooooOO) {
        this.settingsStorage = oooooOO;
    }

    public final C9331OooOOO HISPj7KHQ7() {
        C9331OooOOO oooOOO = (C9331OooOOO) ((C9417o000Oo0o) this.settingsStorage).eyd3OXAZgV(C9331OooOOO.class, "blips");
        if (oooOOO != null) {
            return oooOOO;
        }
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskCoreSettingsStorage", "Unable to load blips settings, returning defaults.", new Object[0]);
        return HISPj7KHQ7;
    }

    public final C9345OooOoOO Wja3o2vx62() {
        C9345OooOoOO oooOoOO = (C9345OooOoOO) ((C9417o000Oo0o) this.settingsStorage).eyd3OXAZgV(C9345OooOoOO.class, "core");
        if (oooOoOO != null) {
            return oooOoOO;
        }
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskCoreSettingsStorage", "Unable to load Core SDK Settings, returning default settings.", new Object[0]);
        return Wja3o2vx62;
    }
}
