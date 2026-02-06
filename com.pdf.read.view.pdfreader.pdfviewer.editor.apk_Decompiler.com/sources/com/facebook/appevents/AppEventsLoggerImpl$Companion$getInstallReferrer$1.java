package com.facebook.appevents;

import com.facebook.internal.InstallReferrerUtil;
import org.jetbrains.annotations.Nullable;

public final class AppEventsLoggerImpl$Companion$getInstallReferrer$1 implements InstallReferrerUtil.Callback {
    public void onReceiveReferrerUrl(@Nullable String str) {
        AppEventsLoggerImpl.Companion.setInstallReferrer(str);
    }
}
