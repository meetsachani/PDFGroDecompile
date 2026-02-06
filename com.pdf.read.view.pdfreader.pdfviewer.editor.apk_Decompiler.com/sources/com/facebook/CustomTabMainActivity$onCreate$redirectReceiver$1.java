package com.facebook;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import com.facebook.gamingservices.cloudgaming.internal.SDKConstants;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;

public final class CustomTabMainActivity$onCreate$redirectReceiver$1 extends BroadcastReceiver {
    public final /* synthetic */ CustomTabMainActivity HISPj7KHQ7;

    public CustomTabMainActivity$onCreate$redirectReceiver$1(CustomTabMainActivity customTabMainActivity) {
        this.HISPj7KHQ7 = customTabMainActivity;
    }

    public void onReceive(@NotNull Context context, @NotNull Intent intent) {
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(intent, SDKConstants.PARAM_INTENT);
        CustomTabMainActivity customTabMainActivity = this.HISPj7KHQ7;
        Intent intent2 = new Intent(customTabMainActivity, CustomTabMainActivity.class);
        intent2.setAction(CustomTabMainActivity.REFRESH_ACTION);
        String str = CustomTabMainActivity.EXTRA_URL;
        intent2.putExtra(str, intent.getStringExtra(str));
        intent2.addFlags(603979776);
        customTabMainActivity.startActivity(intent2);
    }
}
