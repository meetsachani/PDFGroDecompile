package oOOO0O0O.o0oooOoO;

import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import oOOO0O0O.o0oo0OoO.C6600OooOo00;

/* renamed from: oOOO0O0O.o0oooOoO.Oooo0OO  reason: case insensitive filesystem */
public final class C7072Oooo0OO implements Runnable {
    public final /* synthetic */ SplashActivity o0000OO0;

    public C7072Oooo0OO(SplashActivity splashActivity) {
        this.o0000OO0 = splashActivity;
    }

    public final void run() {
        SplashActivity splashActivity = this.o0000OO0;
        if (splashActivity.currentProgress < 100) {
            splashActivity.currentProgress = splashActivity.currentProgress + 1;
            splashActivity.handler.postDelayed(this, (long) splashActivity.progressUpdateInterval);
            return;
        }
        splashActivity.runOnUiThread(new C6600OooOo00((Object) splashActivity, 11));
    }
}
