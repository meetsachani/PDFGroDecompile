package com.bytedance.sdk.openadsdk.activity;

import android.app.Activity;
import android.os.Build;
import com.bytedance.sdk.component.utils.ySz;
import java.lang.reflect.Field;

public class TTBaseActivity extends Activity {
    protected boolean Da = false;

    public void Eq(boolean z) {
        this.Da = z;
    }

    public void finish() {
        try {
            super.finish();
        } catch (Exception unused) {
        }
    }

    public void onPause() {
        if (Build.VERSION.SDK_INT >= 33) {
            try {
                super.onPause();
            } catch (IllegalArgumentException unused) {
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                } catch (Exception unused2) {
                }
            }
        } else {
            super.onPause();
        }
    }

    public void onResume() {
        if (Build.VERSION.SDK_INT <= 28) {
            try {
                super.onResume();
            } catch (IllegalArgumentException e) {
                ySz.Is("TTBaseActivity", "super.onResume() run fail", e);
                try {
                    Field declaredField = Activity.class.getDeclaredField("mCalled");
                    declaredField.setAccessible(true);
                    declaredField.set(this, Boolean.TRUE);
                } catch (Exception e2) {
                    ySz.Is("TTBaseActivity", "onResume set mCalled fail", e2);
                }
            }
        } else {
            super.onResume();
        }
    }
}
