package oOOO0O0O.oOOOOooo;

import android.content.Context;
import android.content.Intent;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import oOOO0O0O.oOOOOoo0.C9462HISPj7KHQ7;
import zendesk.commonui.i;
import zendesk.support.guide.HelpCenterActivity;
import zendesk.support.guide.HelpCenterUiConfig;

/* renamed from: oOOO0O0O.oOOOOooo.cWbN6pumKk  reason: case insensitive filesystem */
public final class C9549cWbN6pumKk {
    private boolean addListPaddingBottom = true;
    /* access modifiers changed from: private */
    public List<Long> categoryIds = Collections.emptyList();
    /* access modifiers changed from: private */
    public boolean collapseCategories = false;
    /* access modifiers changed from: private */
    public boolean contactUsButtonVisible = true;
    /* access modifiers changed from: private */
    public boolean deflectionEnabled = true;
    /* access modifiers changed from: private */
    public String[] labelNames = new String[0];
    /* access modifiers changed from: private */
    public List<Long> sectionIds = Collections.emptyList();
    /* access modifiers changed from: private */
    public boolean showConversationsMenuButton = true;
    /* access modifiers changed from: private */
    public List<i> uiConfigs = new ArrayList();

    public final void OooO00o() {
        this.contactUsButtonVisible = false;
    }

    public final void OooO0O0() {
        this.showConversationsMenuButton = false;
    }

    public final void OyIbF7L6XB(Context context, i... iVarArr) {
        List<i> asList = Arrays.asList(iVarArr);
        this.uiConfigs = asList;
        HelpCenterUiConfig helpCenterUiConfig = (HelpCenterUiConfig) C9462HISPj7KHQ7.eyd3OXAZgV(HelpCenterUiConfig.class, asList);
        if (helpCenterUiConfig != null) {
            this.contactUsButtonVisible = helpCenterUiConfig.contactUsButtonVisibility;
            this.categoryIds = helpCenterUiConfig.categoryIds;
            this.sectionIds = helpCenterUiConfig.sectionIds;
            this.collapseCategories = helpCenterUiConfig.collapseCategories;
            this.addListPaddingBottom = helpCenterUiConfig.addListPaddingBottom;
            this.labelNames = helpCenterUiConfig.labelNames;
            this.showConversationsMenuButton = helpCenterUiConfig.showConversationsMenuButton;
        }
        Intent intent = new Intent(context, HelpCenterActivity.class);
        C9462HISPj7KHQ7.BsUTWEAMAI(intent, new HelpCenterUiConfig(this));
        context.startActivity(intent);
    }
}
