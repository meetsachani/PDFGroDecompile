package com.facebook.login;

import android.content.Context;
import com.facebook.FacebookSdk;
import org.jetbrains.annotations.Nullable;

public final class OooO0OO {
    public static final OooO0OO HISPj7KHQ7 = new Object();
    @Nullable
    private static LoginLogger logger;

    public final synchronized LoginLogger HISPj7KHQ7(Context context) {
        if (context == null) {
            context = FacebookSdk.getApplicationContext();
        }
        if (context == null) {
            return null;
        }
        if (logger == null) {
            logger = new LoginLogger(context, FacebookSdk.getApplicationId());
        }
        return logger;
    }
}
