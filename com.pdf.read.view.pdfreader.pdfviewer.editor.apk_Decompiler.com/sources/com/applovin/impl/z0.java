package com.applovin.impl;

import android.app.Activity;
import android.content.ActivityNotFoundException;
import android.content.Context;
import android.content.Intent;
import android.graphics.Color;
import android.graphics.drawable.Drawable;
import android.graphics.drawable.GradientDrawable;
import android.graphics.drawable.StateListDrawable;
import android.net.Uri;
import android.os.Build;
import android.os.Bundle;
import android.os.SystemClock;
import android.view.MotionEvent;
import android.view.View;
import android.view.ViewTreeObserver;
import android.view.animation.AlphaAnimation;
import android.widget.FrameLayout;
import com.applovin.creative.MaxCreativeDebuggerActivity;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.d;
import com.applovin.impl.h1;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.BundleUtils;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.fasterxml.jackson.core.util.MinimalPrettyPrinter;
import com.ironsource.d9;
import com.vungle.ads.internal.protos.Sdk$SDKError;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00O00oO.OooOo;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3403Oooo0O0;
import oOOO0O0O.o00ooOO.Oooo0;

public class z0 implements h1.a {
    /* access modifiers changed from: private */
    public static WeakReference m;
    /* access modifiers changed from: private */
    public static final AtomicBoolean n = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3587b;
    private final List c = new ArrayList(10);
    private final Object d = new Object();
    /* access modifiers changed from: private */
    public final y0 e;
    private WeakReference f = new WeakReference((Object) null);
    private h1 g;
    private t6 h;
    private int i;
    private boolean j;
    private long k;
    private boolean l;

