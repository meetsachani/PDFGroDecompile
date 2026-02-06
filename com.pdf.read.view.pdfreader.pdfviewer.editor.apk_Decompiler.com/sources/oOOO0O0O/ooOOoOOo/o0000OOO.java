package oOOO0O0O.oOOOOooO;

import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9372Ooooo0o;
import oOOO0O0O.oOOOOoo.C9416o000Oo0O;
import oOOO0O0O.oOo000Oo.C9738HISPj7KHQ7;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.core.AuthenticationType;

public final class o0000OOO extends C9741cWbN6pumKk {
    public final /* synthetic */ C9528o0000OOo HISPj7KHQ7;
    private final C9741cWbN6pumKk callback;

    public o0000OOO(C9528o0000OOo o0000ooo, C9741cWbN6pumKk cwbn6pumkk) {
        this.HISPj7KHQ7 = o0000ooo;
        this.callback = cwbn6pumkk;
    }

    public final void HISPj7KHQ7(C9738HISPj7KHQ7 hISPj7KHQ7) {
        if (this.callback != null) {
            C7543eyd3OXAZgV.Wja3o2vx62("ZendeskSettingsProvider", "Returning default Support Settings.", new Object[0]);
            this.callback.Wja3o2vx62(new C9538o0ooOO0(o0ooOOo.HISPj7KHQ7(), C9474OooOO0o.HISPj7KHQ7(), (AuthenticationType) null));
        }
    }

    public final void Wja3o2vx62(Object obj) {
        C9741cWbN6pumKk cwbn6pumkk = this.callback;
        C9528o0000OOo o0000ooo = this.HISPj7KHQ7;
        ((C9416o000Oo0O) o0000ooo.sdkSettingsProvider).cWbN6pumKk("help_center", C9474OooOO0o.class, new o0000OO(o0000ooo, cwbn6pumkk, (C9372Ooooo0o) obj));
    }
}
