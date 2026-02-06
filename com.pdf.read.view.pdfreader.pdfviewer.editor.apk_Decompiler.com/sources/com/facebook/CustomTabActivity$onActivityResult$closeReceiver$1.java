package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class CustomTabActivity$onActivityResult$closeReceiver$1 extends BroadcastReceiver {
    public final /* synthetic */ CustomTabActivity HISPj7KHQ7;

    public CustomTabActivity$onActivityResult$closeReceiver$1(CustomTabActivity customTabActivity) {
        this.HISPj7KHQ7 = customTabActivity;
    }

    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        this.HISPj7KHQ7.finish();
    }
}
