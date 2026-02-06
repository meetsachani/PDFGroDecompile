package com.grow.common.utilities.subscription_module.helper;

import androidx.annotation.Keep;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

@Keep
public interface ProductPurchaseHandleListener {
    void onPurchaseFailed(int i, @NotNull String str, @NotNull String str2);

    void onPurchaseSuccess(@NotNull String str, @Nullable String str2, @Nullable String str3);
}
