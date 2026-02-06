package zendesk.support.guide;

import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;

public class ArticleUiConfig implements i {
    private final ArticleViewModel article;
    private final long articleId;
    private final int configurationState;
    private final boolean contactUsVisible;
    private final boolean deflectionEnabled;
    private final List<i> uiConfigs;

    private ArticleUiConfig(HISPj7KHQ7 hISPj7KHQ7) {
        this.configurationState = hISPj7KHQ7.configurationState;
        this.article = hISPj7KHQ7.article;
        this.articleId = hISPj7KHQ7.articleId;
        this.contactUsVisible = hISPj7KHQ7.contactUsVisible;
        this.deflectionEnabled = hISPj7KHQ7.deflectionEnabled;
        this.uiConfigs = hISPj7KHQ7.uiConfigs;
    }

    public ArticleViewModel getArticle() {
        return this.article;
    }

    public long getArticleId() {
        return this.articleId;
    }

    public int getConfigurationState() {
        return this.configurationState;
    }

    public List<i> getUiConfigs() {
        return C9462HISPj7KHQ7.HISPj7KHQ7(this.uiConfigs, this);
    }

    public boolean isContactUsButtonVisible() {
        return this.contactUsVisible;
    }

    public boolean isDeflectionEnabled() {
        return this.deflectionEnabled;
    }
}
