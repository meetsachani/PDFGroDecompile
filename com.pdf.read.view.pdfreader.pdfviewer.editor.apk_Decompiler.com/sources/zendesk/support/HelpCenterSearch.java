package zendesk.support;

import java.io.Serializable;
import java.util.Locale;

public class HelpCenterSearch implements Serializable, Cloneable {
    /* access modifiers changed from: private */
    public String categoryIds;
    /* access modifiers changed from: private */
    public String include;
    /* access modifiers changed from: private */
    public String labelNames;
    /* access modifiers changed from: private */
    public Locale locale;
    /* access modifiers changed from: private */
    public Integer page;
    /* access modifiers changed from: private */
    public Integer perPage;
    /* access modifiers changed from: private */
    public String query;
    /* access modifiers changed from: private */
    public String sectionIds;

    private HelpCenterSearch() {
    }

    public String getCategoryIds() {
        return this.categoryIds;
    }

    public String getInclude() {
        return this.include;
    }

    public String getLabelNames() {
        return this.labelNames;
    }

    public Locale getLocale() {
        return this.locale;
    }

    public Integer getPage() {
        return this.page;
    }

    public Integer getPerPage() {
        return this.perPage;
    }

    public String getQuery() {
        return this.query;
    }

    public String getSectionIds() {
        return this.sectionIds;
    }
}
