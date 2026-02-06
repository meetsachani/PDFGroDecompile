package oOOO0O0O.o0oooOoO;

import androidx.activity.result.ActivityResult;
import com.pdf.read.view.pdfreader.pdfviewer.editor.activities.SplashActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import oOOO0O0O.Oooo0.HISPj7KHQ7;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0oooOoO.Oooo0O0  reason: case insensitive filesystem */
public final /* synthetic */ class C7071Oooo0O0 implements HISPj7KHQ7 {
    public final /* synthetic */ SplashActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ C7071Oooo0O0(SplashActivity splashActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = splashActivity;
    }

    public final void HISPj7KHQ7(Object obj) {
        ActivityResult activityResult = (ActivityResult) obj;
        switch (this.o0000OO0) {
            case 0:
                int i = SplashActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                int eyd3OXAZgV = activityResult.eyd3OXAZgV();
                SplashActivity splashActivity = this.o0000OO;
                if (eyd3OXAZgV == -1 || PreferenceHolder.INSTANCE.isSubscribed(splashActivity)) {
                    splashActivity.OooOOO();
                    return;
                }
                Oooo0 oooo0 = new Oooo0(splashActivity, 3);
                splashActivity.getClass();
                SplashAdController.showSplashInterstitialAd$default(SplashAdController.INSTANCE, splashActivity, true, (String) null, oooo0, 4, (Object) null);
                return;
            default:
                int i2 = SplashActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(activityResult, "result");
                this.o0000OO.OooOOOO();
                return;
        }
    }
}
