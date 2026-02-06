package oOOO0O0O.o0oooo0O;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.activity.ParentBaseActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;

/* renamed from: oOOO0O0O.o0oooo0O.R7N8DF4OVS  reason: case insensitive filesystem */
public final /* synthetic */ class C7133R7N8DF4OVS implements Runnable {
    public final /* synthetic */ ParentBaseActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7133R7N8DF4OVS(ParentBaseActivity parentBaseActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = parentBaseActivity;
    }

    public final void run() {
        ParentBaseActivity parentBaseActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = ParentBaseActivity.o0000OO;
                HISPj7KHQ7.OooO00o(true);
                int i2 = com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.HISPj7KHQ7;
                com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.HISPj7KHQ7.OooO0OO(parentBaseActivity);
                return;
            default:
                ParentBaseActivity.access$preLoadAdmobAds(parentBaseActivity);
                return;
        }
    }
}
