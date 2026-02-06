package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.content.Intent;
import android.content.IntentFilter;
import android.content.res.Configuration;
import android.database.ContentObserver;
import android.os.Bundle;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.provider.Settings;
import android.view.KeyEvent;
import android.view.View;
import android.view.ViewGroup;
import android.view.ViewParent;
import com.applovin.adview.AppLovinAdView;
import com.applovin.adview.AppLovinFullscreenActivity;
import com.applovin.impl.adview.a;
import com.applovin.impl.adview.e;
import com.applovin.impl.c2;
import com.applovin.impl.d0;
import com.applovin.impl.g4;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.ad.AppLovinAdImpl;
import com.applovin.impl.sdk.i;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.AppLovinAdClickListener;
import com.applovin.sdk.AppLovinAdDisplayListener;
import com.applovin.sdk.AppLovinAdSize;
import com.applovin.sdk.AppLovinAdType;
import com.applovin.sdk.AppLovinAdVideoPlaybackListener;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.cWbN6pumKk;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00ooOO.C3387OooOOOo;
import oOOO0O0O.o00ooOO.C3388OooOOo;
import oOOO0O0O.o00ooOO.C3389OooOOo0;
import oOOO0O0O.o00ooOO.C3390OooOOoo;
import org.json.JSONObject;

public abstract class r1 implements c2.a, AppLovinBroadcastManager.Receiver, a.b {
    protected int A = i.h;
    protected boolean B;
    private ContentObserver C;
    /* access modifiers changed from: private */
    public Float D;
    protected AppLovinAdClickListener E;
    protected AppLovinAdDisplayListener F;
    protected AppLovinAdVideoPlaybackListener G;
    protected final c2 H;
    protected t6 I;
    protected t6 J;
    protected boolean K;
    private final d0 L;
    private boolean M = false;
    protected final com.applovin.impl.sdk.ad.b a;

    /* renamed from: b  reason: collision with root package name */
    protected final k f3454b;
    protected final o c;
    protected Activity d;
    private final int e;
    private final Handler f;
    private final b g;
    private final i.a h;
    protected AppLovinAdView i;
    protected com.applovin.impl.adview.k j;
    protected final com.applovin.impl.adview.g k;
    protected final com.applovin.impl.adview.g l;
    protected final long m = SystemClock.elapsedRealtime();
    private final AtomicBoolean n = new AtomicBoolean();
    private final AtomicBoolean o = new AtomicBoolean();
    private boolean p;
    protected long q = -1;
    protected long r;
    private boolean s;
    protected boolean t;
    protected int u;
    protected boolean v;
    /* access modifiers changed from: private */
    public int w = 0;
    /* access modifiers changed from: private */
    public final ArrayList x = new ArrayList();
    protected int y = 0;
    protected int z = 0;

    public class a implements AppLovinAdDisplayListener {
        public a() {
        }

        public void adDisplayed(AppLovinAd appLovinAd) {
            o oVar = r1.this.c;
            if (o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Web content rendered");
            }
        }

        public void adHidden(AppLovinAd appLovinAd) {
            o oVar = r1.this.c;
            if (o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Closing from WebView");
            }
            r1.this.a("web_view");
        }
    }

    public class b implements i.a {
        public b() {
        }

        public void a(int i) {
            r1 r1Var = r1.this;
            if (r1Var.A != i.h) {
                r1Var.B = true;
            }
            com.applovin.impl.adview.b f = r1Var.i.getController().f();
            if (f == null) {
                o oVar = r1.this.c;
                if (o.a()) {
                    r1.this.c.k("AppLovinFullscreenActivity", "Unable to handle ringer mode change: no valid web view.");
                }
            } else if (i.a(i) && !i.a(r1.this.A)) {
                f.a("javascript:al_muteSwitchOn();");
            } else if (i == 2) {
                f.a("javascript:al_muteSwitchOff();");
            }
            r1.this.A = i;
        }
    }

    public class c extends b {
        final /* synthetic */ k a;

        public c(k kVar) {
            this.a = kVar;
        }

