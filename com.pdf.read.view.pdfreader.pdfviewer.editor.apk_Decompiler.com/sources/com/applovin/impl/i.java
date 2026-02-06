package com.applovin.impl;

import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxAdFormat;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.ironsource.nw;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import java.util.Set;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;

public class i implements AppLovinCommunicatorSubscriber {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Object f3320b = new Object();
    private final LinkedHashMap c = new a();
    private final Set d = Collections.synchronizedSet(new HashSet());

    public class a extends LinkedHashMap {
        public a() {
        }

        public boolean removeEldestEntry(Map.Entry entry) {
            return size() > 16;
        }
    }

    public interface b {
        void onCreativeIdGenerated(String str, String str2);
    }

    public i(k kVar) {
        this.a = kVar;
        if (c()) {
            AppLovinCommunicator.getInstance(k.o()).subscribe((AppLovinCommunicatorSubscriber) this, "safedk_ad_info");
        }
    }

    public Bundle a(String str) {
        Bundle bundle;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        synchronized (this.f3320b) {
            bundle = (Bundle) this.c.get(str);
        }
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("AdReviewManager", "Retrieved ad info (" + bundle + ") for serve id: " + str);
        }
        return bundle;
    }

    public void b(b bVar) {
        this.d.remove(bVar);
    }

    public void c(String str) {
        this.a.O();
        if (o.a()) {
            C3038OoooO.OooOOO0("Removing ad info for serve id: ", str, this.a.O(), "AdReviewManager");
        }
        if (!TextUtils.isEmpty(str)) {
            synchronized (this.f3320b) {
                this.c.remove(str);
            }
        }
    }

    public String getCommunicatorId() {
        return "i";
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("safedk_ad_info".equals(appLovinCommunicatorMessage.getTopic())) {
            Bundle bundle = appLovinCommunicatorMessage.getMessageData().getBundle("public");
            if (bundle == null) {
                this.a.O();
                if (o.a()) {
                    this.a.O().k("AdReviewManager", "Received SafeDK ad info without public data");
                    return;
                }
                return;
            }
            Bundle bundle2 = appLovinCommunicatorMessage.getMessageData().getBundle("private");
            if (bundle2 == null) {
                this.a.O();
                if (o.a()) {
                    this.a.O().k("AdReviewManager", "Received SafeDK ad info without private data");
                }
            } else if (MaxAdFormat.formatFromString(bundle2.getString(FirebaseAnalytics.Param.AD_FORMAT)) == null) {
                this.a.O();
                if (o.a()) {
                    this.a.O().k("AdReviewManager", "Received SafeDK ad info without ad format");
                }
            } else {
                String string = bundle2.getString("id");
                if (TextUtils.isEmpty(string)) {
                    this.a.O();
                    if (o.a()) {
                        this.a.O().k("AdReviewManager", "Received SafeDK ad info without serve id");
                        return;
                    }
                    return;
                }
                synchronized (this.f3320b) {
                    try {
                        this.a.O();
                        if (o.a()) {
                            o O = this.a.O();
                            O.a("AdReviewManager", "Storing current SafeDK ad info for serve id: " + string + ", public data: " + bundle);
                        }
                        this.c.put(string, bundle);
                    } catch (Throwable th) {
                        while (true) {
                            throw th;
                        }
                    }
                }
                String string2 = bundle.getString("ad_review_creative_id");
                this.a.O();
                if (o.a()) {
                    C3038OoooO.OooOOO0("Received SafeDK ad info with Ad Review creative id: ", string2, this.a.O(), "AdReviewManager");
                }
                if (StringUtils.isValidString(string2) && !this.d.isEmpty()) {
                    HashSet hashSet = new HashSet(this.d);
                    this.a.O();
                    if (o.a()) {
                        o O2 = this.a.O();
                        O2.a("AdReviewManager", "Notifying listeners: " + this.d);
                    }
                    Iterator it2 = hashSet.iterator();
                    while (it2.hasNext()) {
                        this.a.q0().a((w4) new f6(this.a, "creativeIdGenerated", new C3377HISPj7KHQ7(2, this, (b) it2.next(), string, string2, false)), r5.b.OTHER);
                    }
                }
            }
        }
    }

    public static String b() {
        return b(nw.f5031b);
    }

    private static String b(String str) {
        Class<?> cls;
        try {
            cls = Class.forName("com.applovin.quality.AppLovinQualityService");
        } catch (Throwable unused) {
            return "";
        }
        return (String) cls.getMethod(str, (Class[]) null).invoke((Object) null, (Object[]) null);
    }

    public void a(b bVar) {
        this.d.add(bVar);
    }

    public static String a() {
        return b("getSdkKey");
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(b bVar, String str, String str2) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("AdReviewManager", "Notifying Ad Review creative id generated for listener: " + bVar);
        }
        bVar.onCreativeIdGenerated(str, str2);
    }

    public static boolean c() {
        return StringUtils.isValidString(b());
    }
}
