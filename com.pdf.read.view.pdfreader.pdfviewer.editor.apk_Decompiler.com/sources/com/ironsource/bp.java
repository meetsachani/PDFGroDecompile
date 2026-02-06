package com.ironsource;

import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.Map;
import kotlin.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.internal.Lambda;
import oOOO0O0O.oO0oO0.C8181OooOO0o;
import oOOO0O0O.oO0oO0.C8190OooOoO0;
import oOOO0O0O.oO0oO00o.C8218SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class bp {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final String f4650b;
    @NotNull
    private final String c;
    @NotNull
    private final String d;
    @Nullable
    private final String e;
    @Nullable
    private final JSONObject f;
    @NotNull
    private final Map<String, JSONObject> g;
    @NotNull
    private final String h;
    @NotNull
    private final String i;
    private final boolean j;
    /* access modifiers changed from: private */
    @Nullable
    public bp k;
    @NotNull
    private final C8218SJowARcXwM l;

    public static final class a extends Lambda implements Function0<NetworkSettings> {
        final /* synthetic */ bp a;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(bp bpVar) {
            super(0);
            this.a = bpVar;
        }

        @NotNull
        /* renamed from: a */
        public final NetworkSettings invoke() {
            String j = this.a.j();
            String l = this.a.l();
            String h = this.a.h();
            String k = this.a.k();
            JSONObject c = this.a.c();
            bp a2 = this.a.k;
            JSONObject jSONObject = null;
            JSONObject mergeJsons = IronSourceUtils.mergeJsons(c, a2 != null ? a2.c() : null);
            JSONObject m = this.a.m();
            bp a3 = this.a.k;
            JSONObject mergeJsons2 = IronSourceUtils.mergeJsons(m, a3 != null ? a3.m() : null);
            JSONObject e = this.a.e();
            bp a4 = this.a.k;
            JSONObject mergeJsons3 = IronSourceUtils.mergeJsons(e, a4 != null ? a4.e() : null);
            JSONObject d = this.a.d();
            bp a5 = this.a.k;
            JSONObject mergeJsons4 = IronSourceUtils.mergeJsons(d, a5 != null ? a5.d() : null);
            JSONObject g = this.a.g();
            bp a6 = this.a.k;
            if (a6 != null) {
                jSONObject = a6.g();
            }
            NetworkSettings networkSettings = new NetworkSettings(j, l, h, k, mergeJsons, mergeJsons2, mergeJsons3, mergeJsons4, IronSourceUtils.mergeJsons(g, jSONObject));
            networkSettings.setIsMultipleInstances(this.a.o());
            networkSettings.setSubProviderId(this.a.n());
            networkSettings.setAdSourceNameForEvents(this.a.b());
            return networkSettings;
        }
    }

    public bp(@NotNull String str, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(str, "providerName");
        C8255OooO0o0.OooOOO0(jSONObject, "networkSettings");
        this.a = str;
        this.f4650b = str;
        String optString = jSONObject.optString(cp.d, str);
        C8255OooO0o0.OooOO0o(optString, "networkSettings.optStrin…,\n          providerName)");
        this.c = optString;
        String optString2 = jSONObject.optString(cp.e, optString);
        C8255OooO0o0.OooOO0o(optString2, "networkSettings.optStrin…roviderTypeForReflection)");
        this.d = optString2;
        Object opt = jSONObject.opt(cp.f);
        this.e = opt instanceof String ? (String) opt : null;
        this.f = jSONObject.optJSONObject("application");
        LevelPlay.AdFormat[] values = LevelPlay.AdFormat.values();
        ArrayList arrayList = new ArrayList(values.length);
        for (LevelPlay.AdFormat a2 : values) {
            arrayList.add(av.a(a2));
        }
        int Wja3o2vx62 = C8190OooOoO0.Wja3o2vx62(C8181OooOO0o.o0ooOO0(arrayList, 10));
        LinkedHashMap linkedHashMap = new LinkedHashMap(Wja3o2vx62 < 16 ? 16 : Wja3o2vx62);
        Iterator it2 = arrayList.iterator();
        while (it2.hasNext()) {
            Object next = it2.next();
            String str2 = (String) next;
            JSONObject optJSONObject = jSONObject.optJSONObject("adFormats");
            JSONObject optJSONObject2 = optJSONObject != null ? optJSONObject.optJSONObject(str2) : null;
            if (optJSONObject2 == null) {
                optJSONObject2 = new JSONObject();
            }
            linkedHashMap.put(next, optJSONObject2);
        }
        this.g = linkedHashMap;
        String optString3 = jSONObject.optString("spId", "0");
        C8255OooO0o0.OooOO0o(optString3, "networkSettings.optStrin…B_PROVIDER_ID_FIELD, \"0\")");
        this.h = optString3;
        String optString4 = jSONObject.optString(cp.a);
        C8255OooO0o0.OooOO0o(optString4, "networkSettings.optString(AD_SOURCE_NAME_FIELD)");
        this.i = optString4;
        this.j = jSONObject.optBoolean(cp.c, false);
        this.l = HISPj7KHQ7.Wja3o2vx62(new a(this));
    }

    @NotNull
    public final String b() {
        return this.i;
    }

    @Nullable
    public final JSONObject c() {
        return this.f;
    }

    @NotNull
    public final JSONObject d() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.g.get("banner"), this.f);
        C8255OooO0o0.OooOO0o(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    @NotNull
    public final JSONObject e() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.g.get("interstitial"), this.f);
        C8255OooO0o0.OooOO0o(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    @NotNull
    public final NetworkSettings f() {
        return (NetworkSettings) this.l.getValue();
    }

    @NotNull
    public final JSONObject g() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.g.get("nativeAd"), this.f);
        C8255OooO0o0.OooOO0o(mergeJsons, "mergeJsons(\n            …EY], applicationSettings)");
        return mergeJsons;
    }

    @NotNull
    public final String h() {
        return this.d;
    }

    @NotNull
    public final String i() {
        return this.f4650b;
    }

    @NotNull
    public final String j() {
        return this.a;
    }

    @Nullable
    public final String k() {
        return this.e;
    }

    @NotNull
    public final String l() {
        return this.c;
    }

    @NotNull
    public final JSONObject m() {
        JSONObject mergeJsons = IronSourceUtils.mergeJsons(this.g.get("rewarded"), this.f);
        C8255OooO0o0.OooOO0o(mergeJsons, "mergeJsons(\n            …     applicationSettings)");
        return mergeJsons;
    }

    @NotNull
    public final String n() {
        return this.h;
    }

    public final boolean o() {
        return this.j;
    }

    @NotNull
    public final Map<String, JSONObject> a() {
        return this.g;
    }

    public final void b(@Nullable bp bpVar) {
        this.k = bpVar;
    }
}
