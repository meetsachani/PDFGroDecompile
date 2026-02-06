package com.applovin.impl;

import android.content.Context;
import android.util.Log;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.AppLovinSdk;
import com.applovin.sdk.AppLovinSdkUtils;
import com.applovin.sdk.R;
import com.facebook.internal.AnalyticsEvents;
import com.iab.omid.library.applovin.Omid;
import com.iab.omid.library.applovin.ScriptInjector;
import com.iab.omid.library.applovin.adsession.Partner;
import com.ironsource.d9;
import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStreamReader;
import java.util.Map;
import oOOO0O0O.o00ooOO.C3399OooOooO;

public class w3 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Context f3569b = k.o();
    private String c;

    public w3(k kVar) {
        this.a = kVar;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void f() {
        if (this.c == null) {
            try {
                BufferedReader bufferedReader = new BufferedReader(new InputStreamReader(this.f3569b.getResources().openRawResource(R.raw.omsdk_v1_5_3)));
                try {
                    StringBuilder sb = new StringBuilder();
                    while (true) {
                        String readLine = bufferedReader.readLine();
                        if (readLine != null) {
                            sb.append(readLine);
                        } else {
                            this.c = sb.toString();
                            try {
                                bufferedReader.close();
                                return;
                            } catch (IOException e) {
                                Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e);
                                return;
                            }
                        }
                    }
                } catch (Throwable th) {
                    try {
                        bufferedReader.close();
                    } catch (IOException e2) {
                        Log.e("OpenMeasurementService", "Failed to close the BufferReader for reading JavaScript Open Measurement SDK", e2);
                    }
                    throw th;
                }
            } catch (Throwable th2) {
                this.a.O();
                if (o.a()) {
                    this.a.O().a("OpenMeasurementService", "Failed to retrieve resource omsdk_v1_5_3.js", th2);
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void g() {
        long currentTimeMillis = System.currentTimeMillis();
        Omid.activate(this.f3569b);
        this.a.O();
        if (o.a()) {
            o O = this.a.O();
            StringBuilder sb = new StringBuilder("Init ");
            sb.append(d() ? AnalyticsEvents.PARAMETER_SHARE_OUTCOME_SUCCEEDED : d9.h.t);
            sb.append(" and took ");
            sb.append(System.currentTimeMillis() - currentTimeMillis);
            sb.append("ms");
            O.a("OpenMeasurementService", sb.toString());
        }
        h();
    }

    private void h() {
        this.a.q0().a((w4) new f6(this.a, "OpenMeasurementService", new C3399OooOooO(this, 0)), r5.b.OTHER);
    }

    public String a() {
        return this.c;
    }

    public Partner b() {
        return Partner.createPartner((String) this.a.a(l4.f0), AppLovinSdk.VERSION);
    }

    public String c() {
        return Omid.getVersion();
    }

    public boolean d() {
        return Omid.isActive();
    }

    public boolean e() {
        String str = this.a.n0().getExtraParameters().get("enable_omsdk_testing");
        if (StringUtils.isValidString(str)) {
            return Boolean.parseBoolean(str);
        }
        return false;
    }

    public void i() {
        if (((Boolean) this.a.a(l4.e0)).booleanValue()) {
            this.a.O();
            if (o.a()) {
                o O = this.a.O();
                O.a("OpenMeasurementService", "Initializing Open Measurement SDK v" + c() + "...");
            }
            AppLovinSdkUtils.runOnUiThread(new C3399OooOooO(this, 1));
        }
    }

    public String a(String str, Map map) {
        String str2;
        try {
            if (e()) {
                String a2 = x3.a(this.a, map);
                if (StringUtils.isValidString(a2)) {
                    str2 = ScriptInjector.injectScriptContentIntoHtml(a2, str);
                    return ScriptInjector.injectScriptContentIntoHtml(this.c, str2);
                }
            }
            str2 = str;
            return ScriptInjector.injectScriptContentIntoHtml(this.c, str2);
        } catch (Throwable th) {
            this.a.O();
            if (o.a()) {
                this.a.O().a("OpenMeasurementService", "Failed to inject JavaScript SDK into HTML", th);
            }
            return str;
        }
    }
}
