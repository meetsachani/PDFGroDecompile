package oOOO0O0O.oOOOOooO;

import java.util.Locale;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOO0OO0O.Wja3o2vx62;
import oOOO0O0O.oOOOOoo.C9390o00000oo;
import oOOO0O0O.oOo000Oo.C9736BsUTWEAMAI;
import oOOO0O0O.oOo000Oo.C9740Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.support.AttachmentType;

/* renamed from: oOOO0O0O.oOOOOooO.o00000oo  reason: case insensitive filesystem */
public final class C9527o00000oo {
    private final OooOO0 helpCenterService;
    private final C9390o00000oo localeConverter;

    public C9527o00000oo(OooOO0 oooOO0, C9390o00000oo o00000oo) {
        this.helpCenterService = oooOO0;
        this.localeConverter = o00000oo;
    }

    public final void HISPj7KHQ7(Long l, Locale locale, C9525o00000o0 o00000o0) {
        this.localeConverter.getClass();
        String HISPj7KHQ7 = C9390o00000oo.HISPj7KHQ7(locale);
        this.helpCenterService.Wja3o2vx62(HISPj7KHQ7, l, "users").Oooo000(new C9736BsUTWEAMAI(o00000o0, new Wja3o2vx62(10)));
    }

    public final void Wja3o2vx62(Locale locale, Long l, AttachmentType attachmentType, C9741cWbN6pumKk cwbn6pumkk) {
        if (attachmentType == null) {
            C7543eyd3OXAZgV.DxDJysLV5r("ZendeskHelpCenterService", "getAttachments() was called with null attachment type", new Object[0]);
            if (cwbn6pumkk != null) {
                cwbn6pumkk.HISPj7KHQ7(new C9740Wja3o2vx62("getAttachments() was called with null attachment type"));
                return;
            }
            return;
        }
        this.localeConverter.getClass();
        this.helpCenterService.eyd3OXAZgV(C9390o00000oo.HISPj7KHQ7(locale), l, attachmentType.getAttachmentType()).Oooo000(new C9736BsUTWEAMAI(cwbn6pumkk, new Wja3o2vx62(11)));
    }

    public final void eyd3OXAZgV(Long l, Locale locale, C9483OooOoO0 oooOoO0, C9525o00000o0 o00000o0) {
        OooOO0 oooOO0 = this.helpCenterService;
        this.localeConverter.getClass();
        oooOO0.HISPj7KHQ7(l, C9390o00000oo.HISPj7KHQ7(locale), oooOoO0).Oooo000(new C9736BsUTWEAMAI(o00000o0));
    }
}
