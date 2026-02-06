package oOOO0O0O.o0oOo0OO;

import android.text.TextPaint;
import android.text.style.ClickableSpan;
import com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.PermissionActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oOo0OO.cWbN6pumKk  reason: case insensitive filesystem */
public final class C6354cWbN6pumKk extends ClickableSpan {
    public final /* synthetic */ ParentBaseActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C6354cWbN6pumKk(ParentBaseActivity parentBaseActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = parentBaseActivity;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x004b, code lost:
        r2 = r2.getPrivacy_policy_url();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void onClick(android.view.View r2) {
        /*
            r1 = this;
            int r0 = r1.o0000OO0
            switch(r0) {
                case 0: goto L_0x0035;
                case 1: goto L_0x000b;
                default: goto L_0x0005;
            }
        L_0x0005:
            java.lang.String r0 = "widget"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            return
        L_0x000b:
            java.lang.String r0 = "widget"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            r2 = 1
            r2 = r2 & r2
            com.grow.common.utilities.ads.AdModuleController$Companion r0 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r0 = r0.with()
            r0.setControlOnPreventOpenAdForSystemDialogAndShare(r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r2 = oOOO0O0O.o.eyd3OXAZgV.eyd3OXAZgV()
            if (r2 == 0) goto L_0x002c
            java.lang.String r2 = r2.getTerms_condition_url()
            if (r2 == 0) goto L_0x002c
            android.net.Uri r2 = android.net.Uri.parse(r2)
            goto L_0x002d
        L_0x002c:
            r2 = 0
        L_0x002d:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity r0 = r1.o0000OO
            com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity r0 = (com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity) r0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO00o(r0, r2)
            return
        L_0x0035:
            java.lang.String r0 = "widget"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            r2 = 1
            r2 = r2 & r2
            com.grow.common.utilities.ads.AdModuleController$Companion r0 = com.grow.common.utilities.ads.AdModuleController.Companion
            com.grow.common.utilities.ads.AdModuleController r0 = r0.with()
            r0.setControlOnPreventOpenAdForSystemDialogAndShare(r2)
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.model.RCCommonDetailsModel r2 = oOOO0O0O.o.eyd3OXAZgV.eyd3OXAZgV()
            if (r2 == 0) goto L_0x0056
            java.lang.String r2 = r2.getPrivacy_policy_url()
            if (r2 == 0) goto L_0x0056
            android.net.Uri r2 = android.net.Uri.parse(r2)
            goto L_0x0057
        L_0x0056:
            r2 = 0
        L_0x0057:
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity r0 = r1.o0000OO
            com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity r0 = (com.grow.common.utilities.feedback.presentation.feedback.view.activity.FeedBackActivity) r0
            com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7.OooO00o(r0, r2)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: oOOO0O0O.o0oOo0OO.C6354cWbN6pumKk.onClick(android.view.View):void");
    }

    public final void updateDrawState(TextPaint textPaint) {
        switch (this.o0000OO0) {
            case 0:
                C8255OooO0o0.OooOOO0(textPaint, "ds");
                super.updateDrawState(textPaint);
                textPaint.setColor(((FeedBackActivity) this.o0000OO).getColor(R.color.feedback_tittle));
                textPaint.setUnderlineText(true);
                return;
            case 1:
                C8255OooO0o0.OooOOO0(textPaint, "ds");
                super.updateDrawState(textPaint);
                textPaint.setColor(((FeedBackActivity) this.o0000OO).getColor(R.color.feedback_tittle));
                textPaint.setUnderlineText(true);
                return;
            default:
                C8255OooO0o0.OooOOO0(textPaint, "ds");
                super.updateDrawState(textPaint);
                textPaint.setUnderlineText(false);
                textPaint.setColor(C3607eyd3OXAZgV.OooOo0(R.color.app_color, (PermissionActivity) this.o0000OO));
                textPaint.bgColor = 0;
                return;
        }
    }
}
