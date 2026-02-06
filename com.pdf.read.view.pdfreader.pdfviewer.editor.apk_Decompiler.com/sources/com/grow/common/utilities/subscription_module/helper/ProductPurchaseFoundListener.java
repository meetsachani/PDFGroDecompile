package com.grow.common.utilities.subscription_module.helper;

import androidx.annotation.Keep;
import java.util.List;
import org.jetbrains.annotations.NotNull;

@Keep
public interface ProductPurchaseFoundListener {
    void onPurchaseFound(@NotNull String str, @NotNull List<String> list, @NotNull String str2);

    void onPurchaseNotFound(@NotNull String str);
}
