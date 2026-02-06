package com.applovin.impl;

import android.content.pm.PackageInfo;
import android.content.pm.PackageManager;
import android.text.TextUtils;
import android.webkit.WebSettings;
import android.webkit.WebView;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdkUtils;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00ooOO.C3407Wja3o2vx62;

public abstract class a8 {
    private static String a;

    /* renamed from: b  reason: collision with root package name */
    private static final Object f3262b = new Object();
    private static final AtomicBoolean c = new AtomicBoolean();
    private static int d;
    private static String e;
    private static String f;
    private static final AtomicBoolean g = new AtomicBoolean();

    static {
        k kVar = k.C0;
        if (kVar == null || !((Boolean) kVar.a(l4.T3)).booleanValue() || !e()) {
            a = "";
            o4.b(n4.I, (Object) null, k.o());
            return;
        }
        a = (String) o4.a(n4.I, (Object) "", k.o());
    }

    public static void a(k kVar) {
        if (!c.getAndSet(true)) {
            AppLovinSdkUtils.runOnUiThread(new C3407Wja3o2vx62(0, kVar));
        }
    }

    public static String b() {
        return f;
    }

    public static String c() {
        return e;
    }

    public static int d() {
        return d;
    }

    private static boolean e() {
        boolean isValidString;
        synchronized (f3262b) {
            isValidString = StringUtils.isValidString((String) o4.a(n4.I, (Object) "", k.o()));
        }
        return isValidString;
    }

    public static void b(k kVar) {
        if (!g.getAndSet(true)) {
            PackageInfo c2 = c(kVar);
            if (c2 == null) {
                kVar.O();
                if (o.a()) {
                    kVar.O().b("WebViewDataCollector", "Failed to get WebView package info");
                    return;
                }
                return;
            }
            d = c2.versionCode;
            e = c2.versionName;
            f = c2.packageName;
        }
    }

    private static PackageInfo c(k kVar) {
        PackageManager packageManager = k.o().getPackageManager();
        if (k0.g()) {
            return WebView.getCurrentWebViewPackage();
        }
        for (String packageInfo : kVar.c(l4.e4)) {
            try {
                return packageManager.getPackageInfo(packageInfo, 0);
            } catch (Throwable unused) {
            }
        }
        return null;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void d(k kVar) {
        try {
            synchronized (f3262b) {
                String defaultUserAgent = WebSettings.getDefaultUserAgent(k.o());
                if (TextUtils.isEmpty(defaultUserAgent)) {
                    kVar.O();
                    if (o.a()) {
                        kVar.O().b("WebViewDataCollector", "Collected invalid user agent");
                    }
                    kVar.E().a(y1.F0, "collectedInvalidUserAgent");
                    return;
                }
                a = defaultUserAgent;
                o4.b(n4.I, (Object) a, k.o());
            }
        } catch (Throwable th) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("WebViewDataCollector", "Failed to collect user agent", th);
            }
            kVar.E().a("WebViewDataCollector", "collectUserAgent", th);
        }
    }

    public static String a() {
        String str;
        synchronized (f3262b) {
            str = a;
        }
        return str;
    }
}
