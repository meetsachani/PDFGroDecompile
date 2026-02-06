package com.facebook.login;

import android.app.Activity;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class OyIbF7L6XB implements StartActivityDelegate {
    @NotNull
    private final Activity activityContext;

    public OyIbF7L6XB(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        this.activityContext = activity;
    }

    public final Activity getActivityContext() {
        return this.activityContext;
    }

    public final void startActivityForResult(Intent intent, int i) {
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        this.activityContext.startActivityForResult(intent, i);
    }
}
