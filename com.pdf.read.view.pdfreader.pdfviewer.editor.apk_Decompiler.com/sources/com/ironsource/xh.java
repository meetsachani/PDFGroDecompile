package com.ironsource;

import android.app.Activity;
import com.ironsource.bi;
import com.ironsource.ci;
import com.ironsource.d9;
import com.ironsource.hs;
import com.ironsource.mh;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.e;
import com.ironsource.xn;
import java.util.Calendar;
import java.util.HashMap;
import java.util.LinkedHashMap;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class xh implements bi {
    @NotNull
    public static final a j = new a((C8263OyIbF7L6XB) null);
    @NotNull
    private final String a;
    /* access modifiers changed from: private */
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    public final xn f5345b;
    /* access modifiers changed from: private */
    @NotNull
    public final ph c;
    /* access modifiers changed from: private */
    @Nullable
    public zh d;
    @Nullable
    private String e;
    @Nullable
    private String f;
    @Nullable
    private Long g;
    @Nullable
    private bi.a h;
    @Nullable
    private ci i;

    public static final class a {
        private a() {
        }

        @NotNull
        public final xh a() {
            String cWbN6pumKk = OooOOO0.cWbN6pumKk("randomUUID().toString()");
            e controllerManager = IronSourceNetwork.getControllerManager();
            C8255OooO0o0.OooOO0o(controllerManager, "controllerManager");
            return new xh(cWbN6pumKk, new wn(cWbN6pumKk, controllerManager, (qi) null, (z2) null, 12, (C8263OyIbF7L6XB) null), new qh());
        }

        public /* synthetic */ a(C8263OyIbF7L6XB oyIbF7L6XB) {
            this();
        }
    }

    public static final class b implements xn.a {
        final /* synthetic */ xh a;

        public b(xh xhVar) {
            this.a = xhVar;
        }

        public void a() {
            bi.a a2 = this.a.a();
            if (a2 != null) {
                a2.onNativeAdShown();
            }
        }

        public void h() {
            bi.a a2 = this.a.a();
            if (a2 != null) {
                a2.onNativeAdClicked();
            }
        }

        public void a(@NotNull zh zhVar) {
            C8255OooO0o0.OooOOO0(zhVar, m5.q);
            this.a.d = zhVar;
            ph c = this.a.c;
            hs.a aVar = hs.l;
            C8255OooO0o0.OooOO0o(aVar, "loadAdSuccess");
            HashMap<String, Object> a2 = this.a.c().a();
            C8255OooO0o0.OooOO0o(a2, "baseEventParams().data");
            c.a(aVar, a2);
            bi.a a3 = this.a.a();
            if (a3 != null) {
                a3.onNativeAdLoadSuccess(zhVar);
            }
        }

        public void a(@NotNull String str) {
            C8255OooO0o0.OooOOO0(str, "reason");
            oh a2 = this.a.c().a(dc.A, str);
            ph c = this.a.c;
            hs.a aVar = hs.g;
            C8255OooO0o0.OooOO0o(aVar, "loadAdFailed");
            HashMap<String, Object> a3 = a2.a();
            C8255OooO0o0.OooOO0o(a3, "eventParams.data");
            c.a(aVar, a3);
            bi.a a4 = this.a.a();
            if (a4 != null) {
                a4.onNativeAdLoadFailed(str);
            }
        }
    }

    public static final class c implements ci.a {
        final /* synthetic */ xh a;

        public /* synthetic */ class a {
            public static final /* synthetic */ int[] a;

            static {
                int[] iArr = new int[ci.b.values().length];
                try {
                    iArr[ci.b.PrivacyIcon.ordinal()] = 1;
                } catch (NoSuchFieldError unused) {
                }
                a = iArr;
            }
        }

        public c(xh xhVar) {
            this.a = xhVar;
        }

        public void a(@NotNull ci.b bVar) {
            C8255OooO0o0.OooOOO0(bVar, "viewName");
            if (a.a[bVar.ordinal()] == 1) {
                this.a.f5345b.b();
                return;
            }
            JSONObject put = new JSONObject().put("viewName", bVar.b());
            xn b2 = this.a.f5345b;
            C8255OooO0o0.OooOO0o(put, "clickParams");
            b2.a(put);
        }

        public void a(@NotNull zw zwVar) {
            C8255OooO0o0.OooOOO0(zwVar, "viewVisibilityParams");
            this.a.f5345b.a(zwVar);
        }
    }

    public xh(@NotNull String str, @NotNull xn xnVar, @NotNull ph phVar) {
        C8255OooO0o0.OooOOO0(str, "id");
        C8255OooO0o0.OooOOO0(xnVar, "controller");
        C8255OooO0o0.OooOOO0(phVar, "eventTracker");
        this.a = str;
        this.f5345b = xnVar;
        this.c = phVar;
        xnVar.a((xn.a) e());
    }

    /* access modifiers changed from: private */
    public final oh c() {
        oh a2 = new oh().a(dc.x, this.f).a(dc.v, this.e).a(dc.w, mh.e.NativeAd.toString()).a(dc.I, Long.valueOf(i()));
        C8255OooO0o0.OooOO0o(a2, "ISNEventParams()\n       …CUSTOM_C, loadDuration())");
        return a2;
    }

    @NotNull
    public static final xh d() {
        return j.a();
    }

    private final b e() {
        return new b(this);
    }

    private final c f() {
        return new c(this);
    }

    private final long i() {
        Long l = this.g;
        if (l == null) {
            return -1;
        }
        return Calendar.getInstance().getTimeInMillis() - l.longValue();
    }

    @Nullable
    public bi.a a() {
        return this.h;
    }

    public void destroy() {
        ci ciVar = this.i;
        if (ciVar != null) {
            ciVar.a((ci.a) null);
        }
        this.f5345b.destroy();
    }

    @Nullable
    public final String g() {
        return this.e;
    }

    @Nullable
    public final String h() {
        return this.f;
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public /* synthetic */ xh(String str, xn xnVar, ph phVar, int i2, C8263OyIbF7L6XB oyIbF7L6XB) {
        this((i2 & 1) != 0 ? OooOOO0.cWbN6pumKk("randomUUID().toString()") : str, xnVar, phVar);
    }

    @Nullable
    public zh b() {
        return this.d;
    }

    public void a(@NotNull Activity activity, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(jSONObject, "loadParams");
        this.g = Long.valueOf(Calendar.getInstance().getTimeInMillis());
        this.e = jSONObject.optString("demandSourceName");
        this.f = jSONObject.optString("inAppBidding");
        ph phVar = this.c;
        hs.a aVar = hs.f;
        C8255OooO0o0.OooOO0o(aVar, "loadAd");
        HashMap<String, Object> a2 = c().a();
        C8255OooO0o0.OooOO0o(a2, "baseEventParams().data");
        phVar.a(aVar, a2);
        JSONObject jSONObject2 = new JSONObject(jSONObject.toString());
        jSONObject2.put(d9.h.y0, String.valueOf(this.g));
        this.f5345b.a(activity, jSONObject2);
    }

    public void a(@Nullable bi.a aVar) {
        this.h = aVar;
    }

    public void a(@NotNull ci ciVar) {
        C8255OooO0o0.OooOOO0(ciVar, "viewHolder");
        LinkedHashMap linkedHashMap = new LinkedHashMap();
        HashMap<String, Object> a2 = c().a();
        C8255OooO0o0.OooOO0o(a2, "baseEventParams().data");
        linkedHashMap.putAll(a2);
        String jSONObject = ciVar.t().toString();
        C8255OooO0o0.OooOO0o(jSONObject, "viewHolder.viewsStatus().toString()");
        linkedHashMap.put(dc.y, jSONObject);
        ph phVar = this.c;
        hs.a aVar = hs.n;
        C8255OooO0o0.OooOO0o(aVar, "registerAd");
        phVar.a(aVar, linkedHashMap);
        this.i = ciVar;
        ciVar.a((ci.a) f());
        this.f5345b.a(ciVar);
    }
}