        private boolean a(Activity activity) {
            return activity.getClass().getName().equals(a7.a(activity.getApplicationContext(), "AppLovinFullscreenActivity", this.a));
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (!r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }

        public void onActivityStarted(Activity activity) {
            if (r1.this.A() && a(activity)) {
                r1.this.e();
            }
        }
    }

    public class d extends ContentObserver {
        final /* synthetic */ k a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public d(Handler handler, k kVar) {
            super(handler);
            this.a = kVar;
        }

        public void onChange(boolean z) {
            Float b2 = this.a.q().b();
            if (b2 != null && r1.this.D != null && !b2.equals(r1.this.D)) {
                String str = b2.floatValue() > r1.this.D.floatValue() ? "volume_up" : "volume_down";
                JSONObject jSONObject = new JSONObject();
                JsonUtils.putDouble(jSONObject, "volume", (double) b2.floatValue());
                r1.this.e("javascript:al_onVolumeChangedEvent('" + str + "'," + jSONObject + ");");
                Float unused = r1.this.D = b2;
            }
        }
    }

    public class e extends b {
        final /* synthetic */ g4 a;

        public e(g4 g4Var) {
            this.a = g4Var;
        }

        public void onActivityResumed(Activity activity) {
            if (activity instanceof AppLovinFullscreenActivity) {
                this.a.b((Object) null);
                r1.this.f3454b.e().b(this);
            }
        }
    }

    public interface f {
        void a(r1 r1Var);

        void a(String str, Throwable th);
    }

    public class g implements AppLovinAdClickListener, View.OnClickListener {
        private g() {
        }

        /* access modifiers changed from: private */
        public /* synthetic */ void a() {
            r1.this.q = SystemClock.elapsedRealtime();
        }

        public void adClicked(AppLovinAd appLovinAd) {
            o oVar = r1.this.c;
            if (o.a()) {
                r1.this.c.a("AppLovinFullscreenActivity", "Clicking through graphic");
            }
            l2.a(r1.this.E, appLovinAd);
            r1.this.z++;
        }

        public void onClick(View view) {
            r1 r1Var = r1.this;
            if (view != r1Var.k || !((Boolean) r1Var.f3454b.a(l4.V1)).booleanValue()) {
                o oVar = r1.this.c;
                if (o.a()) {
                    o oVar2 = r1.this.c;
                    oVar2.b("AppLovinFullscreenActivity", "Unhandled click on widget: " + view);
                    return;
                }
                return;
            }
            r1.e(r1.this);
            if (r1.this.a.a1()) {
                r1 r1Var2 = r1.this;
                r1Var2.e("javascript:al_onCloseButtonTapped(" + r1.this.w + "," + r1.this.y + "," + r1.this.z + ");");
            }
            List P = r1.this.a.P();
            o oVar3 = r1.this.c;
            if (o.a()) {
                o oVar4 = r1.this.c;
                oVar4.a("AppLovinFullscreenActivity", "Handling close button tap " + r1.this.w + " with multi close delay: " + P);
            }
            if (P == null || P.size() <= r1.this.w) {
                r1.this.a("native_close_button");
                return;
            }
            r1.this.x.add(Long.valueOf(SystemClock.elapsedRealtime() - r1.this.q));
            List N = r1.this.a.N();
            if (N != null && N.size() > r1.this.w) {
                r1 r1Var3 = r1.this;
                r1Var3.k.a((e.a) N.get(r1Var3.w));
            }
            o oVar5 = r1.this.c;
            if (o.a()) {
                o oVar6 = r1.this.c;
                oVar6.a("AppLovinFullscreenActivity", "Scheduling next close button with delay: " + P.get(r1.this.w));
            }
            r1.this.k.setVisibility(8);
            r1 r1Var4 = r1.this;
            r1Var4.a(r1Var4.k, (long) ((Integer) P.get(r1Var4.w)).intValue(), (Runnable) new eyd3OXAZgV(this, 1));
        }

