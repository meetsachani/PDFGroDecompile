package oOOO0O0O.oOOOOooO;

import java.util.Locale;
import oOOO0O0O.o0O0o00o.Wja3o2vx62;
import oOOO0O0O.o0O0o00o.eyd3OXAZgV;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7548eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.o00000;
import oOOO0O0O.oOo000Oo.C9740Wja3o2vx62;
import oOOO0O0O.oOo000Oo.C9741cWbN6pumKk;
import zendesk.support.Article;
import zendesk.support.AttachmentType;
import zendesk.support.Support;

/* renamed from: oOOO0O0O.oOOOOooO.o00000oO  reason: case insensitive filesystem */
public final class C9526o00000oO implements C9473OooO0oo {
    private final C9506OoooOoO blipsProvider;
    /* access modifiers changed from: private */
    public final C9527o00000oo helpCenterService;
    /* access modifiers changed from: private */
    public final OooOO0O helpCenterSessionCache;
    private final C9539o0ooOoO settingsProvider;
    private final C9530o0000Oo0 zendeskTracker;

    public C9526o00000oO(C9539o0ooOoO o0ooooo, C9506OoooOoO ooooOoO, C9527o00000oo o00000oo, OooOO0O oooOO0O, C9530o0000Oo0 o0000oo0) {
        this.settingsProvider = o0ooooo;
        this.blipsProvider = ooooOoO;
        this.helpCenterService = o00000oo;
        this.helpCenterSessionCache = oooOO0O;
        this.zendeskTracker = o0000oo0;
    }

    public static Locale BsUTWEAMAI(C9538o0ooOO0 o0oooo0) {
        Support support = Support.INSTANCE;
        if (support.getHelpCenterLocaleOverride() != null) {
            return support.getHelpCenterLocaleOverride();
        }
        String eyd3OXAZgV = o0oooo0 != null ? o0oooo0.eyd3OXAZgV() : "";
        return C7545DxDJysLV5r.eyd3OXAZgV(eyd3OXAZgV) ? Locale.getDefault() : C7548eyd3OXAZgV.HISPj7KHQ7(eyd3OXAZgV);
    }

    public static boolean R7N8DF4OVS(C9741cWbN6pumKk cwbn6pumkk, Object... objArr) {
        boolean z = true;
        for (Object obj : objArr) {
            if (obj == null) {
                z = false;
            }
        }
        if (z) {
            return false;
        }
        C7543eyd3OXAZgV.DxDJysLV5r("ZendeskHelpCenterProvider", "One or more provided parameters are null.", new Object[0]);
        if (cwbn6pumkk != null) {
            cwbn6pumkk.HISPj7KHQ7(new C9740Wja3o2vx62("One or more provided parameters are null."));
        }
        return true;
    }

    public static boolean cWbN6pumKk(C9741cWbN6pumKk cwbn6pumkk, C9538o0ooOO0 o0oooo0) {
        if (!o0oooo0.R7N8DF4OVS()) {
            C7543eyd3OXAZgV.DxDJysLV5r("ZendeskHelpCenterProvider", "Help Center settings are null. Can not continue with the call", new Object[0]);
            if (cwbn6pumkk != null) {
                cwbn6pumkk.HISPj7KHQ7(new C9740Wja3o2vx62("Help Center settings are null. Can not continue with the call"));
            }
            return true;
        } else if (o0oooo0.OyIbF7L6XB()) {
            return false;
        } else {
            C7543eyd3OXAZgV.DxDJysLV5r("ZendeskHelpCenterProvider", "Help Center is disabled in your app's settings. Can not continue with the call", new Object[0]);
            if (cwbn6pumkk != null) {
                cwbn6pumkk.HISPj7KHQ7(new C9740Wja3o2vx62("Help Center is disabled in your app's settings. Can not continue with the call"));
            }
            return true;
        }
    }

    public final void DxDJysLV5r(Long l, AttachmentType attachmentType, C9741cWbN6pumKk cwbn6pumkk) {
        if (!R7N8DF4OVS(cwbn6pumkk, l, attachmentType)) {
            ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(new C9524o00000Oo(this, cwbn6pumkk, cwbn6pumkk, l, attachmentType, 0));
        }
    }

    public final void SJowARcXwM(Article article, Locale locale, o00000 o00000) {
        if (!R7N8DF4OVS(o00000, article)) {
            ((C9520Wja3o2vx62) this.zendeskTracker).getClass();
            C7543eyd3OXAZgV.Wja3o2vx62("AnswersTracker", "helpCenterArticleViewed", new Object[0]);
            Wja3o2vx62.HISPj7KHQ7().OooO0OO(new eyd3OXAZgV("help-center-article-viewed"));
            ((o0000OO0) this.blipsProvider).HISPj7KHQ7(article);
            ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(new C9524o00000Oo(this, o00000, o00000, article, locale, 1));
        }
    }

    public final void eyd3OXAZgV(Long l, zendesk.support.guide.Wja3o2vx62 wja3o2vx62) {
        if (!R7N8DF4OVS(wja3o2vx62, l)) {
            ((C9528o0000OOo) this.settingsProvider).eyd3OXAZgV(new C9532o0000Ooo(this, wja3o2vx62, wja3o2vx62, l));
        }
    }
}
