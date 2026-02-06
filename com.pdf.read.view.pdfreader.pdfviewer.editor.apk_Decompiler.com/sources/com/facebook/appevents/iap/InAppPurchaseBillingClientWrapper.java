package com.facebook.appevents.iap;

import com.facebook.appevents.iap.InAppPurchaseUtils;
import org.jetbrains.annotations.NotNull;

public interface InAppPurchaseBillingClientWrapper {
    @NotNull
    Object getBillingClient();

    void queryPurchaseHistory(@NotNull InAppPurchaseUtils.IAPProductType iAPProductType, @NotNull Runnable runnable);

    void queryPurchases(@NotNull InAppPurchaseUtils.IAPProductType iAPProductType, @NotNull Runnable runnable);
}
