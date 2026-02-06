package zendesk.support.request;

import android.text.style.URLSpan;
import android.view.View;
import oOOO0O0O.oOOOOooO.o00000O;
import zendesk.commonui.i;

class DocumentRenderer$ZendeskUrlSpan extends URLSpan {
    private final o00000O deepLinkHelper;
    private final i uiConfig;

    public final void onClick(View view) {
        if (!this.deepLinkHelper.HISPj7KHQ7(getURL(), this.uiConfig, view.getContext())) {
            super.onClick(view);
        }
    }
}
