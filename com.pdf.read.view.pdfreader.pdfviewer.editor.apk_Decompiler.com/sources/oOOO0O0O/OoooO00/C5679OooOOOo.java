package oOOO0O0O.oOOOo00;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;
import zendesk.support.requestlist.RequestListActivity;
import zendesk.support.requestlist.RequestListUiConfig;

/* renamed from: oOOO0O0O.oOOOo00.OooOOOo  reason: case insensitive filesystem */
public final class C5679OooOOOo {
    /* access modifiers changed from: private */
    public List<i> uiConfigs = new ArrayList();

    public final Intent Wja3o2vx62(Context context, List list) {
        this.uiConfigs = list;
        RequestListUiConfig requestListUiConfig = new RequestListUiConfig(this);
        Intent intent = new Intent(context, RequestListActivity.class);
        C9462HISPj7KHQ7.BsUTWEAMAI(intent, requestListUiConfig);
        return intent;
    }
}
