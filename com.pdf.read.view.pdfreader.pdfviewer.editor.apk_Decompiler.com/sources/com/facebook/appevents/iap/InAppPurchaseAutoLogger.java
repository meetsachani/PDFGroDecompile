package com.facebook.appevents.iap;

import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4;
import com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7;
import com.facebook.appevents.iap.InAppPurchaseUtils;
import com.facebook.internal.instrument.crashshield.CrashShieldHandler;
import java.util.concurrent.atomic.AtomicBoolean;
import org.jetbrains.annotations.NotNull;

public final class InAppPurchaseAutoLogger {
    @NotNull
    public static final InAppPurchaseAutoLogger INSTANCE = new Object();
    @NotNull
    private static final AtomicBoolean failedToCreateWrapper = new AtomicBoolean(false);

    /* JADX WARNING: Code restructure failed: missing block: B:37:0x007b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final synchronized void startIapLogging(@org.jetbrains.annotations.NotNull android.content.Context r6, @org.jetbrains.annotations.NotNull com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion r7) {
        /*
            java.lang.Class<com.facebook.appevents.iap.InAppPurchaseAutoLogger> r0 = com.facebook.appevents.iap.InAppPurchaseAutoLogger.class
            monitor-enter(r0)
            java.lang.Class<com.facebook.appevents.iap.InAppPurchaseAutoLogger> r1 = com.facebook.appevents.iap.InAppPurchaseAutoLogger.class
            boolean r1 = com.facebook.internal.instrument.crashshield.CrashShieldHandler.isObjectCrashing(r1)     // Catch:{ all -> 0x0083 }
            if (r1 == 0) goto L_0x000d
            monitor-exit(r0)
            return
        L_0x000d:
            java.lang.String r1 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r1)     // Catch:{ all -> 0x0033 }
            java.lang.String r1 = "billingClientVersion"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r7, r1)     // Catch:{ all -> 0x0033 }
            java.util.concurrent.atomic.AtomicBoolean r1 = failedToCreateWrapper     // Catch:{ all -> 0x0033 }
            boolean r2 = r1.get()     // Catch:{ all -> 0x0033 }
            if (r2 == 0) goto L_0x0021
            monitor-exit(r0)
            return
        L_0x0021:
            kotlin.jvm.internal.Ref$ObjectRef r2 = new kotlin.jvm.internal.Ref$ObjectRef     // Catch:{ all -> 0x0033 }
            r2.<init>()     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r3 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V2_V4     // Catch:{ all -> 0x0033 }
            if (r7 != r3) goto L_0x0035
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4$Companion r4 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4.Companion     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV2V4 r4 = r4.getOrCreateInstance(r6)     // Catch:{ all -> 0x0033 }
            r2.element = r4     // Catch:{ all -> 0x0033 }
            goto L_0x0041
        L_0x0033:
            r6 = move-exception
            goto L_0x007c
        L_0x0035:
            com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion r4 = com.facebook.appevents.iap.InAppPurchaseUtils.BillingClientVersion.V5_V7     // Catch:{ all -> 0x0033 }
            if (r7 != r4) goto L_0x0041
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7$Companion r4 = com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7.Companion     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapperV5V7 r4 = r4.getOrCreateInstance(r6)     // Catch:{ all -> 0x0033 }
            r2.element = r4     // Catch:{ all -> 0x0033 }
        L_0x0041:
            T r4 = r2.element     // Catch:{ all -> 0x0033 }
            if (r4 != 0) goto L_0x004b
            r6 = 1
            r1.set(r6)     // Catch:{ all -> 0x0033 }
            monitor-exit(r0)
            return
        L_0x004b:
            com.facebook.internal.FeatureManager$Feature r1 = com.facebook.internal.FeatureManager.Feature.AndroidIAPSubscriptionAutoLogging     // Catch:{ all -> 0x0033 }
            boolean r1 = com.facebook.internal.FeatureManager.isEnabled(r1)     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x006b
            boolean r1 = com.facebook.appevents.integrity.ProtectedModeManager.isEnabled()     // Catch:{ all -> 0x0033 }
            if (r1 == 0) goto L_0x005b
            if (r7 != r3) goto L_0x006b
        L_0x005b:
            T r1 = r2.element     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper r1 = (com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper) r1     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseUtils$IAPProductType r3 = com.facebook.appevents.iap.InAppPurchaseUtils.IAPProductType.INAPP     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o00ooo0.HISPj7KHQ7 r4 = new oOOO0O0O.o00ooo0.HISPj7KHQ7     // Catch:{ all -> 0x0033 }
            r5 = 7
            r4.<init>(r2, r5, r7, r6)     // Catch:{ all -> 0x0033 }
            r1.queryPurchaseHistory(r3, r4)     // Catch:{ all -> 0x0033 }
            goto L_0x007a
        L_0x006b:
            T r1 = r2.element     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper r1 = (com.facebook.appevents.iap.InAppPurchaseBillingClientWrapper) r1     // Catch:{ all -> 0x0033 }
            com.facebook.appevents.iap.InAppPurchaseUtils$IAPProductType r2 = com.facebook.appevents.iap.InAppPurchaseUtils.IAPProductType.INAPP     // Catch:{ all -> 0x0033 }
            oOOO0O0O.o0O0ooOO.HISPj7KHQ7 r3 = new oOOO0O0O.o0O0ooOO.HISPj7KHQ7     // Catch:{ all -> 0x0033 }
            r4 = 0
            r3.<init>(r7, r6, r4)     // Catch:{ all -> 0x0033 }
            r1.queryPurchaseHistory(r2, r3)     // Catch:{ all -> 0x0033 }
        L_0x007a:
            monitor-exit(r0)
            return
        L_0x007c:
            java.lang.Class<com.facebook.appevents.iap.InAppPurchaseAutoLogger> r7 = com.facebook.appevents.iap.InAppPurchaseAutoLogger.class
            com.facebook.internal.instrument.crashshield.CrashShieldHandler.handleThrowable(r6, r7)     // Catch:{ all -> 0x0083 }
            monitor-exit(r0)
            return
        L_0x0083:
            r6 = move-exception
            monitor-exit(r0)
            throw r6
        */
        throw new UnsupportedOperationException("Method not decompiled: com.facebook.appevents.iap.InAppPurchaseAutoLogger.startIapLogging(android.content.Context, com.facebook.appevents.iap.InAppPurchaseUtils$BillingClientVersion):void");
    }

    public final void HISPj7KHQ7(InAppPurchaseUtils.BillingClientVersion billingClientVersion, String str) {
        if (!CrashShieldHandler.isObjectCrashing(this)) {
            try {
                boolean isFirstAppLaunchWithNewIAP = InAppPurchaseLoggerManager.getIsFirstAppLaunchWithNewIAP();
                if (isFirstAppLaunchWithNewIAP) {
                    InAppPurchaseLoggerManager.migrateOldCacheHistory();
                }
                if (billingClientVersion == InAppPurchaseUtils.BillingClientVersion.V2_V4) {
                    InAppPurchaseBillingClientWrapperV2V4.Companion companion = InAppPurchaseBillingClientWrapperV2V4.Companion;
                    InAppPurchaseLoggerManager.filterPurchaseLogging(companion.getIapPurchaseDetailsMap(), companion.getSkuDetailsMap(), false, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                    InAppPurchaseLoggerManager.filterPurchaseLogging(companion.getSubsPurchaseDetailsMap(), companion.getSkuDetailsMap(), true, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                    companion.getIapPurchaseDetailsMap().clear();
                    companion.getSubsPurchaseDetailsMap().clear();
                } else {
                    InAppPurchaseBillingClientWrapperV5V7.Companion companion2 = InAppPurchaseBillingClientWrapperV5V7.Companion;
                    InAppPurchaseLoggerManager.filterPurchaseLogging(companion2.getIapPurchaseDetailsMap(), companion2.getProductDetailsMap(), false, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                    InAppPurchaseLoggerManager.filterPurchaseLogging(companion2.getSubsPurchaseDetailsMap(), companion2.getProductDetailsMap(), true, str, billingClientVersion, isFirstAppLaunchWithNewIAP);
                    companion2.getIapPurchaseDetailsMap().clear();
                    companion2.getSubsPurchaseDetailsMap().clear();
                }
                if (isFirstAppLaunchWithNewIAP) {
                    InAppPurchaseLoggerManager.setAppHasBeenLaunchedWithNewIAP();
                }
            } catch (Throwable th) {
                CrashShieldHandler.handleThrowable(th, this);
            }
        }
    }

    @NotNull
    public final AtomicBoolean getFailedToCreateWrapper() {
        if (CrashShieldHandler.isObjectCrashing(this)) {
            return null;
        }
        try {
            return failedToCreateWrapper;
        } catch (Throwable th) {
            CrashShieldHandler.handleThrowable(th, this);
            return null;
        }
    }
}