        public /* synthetic */ g(r1 r1Var, a aVar) {
            this();
        }
    }

    public r1(com.applovin.impl.sdk.ad.b bVar, Activity activity, Map map, k kVar, AppLovinAdClickListener appLovinAdClickListener, AppLovinAdDisplayListener appLovinAdDisplayListener, AppLovinAdVideoPlaybackListener appLovinAdVideoPlaybackListener) {
        Handler handler = new Handler(Looper.getMainLooper());
        this.f = handler;
        this.a = bVar;
        this.f3454b = kVar;
        this.c = kVar.O();
        this.d = activity;
        this.e = bVar.b0();
        this.E = appLovinAdClickListener;
        this.F = appLovinAdDisplayListener;
        this.G = appLovinAdVideoPlaybackListener;
        c2 c2Var = new c2(activity, kVar);
        this.H = c2Var;
        c2Var.a(this);
        this.L = new d0(kVar);
        g gVar = new g(this, (a) null);
        if (((Boolean) kVar.a(l4.r2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.render_process_gone"));
        }
        if (((Boolean) kVar.a(l4.x2)).booleanValue()) {
            AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.al_onPoststitialShow_evaluation_error"));
        }
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_shown"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_hidden"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_tabs_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.custom_intent_launch_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.external_redirect_failure"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_success"));
        AppLovinBroadcastManager.registerReceiver(this, new IntentFilter("com.applovin.preload_failure"));
        p1 p1Var = new p1(kVar.y0(), AppLovinAdSize.INTERSTITIAL, activity);
        this.i = p1Var;
        p1Var.setAdClickListener(gVar);
        this.i.setAdDisplayListener(new a());
        bVar.h().putString("ad_view_address", r7.a((View) this.i));
        this.i.getController().a((a.b) this);
        x1 x1Var = new x1(map, kVar);
        if (x1Var.c()) {
            this.j = new com.applovin.impl.adview.k(x1Var, activity);
        }
        kVar.k().trackImpression(bVar);
        List P = bVar.P();
        if (bVar.s() >= 0 || P != null) {
            com.applovin.impl.adview.g gVar2 = new com.applovin.impl.adview.g(bVar.q(), activity);
            this.k = gVar2;
            gVar2.setVisibility(8);
            gVar2.setOnClickListener(gVar);
        } else {
            this.k = null;
        }
        com.applovin.impl.adview.g gVar3 = new com.applovin.impl.adview.g(e.a.WHITE_ON_TRANSPARENT, activity);
        this.l = gVar3;
        gVar3.setOnClickListener(new cWbN6pumKk(this, 6));
        if (bVar.e1()) {
            this.h = new b();
        } else {
            this.h = null;
        }
        this.g = new c(kVar);
        if (bVar.d1()) {
            this.D = kVar.q().b();
            this.C = new d(handler, kVar);
            activity.getContentResolver().registerContentObserver(Settings.System.CONTENT_URI.buildUpon().appendPath("volume_music_speaker").build(), false, this.C);
        }
    }

    /* access modifiers changed from: private */
    public boolean A() {
        return c() >= 0;
    }

    private void C() {
        if (this.h != null) {
            this.f3454b.q().a(this.h);
        }
        if (this.g != null) {
            this.f3454b.e().a(this.g);
        }
    }

