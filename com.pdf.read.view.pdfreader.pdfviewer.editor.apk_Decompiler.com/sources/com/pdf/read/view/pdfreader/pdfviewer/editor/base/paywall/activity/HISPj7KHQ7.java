package com.pdf.read.view.pdfreader.pdfviewer.editor.base.paywall.activity;

import com.pdf.read.view.pdfreader.pdfviewer.editor.base.BaseApplication;
import kotlin.Unit;
import kotlin.jvm.functions.Function1;
import kotlinx.coroutines.CoroutineStart;
import oOOO0O0O.o0oOoOO0.C6375HISPj7KHQ7;
import oOOO0O0O.o0ooooo0.C7145Wja3o2vx62;
import oOOO0O0O.oOo00OoO.C9869SJowARcXwM;
import oOOO0O0O.oOo00OoO.C9872eyd3OXAZgV;

public final /* synthetic */ class HISPj7KHQ7 implements Function1 {
    public final /* synthetic */ PaywallActivity o0000OO0;

    public /* synthetic */ HISPj7KHQ7(PaywallActivity paywallActivity) {
        this.o0000OO0 = paywallActivity;
    }

    public final Object invoke(Object obj) {
        C7145Wja3o2vx62 subscriptionCallback;
        C7145Wja3o2vx62 subscriptionCallback2;
        boolean booleanValue = ((Boolean) obj).booleanValue();
        int i = PaywallActivity.o0000OOO;
        PaywallActivity paywallActivity = this.o0000OO0;
        if (booleanValue) {
            kotlinx.coroutines.HISPj7KHQ7.SJowARcXwM(C6375HISPj7KHQ7.HISPj7KHQ7(), (C9869SJowARcXwM) null, (CoroutineStart) null, new PaywallActivity$launchPaywallForPurchase$1$1(paywallActivity, (C9872eyd3OXAZgV<? super PaywallActivity$launchPaywallForPurchase$1$1>) null), 3);
            BaseApplication OooOOO0 = paywallActivity.OooOOO0();
            if (!(OooOOO0 == null || (subscriptionCallback2 = OooOOO0.getSubscriptionCallback()) == null)) {
                subscriptionCallback2.onSuccess();
            }
        } else {
            BaseApplication OooOOO02 = paywallActivity.OooOOO0();
            if (!(OooOOO02 == null || (subscriptionCallback = OooOOO02.getSubscriptionCallback()) == null)) {
                subscriptionCallback.onFailed();
            }
        }
        return Unit.INSTANCE;
    }
}
