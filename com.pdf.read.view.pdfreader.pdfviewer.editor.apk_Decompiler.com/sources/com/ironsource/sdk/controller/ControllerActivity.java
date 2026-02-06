package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.os.Bundle;
import android.os.Handler;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.widget.FrameLayout;
import android.widget.RelativeLayout;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.dk;
import com.ironsource.hs;
import com.ironsource.jh;
import com.ironsource.k;
import com.ironsource.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.oh;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.sdk.controller.v;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sdk.utils.SDKUtils;
import com.ironsource.th;
import com.ironsource.u5;
import com.ironsource.up;
import com.ironsource.ux;
import com.ironsource.vf;
import com.ironsource.ww;
import com.ironsource.y2;
import java.util.Map;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public class ControllerActivity extends Activity implements up, ww {
    private static final String n = "ControllerActivity";
    private static final int o = 1;
    private static String p = "removeWebViewContainerView | mContainer is null";
    private static String q = "removeWebViewContainerView | view is null";
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private v f5127b;
    private RelativeLayout c;
    public int currentRequestedRotation = -1;
    private FrameLayout d;
    private vf e;
    /* access modifiers changed from: private */
    public boolean f = false;
    private String g;
    /* access modifiers changed from: private */
    public Handler h = new Handler();
    /* access modifiers changed from: private */
    public final Runnable i = new a();
    final RelativeLayout.LayoutParams j = new RelativeLayout.LayoutParams(-1, -1);
    private y2 k;
    private boolean l;
    private boolean m;

    public class a implements Runnable {
        public a() {
        }

        public void run() {
            ControllerActivity.this.getWindow().getDecorView().setSystemUiVisibility(SDKUtils.getActivityUIFlags(ControllerActivity.this.f));
        }
    }

    public class b implements View.OnSystemUiVisibilityChangeListener {
        public b() {
        }

        public void onSystemUiVisibilityChange(int i) {
            if ((i & 4098) == 0) {
                ControllerActivity.this.h.removeCallbacks(ControllerActivity.this.i);
                ControllerActivity.this.h.postDelayed(ControllerActivity.this.i, 500);
            }
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            ControllerActivity.this.getWindow().addFlags(128);
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            ControllerActivity.this.getWindow().clearFlags(128);
        }
    }

    private View a(ViewGroup viewGroup) {
        return d() ? viewGroup.findViewById(1) : jh.a().a(this.a).getPresentingView();
    }

    private boolean d() {
        return this.a == null;
    }

    private void e() {
        runOnUiThread(new c());
    }

    private void f() {
        ViewGroup viewGroup;
        try {
            if (this.c != null) {
                ViewGroup viewGroup2 = (ViewGroup) this.d.getParent();
                View a2 = a(viewGroup2);
                if (a2 != null) {
                    if (isFinishing() && (viewGroup = (ViewGroup) a2.getParent()) != null) {
                        viewGroup.removeView(a2);
                    }
                    viewGroup2.removeView(this.d);
                    return;
                }
                throw new Exception(q);
            }
            throw new Exception(p);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            th.a(hs.s, (Map<String, Object>) new oh().a(dc.A, e2.getMessage()).a());
            String str = n;
            Logger.i(str, "removeWebViewContainerView fail " + e2.getMessage());
        }
    }

    private void g() {
        String str;
        String str2;
        int L = this.e.L(this);
        String str3 = n;
        Logger.i(str3, "setInitiateLandscapeOrientation");
        if (L == 0) {
            str = "ROTATION_0";
        } else {
            if (L == 2) {
                str2 = "ROTATION_180";
            } else if (L == 3) {
                str2 = "ROTATION_270 Right Landscape";
            } else if (L == 1) {
                str = "ROTATION_90 Left Landscape";
            } else {
                Logger.i(str3, "No Rotation");
                return;
            }
            Logger.i(str3, str2);
            setRequestedOrientation(8);
            return;
        }
        Logger.i(str3, str);
        setRequestedOrientation(0);
    }

    private void h() {
        String str;
        int L = this.e.L(this);
        String str2 = n;
        Logger.i(str2, "setInitiatePortraitOrientation");
        if (L == 0) {
            str = "ROTATION_0";
        } else if (L == 2) {
            Logger.i(str2, "ROTATION_180");
            setRequestedOrientation(9);
            return;
        } else if (L == 1) {
            str = "ROTATION_270 Right Landscape";
        } else if (L == 3) {
            str = "ROTATION_90 Left Landscape";
        } else {
            Logger.i(str2, "No Rotation");
            return;
        }
        Logger.i(str2, str);
        setRequestedOrientation(1);
    }

    public boolean onBackButtonPressed() {
        onBackPressed();
        return true;
    }

    public void onBackPressed() {
        Logger.i(n, "onBackPressed");
        if (!u5.a().a(this)) {
            super.onBackPressed();
        }
    }

    public void onCloseRequested() {
        finish();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        this.e = on.U().f();
        try {
            new l(this).a();
            new k(this).a();
            v vVar = (v) dk.b((Context) this).a().j();
            this.f5127b = vVar;
            vVar.s().setId(1);
            this.f5127b.a((up) this);
            this.f5127b.a((ww) this);
            Intent intent = getIntent();
            this.g = intent.getStringExtra(d9.h.m);
            this.f = intent.getBooleanExtra(d9.h.v, false);
            this.a = intent.getStringExtra("adViewId");
            this.l = false;
            this.m = intent.getBooleanExtra(d9.h.z0, false);
            if (this.f) {
                getWindow().getDecorView().setOnSystemUiVisibilityChangeListener(new b());
                runOnUiThread(this.i);
            }
            RelativeLayout relativeLayout = new RelativeLayout(this);
            this.c = relativeLayout;
            setContentView(relativeLayout, this.j);
            this.d = a(this.a);
            if (this.c.findViewById(1) == null && this.d.getParent() != null) {
                finish();
            }
            c();
            this.c.addView(this.d, this.j);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
            finish();
        }
    }

    public void onDestroy() {
        super.onDestroy();
        String str = n;
        Logger.i(str, "onDestroy");
        f();
        if (!this.l) {
            Logger.i(str, "onDestroy | destroyedFromBackground");
            b();
        }
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        if (i2 != 4 || !this.f5127b.y()) {
            if (this.f && (i2 == 25 || i2 == 24)) {
                this.h.removeCallbacks(this.i);
                this.h.postDelayed(this.i, 500);
            }
            return super.onKeyDown(i2, keyEvent);
        }
        this.f5127b.x();
        return true;
    }

    public void onOrientationChanged(String str, int i2) {
        a(str, i2);
    }

    public void onPause() {
        super.onPause();
        String str = n;
        Logger.i(str, "onPause, isFinishing=" + isFinishing());
        t.a((Activity) this);
        v vVar = this.f5127b;
        if (vVar != null) {
            vVar.a((Context) this);
            if (!this.m) {
                this.f5127b.B();
            }
            this.f5127b.a(false, d9.h.Z);
            this.f5127b.g(this.g, d9.h.t0);
        }
        if (isFinishing()) {
            this.l = true;
            b();
        }
    }

    public void onResume() {
        super.onResume();
        Logger.i(n, d9.h.u0);
        v vVar = this.f5127b;
        if (vVar != null) {
            vVar.b((Context) this);
            if (!this.m) {
                this.f5127b.F();
            }
            this.f5127b.a(true, d9.h.Z);
            this.f5127b.g(this.g, d9.h.u0);
        }
        t.b((Activity) this);
    }

    public void onStart() {
        super.onStart();
        Logger.i(n, "onStart");
        v vVar = this.f5127b;
        if (vVar != null) {
            vVar.g(this.g, "onStart");
        }
    }

    public void onStop() {
        super.onStop();
        Logger.i(n, "onStop");
        v vVar = this.f5127b;
        if (vVar != null) {
            vVar.g(this.g, "onStop");
        }
    }

    public void onUserLeaveHint() {
        super.onUserLeaveHint();
        Logger.i(n, "onUserLeaveHint");
        v vVar = this.f5127b;
        if (vVar != null) {
            vVar.g(this.g, "onUserLeaveHint");
        }
    }

    public void onVideoEnded() {
        toggleKeepScreen(false);
    }

    public void onVideoPaused() {
        toggleKeepScreen(false);
    }

    public void onVideoResumed() {
        toggleKeepScreen(true);
    }

    public void onVideoStarted() {
        toggleKeepScreen(true);
    }

    public void onVideoStopped() {
        toggleKeepScreen(false);
    }

    public void onWindowFocusChanged(boolean z) {
        super.onWindowFocusChanged(z);
        if (this.f && z) {
            runOnUiThread(this.i);
        }
    }

    public void setRequestedOrientation(int i2) {
        if (this.currentRequestedRotation != i2) {
            String str = n;
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "Rotation: Req = ", " Curr = ");
            OooOO0.append(this.currentRequestedRotation);
            Logger.i(str, OooOO0.toString());
            this.currentRequestedRotation = i2;
            super.setRequestedOrientation(i2);
        }
    }

    public void toggleKeepScreen(boolean z) {
        if (z) {
            e();
        } else {
            a();
        }
    }

    private FrameLayout a(String str) {
        return !b(str) ? this.f5127b.s() : ux.a(getApplicationContext(), jh.a().a(str).getPresentingView());
    }

    private void b() {
        String str = n;
        Logger.i(str, "clearWebviewController");
        v vVar = this.f5127b;
        if (vVar == null) {
            Logger.i(str, "clearWebviewController, null");
            return;
        }
        vVar.a(v.u.Gone);
        this.f5127b.C();
        this.f5127b.D();
        this.f5127b.g(this.g, "onDestroy");
    }

    private void c() {
        Intent intent = getIntent();
        a(intent.getStringExtra(d9.h.A), intent.getIntExtra(d9.h.B, 0));
    }

    private void a() {
        runOnUiThread(new d());
    }

    private boolean b(String str) {
        return !TextUtils.isEmpty(str) && !str.equals(Integer.toString(1));
    }

    private void a(String str, int i2) {
        int i3;
        if (str == null) {
            return;
        }
        if (d9.h.C.equalsIgnoreCase(str)) {
            g();
        } else if (d9.h.D.equalsIgnoreCase(str)) {
            h();
        } else {
            if ("device".equalsIgnoreCase(str)) {
                if (this.e.E(this)) {
                    i3 = 1;
                } else {
                    return;
                }
            } else if (getRequestedOrientation() == -1) {
                i3 = 4;
            } else {
                return;
            }
            setRequestedOrientation(i3);
        }
    }
}
