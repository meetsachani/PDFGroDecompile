package oOOO0O0O.o0oooOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.AppScanningActivity;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;

/* renamed from: oOOO0O0O.o0oooOoO.eyd3OXAZgV  reason: case insensitive filesystem */
public final class C7079eyd3OXAZgV implements Runnable {
    public final /* synthetic */ AppScanningActivity o0000OO0;

    public C7079eyd3OXAZgV(AppScanningActivity appScanningActivity) {
        this.o0000OO0 = appScanningActivity;
    }

    public final void run() {
        AppScanningActivity appScanningActivity = this.o0000OO0;
        if (appScanningActivity.currentProgress < 100) {
            appScanningActivity.currentProgress = appScanningActivity.currentProgress + 1;
            appScanningActivity.runOnUiThread(new C6600OooOo00((Object) appScanningActivity, 7));
            appScanningActivity.handler.postDelayed(this, appScanningActivity.progressUpdateInterval);
            return;
        }
        AppScanningActivity.OooOO0(appScanningActivity);
    }
}
