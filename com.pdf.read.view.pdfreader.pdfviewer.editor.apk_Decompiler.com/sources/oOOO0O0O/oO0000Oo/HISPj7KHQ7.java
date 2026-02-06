package oOOO0O0O.oO0000Oo;

import android.view.View;
import com.grow.common.utilities.subscription_module.model.PaywallAllDataModel;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.oO000.OooO0O0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ PaywallAllDataModel.PaywallDetailsModel o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ PaywallActivity o0000OOO;

    public /* synthetic */ HISPj7KHQ7(PaywallAllDataModel.PaywallDetailsModel paywallDetailsModel, PaywallActivity paywallActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = paywallDetailsModel;
        this.o0000OOO = paywallActivity;
    }

    public final Object invoke(Object obj) {
        PaywallActivity paywallActivity = this.o0000OOO;
        PaywallAllDataModel.PaywallDetailsModel paywallDetailsModel = this.o0000OO;
        View view = (View) obj;
        switch (this.o0000OO0) {
            case 0:
                int i = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                if (paywallDetailsModel.getMainPaywall().getPrivacyPolicyUrl().length() == 0) {
                    return Unit.INSTANCE;
                }
                OooO0O0.eyd3OXAZgV(paywallActivity, paywallDetailsModel.getMainPaywall().getPrivacyPolicyUrl());
                return Unit.INSTANCE;
            default:
                int i2 = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0(view, "it");
                if (paywallDetailsModel.getMainPaywall().getTermsUrl().length() == 0) {
                    return Unit.INSTANCE;
                }
                OooO0O0.eyd3OXAZgV(paywallActivity, paywallDetailsModel.getMainPaywall().getTermsUrl());
                return Unit.INSTANCE;
        }
    }
}
