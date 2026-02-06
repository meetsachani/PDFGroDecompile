package com.grow.common.utilities.subscription_module.helper;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;

@Keep
public interface ProductBillingClientListener {
    void onBillingServiceDisconnected();

    void onBillingSetupFinished(@NotNull String str, @NotNull String str2);
}
