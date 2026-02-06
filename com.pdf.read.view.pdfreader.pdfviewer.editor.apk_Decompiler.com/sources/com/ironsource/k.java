package com.ironsource;

import android.app.Activity;
import android.os.Build;
import android.view.Window;
import android.view.WindowInsets;
import android.view.WindowInsetsController;
import java.lang.ref.WeakReference;

public class k implements bx {
    private WeakReference<Activity> a;

    public k(Activity activity) {
        this.a = new WeakReference<>(activity);
    }

    public void a() {
        Activity activity = this.a.get();
        if (activity != null) {
            int i = Build.VERSION.SDK_INT;
            Window window = activity.getWindow();
            if (i >= 30) {
                WindowInsetsController OooO0Oo = window.getDecorView().getWindowInsetsController();
                if (OooO0Oo != null) {
                    OooO0Oo.hide(WindowInsets.Type.statusBars());
                    return;
                }
                return;
            }
            window.setFlags(1024, 1024);
        }
    }
}
