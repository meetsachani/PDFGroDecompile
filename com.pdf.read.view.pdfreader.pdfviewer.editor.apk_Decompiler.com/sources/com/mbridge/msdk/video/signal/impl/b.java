package com.mbridge.msdk.video.signal.impl;

import android.content.res.Configuration;
import com.mbridge.msdk.foundation.tools.o0;

public class b implements com.mbridge.msdk.video.signal.b {
    public void a(Configuration configuration) {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onConfigurationChanged:" + configuration.orientation);
    }

    public void b() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onDestory");
    }

    public void c() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onStop");
    }

    public void d() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onResume");
    }

    public void e() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onBackPressed");
    }

    public void f() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onRestart");
    }

    public void g() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onPause");
    }

    public void h() {
        o0.a("DefaultJSActivity", "DefaultJSActivity-onStart");
    }

    public int a() {
        o0.a("DefaultJSActivity", "isSystemResume");
        return 0;
    }

    public void a(int i) {
        o0.a("DefaultJSActivity", "setSystemResume,isResume:" + i);
    }
}