    public class a extends b {
        public a() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                o.g("AppLovinSdk", "Started Creative Debugger");
                if (!z0.this.h() || z0.m.get() != activity) {
                    MaxCreativeDebuggerActivity maxCreativeDebuggerActivity = (MaxCreativeDebuggerActivity) activity;
                    WeakReference unused = z0.m = new WeakReference(maxCreativeDebuggerActivity);
                    maxCreativeDebuggerActivity.a(z0.this.e, z0.this.a.e());
                }
                z0.n.set(false);
            }
        }

        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxCreativeDebuggerActivity) {
                o.g("AppLovinSdk", "Creative Debugger destroyed");
                WeakReference unused = z0.m = null;
            }
        }
    }

    public class b implements d.b {
        final /* synthetic */ Object a;

        public b(Object obj) {
            this.a = obj;
        }

        public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
            maxCreativeDebuggerDisplayedAdActivity.a(new l1(this.a, z0.this.a.I().b()), z0.this.a);
            z0.n.set(false);
        }
    }

    public z0(k kVar) {
        this.a = kVar;
        Context o = k.o();
        this.f3587b = o;
        this.e = new y0(o);
    }

    private void e(Object obj) {
        o.g("AppLovinSdk", "Starting Creative Debugger for current fullscreen ad...");
        d.a(this.f3587b, MaxCreativeDebuggerDisplayedAdActivity.class, this.a.e(), new b(obj));
    }

    private Drawable f() {
        GradientDrawable gradientDrawable = new GradientDrawable();
        gradientDrawable.setShape(1);
        gradientDrawable.setColor(Color.rgb(5, Sdk$SDKError.Reason.MRAID_JS_WRITE_FAILED_VALUE, 170));
        GradientDrawable gradientDrawable2 = new GradientDrawable();
        gradientDrawable2.setShape(1);
        gradientDrawable2.setColor(Color.rgb(2, 98, 127));
        StateListDrawable stateListDrawable = new StateListDrawable();
        stateListDrawable.addState(new int[]{16842919}, gradientDrawable2);
        stateListDrawable.addState(new int[0], gradientDrawable);
        return stateListDrawable;
    }

    /* access modifiers changed from: private */
    public boolean h() {
        WeakReference weakReference = m;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void i() {
        long seconds = TimeUnit.MILLISECONDS.toSeconds(SystemClock.elapsedRealtime() - this.k);
        if (this.k != 0 && seconds >= 10) {
            this.a.E().a(y1.d, "showingMediationDebuggerFromHoldingCreativeDebuggerButton");
            this.a.X0();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void j() {
        this.i = 0;
    }

    private void m() {
        this.a.e().a(new a());
    }

    public boolean g() {
        return ((Boolean) this.a.a(l4.i1)).booleanValue() && this.a.n0().isCreativeDebuggerEnabled();
    }

    public void k() {
        h1 h1Var = this.g;
        if (h1Var != null) {
            h1Var.b();
        }
    }

    public void l() {
        if (g()) {
            this.j = ((Boolean) this.a.a(l4.j1)).booleanValue();
            if (this.g == null) {
                this.g = new h1(this.a, this);
            }
            this.g.a();
        }
    }

    public void n() {
        ArrayList arrayList;
        if (h() || !n.compareAndSet(false, true)) {
            o.h("AppLovinSdk", "Creative Debugger is already showing");
            return;
        }
        Object a2 = this.a.I().a();
        if (a2 != null) {
            e(a2);
            return;
        }
        synchronized (this.d) {
            arrayList = new ArrayList(this.c);
        }
        this.e.a(arrayList, this.a);
        if (!this.l) {
            m();
            this.l = true;
        }
        o.g("AppLovinSdk", "Starting Creative Debugger...");
        d.a(this.f3587b, MaxCreativeDebuggerActivity.class);
    }

    public void b() {
        if (this.i == 0) {
            this.h = t6.a(TimeUnit.SECONDS.toMillis(3), this.a, new Oooo0(this, 0));
        }
        int i2 = this.i;
        if (i2 % 2 == 0) {
            this.i = i2 + 1;
        }
    }

    public void d(Object obj) {
        if (!g() || obj == null) {
            return;
        }
        if (l3.a(obj) && !c(obj)) {
            return;
        }
        if (!l3.b(obj) || !c(obj)) {
            synchronized (this.d) {
                try {
                    this.c.add(0, new l1(obj, System.currentTimeMillis()));
                    if (this.c.size() > 10) {
                        List list = this.c;
                        list.remove(list.size() - 1);
                    }
                } catch (Throwable th) {
                    throw th;
                }
            }
        }
    }

    private boolean c(Object obj) {
        MaxAdFormat maxAdFormat;
        if (obj instanceof com.applovin.impl.sdk.ad.b) {
            maxAdFormat = ((com.applovin.impl.sdk.ad.b) obj).getAdZone().d();
        } else {
            maxAdFormat = obj instanceof q2 ? ((q2) obj).getFormat() : null;
        }
        return maxAdFormat != null && maxAdFormat.isFullscreenAd();
    }

    /* access modifiers changed from: private */
    public void e() {
        if (g() && this.f.get() == null && !h()) {
            Activity b2 = this.a.e().b();
            if (b2 == null) {
                this.a.O();
                if (o.a()) {
                    this.a.O().b("AppLovinSdk", "Failed to display Creative Debugger button");
                    return;
                }
                return;
            }
            View findViewById = b2.findViewById(16908290);
            if (findViewById instanceof FrameLayout) {
                FrameLayout frameLayout = (FrameLayout) findViewById;
                View a2 = a(frameLayout, b2);
                frameLayout.addView(a2);
                AlphaAnimation alphaAnimation = new AlphaAnimation(0.0f, 1.0f);
                alphaAnimation.setDuration(150);
                a2.startAnimation(alphaAnimation);
                ViewTreeObserver viewTreeObserver = findViewById.getViewTreeObserver();
                C3403Oooo0O0 oooo0O0 = new C3403Oooo0O0(this, 0, a2, frameLayout);
                viewTreeObserver.addOnGlobalLayoutListener(oooo0O0);
                AppLovinSdkUtils.runOnUiThreadDelayed(new OooOo(this, a2, frameLayout, viewTreeObserver, oooo0O0, 2), TimeUnit.SECONDS.toMillis(5));
                this.f = new WeakReference(a2);
            }
        }
    }

    public void a() {
        int i2 = this.i;
        if (i2 % 2 == 1) {
            this.i = i2 + 1;
        }
        if (this.i / 2 == 2) {
            AppLovinSdkUtils.runOnUiThread(new Oooo0(this, 2));
            this.i = 0;
            this.h.a();
        }
    }

    private void b(View view, FrameLayout frameLayout) {
        if (this.j) {
            view.setOnTouchListener((View.OnTouchListener) null);
            this.k = 0;
        }
        frameLayout.removeView(view);
        this.f = new WeakReference((Object) null);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view, FrameLayout frameLayout) {
        if (view.getParent() == null && this.f.get() != null) {
            frameLayout.addView(view);
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view, FrameLayout frameLayout, ViewTreeObserver viewTreeObserver, ViewTreeObserver.OnGlobalLayoutListener onGlobalLayoutListener) {
        if (this.k <= 0 || !this.j) {
            b(view, frameLayout);
        } else {
            view.setVisibility(4);
        }
        if (viewTreeObserver.isAlive()) {
            viewTreeObserver.removeOnGlobalLayoutListener(onGlobalLayoutListener);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0020, code lost:
        r3 = new com.applovin.impl.j(r0, r2.a).a();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String b(java.lang.Object r3) {
        /*
            r2 = this;
            boolean r0 = r3 instanceof com.applovin.impl.sdk.ad.b
            if (r0 == 0) goto L_0x000f
            com.applovin.impl.sdk.ad.b r3 = (com.applovin.impl.sdk.ad.b) r3
            org.json.JSONObject r3 = r3.getOriginalFullResponse()
            java.lang.String r3 = r3.toString()
            return r3
        L_0x000f:
            boolean r0 = r3 instanceof com.applovin.impl.q2
            if (r0 == 0) goto L_0x0033
            r0 = r3
            com.applovin.impl.q2 r0 = (com.applovin.impl.q2) r0
            java.lang.String r0 = r0.E()
            boolean r3 = com.applovin.impl.l3.b((java.lang.Object) r3)
            if (r3 == 0) goto L_0x0032
            com.applovin.impl.j r3 = new com.applovin.impl.j
            com.applovin.impl.sdk.k r1 = r2.a
            r3.<init>(r0, r1)
            org.json.JSONObject r3 = r3.a()
            if (r3 == 0) goto L_0x0032
            java.lang.String r3 = r3.toString()
            return r3
        L_0x0032:
            return r0
        L_0x0033:
            r3 = 0
            return r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z0.b(java.lang.Object):java.lang.String");
    }

    /* JADX WARNING: type inference failed for: r0v4, types: [android.widget.ImageButton, android.widget.ImageView, android.view.View] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private android.view.View a(android.widget.FrameLayout r6, android.app.Activity r7) {
        /*
            r5 = this;
            r0 = 40
            int r0 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r0)
            int r1 = r0 / 10
            android.widget.FrameLayout$LayoutParams r2 = new android.widget.FrameLayout$LayoutParams
            r3 = 8388629(0x800015, float:1.1754973E-38)
            r2.<init>(r0, r0, r3)
            r2.setMargins(r1, r1, r1, r1)
            android.widget.ImageButton r0 = new android.widget.ImageButton     // Catch:{ all -> 0x0030 }
            r0.<init>(r7)     // Catch:{ all -> 0x0030 }
            android.content.res.Resources r3 = r7.getResources()     // Catch:{ all -> 0x0030 }
            int r4 = com.applovin.sdk.R.drawable.applovin_ic_white_small     // Catch:{ all -> 0x0030 }
            android.graphics.drawable.Drawable r3 = r3.getDrawable(r4)     // Catch:{ all -> 0x0030 }
            r0.setImageDrawable(r3)     // Catch:{ all -> 0x0030 }
            android.widget.ImageView$ScaleType r3 = android.widget.ImageView.ScaleType.FIT_CENTER     // Catch:{ all -> 0x0030 }
            r0.setScaleType(r3)     // Catch:{ all -> 0x0030 }
            int r3 = r1 * 2
            r0.setPadding(r1, r1, r1, r3)     // Catch:{ all -> 0x0030 }
            goto L_0x004b
        L_0x0030:
            android.widget.Button r0 = new android.widget.Button
            r0.<init>(r7)
            java.lang.String r1 = "ⓘ"
            r0.setText(r1)
            r1 = -1
            r0.setTextColor(r1)
            r1 = 0
            r0.setAllCaps(r1)
            r3 = 1101004800(0x41a00000, float:20.0)
            r4 = 2
            r0.setTextSize(r4, r3)
            r0.setPadding(r1, r1, r1, r1)
        L_0x004b:
            r0.setLayoutParams(r2)
            android.graphics.drawable.Drawable r1 = r5.f()
            r0.setBackground(r1)
            boolean r1 = r5.j
            if (r1 == 0) goto L_0x0062
            oOOO0O0O.o00ooOO.Oooo00o r1 = new oOOO0O0O.o00ooOO.Oooo00o
            r1.<init>(r5, r6)
            r0.setOnTouchListener(r1)
            goto L_0x006b
        L_0x0062:
            com.facebook.cWbN6pumKk r6 = new com.facebook.cWbN6pumKk
            r1 = 7
            r6.<init>(r5, r1)
            r0.setOnClickListener(r6)
        L_0x006b:
            boolean r6 = com.applovin.impl.k0.d()
            if (r6 == 0) goto L_0x007a
            r6 = 5
            int r6 = com.applovin.sdk.AppLovinSdkUtils.dpToPx(r7, r6)
            float r6 = (float) r6
            r0.setElevation(r6)
        L_0x007a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.z0.a(android.widget.FrameLayout, android.app.Activity):android.view.View");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ boolean a(FrameLayout frameLayout, View view, MotionEvent motionEvent) {
        if (motionEvent.getAction() == 0) {
            this.k = SystemClock.elapsedRealtime();
            AppLovinSdkUtils.runOnUiThreadDelayed(new Oooo0(this, 1), TimeUnit.SECONDS.toMillis(10));
        } else if (motionEvent.getAction() == 1 || motionEvent.getAction() == 3) {
            if (view.getVisibility() == 0) {
                this.k = 0;
                n();
            } else {
                b(view, frameLayout);
            }
        }
        return true;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        n();
    }

    /* JADX WARNING: type inference failed for: r0v10, types: [java.lang.Object[], java.io.Serializable] */
    public void a(l1 l1Var, Context context, boolean z) {
        Object a2 = l1Var.a();
        String a3 = a(l1Var);
        n2 n2Var = new n2();
        if (z) {
            n2Var.b("Please describe the issue you had with this ad:\n\n\n\n");
        }
        n2Var.b(a3);
        String b2 = this.a.z().b(a2);
        if (b2 != null) {
            n2Var.a("\nBid Response:\n");
            n2Var.a(b2);
        }
        String str = "MAX Ad Report";
        Intent createChooser = Intent.createChooser(new Intent("android.intent.action.SEND").setType("text/plain").putExtra("android.intent.extra.SUBJECT", a2 instanceof com.applovin.impl.sdk.ad.b ? "AppLovin Ad Report" : str).putExtra("android.intent.extra.TEXT", n2Var.toString()).setPackage((String) null), "Share Ad Report");
        if (z) {
            try {
                Intent intent = new Intent("android.intent.action.SENDTO", Uri.parse("mailto:"));
                if (a2 instanceof com.applovin.impl.sdk.ad.b) {
                    str = "AppLovin Ad Report";
                }
                Intent intent2 = intent.putExtra("android.intent.extra.SUBJECT", str).putExtra("android.intent.extra.TEXT", n2Var.toString()).setPackage("com.google.android.gm");
                String str2 = this.a.n0().getExtraParameters().get("creative_debugger_email_recipients");
                if (StringUtils.isValidString(str2)) {
                    intent2.putExtra("android.intent.extra.EMAIL", CollectionUtils.explode(str2).toArray());
                }
                context.startActivity(intent2);
            } catch (ActivityNotFoundException unused) {
                context.startActivity(createChooser);
            }
        } else {
            context.startActivity(createChooser);
        }
    }

    public String a(l1 l1Var) {
        Object a2 = l1Var.a();
        n2 n2Var = new n2();
        n2Var.b("Ad Info:\n");
        if (a2 instanceof com.applovin.impl.sdk.ad.b) {
            com.applovin.impl.sdk.ad.b bVar = (com.applovin.impl.sdk.ad.b) a2;
            n2Var.a("Network", "APPLOVIN").a(bVar).b(bVar);
        } else if (a2 instanceof q2) {
            n2Var.a((q2) a2);
        }
        n2Var.a(this.a);
        n2Var.a("Epoch Timestamp (ms)", Long.valueOf(l1Var.b()));
        n2 a3 = n2Var.a("\nDebug Info:\n").a("Platform", "fireos".equals(this.a.B().x()) ? "Fire OS" : d9.d).a("AppLovin SDK Version", AppLovinSdk.VERSION).a("Plugin Version", this.a.a(l4.B3)).a("App Package Name", this.f3587b.getPackageName());
        String str = Build.BRAND;
        String str2 = Build.MODEL;
        String str3 = Build.DEVICE;
        a3.a("Device", str + MinimalPrettyPrinter.DEFAULT_ROOT_VALUE_SEPARATOR + str2 + " (" + str3 + ")").a("OS Version", Build.VERSION.RELEASE).a("AppLovin Random Token", this.a.h0()).a("Ad Review Version", i.b()).a(a(a2)).a("User ID", this.a.w0().e() != null ? this.a.w0().e() : "None").a("MD", this.a.a(l4.t));
        return n2Var.toString();
    }

    private Bundle a(Object obj) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("CreativeDebuggerService", "Retrieving Ad Review info for ad: " + obj);
        }
        String a2 = a7.a(obj);
        Bundle a3 = this.a.j().a(a2);
        this.a.O();
        if (o.a()) {
            C3038OoooO.OooOOO0("Serve id: ", a2, this.a.O(), "CreativeDebuggerService");
        }
        this.a.O();
        if (o.a()) {
            o O2 = this.a.O();
            O2.a("CreativeDebuggerService", "Public data: " + a3);
        }
        if (a3 == null) {
            return null;
        }
        for (String next : a3.keySet()) {
            Object obj2 = a3.get(next);
            a3.remove(next);
            BundleUtils.put(StringUtils.toHumanReadableString(next), obj2, a3);
        }
        return a3;
    }
}
