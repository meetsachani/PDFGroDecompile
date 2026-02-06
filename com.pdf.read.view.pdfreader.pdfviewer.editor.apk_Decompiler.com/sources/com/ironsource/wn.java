package com.ironsource;

import android.app.Activity;
import com.ironsource.d9;
import com.ironsource.sdk.controller.e;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.xn;
import com.ironsource.zh;
import com.mbridge.msdk.mbbid.out.BidResponsed;
import oOOO0O0O.o0oo0OoO.C6598OooOo;
import oOOO0O0O.o0oo0OoO.C6603OooOoO;
import oOOO0O0O.o0oo0OoO.C6604OooOoO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public final class wn implements xn {
    @NotNull
    private final String a;
    @NotNull

    /* renamed from: b  reason: collision with root package name */
    private final e f5325b;
    @NotNull
    private final qi c;
    @NotNull
    private final z2 d;
    private final String e;
    @Nullable
    private xn.a f;

    public static final class a {
        @NotNull
        public static final a a = new a();
        @NotNull

        /* renamed from: b  reason: collision with root package name */
        public static final String f5326b = "nativeAd.load";
        @NotNull
        public static final String c = "nativeAd.loadReport";
        @NotNull
        public static final String d = "nativeAd.register";
        @NotNull
        public static final String e = "nativeAd.click";
        @NotNull
        public static final String f = "nativeAd.privacyClick";
        @NotNull
        public static final String g = "nativeAd.visibilityChanged";
        @NotNull
        public static final String h = "nativeAd.destroy";

        private a() {
        }
    }

    public wn(@NotNull String str, @NotNull e eVar, @NotNull qi qiVar, @NotNull z2 z2Var) {
        C8255OooO0o0.OooOOO0(str, "id");
        C8255OooO0o0.OooOOO0(eVar, "controllerManager");
        C8255OooO0o0.OooOOO0(qiVar, "imageLoader");
        C8255OooO0o0.OooOOO0(z2Var, "adViewManagement");
        this.a = str;
        this.f5325b = eVar;
        this.c = qiVar;
        this.d = z2Var;
        this.e = BidResponsed.KEY_WN;
        eVar.a(str, c());
    }

    private final l.b c() {
        return new C6598OooOo(this, 0);
    }

    private final JSONObject d() {
        JSONObject put = new JSONObject().put(f.b.g, a.e).put("sdkCallback", d9.g.U);
        C8255OooO0o0.OooOO0o(put, "JSONObject()\n        .pu…hods.ON_RECEIVED_MESSAGE)");
        return put;
    }

    @Nullable
    public xn.a a() {
        return this.f;
    }

    public void b() {
        this.f5325b.a(new f.c(this.a, a.f, new JSONObject()), (l.a) null);
    }

    public void destroy() {
        this.f5325b.a(new f.c(this.a, a.h, new JSONObject()), (l.a) null);
    }

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public /* synthetic */ wn(java.lang.String r2, com.ironsource.sdk.controller.e r3, com.ironsource.qi r4, com.ironsource.z2 r5, int r6, oOOO0O0O.oO0oOO0O.C8263OyIbF7L6XB r7) {
        /*
            r1 = this;
            r7 = r6 & 4
            if (r7 == 0) goto L_0x000b
            com.ironsource.pi r4 = new com.ironsource.pi
            r7 = 1
            r0 = 0
            r4.<init>(r0, r7, r0)
        L_0x000b:
            r6 = r6 & 8
            if (r6 == 0) goto L_0x0018
            com.ironsource.jh r5 = com.ironsource.jh.a()
            java.lang.String r6 = "getInstance()"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)
        L_0x0018:
            r1.<init>(r2, r3, r4, r5)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.wn.<init>(java.lang.String, com.ironsource.sdk.controller.e, com.ironsource.qi, com.ironsource.z2, int, oOOO0O0O.oO0oOO0O.OyIbF7L6XB):void");
    }

    private final void a(Activity activity, f.a aVar) {
        if (aVar.d() == null) {
            xn.a a2 = a();
            if (a2 != null) {
                a2.a("failed to load native ad: missing params");
            }
        } else if (!aVar.d().optBoolean("success", false)) {
            String optString = aVar.d().optString("reason", "failed to load native ad: unexpected error");
            xn.a a3 = a();
            if (a3 != null) {
                C8255OooO0o0.OooOO0o(optString, "reason");
                a3.a(optString);
            }
        } else {
            zh.b a4 = new zh.a(this.c, this.d).a(activity, aVar.d());
            a(a4, a4.a().h());
        }
    }

    private final void b(f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.e, "failed to handle show on native ad: missing params");
        } else if (!aVar.d().optBoolean("success", false)) {
            String optString = aVar.d().optString("reason", "unexpected error");
            String str = this.e;
            Logger.i(str, "failed to handle show on native ad: " + optString);
        } else {
            xn.a a2 = a();
            if (a2 != null) {
                a2.a();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void b(wn wnVar, f.a aVar) {
        C8255OooO0o0.OooOOO0(wnVar, "this$0");
        C8255OooO0o0.OooOOO0(aVar, "it");
        wnVar.b(aVar);
    }

    public void a(@NotNull Activity activity, @NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(jSONObject, "loadParams");
        this.f5325b.a(activity);
        this.f5325b.a(new f.c(this.a, a.f5326b, jSONObject), (l.a) new C6603OooOoO(this, activity, 0));
    }

    public void a(@NotNull ci ciVar) {
        C8255OooO0o0.OooOOO0(ciVar, "viewHolder");
        JSONObject put = new JSONObject().put("assetViews", ciVar.t()).put("adViewClickCommand", d());
        String str = this.a;
        C8255OooO0o0.OooOO0o(put, "params");
        this.f5325b.a(new f.c(str, a.d, put), (l.a) null);
    }

    private final void a(qn qnVar) {
        if (qnVar.f() == null) {
            Logger.i(this.e, "failed to handle click on native ad: missing params");
        } else if (!qnVar.f().optBoolean("success", false)) {
            String optString = qnVar.f().optString("reason", "unexpected error");
            String str = this.e;
            Logger.i(str, "failed to handle click on native ad: " + optString);
        } else {
            xn.a a2 = a();
            if (a2 != null) {
                a2.h();
            }
        }
    }

    private final void a(f.a aVar) {
        if (aVar.d() == null) {
            Logger.i(this.e, "failed to handle click on native ad: missing params");
        } else if (!aVar.d().optBoolean("success", false)) {
            String optString = aVar.d().optString("reason", "unexpected error");
            String str = this.e;
            Logger.i(str, "failed to handle click on native ad: " + optString);
        } else {
            xn.a a2 = a();
            if (a2 != null) {
                a2.h();
            }
        }
    }

    /* access modifiers changed from: private */
    public static final void a(wn wnVar, Activity activity, f.a aVar) {
        C8255OooO0o0.OooOOO0(wnVar, "this$0");
        C8255OooO0o0.OooOOO0(activity, "$activity");
        C8255OooO0o0.OooOOO0(aVar, "it");
        wnVar.a(activity, aVar);
    }

    /* access modifiers changed from: private */
    public static final void a(wn wnVar, qn qnVar) {
        C8255OooO0o0.OooOOO0(wnVar, "this$0");
        C8255OooO0o0.OooOOO0(qnVar, "msg");
        if (C8255OooO0o0.OooO0o(qnVar.e(), a.e)) {
            wnVar.a(qnVar);
        }
    }

    /* access modifiers changed from: private */
    public static final void a(wn wnVar, f.a aVar) {
        C8255OooO0o0.OooOOO0(wnVar, "this$0");
        C8255OooO0o0.OooOOO0(aVar, "it");
        wnVar.a(aVar);
    }

    /* access modifiers changed from: private */
    public static final void a(wn wnVar, zh zhVar, f.a aVar) {
        C8255OooO0o0.OooOOO0(wnVar, "this$0");
        C8255OooO0o0.OooOOO0(zhVar, "$adData");
        C8255OooO0o0.OooOOO0(aVar, "it");
        wnVar.a(zhVar, aVar);
    }

    public void a(@Nullable xn.a aVar) {
        this.f = aVar;
    }

    private final void a(zh.b bVar, zh zhVar) {
        this.f5325b.a(new f.c(this.a, "nativeAd.loadReport." + this.a, bVar.b()), (l.a) new C6603OooOoO(this, zhVar, 1));
    }

    private final void a(zh zhVar, f.a aVar) {
        if (aVar.d() == null) {
            xn.a a2 = a();
            if (a2 != null) {
                a2.a("failed to load native ad: missing report params");
            }
        } else if (!aVar.d().optBoolean("success", false)) {
            String optString = aVar.d().optString("reason", "failed to load native ad: unexpected error");
            xn.a a3 = a();
            if (a3 != null) {
                C8255OooO0o0.OooOO0o(optString, "reason");
                a3.a(optString);
            }
        } else {
            xn.a a4 = a();
            if (a4 != null) {
                a4.a(zhVar);
            }
        }
    }

    public void a(@NotNull zw zwVar) {
        C8255OooO0o0.OooOOO0(zwVar, "viewVisibilityParams");
        this.f5325b.a(new f.c(this.a, a.g, zwVar.g()), (l.a) new C6604OooOoO0(this, 1));
    }

    public void a(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "clickParams");
        this.f5325b.a(new f.c(this.a, a.e, jSONObject), (l.a) new C6604OooOoO0(this, 0));
    }
}
