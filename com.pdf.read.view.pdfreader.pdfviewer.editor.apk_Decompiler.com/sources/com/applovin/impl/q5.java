package com.applovin.impl;

import android.app.Activity;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkConfiguration;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o00ooOO.C3381OooO0Oo;

public class q5 extends w4 {
    private final k g;

    public q5(k kVar) {
        super("TaskInitializeSdk", kVar, true);
        this.g = kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void e() {
        this.g.S().a(this.g.e().b());
    }

    private void f() {
        if (!this.g.S().c()) {
            Activity u0 = this.g.u0();
            if (u0 != null) {
                this.g.S().a(u0);
                return;
            }
            m1 E = this.g.E();
            y1 y1Var = y1.k0;
            E.a(y1Var, this.f3570b + ":maybeInitializeAdapters()");
            this.g.q0().a((w4) new f6(this.g, true, "initializeAdapters", new C3381OooO0Oo(this, 2)), r5.b.CORE, TimeUnit.SECONDS.toMillis(1));
        }
    }

    private void g() {
        String str;
        boolean c = this.g.o0().c();
        Map n = this.g.B().n();
        Map K = this.g.B().K();
        String a = c ? this.g.B().f().a() : "<Enable verbose logging to see the GAID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        if (c) {
            str = n.get("idfv") + " (use this for test devices)";
        } else {
            str = "<Enable verbose logging to see the App Set ID to use for test devices - https://monetization-support.applovin.com/hc/en-us/articles/236114328-How-can-I-expose-verbose-logging-for-the-SDK>";
        }
        n2 n2Var = new n2();
        n2Var.a().a("=====AppLovin SDK=====");
        n2Var.a("===SDK Versions===").a("Version", AppLovinSdk.VERSION).a("Plugin Version", this.g.a(l4.B3)).a("Ad Review Version", i.b()).a("OM SDK Version", this.g.d0().c());
        n2Var.a("===Device Info===").a("OS", a7.d()).a(IronSourceConstants.TYPE_GAID, a).a("App Set ID", str).a("Model", n.get("model")).a("Locale", n.get("locale")).a("Emulator", n.get("sim")).a("Tablet", n.get("is_tablet"));
        n2Var.a("===App Info===").a("Application ID", K.get("package_name")).a("Target SDK", K.get("target_sdk"));
        n2Var.a("===SDK Settings===").a("SDK Key", this.g.i0()).a("Mediation Provider", this.g.V()).a("TG", z6.a(this.g)).a("MD", this.g.a(l4.t)).a("Test Mode On", Boolean.valueOf(this.g.s0().c())).a("Verbose Logging On", Boolean.valueOf(c));
        n2Var.a("===Privacy States===\nPlease review AppLovin MAX documentation to be compliant with regional privacy policies.").a(l0.a(a()));
        n2Var.a("===MAX Terms and Privcay Policy Flow===");
        p0 y = this.g.y();
        boolean j = y.j();
        n2Var.a("Enabled", Boolean.valueOf(j));
        if (j) {
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography = this.g.w().getConsentFlowUserGeography();
            AppLovinSdkConfiguration.ConsentFlowUserGeography d = y.d();
            AppLovinSdkConfiguration.ConsentFlowUserGeography consentFlowUserGeography2 = AppLovinSdkConfiguration.ConsentFlowUserGeography.GDPR;
            String str2 = "Other";
            n2Var.a("Consent Flow Geography", consentFlowUserGeography == consentFlowUserGeography2 ? "GDPR" : consentFlowUserGeography == AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER ? str2 : "Unknown");
            if (a7.c(this.g)) {
                if (d == consentFlowUserGeography2) {
                    str2 = "GDPR";
                } else if (consentFlowUserGeography != AppLovinSdkConfiguration.ConsentFlowUserGeography.OTHER) {
                    str2 = "None";
                }
                n2Var.a("Debug User Geography", str2);
            }
        }
        n2Var.a("Privacy Policy URI", y.f()).a("Terms of Service URI", y.h());
        n2Var.a("===CMP (CONSENT MANAGEMENT PLATFORM)===").a(this.g.r0().i());
        n2Var.a();
        o.g("AppLovinSdk", n2Var.toString());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:31:0x0179, code lost:
        if (r12.g.B0() != false) goto L_0x0200;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:48:0x01fe, code lost:
        if (r12.g.B0() != false) goto L_0x0200;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:49:0x0200, code lost:
        r2 = com.facebook.internal.AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:50:0x0201, code lost:
        r5.append(r2);
        r5.append(" in ");
        r5.append(java.lang.System.currentTimeMillis() - r6);
        r5.append("ms");
        r8.a(r9, r5.toString());
     */
    /* JADX WARNING: Code restructure failed: missing block: B:61:?, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void run() {
        /*
            r12 = this;
            java.lang.String r0 = "ms"
            java.lang.String r1 = " in "
            java.lang.String r2 = "failed"
            java.lang.String r3 = "succeeded"
            java.lang.String r4 = " initialization "
            java.lang.String r5 = "AppLovin SDK "
            long r6 = java.lang.System.currentTimeMillis()
            boolean r8 = com.applovin.impl.sdk.o.a()
            if (r8 == 0) goto L_0x0032
            com.applovin.impl.sdk.o r8 = r12.c
            java.lang.String r9 = r12.f3570b
            java.lang.StringBuilder r10 = new java.lang.StringBuilder
            java.lang.String r11 = "Initializing AppLovin SDK v"
            r10.<init>(r11)
            java.lang.String r11 = com.applovin.sdk.AppLovinSdk.VERSION
            r10.append(r11)
            java.lang.String r11 = "..."
            r10.append(r11)
            java.lang.String r10 = r10.toString()
            r8.a((java.lang.String) r9, (java.lang.String) r10)
        L_0x0032:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.m r8 = r8.H()     // Catch:{ all -> 0x0087 }
            android.content.Context r9 = r12.a()     // Catch:{ all -> 0x0087 }
            r8.b((android.content.Context) r9)     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.m r8 = r8.H()     // Catch:{ all -> 0x0087 }
            android.content.Context r9 = r12.a()     // Catch:{ all -> 0x0087 }
            r8.e((android.content.Context) r9)     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.r5 r8 = r8.q0()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.x4 r9 = new com.applovin.impl.x4     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r10 = r12.g     // Catch:{ all -> 0x0087 }
            r9.<init>(r10)     // Catch:{ all -> 0x0087 }
            com.applovin.impl.r5$b r10 = com.applovin.impl.r5.b.OTHER     // Catch:{ all -> 0x0087 }
            r8.a((com.applovin.impl.w4) r9, (com.applovin.impl.r5.b) r10)     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.l r8 = r8.B()     // Catch:{ all -> 0x0087 }
            r8.U()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.k4 r8 = r8.l0()     // Catch:{ all -> 0x0087 }
            r8.c()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.z0 r8 = r8.z()     // Catch:{ all -> 0x0087 }
            r8.l()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            boolean r8 = com.applovin.impl.a7.c((com.applovin.impl.sdk.k) r8)     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x008a
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            r8.a()     // Catch:{ all -> 0x0087 }
            goto L_0x008a
        L_0x0087:
            r8 = move-exception
            goto L_0x017d
        L_0x008a:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            r8.Y0()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.array.ArrayService r8 = r8.p()     // Catch:{ all -> 0x0087 }
            r8.collectAppHubData()     // Catch:{ all -> 0x0087 }
            r12.g()     // Catch:{ all -> 0x0087 }
            r12.f()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            r9 = 1
            r8.a((boolean) r9)     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.network.b r8 = r8.e0()     // Catch:{ all -> 0x0087 }
            r8.b()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.AppLovinAdServiceImpl r8 = r8.k()     // Catch:{ all -> 0x0087 }
            r8.maybeFireAppKilledWhilePlayingAdPostback()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.EventServiceImpl r8 = r8.G()     // Catch:{ all -> 0x0087 }
            r8.maybeTrackAppOpenEvent()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.a1 r8 = r8.A()     // Catch:{ all -> 0x0087 }
            r8.a()     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.J2     // Catch:{ all -> 0x0087 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ all -> 0x0087 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0087 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x00e1
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.y7 r8 = r8.x0()     // Catch:{ all -> 0x0087 }
            r8.b()     // Catch:{ all -> 0x0087 }
        L_0x00e1:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.T0     // Catch:{ all -> 0x0087 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ all -> 0x0087 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0087 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x00fb
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.d r8 = r8.h()     // Catch:{ all -> 0x0087 }
            r8.b()     // Catch:{ all -> 0x0087 }
            goto L_0x0104
        L_0x00fb:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.sdk.d r8 = r8.h()     // Catch:{ all -> 0x0087 }
            r8.g()     // Catch:{ all -> 0x0087 }
        L_0x0104:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.f3 r8 = r8.U()     // Catch:{ all -> 0x0087 }
            boolean r8 = r8.g()     // Catch:{ all -> 0x0087 }
            if (r8 != 0) goto L_0x0130
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.l4 r9 = com.applovin.impl.g3.R6     // Catch:{ all -> 0x0087 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ all -> 0x0087 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x0087 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x0139
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            boolean r8 = com.applovin.impl.a7.c((com.applovin.impl.sdk.k) r8)     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x0139
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            boolean r8 = r8.G0()     // Catch:{ all -> 0x0087 }
            if (r8 == 0) goto L_0x0139
        L_0x0130:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x0087 }
            com.applovin.impl.f3 r8 = r8.U()     // Catch:{ all -> 0x0087 }
            r8.e()     // Catch:{ all -> 0x0087 }
        L_0x0139:
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.sdk.r r8 = r8.g0()
            if (r8 == 0) goto L_0x0154
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.u
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.String r8 = (java.lang.String) r8
            com.applovin.impl.sdk.k r9 = r12.g
            com.applovin.impl.sdk.r r9 = r9.g0()
            r9.b((java.lang.String) r8)
        L_0x0154:
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.w3 r8 = r8.d0()
            r8.i()
            boolean r8 = com.applovin.impl.sdk.o.a()
            if (r8 == 0) goto L_0x0219
            com.applovin.impl.sdk.o r8 = r12.c
            java.lang.String r9 = r12.f3570b
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r10 = com.applovin.sdk.AppLovinSdk.VERSION
            r5.append(r10)
            r5.append(r4)
            com.applovin.impl.sdk.k r4 = r12.g
            boolean r4 = r4.B0()
            if (r4 == 0) goto L_0x0201
            goto L_0x0200
        L_0x017d:
            java.lang.String r9 = "AppLovinSdk"
            java.lang.String r10 = "Failed to initialize SDK!"
            com.applovin.impl.sdk.o.c(r9, r10, r8)     // Catch:{ all -> 0x01a7 }
            com.applovin.impl.sdk.k r9 = r12.g     // Catch:{ all -> 0x01a7 }
            r10 = 0
            r9.a((boolean) r10)     // Catch:{ all -> 0x01a7 }
            r12.a((java.lang.Throwable) r8)     // Catch:{ all -> 0x01a7 }
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x01a7 }
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.i     // Catch:{ all -> 0x01a7 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ all -> 0x01a7 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x01a7 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x01a7 }
            if (r8 == 0) goto L_0x01a9
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x01a7 }
            com.applovin.impl.sdk.network.b r8 = r8.e0()     // Catch:{ all -> 0x01a7 }
            r8.a()     // Catch:{ all -> 0x01a7 }
            goto L_0x01a9
        L_0x01a7:
            r8 = move-exception
            goto L_0x021a
        L_0x01a9:
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x01a7 }
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.h     // Catch:{ all -> 0x01a7 }
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)     // Catch:{ all -> 0x01a7 }
            java.lang.Boolean r8 = (java.lang.Boolean) r8     // Catch:{ all -> 0x01a7 }
            boolean r8 = r8.booleanValue()     // Catch:{ all -> 0x01a7 }
            if (r8 == 0) goto L_0x01be
            com.applovin.impl.sdk.k r8 = r12.g     // Catch:{ all -> 0x01a7 }
            r8.U0()     // Catch:{ all -> 0x01a7 }
        L_0x01be:
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.sdk.r r8 = r8.g0()
            if (r8 == 0) goto L_0x01d9
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.l4 r9 = com.applovin.impl.l4.u
            java.lang.Object r8 = r8.a((com.applovin.impl.l4) r9)
            java.lang.String r8 = (java.lang.String) r8
            com.applovin.impl.sdk.k r9 = r12.g
            com.applovin.impl.sdk.r r9 = r9.g0()
            r9.b((java.lang.String) r8)
        L_0x01d9:
            com.applovin.impl.sdk.k r8 = r12.g
            com.applovin.impl.w3 r8 = r8.d0()
            r8.i()
            boolean r8 = com.applovin.impl.sdk.o.a()
            if (r8 == 0) goto L_0x0219
            com.applovin.impl.sdk.o r8 = r12.c
            java.lang.String r9 = r12.f3570b
            java.lang.StringBuilder r5 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooOO0O(r5)
            java.lang.String r10 = com.applovin.sdk.AppLovinSdk.VERSION
            r5.append(r10)
            r5.append(r4)
            com.applovin.impl.sdk.k r4 = r12.g
            boolean r4 = r4.B0()
            if (r4 == 0) goto L_0x0201
        L_0x0200:
            r2 = r3
        L_0x0201:
            r5.append(r2)
            r5.append(r1)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r6
            r5.append(r1)
            r5.append(r0)
            java.lang.String r0 = r5.toString()
            r8.a((java.lang.String) r9, (java.lang.String) r0)
        L_0x0219:
            return
        L_0x021a:
            com.applovin.impl.sdk.k r9 = r12.g
            com.applovin.impl.sdk.r r9 = r9.g0()
            if (r9 == 0) goto L_0x0235
            com.applovin.impl.sdk.k r9 = r12.g
            com.applovin.impl.l4 r10 = com.applovin.impl.l4.u
            java.lang.Object r9 = r9.a((com.applovin.impl.l4) r10)
            java.lang.String r9 = (java.lang.String) r9
            com.applovin.impl.sdk.k r10 = r12.g
            com.applovin.impl.sdk.r r10 = r10.g0()
            r10.b((java.lang.String) r9)
        L_0x0235:
            com.applovin.impl.sdk.k r9 = r12.g
            com.applovin.impl.w3 r9 = r9.d0()
            r9.i()
            boolean r9 = com.applovin.impl.sdk.o.a()
            if (r9 == 0) goto L_0x0276
            com.applovin.impl.sdk.o r9 = r12.c
            java.lang.String r10 = r12.f3570b
            java.lang.StringBuilder r11 = new java.lang.StringBuilder
            r11.<init>(r5)
            java.lang.String r5 = com.applovin.sdk.AppLovinSdk.VERSION
            r11.append(r5)
            r11.append(r4)
            com.applovin.impl.sdk.k r4 = r12.g
            boolean r4 = r4.B0()
            if (r4 == 0) goto L_0x025e
            r2 = r3
        L_0x025e:
            r11.append(r2)
            r11.append(r1)
            long r1 = java.lang.System.currentTimeMillis()
            long r1 = r1 - r6
            r11.append(r1)
            r11.append(r0)
            java.lang.String r0 = r11.toString()
            r9.a((java.lang.String) r10, (java.lang.String) r0)
        L_0x0276:
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.applovin.impl.q5.run():void");
    }
}
