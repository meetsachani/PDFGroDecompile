package zendesk.support.guide;

import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import oOOO0O0O.oOOOOooo.C9549cWbN6pumKk;
import zendesk.commonui.i;

public class HelpCenterUiConfig implements i {
    /* access modifiers changed from: private */
    public final boolean addListPaddingBottom;
    /* access modifiers changed from: private */
    public final List<Long> categoryIds;
    /* access modifiers changed from: private */
    public final boolean collapseCategories;
    /* access modifiers changed from: private */
    public final boolean contactUsButtonVisibility;
    private final boolean deflectionEnabled;
    /* access modifiers changed from: private */
    public final String[] labelNames;
    /* access modifiers changed from: private */
    public final List<Long> sectionIds;
    /* access modifiers changed from: private */
    public final boolean showConversationsMenuButton;
    private List<i> uiConfigs;

    private HelpCenterUiConfig(C9549cWbN6pumKk cwbn6pumkk) {
        this.categoryIds = cwbn6pumkk.categoryIds;
        this.sectionIds = cwbn6pumkk.sectionIds;
        this.labelNames = cwbn6pumkk.labelNames;
        boolean DxDJysLV5r = cwbn6pumkk.contactUsButtonVisible;
        this.contactUsButtonVisibility = DxDJysLV5r;
        this.addListPaddingBottom = DxDJysLV5r;
        this.collapseCategories = cwbn6pumkk.collapseCategories;
        this.showConversationsMenuButton = cwbn6pumkk.showConversationsMenuButton;
        this.uiConfigs = cwbn6pumkk.uiConfigs;
        this.deflectionEnabled = cwbn6pumkk.deflectionEnabled;
    }

    public List<Long> getCategoryIds() {
        return this.categoryIds;
    }

    public String[] getLabelNames() {
        return this.labelNames;
    }

    public List<Long> getSectionIds() {
        return this.sectionIds;
    }

    public List<i> getUiConfigs() {
        return C9462HISPj7KHQ7.HISPj7KHQ7(this.uiConfigs, this);
    }

    public boolean isCollapseCategories() {
        return this.collapseCategories;
    }

    public boolean isContactUsButtonVisible() {
        return this.contactUsButtonVisibility;
    }

    public boolean isDeflectionEnabled() {
        return this.deflectionEnabled;
    }

    public boolean isShowConversationsMenuButton() {
        return this.showConversationsMenuButton;
    }
}
