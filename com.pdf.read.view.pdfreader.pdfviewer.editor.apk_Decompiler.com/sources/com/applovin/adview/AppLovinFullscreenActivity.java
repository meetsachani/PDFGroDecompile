package com.applovin.adview;

import android.app.Activity;
import android.content.Intent;
import android.content.res.Configuration;
import android.os.Bundle;
import android.os.Process;
import android.text.TextUtils;
import android.view.KeyEvent;
import android.view.View;
import android.webkit.WebView;
import android.window.OnBackInvokedCallback;
import com.applovin.impl.a2;
import com.applovin.impl.a7;
import com.applovin.impl.adview.activity.FullscreenAdService;
import com.applovin.impl.c0;
import com.applovin.impl.d;
import com.applovin.impl.e;
import com.applovin.impl.g;
import com.applovin.impl.h2;
import com.applovin.impl.i1;
import com.applovin.impl.k0;
import com.applovin.impl.l4;
import com.applovin.impl.n4;
import com.applovin.impl.r1;
import com.applovin.impl.r7;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.y1;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.ironsource.d9;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.WeakHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import org.json.JSONObject;

public class AppLovinFullscreenActivity extends Activity implements i1 {
    private static final Set i = Collections.newSetFromMap(new WeakHashMap());
    private static final Object j = new Object();
    public static h2 parentInterstitialWrapper;
    /* access modifiers changed from: private */
    public k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public r1 f3252b;
    private final AtomicBoolean c = new AtomicBoolean(true);
    private com.applovin.impl.adview.activity.a d;
    private b e;
    private boolean f;
    private c0 g;
    private long h;

    public static class b implements OnBackInvokedCallback {
        private final Runnable a;

        public b(Runnable runnable) {
            this.a = runnable;
        }

        public void onBackInvoked() {
            this.a.run();
        }
    }

    private void b() {
        k kVar = this.a;
        if (kVar != null && ((Boolean) kVar.a(l4.Y1)).booleanValue()) {
            Long l = (Long) this.a.a(l4.Z1);
            this.g = c0.a(l.longValue(), true, this.a, new C3406SJowARcXwM(21, this, l));
        }
    }

