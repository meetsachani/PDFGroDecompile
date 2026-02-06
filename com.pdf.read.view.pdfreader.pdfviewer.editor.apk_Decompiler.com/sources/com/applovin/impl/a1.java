package com.applovin.impl;

import android.app.Activity;
import android.content.ComponentName;
import android.content.Intent;
import android.net.Uri;
import android.os.Bundle;
import android.text.TextUtils;
import com.applovin.impl.sdk.AppLovinBroadcastManager;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.CollectionUtils;
import com.applovin.sdk.AppLovinAd;
import com.applovin.sdk.R;
import com.facebook.bolts.SJowARcXwM;
import com.facebook.internal.AnalyticsEvents;
import com.ironsource.d9;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import oOOO0O0O.o000oOoO.C1651OooO;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.o000oOoO.C1658OooO0oO;
import oOOO0O0O.o000oOoO.C1662OooOO0o;
import oOOO0O0O.o000oOoO.C1669eyd3OXAZgV;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;

public class a1 {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public C1653OooO0O0 f3257b;

    public class a extends C1651OooO {
        public a() {
        }

        public void onCustomTabsServiceConnected(ComponentName componentName, C1653OooO0O0 oooO0O0) {
            a1.this.a.O();
            if (o.a()) {
                o O = a1.this.a.O();
                O.a("CustomTabsManager", "Connection successful: " + componentName);
            }
            C1653OooO0O0 unused = a1.this.f3257b = oooO0O0;
        }

        public void onServiceDisconnected(ComponentName componentName) {
            a1.this.a.O();
            if (o.a()) {
                o O = a1.this.a.O();
                O.a("CustomTabsManager", "Service disconnected: " + componentName);
            }
            C1653OooO0O0 unused = a1.this.f3257b = null;
        }
    }

    public class b extends C1669eyd3OXAZgV {
        private final WeakReference a;

        public b(com.applovin.impl.adview.a aVar) {
            this.a = new WeakReference(aVar);
        }

