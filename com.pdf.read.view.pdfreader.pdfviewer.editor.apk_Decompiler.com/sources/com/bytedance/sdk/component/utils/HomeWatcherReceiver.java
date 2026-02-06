package com.bytedance.sdk.component.utils;

import android.content.BroadcastReceiver;
import android.content.Context;
import android.content.Intent;
import android.util.Log;

public class HomeWatcherReceiver extends BroadcastReceiver {
    private Is Is;

    public interface Is {
        void Is();

        void vDE();
    }

    public void Is(Is is) {
        this.Is = is;
    }

    public void onReceive(Context context, Intent intent) {
        if (intent != null) {
            try {
                String action = intent.getAction();
                Log.i("HomeReceiver", "onReceive: action: ".concat(String.valueOf(action)));
                if ("android.intent.action.CLOSE_SYSTEM_DIALOGS".equals(action)) {
                    String stringExtra = intent.getStringExtra("reason");
                    Log.i("HomeReceiver", "reason: ".concat(String.valueOf(stringExtra)));
                    if ("homekey".equals(stringExtra)) {
                        Log.i("HomeReceiver", "homekey");
                        Is is = this.Is;
                        if (is != null) {
                            is.Is();
                        }
                    } else if ("recentapps".equals(stringExtra)) {
                        Log.i("HomeReceiver", "long press home key or activity switch");
                        Is is2 = this.Is;
                        if (is2 != null) {
                            is2.vDE();
                        }
                    } else if ("assist".equals(stringExtra)) {
                        Log.i("HomeReceiver", "assist");
                    }
                }
            } catch (Throwable unused) {
            }
        }
    }
}
