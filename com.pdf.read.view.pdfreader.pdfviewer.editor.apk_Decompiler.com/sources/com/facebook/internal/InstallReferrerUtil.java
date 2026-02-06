package com.facebook.internal;

import com.facebook.FacebookSdk;
import oOOO0O0O.o00ooO0o.C3372HISPj7KHQ7;
import oOOO0O0O.o00ooO0o.C3374eyd3OXAZgV;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class InstallReferrerUtil {
    @NotNull
    public static final InstallReferrerUtil INSTANCE = new Object();
    @NotNull
    private static final String IS_REFERRER_UPDATED = "is_referrer_updated";

    public interface Callback {
        void onReceiveReferrerUrl(@Nullable String str);
    }

    public static final void access$updateReferrer(InstallReferrerUtil installReferrerUtil) {
        installReferrerUtil.getClass();
        FacebookSdk.getApplicationContext().getSharedPreferences(FacebookSdk.APP_EVENT_PREFERENCES, 0).edit().putBoolean(IS_REFERRER_UPDATED, true).apply();
    }

    public static final void tryUpdateReferrerInfo(@NotNull Callback callback) {
        C8255OooO0o0.OooOOO0(callback, "callback");
        INSTANCE.getClass();
        if (!FacebookSdk.getApplicationContext().getSharedPreferences(FacebookSdk.APP_EVENT_PREFERENCES, 0).getBoolean(IS_REFERRER_UPDATED, false)) {
            C3374eyd3OXAZgV HISPj7KHQ7 = new C3372HISPj7KHQ7(FacebookSdk.getApplicationContext()).HISPj7KHQ7();
            try {
                HISPj7KHQ7.BsUTWEAMAI(new InstallReferrerUtil$tryConnectReferrerInfo$installReferrerStateListener$1(HISPj7KHQ7, callback));
            } catch (Exception unused) {
            }
        }
    }
}
