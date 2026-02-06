package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.Context;
import android.content.DialogInterface;
import android.content.Intent;
import android.os.Bundle;
import com.applovin.impl.m0;
import com.applovin.impl.r5;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.sdk.utils.JsonUtils;
import com.applovin.impl.v2;
import com.applovin.mediation.MaxDebuggerActivity;
import com.applovin.sdk.AppLovinSdkUtils;
import com.facebook.login.eyd3OXAZgV;
import com.ironsource.ne;
import java.lang.ref.WeakReference;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.concurrent.TimeUnit;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooOO.C3378OooO00o;
import org.json.JSONArray;
import org.json.JSONObject;

public class f3 implements m0.e {
    /* access modifiers changed from: private */
    public static WeakReference l;
    /* access modifiers changed from: private */
    public static final AtomicBoolean m = new AtomicBoolean();
    /* access modifiers changed from: private */
    public final k a;

    /* renamed from: b  reason: collision with root package name */
    private final o f3308b;
    private final Context c;
    /* access modifiers changed from: private */
    public final e3 d;
    private final Map e = new HashMap();
    private final AtomicBoolean f = new AtomicBoolean();
    private boolean g;
    private int h = 2;
    private boolean i;
    private Map j;
    private final a0 k;

    public class a extends b {
        public a() {
        }

        public void onActivityCreated(Activity activity, Bundle bundle) {
            if (activity instanceof MaxDebuggerActivity) {
                o.g("AppLovinSdk", "Started mediation debugger");
                if (!f3.this.c() || f3.l.get() != activity) {
                    MaxDebuggerActivity maxDebuggerActivity = (MaxDebuggerActivity) activity;
                    WeakReference unused = f3.l = new WeakReference(maxDebuggerActivity);
                    maxDebuggerActivity.setListAdapter(f3.this.d, f3.this.a.e());
                }
                f3.m.set(false);
            }
        }

        public void onActivityDestroyed(Activity activity) {
            if (activity instanceof MaxDebuggerActivity) {
                o.g("AppLovinSdk", "Mediation debugger destroyed");
                WeakReference unused = f3.l = null;
            }
        }
    }

    public f3(k kVar) {
        this.a = kVar;
        this.f3308b = kVar.O();
        Context o = k.o();
        this.c = o;
        e3 e3Var = new e3(o);
        this.d = e3Var;
        this.k = new a0(kVar, e3Var);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        Activity u0 = this.a.u0();
        if (u0 == null || u0.isFinishing()) {
            o.h("AppLovinSdk", "MAX Mediation Debugger has flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this log will only be shown in your development builds. Live apps will not be affected.");
        } else {
            new AlertDialog.Builder(u0).setTitle("Review Integration Errors").setMessage("Looks like MAX Mediation Debugger flagged several errors in your build. Make sure to resolve these before you go live.\n\nNote that this prompt will only be shown in your development builds. Live apps will not be affected.").setPositiveButton("Show Mediation Debugger", new eyd3OXAZgV(this, 1)).setNegativeButton("DISMISS", (DialogInterface.OnClickListener) null).create().show();
        }
    }

    private void f() {
        this.a.e().a(new a());
    }

    public void e() {
        if (this.f.compareAndSet(false, true)) {
            this.a.q0().a((w4) new k5(this, this.a), r5.b.OTHER);
        }
    }

    public boolean g() {
        return this.g;
    }

    public void h() {
        a((Map) null);
    }

    public String toString() {
        return "MediationDebuggerService{, listAdapter=" + this.d + "}";
    }

    /* access modifiers changed from: private */
    public boolean c() {
        WeakReference weakReference = l;
        return (weakReference == null || weakReference.get() == null) ? false : true;
    }

    public void a(boolean z, int i2) {
        this.g = z;
        this.h = i2;
    }

    public void a(Map map) {
        this.j = map;
        e();
        if (c() || !m.compareAndSet(false, true)) {
            o.h("AppLovinSdk", "Mediation debugger is already showing");
            return;
        }
        if (!this.i) {
            f();
            this.i = true;
        }
        Intent intent = new Intent(this.c, MaxDebuggerActivity.class);
        intent.setFlags(268435456);
        o.g("AppLovinSdk", "Starting mediation debugger...");
        this.c.startActivity(intent);
    }

