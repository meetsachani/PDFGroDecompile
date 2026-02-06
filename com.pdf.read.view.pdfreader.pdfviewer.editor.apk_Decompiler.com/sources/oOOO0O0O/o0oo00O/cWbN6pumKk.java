package oOOO0O0O.o0oo00o;

import com.grow.pdfpro.ui.activities.PdfViewActivity;
import com.grow.pdfpro.ui.activities.ShareImageActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.ads.auto_interstitial.SplashAdController;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class cWbN6pumKk implements Function1 {
    public final /* synthetic */ Function0 o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ cWbN6pumKk(Function0 function0, int i) {
        this.o0000OO0 = i;
        this.o0000OO = function0;
    }

    public final Object invoke(Object obj) {
        Function0 function0 = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                ((Integer) obj).intValue();
                int i = PdfViewActivity.o0000OO;
                if (function0 != null) {
                    function0.invoke();
                }
                return Unit.INSTANCE;
            case 1:
                ((Integer) obj).intValue();
                int i2 = ShareImageActivity.o0000OOO;
                function0.invoke();
                return Unit.INSTANCE;
            case 2:
                ((Integer) obj).intValue();
                function0.invoke();
                return Unit.INSTANCE;
            case 3:
                return SplashAdController.showSplashInterstitialAd$lambda$3(function0, ((Integer) obj).intValue());
            case 4:
                return SplashAdController.showSplashAppOpenAd$lambda$4(function0, ((Integer) obj).intValue());
            case 5:
                ((Boolean) obj).booleanValue();
                int i3 = PaywallActivity.o0000OOO;
                function0.invoke();
                return Unit.INSTANCE;
            default:
                C8255OooO0o0.OooOOO0(obj, "it");
                return function0.invoke();
        }
    }
}
