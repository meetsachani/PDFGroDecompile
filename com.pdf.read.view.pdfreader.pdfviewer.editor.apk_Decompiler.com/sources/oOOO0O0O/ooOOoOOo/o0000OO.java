package oOOO0O0O.oOOOOooO;

import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9372Ooooo0o;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.core.AuthenticationType;

public final class o0000OO extends C9741cWbN6pumKk {
    public final /* synthetic */ C9528o0000OOo HISPj7KHQ7;
    private final C9741cWbN6pumKk callback;
    private final C9372Ooooo0o supportSettingsPack;

    public o0000OO(C9528o0000OOo o0000ooo, C9741cWbN6pumKk cwbn6pumkk, C9372Ooooo0o ooooo0o) {
        this.HISPj7KHQ7 = o0000ooo;
        this.callback = cwbn6pumkk;
        this.supportSettingsPack = ooooo0o;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        if (this.callback != null) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskSettingsProvider", "Returning default Help Center Settings.", new Object[0]);
            this.callback.Wja3o2vx62(new C9538o0ooOO0((o0ooOOo) this.supportSettingsPack.Wja3o2vx62(), C9474OooOO0o.HISPj7KHQ7(), this.supportSettingsPack.HISPj7KHQ7().HISPj7KHQ7()));
        }
    }

    public final void Wja3o2vx62(Object obj) {
        C9372Ooooo0o ooooo0o = (C9372Ooooo0o) obj;
        C9474OooOO0o oooOO0o = (C9474OooOO0o) ooooo0o.Wja3o2vx62();
        AuthenticationType HISPj7KHQ72 = ooooo0o.HISPj7KHQ7().HISPj7KHQ7();
        C9528o0000OOo.Wja3o2vx62(this.HISPj7KHQ7, oooOO0o);
        C7543eyd3OXAZgV.Wja3o2vx62("ZendeskSettingsProvider", "Successfully retrieved Settings", new Object[0]);
        C9741cWbN6pumKk cwbn6pumkk = this.callback;
        if (cwbn6pumkk != null) {
            cwbn6pumkk.Wja3o2vx62(new C9538o0ooOO0((o0ooOOo) this.supportSettingsPack.Wja3o2vx62(), oooOO0o, HISPj7KHQ72));
        }
    }
}