    public static /* synthetic */ int e(r1 r1Var) {
        int i2 = r1Var.w;
        r1Var.w = i2 + 1;
        return i2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void k() {
        if (this.a.b0() <= this.e && !d.a(this.d)) {
            if (o.a()) {
                this.c.d("AppLovinFullscreenActivity", "Ad reshow timed out. Will attempt to bring existing ad activity to front.");
            }
            this.p = false;
            long c2 = this.a.c();
            if (c2 > 0) {
                a(c2).a(g4.h, (g4.b) new C3388OooOOo(this));
            } else {
                f("app_relaunch_reshow_timed_out");
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void l() {
        if (!this.a.N0().getAndSet(true)) {
            this.f3454b.q0().a((w4) new a6(this.a, this.f3454b), r5.b.OTHER);
        }
    }

    public abstract void B();

    public abstract void a(ViewGroup viewGroup);

    public abstract void b(long j2);

    public void g() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling render process crash");
        }
        this.t = true;
    }

    public boolean h() {
        return this.s;
    }

    public boolean i() {
        return AppLovinAdType.INCENTIVIZED == this.a.getType();
    }

    public boolean j() {
        return this.d instanceof AppLovinFullscreenActivity;
    }

    public void m() {
        if (!this.p && this.o.compareAndSet(false, true)) {
            l2.b(this.F, (AppLovinAd) this.a);
            this.f3454b.I().b((Object) this.a);
            HashMap hashMap = new HashMap();
            com.applovin.impl.sdk.ad.b bVar = this.a;
            if (bVar != null) {
                CollectionUtils.putStringIfValid("source", bVar.F(), hashMap);
                CollectionUtils.putStringIfValid("details", a2.b(this.a), hashMap);
            }
            this.f3454b.g().a(y1.t, this.a, (Map) hashMap);
        }
    }

    public abstract void n();

    public void o() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.d();
        }
    }

    public void onReceive(Intent intent, Map map) {
        String action = intent.getAction();
        if (action != null) {
            char c2 = 65535;
            switch (action.hashCode()) {
                case -1852867992:
                    if (action.equals("com.applovin.al_onPoststitialShow_evaluation_error")) {
                        c2 = 0;
                        break;
                    }
                    break;
                case -1770043299:
                    if (action.equals("com.applovin.custom_intent_launch_failure")) {
                        c2 = 1;
                        break;
                    }
                    break;
                case -1638166742:
                    if (action.equals("com.applovin.external_redirect_success")) {
                        c2 = 2;
                        break;
                    }
                    break;
                case -859884819:
                    if (action.equals("com.applovin.custom_tabs_failure")) {
                        c2 = 3;
                        break;
                    }
                    break;
                case -857571151:
                    if (action.equals("com.applovin.external_redirect_failure")) {
                        c2 = 4;
                        break;
                    }
                    break;
                case -794532889:
                    if (action.equals("com.applovin.custom_tabs_hidden")) {
                        c2 = 5;
                        break;
                    }
                    break;
                case -292584652:
                    if (action.equals("com.applovin.custom_tabs_shown")) {
                        c2 = 6;
                        break;
                    }
                    break;
                case -269649010:
                    if (action.equals("com.applovin.render_process_gone")) {
                        c2 = 7;
                        break;
                    }
                    break;
                case 329711075:
                    if (action.equals("com.applovin.preload_success")) {
                        c2 = 8;
                        break;
                    }
                    break;
                case 1110306666:
                    if (action.equals("com.applovin.preload_failure")) {
                        c2 = 9;
                        break;
                    }
                    break;
                case 1744328406:
                    if (action.equals("com.applovin.custom_intent_launch_success")) {
                        c2 = 10;
                        break;
                    }
                    break;
            }
            switch (c2) {
                case 0:
                    f();
                    return;
                case 1:
                case 10:
                    a(action, map);
                    return;
                case 2:
                case 4:
                    c(action, map);
                    return;
                case 3:
                case 5:
                case 6:
                    b(action, map);
                    return;
                case 7:
                    if (!this.t) {
                        g();
                        return;
                    }
                    return;
                case 8:
                case 9:
                    d(action, map);
                    return;
                default:
                    return;
            }
        }
    }

    public void p() {
        t6 t6Var = this.I;
        if (t6Var != null) {
            t6Var.e();
        }
    }

    public void q() {
        com.applovin.impl.adview.b f2;
        if (this.i != null && this.a.F0() && (f2 = this.i.getController().f()) != null) {
            this.L.a((View) f2, (d0.c) new C3388OooOOo(this));
        }
    }

