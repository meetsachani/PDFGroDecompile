package com.artifex.sonui;

import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import com.artifex.sonui.editor.BaseActivity;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class SplashActivity extends BaseActivity {
    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(C6676OooO0o.o00Oo0("sodk_splash"));
        new Handler().postDelayed(new Runnable() {
            public void run() {
                SplashActivity.this.startActivity(new Intent(this, ExplorerActivity.class));
                SplashActivity.this.finish();
            }
        }, 2000);
    }
}
