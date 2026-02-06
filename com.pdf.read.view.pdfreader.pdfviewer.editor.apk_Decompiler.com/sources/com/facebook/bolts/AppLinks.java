package com.facebook.bolts;

import android.content.Intent;
import android.os.Bundle;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class AppLinks {
    @NotNull
    public static final AppLinks INSTANCE = new Object();
    @NotNull
    public static final String KEY_NAME_APPLINK_DATA = "al_applink_data";
    @NotNull
    public static final String KEY_NAME_EXTRAS = "extras";

    @Nullable
    public static final Bundle getAppLinkData(@NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        return intent.getBundleExtra("al_applink_data");
    }

    @Nullable
    public static final Bundle getAppLinkExtras(@NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        Bundle appLinkData = getAppLinkData(intent);
        if (appLinkData == null) {
            return null;
        }
        return appLinkData.getBundle("extras");
    }
}
