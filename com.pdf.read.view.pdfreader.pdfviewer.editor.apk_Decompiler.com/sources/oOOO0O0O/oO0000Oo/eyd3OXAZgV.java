package oOOO0O0O.oO0000Oo;

import android.os.Bundle;
import android.view.View;
import com.pdf.read.view.pdfreader.pdfviewer.editor.R;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity.PaywallActivity;
import com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.extentions.HISPj7KHQ7;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.Oooo000.OooOo00;
import oOOO0O0O.o0O000oo.C3607eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final /* synthetic */ class eyd3OXAZgV implements Function1 {
    public final /* synthetic */ PaywallActivity o0000OO;
    public final /* synthetic */ int o0000OO0;

    public /* synthetic */ eyd3OXAZgV(PaywallActivity paywallActivity, int i) {
        this.o0000OO0 = i;
        this.o0000OO = paywallActivity;
    }

    public final Object invoke(Object obj) {
        PaywallActivity paywallActivity = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                int i = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((OooOo00) obj, "$this$addCallback");
                HISPj7KHQ7.OooO0o((Bundle) null, C3607eyd3OXAZgV.OooOo0o(R.string.event_key_paywall_c_, paywallActivity).concat(C3607eyd3OXAZgV.OooOo0o(R.string.event_key_close, paywallActivity)));
                paywallActivity.finish();
                return Unit.INSTANCE;
            case 1:
                int i2 = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                paywallActivity.getOnBackPressedDispatcher().OyIbF7L6XB();
                return Unit.INSTANCE;
            case 2:
                return PaywallActivity.OooO0o0(paywallActivity, (View) obj);
            default:
                int i3 = PaywallActivity.o0000OOO;
                C8255OooO0o0.OooOOO0((View) obj, "it");
                if (!HISPj7KHQ7.OyIbF7L6XB(paywallActivity)) {
                    String string = paywallActivity.getString(R.string.paywall_no_internet);
                    C8255OooO0o0.OooOO0o(string, "getString(...)");
                    com.pdf.read.view.pdfreader.pdfviewer.editor.base.utils.helpers.HISPj7KHQ7.OooO0Oo(paywallActivity, string);
                    return Unit.INSTANCE;
                }
                paywallActivity.OooOOOo(new Wja3o2vx62(paywallActivity, 1));
                return Unit.INSTANCE;
        }
    }
}