        public void onNavigationEvent(int i, Bundle bundle) {
            com.applovin.impl.adview.a aVar = (com.applovin.impl.adview.a) this.a.get();
            if (aVar == null) {
                a1.this.a.O();
                if (o.a()) {
                    o O = a1.this.a.O();
                    O.b("CustomTabsManager", "Unable to track navigation event (" + i + "). Controller is null.");
                    return;
                }
                return;
            }
            com.applovin.impl.sdk.ad.b g = aVar.g();
            if (g == null) {
                a1.this.a.O();
                if (o.a()) {
                    o O2 = a1.this.a.O();
                    O2.b("CustomTabsManager", "Unable to track navigation event (" + i + "). No ad specified.");
                    return;
                }
                return;
            }
            switch (i) {
                case 1:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsNavigationStarted(g);
                        return;
                    }
                    return;
                case 2:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsNavigationFinished(g);
                        return;
                    }
                    return;
                case 3:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsNavigationFailed(g);
                        return;
                    }
                    return;
                case 4:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsNavigationAborted(g);
                        return;
                    }
                    return;
                case 5:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsTabShown(g);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_shown"), (Map<String, Object>) null);
                    l2.c(aVar.e(), (AppLovinAd) g, aVar.i());
                    return;
                case 6:
                    if (g.X0()) {
                        a1.this.a.k().trackCustomTabsTabHidden(g);
                    }
                    AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_hidden"), (Map<String, Object>) null);
                    l2.a(aVar.e(), (AppLovinAd) g, aVar.i());
                    return;
                default:
                    a1.this.a.O();
                    if (o.a()) {
                        o O3 = a1.this.a.O();
                        O3.a("CustomTabsManager", "Unknown navigation event: " + i);
                        return;
                    }
                    return;
            }
        }

        public void onRelationshipValidationResult(int i, Uri uri, boolean z, Bundle bundle) {
            a1.this.a.O();
            if (o.a()) {
                o O = a1.this.a.O();
                StringBuilder sb = new StringBuilder("Validation ");
                sb.append(z ? AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED : d9.h.t);
                sb.append(" for session-URL relation(");
                sb.append(i);
                sb.append("), requestedOrigin(");
                sb.append(uri);
                sb.append(")");
                O.a("CustomTabsManager", sb.toString());
            }
        }
    }

    public a1(k kVar) {
        this.a = kVar;
    }

    public void b(List list, C1662OooOO0o oooOO0o) {
        if (!list.isEmpty()) {
            if (oooOO0o == null) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("CustomTabsManager", "Custom Tabs session is null, cannot warmup urls");
                    return;
                }
                return;
            }
            a("warmup urls", (Runnable) new SJowARcXwM(this, 14, list, oooOO0o));
        }
    }

    public void a() {
        if (((Boolean) this.a.a(l4.w6)).booleanValue() && this.f3257b == null) {
            String Wja3o2vx62 = C1653OooO0O0.Wja3o2vx62(k.o(), this.a.c(l4.x6), true);
            String Wja3o2vx622 = C1653OooO0O0.Wja3o2vx62(k.o(), (List) null, false);
            LinkedList linkedList = new LinkedList();
            if (((Boolean) this.a.a(l4.y6)).booleanValue()) {
                CollectionUtils.addUniqueObjectIfExists(Wja3o2vx622, linkedList);
                CollectionUtils.addUniqueObjectIfExists(Wja3o2vx62, linkedList);
            } else {
                CollectionUtils.addUniqueObjectIfExists(Wja3o2vx62, linkedList);
                CollectionUtils.addUniqueObjectIfExists(Wja3o2vx622, linkedList);
            }
            if (linkedList.isEmpty()) {
                this.a.O();
                if (o.a()) {
                    this.a.O().b("CustomTabsManager", "Unable to find a supported Custom Tabs package name");
                    return;
                }
                return;
            }
            a(linkedList);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:12:0x0044, code lost:
        if (com.applovin.impl.sdk.o.a() != false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0071, code lost:
        if (com.applovin.impl.sdk.o.a() != false) goto L_0x0073;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0073, code lost:
        r6.a.O().a("CustomTabsManager", "Retrying with next package name...");
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x007c, code lost:
        a(r7);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(java.util.LinkedList r7) {
        /*
            r6 = this;
            java.lang.String r0 = "Retrying with next package name..."
            java.lang.String r1 = "CustomTabsManager"
            r2 = 0
            android.content.Context r3 = com.applovin.impl.sdk.k.o()     // Catch:{ all -> 0x0031 }
            java.lang.Object r4 = r7.poll()     // Catch:{ all -> 0x0031 }
            java.lang.String r4 = (java.lang.String) r4     // Catch:{ all -> 0x0031 }
            com.applovin.impl.a1$a r5 = new com.applovin.impl.a1$a     // Catch:{ all -> 0x0031 }
            r5.<init>()     // Catch:{ all -> 0x0031 }
            boolean r2 = oOOO0O0O.o000oOoO.C1653OooO0O0.HISPj7KHQ7(r3, r4, r5)     // Catch:{ all -> 0x0031 }
            if (r2 != 0) goto L_0x0033
            com.applovin.impl.sdk.k r3 = r6.a     // Catch:{ all -> 0x0031 }
            r3.O()     // Catch:{ all -> 0x0031 }
            boolean r3 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x0031 }
            if (r3 == 0) goto L_0x0033
            com.applovin.impl.sdk.k r3 = r6.a     // Catch:{ all -> 0x0031 }
            com.applovin.impl.sdk.o r3 = r3.O()     // Catch:{ all -> 0x0031 }
            java.lang.String r4 = "Custom Tabs service not available"
            r3.b(r1, r4)     // Catch:{ all -> 0x0031 }
            goto L_0x0033
        L_0x0031:
            r3 = move-exception
            goto L_0x0047
        L_0x0033:
            if (r2 != 0) goto L_0x007f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L_0x007f
            com.applovin.impl.sdk.k r2 = r6.a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x007c
            goto L_0x0073
        L_0x0047:
            com.applovin.impl.sdk.k r4 = r6.a     // Catch:{ all -> 0x005e }
            r4.O()     // Catch:{ all -> 0x005e }
            boolean r4 = com.applovin.impl.sdk.o.a()     // Catch:{ all -> 0x005e }
            if (r4 == 0) goto L_0x0060
            com.applovin.impl.sdk.k r4 = r6.a     // Catch:{ all -> 0x005e }
            com.applovin.impl.sdk.o r4 = r4.O()     // Catch:{ all -> 0x005e }
            java.lang.String r5 = "Failed to bind to service"
            r4.a(r1, r5, r3)     // Catch:{ all -> 0x005e }
            goto L_0x0060
        L_0x005e:
            r3 = move-exception
            goto L_0x0080
        L_0x0060:
            if (r2 != 0) goto L_0x007f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L_0x007f
            com.applovin.impl.sdk.k r2 = r6.a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x007c
        L_0x0073:
            com.applovin.impl.sdk.k r2 = r6.a
            com.applovin.impl.sdk.o r2 = r2.O()
            r2.a((java.lang.String) r1, (java.lang.String) r0)
        L_0x007c:
            r6.a((java.util.LinkedList) r7)
        L_0x007f:
            return
        L_0x0080:
            if (r2 != 0) goto L_0x009f
            boolean r2 = r7.isEmpty()
            if (r2 != 0) goto L_0x009f
            com.applovin.impl.sdk.k r2 = r6.a
            r2.O()
            boolean r2 = com.applovin.impl.sdk.o.a()
            if (r2 == 0) goto L_0x009c
            com.applovin.impl.sdk.k r2 = r6.a
            com.applovin.impl.sdk.o r2 = r2.O()
            r2.a((java.lang.String) r1, (java.lang.String) r0)
        L_0x009c:
            r6.a((java.util.LinkedList) r7)
        L_0x009f:
            throw r3
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.a1.a(java.util.LinkedList):void");
    }

    public C1662OooOO0o a(com.applovin.impl.adview.a aVar) {
        if (this.f3257b == null) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("CustomTabsManager", "Custom Tabs service is not connected, cannot start session");
            }
            return null;
        }
        this.a.O();
        if (o.a()) {
            this.a.O().a("CustomTabsManager", "Starting Custom Tabs session");
        }
        try {
            C1662OooOO0o eyd3OXAZgV = this.f3257b.eyd3OXAZgV(new b(aVar));
            a(eyd3OXAZgV, aVar.g());
            return eyd3OXAZgV;
        } catch (Exception e) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("CustomTabsManager", "Failed to create Custom Tabs session", e);
            }
            return null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(List list, C1662OooOO0o oooOO0o) {
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            O.a("CustomTabsManager", "Warming up URLs: " + list);
        }
        String str = (String) list.remove(0);
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            Bundle bundle = new Bundle();
            bundle.putParcelable("android.support.customtabs.otherurls.URL", Uri.parse((String) it2.next()));
            arrayList.add(bundle);
        }
        boolean R7N8DF4OVS = oooOO0o.R7N8DF4OVS(Uri.parse(str), arrayList);
        this.a.O();
        if (o.a()) {
            this.a.O().a("CustomTabsManager", "Warmup for URLs ".concat(R7N8DF4OVS ? AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED : d9.h.t));
        }
    }

    public void a(String str, com.applovin.impl.adview.a aVar, Activity activity) {
        if (a("launch url", (Runnable) new C3377HISPj7KHQ7((Object) this, (Object) aVar, (Object) activity, (Object) str, 0))) {
            this.a.m0().pauseForClick();
        } else {
            AppLovinBroadcastManager.sendBroadcast(new Intent("com.applovin.custom_tabs_failure"), CollectionUtils.map("url", str));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.adview.a aVar, Activity activity, String str) {
        a(aVar, activity).HISPj7KHQ7(activity, Uri.parse(str));
    }

    private void a(C1662OooOO0o oooOO0o, com.applovin.impl.sdk.ad.b bVar) {
        if (bVar != null && bVar.H0()) {
            a("client warmup", (Runnable) new SJowARcXwM(this, 13, bVar, oooOO0o));
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(com.applovin.impl.sdk.ad.b bVar, C1662OooOO0o oooOO0o) {
        this.f3257b.DxDJysLV5r();
        b1 A = bVar.A();
        if (A != null) {
            Integer e = A.e();
            String b2 = A.b();
            if (e != null && !TextUtils.isEmpty(b2)) {
                if (oooOO0o == null) {
                    this.a.O();
                    if (o.a()) {
                        this.a.O().b("CustomTabsManager", "Cannot validate session-URL relation because the session is null");
                        return;
                    }
                    return;
                }
                this.a.O();
                if (o.a()) {
                    o O = this.a.O();
                    O.a("CustomTabsManager", "Validating session-URL relation: " + e + " with digital asset link: " + b2);
                }
                oooOO0o.OooO00o(Uri.parse(b2), e.intValue());
            }
        }
    }

    /* JADX WARNING: type inference failed for: r2v5, types: [oOOO0O0O.o000oOoO.HISPj7KHQ7, java.lang.Object] */
    /* JADX WARNING: type inference failed for: r2v6, types: [oOOO0O0O.o000oOoO.HISPj7KHQ7, java.lang.Object] */
    private C1658OooO0oO a(com.applovin.impl.adview.a aVar, Activity activity) {
        this.a.O();
        if (o.a()) {
            this.a.O().a("CustomTabsManager", "Creating Custom Tabs intent");
        }
        com.applovin.impl.sdk.ad.b g = aVar.g();
        C1656OooO0o oooO0o = new C1656OooO0o(aVar.h());
        b1 A = g != null ? g.A() : null;
        if (((Boolean) this.a.a(l4.z6)).booleanValue()) {
            oooO0o.OooO0oo(activity, R.anim.applovin_slide_up_animation, R.anim.applovin_slide_down_animation);
            oooO0o.OyIbF7L6XB(activity, R.anim.applovin_slide_up_animation, R.anim.applovin_slide_down_animation);
        }
        if (A != null) {
            Integer h = A.h();
            if (h != null) {
                ? obj = new Object();
                obj.Wja3o2vx62(h.intValue());
                oooO0o.cWbN6pumKk(obj.HISPj7KHQ7());
            }
            Integer a2 = A.a();
            if (a2 != null) {
                ? obj2 = new Object();
                obj2.Wja3o2vx62(a2.intValue());
                oooO0o.R7N8DF4OVS(obj2.HISPj7KHQ7());
            }
            Boolean i = A.i();
            if (i != null) {
                oooO0o.OooO(i.booleanValue());
            }
            Boolean g2 = A.g();
            if (g2 != null) {
                oooO0o.OooO0oO(g2.booleanValue());
            }
            Boolean c = A.c();
            if (c != null) {
                oooO0o.OooO0Oo(c.booleanValue());
            }
            Integer f = A.f();
            if (f != null) {
                oooO0o.OooO0o(f.intValue());
            }
        }
        C1658OooO0oO HISPj7KHQ7 = oooO0o.HISPj7KHQ7();
        if (A != null) {
            String d = A.d();
            Intent intent = HISPj7KHQ7.HISPj7KHQ7;
            if (d != null) {
                intent.putExtra("android.intent.extra.REFERRER", Uri.parse(d));
            }
            Bundle v = g.v();
            if (!v.isEmpty()) {
                intent.putExtra("com.android.browser.headers", v);
            }
        }
        return HISPj7KHQ7;
    }

    private boolean a(String str, Runnable runnable) {
        try {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("CustomTabsManager", "Running operation: " + str);
            }
            runnable.run();
            this.a.O();
            if (!o.a()) {
                return true;
            }
            o O2 = this.a.O();
            O2.a("CustomTabsManager", "Finished operation: " + str);
            return true;
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                o O3 = this.a.O();
                O3.a("CustomTabsManager", "Failed to run operation: " + str, th);
            }
            this.a.E().a("CustomTabsManager", str, th);
            return false;
        }
    }
}
