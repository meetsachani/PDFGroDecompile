package oOOO0O0O.o0ooooO0;

import android.app.Activity;
import com.grow.common.utilities.ads.AdModuleController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.extantion.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import oOOO0O0O.o0oo0OOO.Oooo0;
import oOOO0O0O.oO0000o.C7190Wja3o2vx62;

/* renamed from: oOOO0O0O.o0ooooO0.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C7140HISPj7KHQ7 implements Function0 {
    public final /* synthetic */ Activity o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Function0 o0000OOO;

    public /* synthetic */ C7140HISPj7KHQ7(Activity activity, Function0 function0) {
        this.o0000OO0 = 3;
        this.o0000OOO = function0;
        this.o0000OO = activity;
    }

    public final Object invoke() {
        switch (this.o0000OO0) {
            case 0:
                this.o0000OO.runOnUiThread(new Oooo0(this.o0000OOO, 2));
                return Unit.INSTANCE;
            case 1:
                return SplashAdController.showInterstitialAdAtOtherScreen$lambda$5(this.o0000OO, this.o0000OOO);
            case 2:
                AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                Function0 function0 = this.o0000OOO;
                Activity activity = this.o0000OO;
                C7190Wja3o2vx62 wja3o2vx62 = new C7190Wja3o2vx62(activity, new C7140HISPj7KHQ7(activity, function0));
                if (!HISPj7KHQ7.eyd3OXAZgV(activity)) {
                    wja3o2vx62 = null;
                }
                if (wja3o2vx62 != null) {
                    wja3o2vx62.show();
                }
                return Unit.INSTANCE;
            default:
                AdModuleController.Companion.with().setControlOnPreventOpenAdForSystemDialogAndShare(true);
                this.o0000OOO.invoke();
                this.o0000OO.setResult(-1);
                return Unit.INSTANCE;
        }
    }

    public /* synthetic */ C7140HISPj7KHQ7(Activity activity, Function0 function0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = activity;
        this.o0000OOO = function0;
    }
}
