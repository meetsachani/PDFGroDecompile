package zendesk.support.guide;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;

public final class HISPj7KHQ7 {
    /* access modifiers changed from: private */
    public ArticleViewModel article;
    /* access modifiers changed from: private */
    public long articleId;
    /* access modifiers changed from: private */
    public int configurationState;
    /* access modifiers changed from: private */
    public boolean contactUsVisible = true;
    /* access modifiers changed from: private */
    public boolean deflectionEnabled = true;
    /* access modifiers changed from: private */
    public List<i> uiConfigs = new ArrayList();

    public HISPj7KHQ7(long j) {
        this.articleId = j;
        this.configurationState = 1;
    }

    public final void cWbN6pumKk(Context context, List list) {
        this.uiConfigs = list;
        ArticleUiConfig articleUiConfig = (ArticleUiConfig) C9462HISPj7KHQ7.eyd3OXAZgV(ArticleUiConfig.class, list);
        if (articleUiConfig != null) {
            this.contactUsVisible = articleUiConfig.isContactUsButtonVisible();
        }
        ArticleUiConfig articleUiConfig2 = new ArticleUiConfig(this);
        Intent intent = new Intent(context, ViewArticleActivity.class);
        C9462HISPj7KHQ7.BsUTWEAMAI(intent, articleUiConfig2);
        context.startActivity(intent);
    }
}
