package oOOO0O0O.o0O0ooOO;

import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7;
import com.facebook.appevents.iap.InAppPurchaseUtils;

/* renamed from: oOOO0O0O.o0O0ooOO.eyd3OXAZgV  reason: case insensitive filesystem */
public final /* synthetic */ class C3956eyd3OXAZgV implements Runnable {
    public final /* synthetic */ InAppPurchaseBillingClientWrapperV5V7 o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ InAppPurchaseUtils.IAPProductType o0000OOO;
    public final /* synthetic */ Runnable o0000OOo;

    public /* synthetic */ C3956eyd3OXAZgV(InAppPurchaseBillingClientWrapperV5V7 inAppPurchaseBillingClientWrapperV5V7, InAppPurchaseUtils.IAPProductType iAPProductType, Runnable runnable, int i) {
        this.o0000OO0 = i;
        this.o0000OO = inAppPurchaseBillingClientWrapperV5V7;
        this.o0000OOO = iAPProductType;
        this.o0000OOo = runnable;
    }

    public final void run() {
        switch (this.o0000OO0) {
            case 0:
                InAppPurchaseBillingClientWrapperV5V7.HISPj7KHQ7(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
            default:
                InAppPurchaseBillingClientWrapperV5V7.eyd3OXAZgV(this.o0000OO, this.o0000OOO, this.o0000OOo);
                return;
        }
    }
}