    /* access modifiers changed from: private */
    public void c() {
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.r();
        }
        if (a7.e(getApplicationContext())) {
            super.onBackPressed();
        }
    }

    public void dismiss(String str) {
        if (k0.j() && this.e != null) {
            getOnBackInvokedDispatcher().unregisterOnBackInvokedCallback(this.e);
            this.e = null;
        }
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.a(str);
        } else {
            finish();
        }
    }

    public void onBackPressed() {
        c();
    }

    public void onConfigurationChanged(Configuration configuration) {
        super.onConfigurationChanged(configuration);
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.a(configuration);
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (bundle == null || parentInterstitialWrapper != null) {
            try {
                requestWindowFeature(1);
            } catch (Throwable th) {
                o.c("AppLovinFullscreenActivity", "Failed to request window feature", th);
            }
            getWindow().setFlags(1024, 1024);
            getWindow().addFlags(16777216);
            getWindow().addFlags(128);
            View findViewById = findViewById(16908290);
            findViewById.setBackgroundColor(-16777216);
            if (TextUtils.isEmpty(getIntent().getStringExtra("com.applovin.interstitial.sdk_key"))) {
                h2 h2Var = parentInterstitialWrapper;
                if (!(h2Var == null || h2Var.f() == null)) {
                    h2.a(parentInterstitialWrapper.f(), parentInterstitialWrapper.c(), "Empty SDK key", (Throwable) null, this);
                }
                finish();
                return;
            }
            k a2 = AppLovinSdk.getInstance(this).a();
            this.a = a2;
            this.f = ((Boolean) a2.a(l4.q2)).booleanValue();
            findViewById.setFitsSystemWindows(true);
            if (k0.b()) {
                r7.a(findViewById, this.a);
            }
            h2 h2Var2 = parentInterstitialWrapper;
            if (!(h2Var2 == null || h2Var2.f() == null)) {
                com.applovin.impl.sdk.ad.b f2 = parentInterstitialWrapper.f();
                if (f2.C0()) {
                    g.a(f2, this, this.a);
                }
            }
            d.a(this.f, (Activity) this);
            if (k0.j() && ((Boolean) this.a.a(l4.E5)).booleanValue()) {
                this.e = new b(new C3381OooO0Oo(this, 9));
                getOnBackInvokedDispatcher().registerOnBackInvokedCallback(0, this.e);
            }
            a();
            b();
            Integer num = (Integer) this.a.a(l4.d6);
            if (num.intValue() > 0) {
                synchronized (j) {
                    Set set = i;
                    set.add(this);
                    a7.a("AppLovinFullscreenActivity", set.size(), num.intValue(), this.a.E());
                }
            }
            h2 h2Var3 = parentInterstitialWrapper;
            if (h2Var3 != null) {
                r1.a(h2Var3.f(), parentInterstitialWrapper.b(), parentInterstitialWrapper.c(), parentInterstitialWrapper.d(), parentInterstitialWrapper.h(), this.a, this, new a());
                return;
            }
            Intent intent = new Intent(this, FullscreenAdService.class);
            com.applovin.impl.adview.activity.a aVar = new com.applovin.impl.adview.activity.a(this, this.a);
            this.d = aVar;
            bindService(intent, aVar, 1);
            if (k0.h()) {
                String str = this.a.n0().getExtraParameters().get("disable_set_data_dir_suffix");
                if (!StringUtils.isValidString(str) || !Boolean.parseBoolean(str)) {
                    try {
                        WebView.setDataDirectorySuffix(String.valueOf(Process.myPid()));
                    } catch (Throwable unused) {
                    }
                }
            }
        } else {
            o.j("AppLovinFullscreenActivity", "Dismissing ad. Activity was destroyed while in background.");
            dismiss("activity_destroyed_while_in_background");
        }
    }

    public void onDestroy() {
        k kVar = this.a;
        if (kVar != null && ((Boolean) kVar.a(l4.X1)).booleanValue()) {
            this.a.p0().b(n4.J);
            this.a.p0().b(n4.L);
            this.a.p0().b(n4.M);
        }
        if (this.g != null) {
            this.a.p0().b(n4.K);
            this.g.a();
            this.g = null;
        }
        com.applovin.impl.adview.activity.a aVar = this.d;
        if (aVar != null) {
            try {
                unbindService(aVar);
            } catch (Throwable unused) {
            }
        }
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            if (r1Var.h()) {
                this.f3252b.s();
            } else {
                long c2 = this.f3252b.c();
                int i2 = (c2 > 0 ? 1 : (c2 == 0 ? 0 : -1));
                if (i2 >= 0) {
                    if (i2 == 0) {
                        this.f3252b.d(true);
                    }
                    AppLovinSdkUtils.runOnUiThreadDelayed(new C3406SJowARcXwM(22, this, parentInterstitialWrapper), c2);
                } else {
                    a(this.f3252b, false, false);
                }
            }
        }
        parentInterstitialWrapper = null;
        super.onDestroy();
    }

    public boolean onKeyDown(int i2, KeyEvent keyEvent) {
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.a(i2, keyEvent);
        }
        return super.onKeyDown(i2, keyEvent);
    }

    public void onPause() {
        super.onPause();
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.t();
        }
    }

    public void onResume() {
        r1 r1Var;
        try {
            super.onResume();
            if (!this.c.get() && (r1Var = this.f3252b) != null) {
                r1Var.u();
            }
        } catch (IllegalArgumentException e2) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("AppLovinFullscreenActivity", "Error was encountered in onResume().", e2);
            }
            this.a.E().a("AppLovinFullscreenActivity", d9.h.u0, (Throwable) e2);
            dismiss("activity_on_resume_error");
        }
    }

    public void onStop() {
        super.onStop();
        r1 r1Var = this.f3252b;
        if (r1Var != null) {
            r1Var.v();
        }
    }

    public void onWindowFocusChanged(boolean z) {
        if (this.f3252b != null) {
            if (!this.c.getAndSet(false)) {
                this.f3252b.b(z);
            }
            if (z) {
                d.a(this.f, (Activity) this);
            }
        }
        super.onWindowFocusChanged(z);
    }

    public void setPresenter(r1 r1Var) {
        this.f3252b = r1Var;
    }

    public class a implements r1.f {
        public a() {
        }

        public void a(r1 r1Var) {
            r1 unused = AppLovinFullscreenActivity.this.f3252b = r1Var;
            r1Var.x();
        }

        public void a(String str, Throwable th) {
            com.applovin.impl.sdk.ad.b f = AppLovinFullscreenActivity.parentInterstitialWrapper.f();
            h2.a(f, AppLovinFullscreenActivity.parentInterstitialWrapper.c(), str, th, AppLovinFullscreenActivity.this);
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "createAppLovinFullscreenActivity");
            CollectionUtils.putStringIfValid("error_message", str, hashMap);
            CollectionUtils.putStringIfValid("top_main_method", th.toString(), hashMap);
            AppLovinFullscreenActivity.this.a.g().a(y1.s, f, (Map) hashMap);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(h2 h2Var) {
        boolean z = this.f3252b.z();
        boolean z2 = false;
        if (z) {
            boolean i2 = h2Var.i();
            if (!i2) {
                this.f3252b.d(false);
            }
            z2 = i2;
        }
        a(this.f3252b, z, z2);
    }

    private void a(r1 r1Var, boolean z, boolean z2) {
        r1Var.a("activity_destroyed_by_app_relaunch");
        if (this.a != null) {
            HashMap<String, String> hashMap = CollectionUtils.hashMap("source", "onDestroyAppLovinFullScreenActivity");
            h2 h2Var = parentInterstitialWrapper;
            com.applovin.impl.sdk.ad.b f2 = h2Var != null ? h2Var.f() : null;
            hashMap.putAll(a2.a((AppLovinAdImpl) f2));
            JSONObject jSONObject = new JSONObject();
            JsonUtils.putBoolean(jSONObject, "reshow_attempted", z);
            JsonUtils.putBoolean(jSONObject, "reshow_success", z2);
            if (f2 != null) {
                JsonUtils.putInt(jSONObject, "reshow_count", f2.b0());
            }
            hashMap.put("details", jSONObject.toString());
            this.a.E().d(y1.j0, (Map) hashMap);
        }
        r1Var.s();
    }

    private void a() {
        h2 h2Var;
        k kVar = this.a;
        if (kVar != null && ((Boolean) kVar.a(l4.X1)).booleanValue() && (h2Var = parentInterstitialWrapper) != null && h2Var.f() != null) {
            com.applovin.impl.sdk.ad.b f2 = parentInterstitialWrapper.f();
            List j2 = f2.j();
            if (!CollectionUtils.isEmpty(j2)) {
                e eVar = (e) j2.get(0);
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_url", eVar.c());
                JsonUtils.putStringIfValid(jSONObject, "app_killed_postback_backup_url", eVar.a());
                this.a.p0().b(n4.L, jSONObject.toString());
                this.a.p0().b(n4.J, Long.valueOf(System.currentTimeMillis()));
                this.a.p0().b(n4.M, CollectionUtils.toJsonString(a2.a((AppLovinAdImpl) f2), JsonUtils.EMPTY_JSON));
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Long l) {
        this.h = l.longValue() + this.h;
        this.a.p0().b(n4.K, Long.valueOf(this.h));
    }
}
