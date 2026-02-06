package com.bytedance.sdk.component.adexpress.theme;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import java.lang.ref.WeakReference;

public class ThemeStatusBroadcastReceiver extends BroadcastReceiver {
    private WeakReference<Is> Is;

    public void Is(Is is) {
        this.Is = new WeakReference<>(is);
    }

    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            int intExtra = intent.getIntExtra("theme_status_change", 0);
            WeakReference<Is> weakReference = this.Is;
            if (weakReference != null && weakReference.get() != null) {
                this.Is.get().onThemeChanged(intExtra);
            }
        }
    }
}
