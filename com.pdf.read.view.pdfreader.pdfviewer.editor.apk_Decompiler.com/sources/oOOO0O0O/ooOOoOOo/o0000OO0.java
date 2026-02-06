package oOOO0O0O.oOOOOooO;

import java.util.HashMap;
import java.util.Locale;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO00ooOO.C7545DxDJysLV5r;
import oOOO0O0O.oO00ooOO.C7548eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9319OooO;
import oOOO0O0O.oOOOOoo.C9350Oooo;
import oOOO0O0O.oOOOOoo.o00000O;
import zendesk.core.BlipsGroup;
import zendesk.support.Article;

public final class o0000OO0 implements C9506OoooOoO {
    private C9319OooO blipsProvider;
    private Locale locale;

    public o0000OO0(C9319OooO oooO, Locale locale2) {
        this.blipsProvider = oooO;
        this.locale = locale2;
    }

    public final void HISPj7KHQ7(Article article) {
        if (article != null) {
            String htmlUrl = article.getHtmlUrl();
            String title = article.getTitle();
            if (C7545DxDJysLV5r.Wja3o2vx62(htmlUrl, title)) {
                HashMap OooO0oo = C3038OoooO.OooO0oo("code", "java");
                ((o00000O) this.blipsProvider).DxDJysLV5r(new C9350Oooo(htmlUrl, C7548eyd3OXAZgV.Wja3o2vx62(this.locale), title, OooO0oo), BlipsGroup.PATHFINDER);
            }
        }
    }
}