    public void r() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onBackPressed()");
        }
        if (this.M) {
            a("back_button");
        }
        if (this.a.a1()) {
            e("javascript:onBackPressed();");
        }
    }

    public void s() {
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView != null) {
            ViewParent parent = appLovinAdView.getParent();
            this.i.destroy();
            this.i = null;
            if ((parent instanceof ViewGroup) && j()) {
                ((ViewGroup) parent).removeAllViews();
            }
        }
        n();
        m();
        this.E = null;
        this.F = null;
        this.G = null;
        this.d = null;
        AppLovinBroadcastManager.unregisterReceiver(this);
    }

    public void t() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onPause()");
        }
        d("javascript:al_onAppPaused();");
        if (this.H.b()) {
            this.H.a();
        }
        o();
    }

    public void u() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onResume()");
        }
        d("javascript:al_onAppResumed();");
        p();
        if (this.H.b()) {
            this.H.a();
        }
    }

    public void v() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "onStop()");
        }
    }

    public abstract void w();

    public abstract void x();

    public void y() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Setting ad fully watched");
        }
        this.K = true;
    }

    public boolean z() {
        return this.p;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(View view) {
        a("backup_close_button");
    }

    /* access modifiers changed from: private */
    public void e() {
        if (A()) {
            if (o.a()) {
                this.c.d("AppLovinFullscreenActivity", "App relaunch detected with launcher activity. Will attempt to re-show the ad");
            }
            this.p = true;
            long f2 = this.a.f();
            if (f2 >= 0) {
                a((Runnable) new C3390OooOOoo(this, 0), f2);
                return;
            }
            return;
        }
        f("app_relaunch");
    }

    private void f(String str) {
        if (!this.o.get()) {
            AppLovinSdkUtils.runOnUiThread(new C3389OooOOo0(this, str, 0));
        }
    }

    public long c() {
        com.applovin.impl.sdk.ad.b bVar = this.a;
        if (bVar == null) {
            return -1;
        }
        return bVar.g();
    }

    public void d(boolean z2) {
        this.p = z2;
    }

    /* JADX WARNING: type inference failed for: r12v0, types: [com.applovin.impl.r1] */
    /* JADX WARNING: type inference failed for: r1v11, types: [com.applovin.impl.s1] */
    /* JADX WARNING: type inference failed for: r1v12, types: [com.applovin.impl.v1] */
    /* JADX WARNING: type inference failed for: r1v13, types: [com.applovin.impl.u1] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.applovin.impl.sdk.ad.b r13, com.applovin.sdk.AppLovinAdClickListener r14, com.applovin.sdk.AppLovinAdDisplayListener r15, com.applovin.sdk.AppLovinAdVideoPlaybackListener r16, java.util.Map r17, com.applovin.impl.sdk.k r18, android.app.Activity r19, com.applovin.impl.r1.f r20) {
        /*
            r9 = r18
            r0 = r13
            r10 = r20
            boolean r1 = r0 instanceof com.applovin.impl.b7
            java.lang.String r11 = " and throwable: "
            if (r1 == 0) goto L_0x003b
            com.applovin.impl.u1 r12 = new com.applovin.impl.u1     // Catch:{ all -> 0x001e }
            r1 = r12
            r2 = r13
            r3 = r19
            r4 = r17
            r5 = r18
            r6 = r14
            r7 = r15
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x001e }
            goto L_0x0081
        L_0x001e:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create FullscreenVastVideoAdPresenter with sdk: "
            r1.<init>(r2)
            r1.append(r9)
            r1.append(r11)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r10.a(r1, r0)
            return
        L_0x003b:
            boolean r1 = r13.hasVideoUrl()
            if (r1 == 0) goto L_0x0070
            com.applovin.impl.v1 r12 = new com.applovin.impl.v1     // Catch:{ all -> 0x0053 }
            r1 = r12
            r2 = r13
            r3 = r19
            r4 = r17
            r5 = r18
            r6 = r14
            r7 = r15
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0053 }
            goto L_0x0081
        L_0x0053:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create FullscreenVideoAdPresenter with sdk: "
            r1.<init>(r2)
            r1.append(r9)
            r1.append(r11)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r10.a(r1, r0)
            return
        L_0x0070:
            com.applovin.impl.s1 r12 = new com.applovin.impl.s1     // Catch:{ all -> 0x0088 }
            r1 = r12
            r2 = r13
            r3 = r19
            r4 = r17
            r5 = r18
            r6 = r14
            r7 = r15
            r8 = r16
            r1.<init>(r2, r3, r4, r5, r6, r7, r8)     // Catch:{ all -> 0x0088 }
        L_0x0081:
            r12.C()
            r10.a(r12)
            return
        L_0x0088:
            r0 = move-exception
            java.lang.StringBuilder r1 = new java.lang.StringBuilder
            java.lang.String r2 = "Failed to create FullscreenGraphicAdPresenter with sdk: "
            r1.<init>(r2)
            r1.append(r9)
            r1.append(r11)
            java.lang.String r2 = r0.getMessage()
            r1.append(r2)
            java.lang.String r1 = r1.toString()
            r10.a(r1, r0)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.r1.a(com.applovin.impl.sdk.ad.b, com.applovin.sdk.AppLovinAdClickListener, com.applovin.sdk.AppLovinAdDisplayListener, com.applovin.sdk.AppLovinAdVideoPlaybackListener, java.util.Map, com.applovin.impl.sdk.k, android.app.Activity, com.applovin.impl.r1$f):void");
    }

    public void b(boolean z2) {
        if (o.a()) {
            o oVar = this.c;
            oVar.d("AppLovinFullscreenActivity", "onWindowFocusChanged(boolean) - " + z2);
        }
        d("javascript:al_onWindowFocusChanged( " + z2 + " );");
        t6 t6Var = this.J;
        if (t6Var == null) {
            return;
        }
        if (z2) {
            t6Var.e();
        } else {
            t6Var.d();
        }
    }

    public void d(String str) {
        if (this.a.J0()) {
            a(str, 0);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(String str) {
        o.h("AppLovinFullscreenActivity", "Dismissing on-screen ad due to " + str);
        try {
            a(str);
        } catch (Throwable unused) {
        }
    }

    public void f() {
        if (o.a()) {
            this.c.d("AppLovinFullscreenActivity", "Handling al_onPoststitialShow evaluation error");
        }
    }

    public int d() {
        int u2 = this.a.u();
        return (u2 <= 0 && ((Boolean) this.f3454b.a(l4.o2)).booleanValue()) ? this.u + 1 : u2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(String str) {
        com.applovin.impl.adview.b f2;
        AppLovinAdView appLovinAdView = this.i;
        if (appLovinAdView != null && (f2 = appLovinAdView.getController().f()) != null) {
            f2.a(str);
        }
    }

    private void d(String str, Map map) {
        e(b8.d(str, map));
    }

    public void c(boolean z2) {
        a(z2, ((Long) this.f3454b.a(l4.p2)).longValue());
        if (!this.a.E0()) {
            l2.a(this.F, (AppLovinAd) this.a);
        }
        this.f3454b.I().a((Object) this.a);
        if (!this.a.E0() && (this.a.hasVideoUrl() || i())) {
            l2.a(this.G, (AppLovinAd) this.a);
        }
        new a4(this.d).a(this.a);
        this.a.setHasShown(true);
    }

    public void e(String str) {
        a(str, 0);
    }

    private void b(String str, Map map) {
        e(b8.b(str, map));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(boolean z2, Void voidR, Void voidR2) {
        if (!z2) {
            f("app_relaunch_bring_to_front_failed");
        }
    }

    private g4 a(long j2) {
        g4 g4Var = new g4("bringAdActivityToFront");
        e eVar = new e(g4Var);
        this.f3454b.e().a(eVar);
        Intent intent = new Intent(this.d, AppLovinFullscreenActivity.class);
        intent.setFlags(131072);
        this.d.startActivity(intent);
        a((Runnable) new SJowARcXwM(this, 18, eVar, g4Var), j2);
        return g4Var;
    }

    public void c(long j2) {
        if (o.a()) {
            o oVar = this.c;
            oVar.a("AppLovinFullscreenActivity", "Scheduling report reward in " + TimeUnit.MILLISECONDS.toSeconds(j2) + " seconds...");
        }
        this.I = t6.a(j2, this.f3454b, new C3390OooOOoo(this, 1));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, g4 g4Var) {
        this.f3454b.e().b(bVar);
        if (!g4Var.c()) {
            g4Var.a((Object) null);
        }
    }

    private void c(String str, Map map) {
        e(b8.c(str, map));
    }

    public boolean a(boolean z2) {
        List a2 = a7.a(z2, this.a, this.f3454b, (Context) this.d);
        if (a2.isEmpty()) {
            return false;
        }
        if (((Boolean) this.f3454b.a(l4.s5)).booleanValue()) {
            if (o.a()) {
                this.c.b("AppLovinFullscreenActivity", "Dismissing ad due to missing resources: " + a2);
            }
            if (((Boolean) this.f3454b.a(l4.v5)).booleanValue()) {
                AppLovinAdDisplayListener appLovinAdDisplayListener = this.F;
                if (appLovinAdDisplayListener instanceof f2) {
                    l2.a(appLovinAdDisplayListener, "Missing ad resources");
                }
            } else {
                h2.a(this.a, this.F, "Missing ad resources", (Throwable) null, (AppLovinFullscreenActivity) null);
            }
            a("missing_ad_resources");
            String str = "Missing ad resources: " + a2;
            HashMap<String, String> hashMap = CollectionUtils.hashMap("error_message", str);
            CollectionUtils.putStringIfValid("details", "Failing ad display", hashMap);
            this.f3454b.E().a(y1.r0, "missingCachedAdResources", (Map) hashMap);
            HashMap<String, String> hashMap2 = CollectionUtils.hashMap("source", "missingCachedAdResources");
            CollectionUtils.putStringIfValid("error_message", str, hashMap2);
            this.f3454b.g().a(y1.s, this.a, (Map) hashMap2);
            return ((Boolean) this.f3454b.a(l4.u5)).booleanValue();
        }
        if (o.a()) {
            this.c.b("AppLovinFullscreenActivity", "Streaming ad due to missing ad resources: " + a2);
        }
        this.a.S0();
        HashMap hashMap3 = new HashMap();
        CollectionUtils.putStringIfValid("error_message", "Missing ad resources: " + a2, hashMap3);
        CollectionUtils.putStringIfValid("details", "Streaming ad", hashMap3);
        this.f3454b.E().a(y1.r0, "missingCachedAdResources", (Map) hashMap3);
        return false;
    }

    public void a(String str) {
        this.s = true;
        long elapsedRealtime = SystemClock.elapsedRealtime() - this.m;
        if (o.a()) {
            o oVar = this.c;
            oVar.d("AppLovinFullscreenActivity", "Dismissing ad after " + TimeUnit.MILLISECONDS.toSeconds(elapsedRealtime) + " seconds from source: " + str);
        }
        com.applovin.impl.sdk.ad.b bVar = this.a;
        if (bVar != null) {
            bVar.getAdEventTracker().f();
        }
        this.f.removeCallbacksAndMessages((Object) null);
        com.applovin.impl.sdk.ad.b bVar2 = this.a;
        a("javascript:al_onPoststitialDismiss();", bVar2 != null ? (long) bVar2.G() : 0);
        if (((Boolean) this.f3454b.a(l4.l6)).booleanValue()) {
            com.applovin.impl.sdk.ad.b bVar3 = this.a;
            if (bVar3 != null) {
                bVar3.a(str);
            }
            n();
        }
        m();
        this.L.b();
        if (this.h != null) {
            this.f3454b.q().b(this.h);
        }
        if (this.g != null) {
            this.f3454b.e().b(this.g);
        }
        if (this.C != null) {
            this.d.getContentResolver().unregisterContentObserver(this.C);
            this.C = null;
        }
        if (j()) {
            this.d.finish();
            return;
        }
        this.f3454b.O();
        if (o.a()) {
            this.f3454b.O().a("AppLovinFullscreenActivity", "Fullscreen ad shown in container view dismissed, destroying the presenter.");
        }
        s();
    }

    public void a(Configuration configuration) {
        if (o.a()) {
            o oVar = this.c;
            oVar.d("AppLovinFullscreenActivity", "onConfigurationChanged(Configuration) -  " + configuration);
        }
    }

    public void a(int i2, KeyEvent keyEvent) {
        if (this.c != null && o.a()) {
            o oVar = this.c;
            oVar.d("AppLovinFullscreenActivity", "onKeyDown(int, KeyEvent) -  " + i2 + ", " + keyEvent);
        }
    }

    public void a(String str, long j2) {
        if (j2 >= 0 && StringUtils.isValidString(str)) {
            a((Runnable) new C3389OooOOo0(this, str, 1), j2);
        }
    }

    public void a(com.applovin.impl.adview.g gVar, long j2, Runnable runnable) {
        if (j2 < ((Long) this.f3454b.a(l4.U1)).longValue()) {
            this.J = t6.a(TimeUnit.SECONDS.toMillis(j2), this.f3454b, new C3387OooOOOo(gVar, runnable, 0));
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(com.applovin.impl.adview.g gVar, Runnable runnable) {
        gVar.bringToFront();
        runnable.run();
    }

    public void a(int i2, boolean z2, boolean z3, long j2) {
        int i3 = i2;
        if (!this.p && this.n.compareAndSet(false, true)) {
            if (this.a.hasVideoUrl() || i()) {
                l2.a(this.G, (AppLovinAd) this.a, (double) i3, z3);
            }
            long elapsedRealtime = SystemClock.elapsedRealtime() - this.m;
            this.f3454b.k().trackVideoEnd(this.a, TimeUnit.MILLISECONDS.toSeconds(elapsedRealtime), i2, z2);
            long j3 = -1;
            if (this.q != -1) {
                j3 = SystemClock.elapsedRealtime() - this.q;
            }
            this.f3454b.k().trackFullScreenAdClosed(this.a, j3, this.x, j2, this.B, this.A);
            if (o.a()) {
                o oVar = this.c;
                StringBuilder sb = new StringBuilder("Video ad ended at percent: ");
                sb.append(i3);
                sb.append("%, elapsedTime: ");
                sb.append(elapsedRealtime);
                OooOOO0.OooOOo(sb, "ms, skipTimeMillis: ", j2, "ms, closeTimeMillis: ");
                oVar.a("AppLovinFullscreenActivity", C2371HISPj7KHQ7.OooO0o(sb, j3, "ms"));
            }
        }
    }

    public void a(com.applovin.impl.adview.a aVar) {
        if (o.a()) {
            this.c.a("AppLovinFullscreenActivity", "Fully watched from ad web view...");
        }
        this.K = true;
    }

    public void a(boolean z2, long j2) {
        if (this.a.T0()) {
            a(z2 ? "javascript:al_mute();" : "javascript:al_unmute();", j2);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        if (((Boolean) this.f3454b.a(l4.M0)).booleanValue()) {
            this.f3454b.H().c(this.a, k.o());
        }
        Map a2 = a2.a((AppLovinAdImpl) this.a);
        a2.putAll(a2.a(this.a));
        this.f3454b.E().d(y1.q0, a2);
        if (((Boolean) this.f3454b.a(l4.P5)).booleanValue()) {
            y();
        }
        if (((Boolean) this.f3454b.a(l4.L5)).booleanValue()) {
            a("black_view_auto_dismiss");
            return;
        }
        this.M = ((Boolean) this.f3454b.a(l4.M5)).booleanValue();
        if (((Boolean) this.f3454b.a(l4.N5)).booleanValue()) {
            B();
        }
    }

    private void a(String str, Map map) {
        e(b8.a(str, map));
    }

    public void a(Runnable runnable, long j2) {
        AppLovinSdkUtils.runOnUiThreadDelayed(runnable, j2, this.f);
    }
}
