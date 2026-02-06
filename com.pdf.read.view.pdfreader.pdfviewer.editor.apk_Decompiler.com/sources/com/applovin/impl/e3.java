package com.applovin.impl;

import android.content.Context;
import android.text.TextUtils;
import com.applovin.communicator.AppLovinCommunicator;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.communicator.AppLovinCommunicatorSubscriber;
import com.applovin.impl.a0;
import com.applovin.impl.j2;
import com.applovin.impl.n6;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.impl.v2;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.ironsource.x4;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.oo0oOO0.HISPj7KHQ7;

public class e3 extends k2 implements AppLovinCommunicatorSubscriber, a0.a {
    private List A = new ArrayList();
    private List B = new ArrayList();
    private List C = new ArrayList();
    private List D = new ArrayList();
    private List E = new ArrayList();
    private k e;
    private List f;
    private List g;
    private List h;
    private List i;
    private String j;
    private String k;
    private String l;
    private boolean m;
    private final StringBuilder n = new StringBuilder("");
    private final AtomicBoolean o = new AtomicBoolean();
    private boolean p;
    private List q = new ArrayList();
    private List r = new ArrayList();
    private List s = new ArrayList();
    private List t = new ArrayList();
    private List u = new ArrayList();
    private List v = new ArrayList();
    private List w = new ArrayList();
    private List x = new ArrayList();
    private List y = new ArrayList();
    private List z = new ArrayList();

