package oOOO0O0O.oO0000Oo;

import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.preferences.PreferenceHolder;
import kotlin.Unit;
import kotlin.jvm.functions.Function0;

public final /* synthetic */ class Wja3o2vx62 implements Function0 {
    public final /* synthetic */ PaywallActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ Wja3o2vx62(PaywallActivity paywallActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = paywallActivity;
    }

    public final Object invoke() {
        PaywallActivity paywallActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = PaywallActivity.o0000OOO;
                paywallActivity.OooOOoo();
                return Unit.INSTANCE;
            case 1:
                int i2 = PaywallActivity.o0000OOO;
                HISPj7KHQ7.DxDJysLV5r(new Wja3o2vx62(paywallActivity, 2));
                return Unit.INSTANCE;
            case 2:
                int i3 = PaywallActivity.o0000OOO;
                if (PreferenceHolder.INSTANCE.isSubscribed(paywallActivity)) {
                    paywallActivity.OooOOOO();
                } else {
                    HISPj7KHQ7.OooO0OO(R.string.paywall_no_purchase_found, paywallActivity);
                }
                return Unit.INSTANCE;
            case 3:
                int i4 = PaywallActivity.o0000OOO;
                paywallActivity.setResult(-1);
                paywallActivity.finish();
                return Unit.INSTANCE;
            default:
                int i5 = PaywallActivity.o0000OOO;
                paywallActivity.setResult(-1);
                paywallActivity.finish();
                return Unit.INSTANCE;
        }
    }
}