    public List a(String str) {
        Map map = this.j;
        if (map == null || map.isEmpty()) {
            return null;
        }
        return (List) this.j.get(str);
    }

    private void a(List list) {
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v2 v2Var = (v2) it2.next();
            if (v2Var.A() && v2Var.q() == v2.a.INVALID_INTEGRATION) {
                AppLovinSdkUtils.runOnUiThreadDelayed(new C3378OooO00o(this, 1), TimeUnit.SECONDS.toMillis(2));
                return;
            }
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i2) {
        h();
    }

    private List a(JSONObject jSONObject, k kVar) {
        JSONArray OooO = C3038OoooO.OooO(jSONObject, ne.C1);
        ArrayList arrayList = new ArrayList(OooO.length());
        for (int i2 = 0; i2 < OooO.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                v2 v2Var = new v2(jSONObject2, kVar);
                arrayList.add(v2Var);
                this.e.put(v2Var.b(), v2Var);
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private List a(JSONObject jSONObject, List list, k kVar) {
        JSONArray OooO = C3038OoooO.OooO(jSONObject, "ad_units");
        ArrayList arrayList = new ArrayList(OooO.length());
        for (int i2 = 0; i2 < OooO.length(); i2++) {
            JSONObject jSONObject2 = JsonUtils.getJSONObject(OooO, i2, (JSONObject) null);
            if (jSONObject2 != null) {
                arrayList.add(new m(jSONObject2, this.e, kVar));
            }
        }
        Collections.sort(arrayList);
        return arrayList;
    }

    private List a(List list, k kVar) {
        List<String> adUnitIds = kVar.K() != null ? kVar.K().getAdUnitIds() : null;
        if (adUnitIds == null || adUnitIds.isEmpty()) {
            return Collections.emptyList();
        }
        ArrayList arrayList = new ArrayList(adUnitIds.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            m mVar = (m) it2.next();
            if (adUnitIds.contains(mVar.c())) {
                arrayList.add(mVar);
            }
        }
        return arrayList;
    }

    private List a(JSONObject jSONObject) {
        ArrayList arrayList = new ArrayList();
        for (String str : JsonUtils.getList(jSONObject, "required_app_ads_txt_entries", new ArrayList())) {
            z zVar = new z(str);
            if (zVar.h()) {
                arrayList.add(zVar);
            } else if (o.a()) {
                o oVar = this.f3308b;
                oVar.b("MediationDebuggerService", "app-ads.txt entry passed down for validation is misformatted: " + str);
            }
        }
        return arrayList;
    }

    public void a(String str, JSONObject jSONObject, int i2) {
        List a2 = a(jSONObject, this.a);
        List a3 = a(jSONObject, a2, this.a);
        List a4 = a(a3, this.a);
        List a5 = a(jSONObject);
        JSONObject jSONObject2 = JsonUtils.getJSONObject(jSONObject, "alert", (JSONObject) null);
        List list = a2;
        List list2 = a5;
        this.d.a(list, a3, a4, list2, JsonUtils.getString(jSONObject2, "title", (String) null), JsonUtils.getString(jSONObject2, "message", (String) null), JsonUtils.getString(jSONObject, "account_id", (String) null), JsonUtils.getBoolean(jSONObject, "should_display_cmp_details", Boolean.TRUE).booleanValue(), this.a);
        if (!a5.isEmpty()) {
            this.k.a();
        }
        if (g()) {
            AppLovinSdkUtils.runOnUiThreadDelayed(new C3378OooO00o(this, 0), TimeUnit.SECONDS.toMillis((long) this.h));
        } else {
            a(a2);
        }
    }

    public void a(String str, int i2, String str2, JSONObject jSONObject) {
        if (o.a()) {
            o oVar = this.f3308b;
            oVar.b("MediationDebuggerService", "Unable to fetch mediation debugger info: server returned " + i2);
        }
        o.h("AppLovinSdk", "Unable to show mediation debugger.");
        this.a.E().a("fetchMediationDebuggerInfo", str, i2, str2);
        this.d.a((List) null, (List) null, (List) null, (List) null, (String) null, (String) null, (String) null, false, this.a);
        this.f.set(false);
    }
}