    public static /* synthetic */ class a {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(12:0|1|2|3|4|5|6|7|8|9|10|12) */
        /* JADX WARNING: Code restructure failed: missing block: B:13:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:5:0x001d */
        /* JADX WARNING: Missing exception handler attribute for start block: B:7:0x0028 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:9:0x0033 */
        static {
            /*
                com.applovin.impl.a0$b[] r0 = com.applovin.impl.a0.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.applovin.impl.a0$b r1 = com.applovin.impl.a0.b.APP_DETAILS_NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.applovin.impl.a0$b r1 = com.applovin.impl.a0.b.INVALID_DEVELOPER_URI     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.applovin.impl.a0$b r1 = com.applovin.impl.a0.b.APPADSTXT_NOT_FOUND     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r2 = 3
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.applovin.impl.a0$b r1 = com.applovin.impl.a0.b.MISSING_APPLOVIN_ENTRIES     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r2 = 4
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x003e }
                com.applovin.impl.a0$b r1 = com.applovin.impl.a0.b.MISSING_NON_APPLOVIN_ENTRIES     // Catch:{ NoSuchFieldError -> 0x003e }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x003e }
                r2 = 5
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x003e }
            L_0x003e:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.e3.a.<clinit>():void");
        }
    }

    public enum b {
        AD_UNITS,
        SELECT_LIVE_NETWORKS,
        SELECT_TEST_MODE_NETWORKS,
        INITIALIZATION_AD_UNITS,
        COUNT
    }

    public enum c {
        SUCCESS,
        WARNING,
        ERROR
    }

    public enum d {
        CMP,
        NETWORK_CONSENT_STATUSES,
        DO_NOT_SELL,
        COUNT
    }

    public enum e {
        APP_INFO,
        MAX,
        PRIVACY,
        ADS,
        INCOMPLETE_NETWORKS,
        MICRO_SDK_PARTNER_NETWORKS,
        COMPLETED_NETWORKS,
        MISSING_NETWORKS,
        COUNT
    }

    public e3(Context context) {
        super(context);
    }

    private List g() {
        boolean c2 = this.e.s0().c();
        List b2 = this.e.s0().b();
        return c2 ? a((String) null, a(b2, false)) : a(a(b2, true), (String) null);
    }

    private List j() {
        String str;
        ArrayList arrayList = new ArrayList(7);
        try {
            str = this.a.getPackageManager().getPackageInfo(this.a.getPackageName(), 0).versionName;
        } catch (Throwable unused) {
            str = null;
        }
        arrayList.add(j2.a().d("Package Name").c(this.a.getPackageName()).a());
        j2.b d2 = j2.a().d("App Version");
        String str2 = "None";
        if (!StringUtils.isValidString(str)) {
            str = str2;
        }
        arrayList.add(d2.c(str).a());
        arrayList.add(j2.a().d("OS").c(a7.d()).a());
        arrayList.add(j2.a().d("Account").c(StringUtils.isValidString(this.l) ? this.l : str2).a());
        j2.b d3 = j2.a().d("Mediation Provider");
        if (StringUtils.isValidString(this.e.V())) {
            str2 = this.e.V();
        }
        arrayList.add(d3.c(str2).a());
        arrayList.add(j2.a().d("OM SDK Version").c(this.e.d0().c()).a());
        arrayList.add(a(k.F0()));
        return arrayList;
    }

    private j2 l() {
        String d2 = this.e.r0().d();
        boolean isValidString = StringUtils.isValidString(d2);
        boolean isValidString2 = StringUtils.isValidString(this.e.r0().j());
        j2.b d3 = j2.a(j2.c.DETAIL).d("CMP (Consent Management Platform)");
        if (!isValidString) {
            d2 = isValidString2 ? "Unknown" : "None";
        }
        j2.b c2 = d3.c(d2);
        if (this.m) {
            boolean z2 = true;
            c2.a(true);
            if (isValidString2) {
                c2.a(this.a);
            } else {
                c2.b("TC Data Not Found");
                c2.a("By January 16, 2024, if you use Google AdMob or Google Ad Manager, you must also use a Google-certified CMP. Test your app in EEA and UK regions to ensure that this warning doesn't appear in those regions.\n\nFor more details, see:\nhttps://support.google.com/admob/answer/13554116");
                if (this.e.w().getConsentFlowUserGeography() != AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR) {
                    z2 = false;
                }
                c2.a(z2 ? R.drawable.applovin_ic_x_mark : R.drawable.applovin_ic_warning);
                c2.b(i0.a(z2 ? R.color.applovin_sdk_xmarkColor : R.color.applovin_sdk_warningColor, this.a));
            }
        }
        return c2.a();
    }

    private j2 m() {
        return j2.a().d("MAX Terms and Privacy Policy Flow").a(this.a).a(true).a();
    }

    private j2 n() {
        boolean hasSupportedCmp = this.e.t().hasSupportedCmp();
        return j2.a().d("Google UMP SDK").a(hasSupportedCmp ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark).b(i0.a(hasSupportedCmp ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.a)).b("Google UMP SDK").a("In order to use MAX Terms and Privacy Policy Flow, you must add the Google User Messaging Platform SDK as a dependency.\n\nFor more details, see:\nhttps://developers.applovin.com/en/android/overview/terms-and-privacy-policy-flow").a(!hasSupportedCmp).a();
    }

    private List q() {
        ArrayList arrayList = new ArrayList(7);
        arrayList.add(j2.a().d("SDK Version").c(AppLovinSdk.VERSION).a());
        String str = (String) this.e.a(l4.B3);
        j2.b d2 = j2.a().d("Plugin Version");
        String str2 = "None";
        if (!StringUtils.isValidString(str)) {
            str = str2;
        }
        arrayList.add(d2.c(str).a());
        arrayList.add(e());
        if (this.e.H0()) {
            String a2 = a7.a(this.e.n0());
            if (StringUtils.isValidString(a2)) {
                str2 = a2;
            }
            arrayList.add(b("Unity Version", str2));
        }
        if (this.e.y().j()) {
            arrayList.add(m());
            arrayList.add(n());
        } else if (this.e.y().l()) {
            arrayList.add(u());
        }
        return arrayList;
    }

    private j2 r() {
        return j2.a().d("Network Consent Statuses").a(this.a).a(true).a();
    }

    private List s() {
        ArrayList arrayList = new ArrayList(d.COUNT.ordinal());
        arrayList.add(l());
        if (StringUtils.isValidString(this.e.r0().j())) {
            arrayList.add(r());
        } else {
            arrayList.add(new f4(l0.b(), false, this.a));
        }
        arrayList.add(new f4(l0.a(), true, this.a));
        return arrayList;
    }

    private j2 u() {
        return j2.a().d("Terms Flow").a(R.drawable.applovin_ic_x_mark).b(i0.a(R.color.applovin_sdk_xmarkColor, this.a)).b("Terms Flow has been replaced").a(this.e.y().g()).a(true).a();
    }

    private void z() {
        StringBuilder sb = new StringBuilder("\n========== MEDIATION DEBUGGER ==========");
        sb.append("\n========== APP INFO ==========");
        sb.append("\nDev Build - " + a7.c(this.e));
        sb.append("\nTest Mode - ".concat(this.e.s0().c() ? "enabled" : x4.e));
        sb.append("\nTarget SDK - " + this.e.B().D().get("target_sdk"));
        sb.append("\n========== MAX ==========");
        String str = AppLovinSdk.VERSION;
        String str2 = (String) this.e.a(l4.B3);
        String b2 = i.b();
        sb.append("\nSDK Version - " + str);
        StringBuilder sb2 = new StringBuilder("\nPlugin Version - ");
        String str3 = "None";
        if (!StringUtils.isValidString(str2)) {
            str2 = str3;
        }
        sb2.append(str2);
        sb.append(sb2.toString());
        StringBuilder sb3 = new StringBuilder("\nAd Review Version - ");
        if (!StringUtils.isValidString(b2)) {
            b2 = "Disabled";
        }
        sb3.append(b2);
        sb.append(sb3.toString());
        if (this.e.H0()) {
            String a2 = a7.a(this.e.n0());
            StringBuilder sb4 = new StringBuilder("\nUnity Version - ");
            if (StringUtils.isValidString(a2)) {
                str3 = a2;
            }
            sb4.append(str3);
            sb.append(sb4.toString());
        }
        sb.append("\n========== PRIVACY ==========");
        sb.append(l0.a(this.a));
        sb.append(this.e.y().e());
        sb.append("\n========== CMP (CONSENT MANAGEMENT PLATFORM) ==========");
        sb.append(this.e.r0().i());
        sb.append("\n========== NETWORK CONSENT STATUSES ==========");
        for (n6 e2 : d()) {
            sb.append(e2.e());
        }
        sb.append("\n========== NETWORKS ==========");
        for (v2 j2 : this.r) {
            a(sb, j2.j());
        }
        for (v2 j3 : this.s) {
            a(sb, j3.j());
        }
        for (v2 j4 : this.q) {
            a(sb, j4.j());
        }
        sb.append("\n========== AD UNITS ==========");
        for (m e3 : this.g) {
            a(sb, e3.e());
        }
        sb.append("\n========== END ==========");
        o.g("MediationDebuggerListAdapter", sb.toString());
        this.n.append(sb.toString());
    }

    public boolean a(j2 j2Var) {
        if (j2Var.k() == null) {
            return false;
        }
        return "MAX Terms and Privacy Policy Flow".equals(j2Var.k().toString());
    }

    public void b(boolean z2) {
        this.p = z2;
    }

    public List c(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return this.x;
        }
        if (i2 == e.MAX.ordinal()) {
            return this.y;
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return this.z;
        }
        if (i2 == e.ADS.ordinal()) {
            return this.A;
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.B;
        }
        if (i2 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return this.C;
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return this.D;
        }
        return this.E;
    }

    public List d() {
        ArrayList arrayList = new ArrayList();
        for (v2 t2 : this.f) {
            arrayList.add(t2.t());
        }
        String k2 = this.e.r0().k();
        if (k2 != null) {
            String c2 = this.e.r0().c();
            Iterator it2 = arrayList.iterator();
            while (it2.hasNext()) {
                n6 n6Var = (n6) it2.next();
                if (n6Var.f() == n6.a.TCF_VENDOR && n6Var.d() != null) {
                    n6Var.a(Boolean.valueOf(p6.a(k2, n6Var.d().intValue() - 1)));
                } else if (n6Var.f() == n6.a.ATP_NETWORK && n6Var.d() != null) {
                    n6Var.a(p6.a(n6Var.d().intValue(), c2));
                }
            }
        } else {
            Iterator it3 = arrayList.iterator();
            while (it3.hasNext()) {
                ((n6) it3.next()).a((Boolean) null);
            }
        }
        return arrayList;
    }

    public j2 e(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return new j4("APP INFO");
        }
        if (i2 == e.MAX.ordinal()) {
            return new j4("MAX");
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return new j4("PRIVACY");
        }
        if (i2 == e.ADS.ordinal()) {
            return new j4("ADS");
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return new j4("INCOMPLETE SDK INTEGRATIONS");
        }
        if (i2 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return new j4("APPLOVIN MICRO SDK PARTNERS");
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return new j4("COMPLETED SDK INTEGRATIONS");
        }
        return new j4("MISSING SDK INTEGRATIONS");
    }

    public List f() {
        return this.g;
    }

    public String getCommunicatorId() {
        return "MediationDebuggerListAdapter";
    }

    public String h() {
        return this.k;
    }

    public String i() {
        return this.j;
    }

    public List k() {
        return this.u;
    }

    public List o() {
        return this.h;
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        if ("privacy_setting_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.z = s();
            c();
        } else if ("network_sdk_version_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.B = a(this.q);
            this.C = a(this.r);
            this.D = a(this.s);
            c();
        } else if ("live_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.A = a(a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("live_networks"), true), (String) null);
            c();
        } else if ("test_mode_networks_updated".equals(appLovinCommunicatorMessage.getTopic())) {
            this.A = a((String) null, a((List) appLovinCommunicatorMessage.getMessageData().getStringArrayList("test_mode_networks"), false));
            c();
        }
    }

    public String p() {
        return this.n.toString();
    }

    public k t() {
        return this.e;
    }

    public String toString() {
        return "MediationDebuggerListAdapter{isInitialized=" + this.o.get() + "}";
    }

    public List v() {
        return this.w;
    }

    public List w() {
        return this.v;
    }

    public boolean x() {
        return this.p;
    }

    public boolean y() {
        return this.o.get();
    }

    public int b() {
        return e.COUNT.ordinal();
    }

    private void b(List list) {
        HashSet hashSet = new HashSet();
        HashSet hashSet2 = new HashSet();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            n f2 = ((m) it2.next()).f();
            for (v7 b2 : f2.a()) {
                hashSet.add(b2.b());
            }
            for (v7 b3 : f2.e()) {
                hashSet2.add(b3.b());
            }
        }
        this.u = new ArrayList(hashSet);
        this.v = new ArrayList(hashSet2);
        Collections.sort(this.u);
        Collections.sort(this.v);
    }

    public void a(List list, List list2, List list3, List list4, String str, String str2, String str3, boolean z2, k kVar) {
        this.e = kVar;
        this.f = list;
        this.g = list2;
        this.h = list3;
        this.i = list4;
        this.j = str;
        this.k = str2;
        this.l = str3;
        this.m = z2;
        if (list != null && this.o.compareAndSet(false, true)) {
            kVar.O();
            if (o.a()) {
                kVar.O().a("MediationDebuggerListAdapter", "Populating networks...");
            }
            c(list);
            b(list2);
            d(this.s);
            this.x.addAll(j());
            this.y.addAll(q());
            this.z.addAll(s());
            this.A.addAll(g());
            this.B = a(this.q);
            this.C = a(this.r);
            this.D = a(this.s);
            this.E = a(this.t);
            ArrayList arrayList = new ArrayList(3);
            arrayList.add("privacy_setting_updated");
            arrayList.add("network_sdk_version_updated");
            arrayList.add("live_networks_updated");
            arrayList.add("test_mode_networks_updated");
            AppLovinCommunicator.getInstance(this.a).subscribe((AppLovinCommunicatorSubscriber) this, (List<String>) arrayList);
            z();
        }
        AppLovinSdkUtils.runOnUiThread(new HISPj7KHQ7(this, 1));
    }

    public int d(int i2) {
        if (i2 == e.APP_INFO.ordinal()) {
            return this.x.size();
        }
        if (i2 == e.MAX.ordinal()) {
            return this.y.size();
        }
        if (i2 == e.PRIVACY.ordinal()) {
            return this.z.size();
        }
        if (i2 == e.ADS.ordinal()) {
            return this.A.size();
        }
        if (i2 == e.INCOMPLETE_NETWORKS.ordinal()) {
            return this.B.size();
        }
        if (i2 == e.MICRO_SDK_PARTNER_NETWORKS.ordinal()) {
            return this.C.size();
        }
        if (i2 == e.COMPLETED_NETWORKS.ordinal()) {
            return this.D.size();
        }
        return this.E.size();
    }

    private j2 b(String str, String str2) {
        j2.b d2 = j2.a().d(str);
        if (StringUtils.isValidString(str2)) {
            d2.c(str2);
        } else {
            d2.a(R.drawable.applovin_ic_x_mark);
            d2.b(i0.a(R.color.applovin_sdk_xmarkColor, this.a));
        }
        return d2.a();
    }

    private void c(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v2 v2Var = (v2) it2.next();
            if (!v2Var.H()) {
                if (v2Var.q() == v2.a.INCOMPLETE_INTEGRATION || v2Var.q() == v2.a.INVALID_INTEGRATION) {
                    if (v2Var.z()) {
                        this.r.add(v2Var);
                    } else {
                        this.q.add(v2Var);
                    }
                } else if (v2Var.q() == v2.a.COMPLETE) {
                    if (v2Var.z()) {
                        this.r.add(v2Var);
                    } else {
                        this.s.add(v2Var);
                    }
                } else if (v2Var.q() == v2.a.MISSING) {
                    this.t.add(v2Var);
                }
            }
        }
    }

    private j2 e() {
        String str;
        j2.b d2 = j2.a().d("Ad Review Version");
        String b2 = i.b();
        if (StringUtils.isValidString(b2)) {
            String a2 = i.a();
            if (!StringUtils.isValidString(a2) || a2.equals(this.e.i0())) {
                str = null;
            } else {
                str = C2371HISPj7KHQ7.OooO0oO(new StringBuilder("MAX Ad Review integrated with wrong SDK key. Please check that your "), this.e.H0() ? "SDK key is downloaded" : "Gradle plugin snippet is integrated", " from the correct account.");
            }
        } else {
            str = "Integrating MAX Ad review is OPTIONAL. This feature gives developers unprecedented transparency into the creatives the users see in their apps.";
        }
        if (str != null) {
            d2.b("MAX Ad Review").a(str).a(R.drawable.applovin_ic_x_mark).b(i0.a(R.color.applovin_sdk_xmarkColor, this.a)).a(true);
        } else {
            d2.c(b2);
        }
        return d2.a();
    }

    private j2 b(String str) {
        j2.b a2 = j2.a();
        if (this.e.s0().c()) {
            a2.a(this.a);
        }
        j2.b d2 = a2.d((StringUtils.isValidString(str) ? "" : "Select ").concat("Test Mode Network"));
        if (!this.e.s0().c()) {
            str = "Enable";
        }
        return d2.c(str).c(-16776961).a("Please re-launch the app to enable test mode. This will allow the selection of test mode networks.").a(true).a();
    }

    private void d(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v2 v2Var = (v2) it2.next();
            if (v2Var.y() == v2.b.READY) {
                this.w.add(v2Var);
            }
        }
    }

    public void a(y yVar, String str) {
        c cVar;
        String str2;
        z zVar;
        String a2;
        c a3;
        ArrayList arrayList = new ArrayList();
        for (z zVar2 : this.i) {
            List list = (List) yVar.a().get(zVar2.b());
            if (list == null || !list.contains(zVar2)) {
                this.e.O();
                if (o.a()) {
                    o O = this.e.O();
                    StringBuilder OooOO0o = C2371HISPj7KHQ7.OooOO0o(str, " is missing a required entry: ");
                    OooOO0o.append(zVar2.d());
                    O.b("MediationDebuggerListAdapter", OooOO0o.toString());
                }
                arrayList.add(zVar2);
            }
        }
        if (arrayList.isEmpty()) {
            str2 = OooOOO0.OooO00o("All required entries found at ", str, ".");
            cVar = c.SUCCESS;
        } else {
            Iterator it2 = arrayList.iterator();
            while (true) {
                if (!it2.hasNext()) {
                    zVar = null;
                    break;
                }
                zVar = (z) it2.next();
                if (zVar.g()) {
                    break;
                }
            }
            if (zVar != null) {
                a0.b bVar = a0.b.MISSING_APPLOVIN_ENTRIES;
                a2 = a(bVar, str, zVar.d());
                a3 = a(bVar);
            } else {
                a0.b bVar2 = a0.b.MISSING_NON_APPLOVIN_ENTRIES;
                a2 = a(bVar2, str, (String) null);
                a3 = a(bVar2);
            }
            String str3 = a2;
            cVar = a3;
            str2 = str3;
        }
        this.y.add(a(str2, cVar));
        c();
    }

    public void a(a0.b bVar, String str) {
        if (bVar == a0.b.APP_DETAILS_NOT_FOUND) {
            this.e.O();
            if (o.a()) {
                this.e.O().a("MediationDebuggerListAdapter", "Could not retrieve app details for this package name; app-ads.txt row will not show on the mediation debugger.");
                return;
            }
            return;
        }
        this.y.add(a(a(bVar, str, (String) null), a(bVar)));
        c();
    }

    private void a(StringBuilder sb, String str) {
        String sb2 = sb.toString();
        if (str.length() + sb2.length() >= ((Integer) this.e.a(l4.r)).intValue()) {
            o.g("MediationDebuggerListAdapter", sb2);
            this.n.append(sb2);
            sb.setLength(1);
        }
        sb.append(str);
    }

    private List a(String str, String str2) {
        ArrayList arrayList = new ArrayList(3);
        j2.b a2 = j2.a();
        arrayList.add(a2.d("View Ad Units (" + this.g.size() + ")").a(this.a).a(true).a());
        arrayList.add(a(str));
        arrayList.add(b(str2));
        if (!this.h.isEmpty()) {
            j2.b a3 = j2.a();
            arrayList.add(a3.d("Selective Init Ad Units (" + this.h.size() + ")").a(this.a).a(true).a());
        }
        arrayList.add(j2.a().d("Test Mode Enabled").c(String.valueOf(this.e.s0().c())).a());
        return arrayList;
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(new o3((v2) it2.next(), this.a));
        }
        return arrayList;
    }

    private j2 a(String str) {
        j2.b a2 = j2.a();
        if (!this.e.s0().c()) {
            a2.a(this.a);
        }
        j2.b d2 = a2.d((StringUtils.isValidString(str) ? "" : "Select ").concat("Live Network"));
        if (this.e.s0().c()) {
            str = "Enable";
        }
        return d2.c(str).c(-16776961).a("Ad loads are not supported while Test Mode is enabled. Please restart the app and make sure your GAID has not been enabled for test mode and that you are not on an emulator.").a(true).a();
    }

    private j2 a(boolean z2) {
        return j2.a().d("Java 8").a(z2 ? R.drawable.applovin_ic_check_mark_bordered : R.drawable.applovin_ic_x_mark).b(i0.a(z2 ? R.color.applovin_sdk_checkmarkColor : R.color.applovin_sdk_xmarkColor, this.a)).b("Upgrade to Java 8").a("For optimal performance, please enable Java 8 support. This will be required in a future SDK release. See: https://developers.applovin.com/en/android/overview/integration").a(!z2).a();
    }

    private j2 a(String str, c cVar) {
        int i2;
        int i3;
        if (cVar == c.SUCCESS) {
            i2 = R.drawable.applovin_ic_check_mark_bordered;
            i3 = i0.a(R.color.applovin_sdk_checkmarkColor, this.a);
        } else if (cVar == c.WARNING) {
            i2 = R.drawable.applovin_ic_warning;
            i3 = i0.a(R.color.applovin_sdk_warningColor, this.a);
        } else {
            i2 = R.drawable.applovin_ic_x_mark;
            i3 = i0.a(R.color.applovin_sdk_xmarkColor, this.a);
        }
        return j2.a().d("app-ads.txt").a(i2).b(i3).b("app-ads.txt").a(str).a(true).a();
    }

    private String a(a0.b bVar, String str, String str2) {
        if (TextUtils.isEmpty(str)) {
            str = "app-ads.txt URL";
        }
        int i2 = a.a[bVar.ordinal()];
        if (i2 == 1) {
            return "Could not retrieve app details from the Play Store for this package name. Check back once this app has been published on the Play Store.";
        }
        if (i2 == 2) {
            return "Unable to find a valid developer URL from the Play Store listing.";
        }
        if (i2 == 3) {
            return OooOOO0.OooO00o("Unable to find app-ads.txt file or parse entries of the file at ", str, ".\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i2 == 4) {
            return C2371HISPj7KHQ7.OooO00o("Text file at ", str, " is missing the required AppLovin line:\n\n", str2, "\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
        }
        if (i2 != 5) {
            return "";
        }
        return OooOOO0.OooO00o("Text file at ", str, " is missing some of the suggested lines.\n\nFor more information, please visit Account -> App-Ads.txt Info at:\nhttps://dash.applovin.com/o/account?r=2#app_ads_txt");
    }

    private c a(a0.b bVar) {
        int i2 = a.a[bVar.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3 || i2 == 4) {
            return c.ERROR;
        }
        if (i2 != 5) {
            return c.ERROR;
        }
        return c.WARNING;
    }

    private String a(List list, boolean z2) {
        if (list == null || list.isEmpty()) {
            return null;
        }
        if (z2) {
            for (m2 m2Var : this.u) {
                if (list.equals(m2Var.b())) {
                    return m2Var.a();
                }
            }
            for (m2 m2Var2 : this.v) {
                if (list.equals(m2Var2.b())) {
                    return m2Var2.a();
                }
            }
        } else {
            for (v2 v2Var : this.w) {
                if (list.equals(v2Var.u())) {
                    return v2Var.g();
                }
            }
        }
        return String.join(",", list);
    }
}
