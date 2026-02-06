package oOOO0O0O.oOOOOooO;

import android.content.Context;
import android.content.Intent;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import oOOO0O0O.OooOO0.C0421OooOooO;
import oOOO0O0O.oO00ooO.C7543eyd3OXAZgV;
import oOOO0O0O.oOOOOoo.C9381R7N8DF4OVS;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import oOOO0O0O.oOOOo00.C5679OooOOOo;
import zendesk.commonui.i;
import zendesk.support.guide.HISPj7KHQ7;
import zendesk.support.guide.ViewArticleActivity;
import zendesk.support.requestlist.RequestListActivity;

/* renamed from: oOOO0O0O.oOOOOooO.OooO0o0  reason: case insensitive filesystem */
public final class C9471OooO0o0 implements C9381R7N8DF4OVS {
    public final /* synthetic */ int HISPj7KHQ7;

    public /* synthetic */ C9471OooO0o0(int i) {
        this.HISPj7KHQ7 = i;
    }

    public final boolean HISPj7KHQ7(String str) {
        switch (this.HISPj7KHQ7) {
            case 0:
                return str.equals("request_view_conversation");
            default:
                return str.equals("help_center_view_article");
        }
    }

    public final void Wja3o2vx62(Map map, Context context) {
        switch (this.HISPj7KHQ7) {
            case 0:
                C0421OooOooO oooOooO = new C0421OooOooO(context);
                if (map != null) {
                    for (Intent HISPj7KHQ72 : (List) map.get("back_stack_activities")) {
                        oooOooO.HISPj7KHQ7(HISPj7KHQ72);
                    }
                }
                int i = RequestListActivity.o0000oO0;
                oooOooO.HISPj7KHQ7(new C5679OooOOOo().Wja3o2vx62(context, Arrays.asList(new i[0])));
                if (map != null) {
                    oooOooO.HISPj7KHQ7((Intent) map.get("request_ui_config"));
                }
                oooOooO.DxDJysLV5r();
                return;
            default:
                if (map == null) {
                    C7543eyd3OXAZgV.OyIbF7L6XB("ViewArticleActionHandle", "Property map is null, cannot open article.", new Object[0]);
                    return;
                }
                long longValue = ((Long) map.get("help_center_article_id")).longValue();
                i DxDJysLV5r = C9462HISPj7KHQ7.DxDJysLV5r(map);
                List<i> uiConfigs = DxDJysLV5r != null ? DxDJysLV5r.getUiConfigs() : Collections.emptyList();
                int i2 = ViewArticleActivity.o0000oOo;
                new HISPj7KHQ7(longValue).cWbN6pumKk(context, uiConfigs);
                return;
        }
    }
}
