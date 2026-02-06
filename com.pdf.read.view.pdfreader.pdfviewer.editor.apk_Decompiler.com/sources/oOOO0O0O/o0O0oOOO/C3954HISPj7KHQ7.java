package oOOO0O0O.o0O0ooOO;

import android.content.Context;
import com.facebook.appevents.iap.InAppPurchaseAutoLogger;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: oOOO0O0O.o0O0ooOO.HISPj7KHQ7  reason: case insensitive filesystem */
public final /* synthetic */ class C3954HISPj7KHQ7 implements Runnable {
    public final /* synthetic */ InAppPurchaseUtils.BillingClientVersion o0000OO;
    public final /* synthetic */ int o0000OO0;
    public final /* synthetic */ Context o0000OOO;

    public /* synthetic */ C3954HISPj7KHQ7(InAppPurchaseUtils.BillingClientVersion billingClientVersion, Context context, int i) {
        this.o0000OO0 = i;
        this.o0000OO = billingClientVersion;
        this.o0000OOO = context;
    }

    public final void run() {
        Class<InAppPurchaseAutoLogger> cls = InAppPurchaseAutoLogger.class;
        Context context = this.o0000OOO;
        InAppPurchaseUtils.BillingClientVersion billingClientVersion = this.o0000OO;
        switch (this.o0000OO0) {
            case 0:
                InAppPurchaseAutoLogger inAppPurchaseAutoLogger = InAppPurchaseAutoLogger.INSTANCE;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(billingClientVersion, "$billingClientVersion");
                        C8255OooO0o0.OooOOO0(context, "$context");
                        InAppPurchaseAutoLogger inAppPurchaseAutoLogger2 = InAppPurchaseAutoLogger.INSTANCE;
                        String packageName = context.getPackageName();
                        C8255OooO0o0.OooOO0o(packageName, "context.packageName");
                        inAppPurchaseAutoLogger2.HISPj7KHQ7(billingClientVersion, packageName);
                        return;
                    } catch (Throwable th) {
                        CrashShieldHandler.handleThrowable(th, cls);
                        return;
                    }
                } else {
                    return;
                }
            default:
                InAppPurchaseAutoLogger inAppPurchaseAutoLogger3 = InAppPurchaseAutoLogger.INSTANCE;
                if (!CrashShieldHandler.isObjectCrashing(cls)) {
                    try {
                        C8255OooO0o0.OooOOO0(billingClientVersion, "$billingClientVersion");
                        C8255OooO0o0.OooOOO0(context, "$context");
                        InAppPurchaseAutoLogger inAppPurchaseAutoLogger4 = InAppPurchaseAutoLogger.INSTANCE;
                        String packageName2 = context.getPackageName();
                        C8255OooO0o0.OooOO0o(packageName2, "context.packageName");
                        inAppPurchaseAutoLogger4.HISPj7KHQ7(billingClientVersion, packageName2);
                        return;
                    } catch (Throwable th2) {
                        CrashShieldHandler.handleThrowable(th2, cls);
                        return;
                    }
                } else {
                    return;
                }
        }
    }
}
