package com.bytedance.sdk.openadsdk.core.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<Object> Is;

    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            intent.getIntExtra("theme_status_change", 0);
            WeakReference<Object> weakReference = this.Is;
            if (weakReference != null && weakReference.get() != null) {
                this.Is.get();
            }
        }
    }
}
