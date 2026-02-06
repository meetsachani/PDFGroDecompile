package com.ironsource.sdk.controller;

import android.app.Activity;
import android.content.Context;
import android.os.CountDownTimer;
import android.util.Log;
import com.ironsource.aa;
import com.ironsource.af;
import com.ironsource.d9;
import com.ironsource.dc;
import com.ironsource.g9;
import com.ironsource.gb;
import com.ironsource.hs;
import com.ironsource.l0;
import com.ironsource.mh;
import com.ironsource.nh;
import com.ironsource.oh;
import com.ironsource.on;
import com.ironsource.pg;
import com.ironsource.q3;
import com.ironsource.q9;
import com.ironsource.qn;
import com.ironsource.rn;
import com.ironsource.ro;
import com.ironsource.s8;
import com.ironsource.sdk.IronSourceNetwork;
import com.ironsource.sdk.controller.f;
import com.ironsource.sdk.controller.l;
import com.ironsource.sdk.utils.IronSourceStorageUtils;
import com.ironsource.sdk.utils.Logger;
import com.ironsource.sx;
import com.ironsource.th;
import com.ironsource.uh;
import com.ironsource.v9;
import com.ironsource.va;
import com.ironsource.w9;
import com.ironsource.wa;
import com.ironsource.wc;
import com.ironsource.x9;
import com.ironsource.xc;
import com.ironsource.ye;
import com.ironsource.z9;
import java.util.HashMap;
import java.util.Map;
import oOOO0O0O.o0oo0OoO.C6598OooOo;
import oOOO0O0O.o0oo0OoO.C6604OooOoO0;
import oOOO0O0O.o0oo0oo0.C6631HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONObject;

public class e implements c, l {
    /* access modifiers changed from: private */
    public final String a = "e";
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public l f5138b;
    private mh.b c = mh.b.None;
    private CountDownTimer d;
    private final s8 e;
    private final s8 f;
    private final pg g;
    /* access modifiers changed from: private */
    public final sx h;
    /* access modifiers changed from: private */
    public final Map<String, l.a> i;
    private final Map<String, l.b> j;
    private final ro k;

    public class a implements Runnable {
        final /* synthetic */ JSONObject a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w9 f5139b;

        public a(JSONObject jSONObject, w9 w9Var) {
            this.a = jSONObject;
            this.f5139b = w9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5139b);
            }
        }
    }

    public class b implements Runnable {
        final /* synthetic */ va a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f5140b;
        final /* synthetic */ w9 c;

        public b(va vaVar, Map map, w9 w9Var) {
            this.a = vaVar;
            this.f5140b = map;
            this.c = w9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, (Map<String, String>) this.f5140b, this.c);
            }
        }
    }

    public class c implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5141b;
        final /* synthetic */ va c;
        final /* synthetic */ v9 d;

        public c(String str, String str2, va vaVar, v9 v9Var) {
            this.a = str;
            this.f5141b = str2;
            this.c = vaVar;
            this.d = v9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5141b, this.c, this.d);
            }
        }
    }

    public class d implements Runnable {
        final /* synthetic */ JSONObject a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ v9 f5142b;

        public d(JSONObject jSONObject, v9 v9Var) {
            this.a = jSONObject;
            this.f5142b = v9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5142b);
            }
        }
    }

    /* renamed from: com.ironsource.sdk.controller.e$e  reason: collision with other inner class name */
    public class C0144e implements Runnable {
        final /* synthetic */ va a;

        public C0144e(va vaVar) {
            this.a = vaVar;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a);
            }
        }
    }

    public class f implements Runnable {
        final /* synthetic */ va a;

        public f(va vaVar) {
            this.a = vaVar;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.b(this.a);
            }
        }
    }

    public class g implements Runnable {
        final /* synthetic */ va a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f5145b;
        final /* synthetic */ v9 c;

        public g(va vaVar, Map map, v9 v9Var) {
            this.a = vaVar;
            this.f5145b = map;
            this.c = v9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, (Map<String, String>) this.f5145b, this.c);
            }
        }
    }

    public class h implements Runnable {
        final /* synthetic */ l.a a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ f.c f5146b;

        public h(l.a aVar, f.c cVar) {
            this.a = aVar;
            this.f5146b = cVar;
        }

        public void run() {
            if (e.this.f5138b != null) {
                if (this.a != null) {
                    e.this.i.put(this.f5146b.f(), this.a);
                }
                e.this.f5138b.a(this.f5146b, this.a);
            }
        }
    }

    public class i implements Runnable {
        final /* synthetic */ JSONObject a;

        public i(JSONObject jSONObject) {
            this.a = jSONObject;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.b(this.a);
            }
        }
    }

    public class j implements Runnable {
        public j() {
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.destroy();
                l unused = e.this.f5138b = null;
            }
        }
    }

    public class k extends CountDownTimer {
        public k(long j, long j2) {
            super(j, j2);
        }

        public void onFinish() {
            Logger.i(e.this.a, "Global Controller Timer Finish");
            e.this.d(d9.c.k);
        }

        public void onTick(long j) {
            String a2 = e.this.a;
            Logger.i(a2, "Global Controller Timer Tick " + j);
        }
    }

    public class l implements Runnable {
        public l() {
        }

        public void run() {
            e.this.c();
        }
    }

    public class m implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5148b;

        public m(String str, String str2) {
            this.a = str;
            this.f5148b = str2;
        }

        public void run() {
            try {
                e eVar = e.this;
                l unused = eVar.f5138b = eVar.b(eVar.h.b(), e.this.h.d(), e.this.h.f(), e.this.h.e(), e.this.h.g(), e.this.h.c(), this.a, this.f5148b);
                e.this.f5138b.a();
            } catch (Throwable th) {
                q9.d().a(th);
                e.this.d(Log.getStackTraceString(th));
            }
        }
    }

    public class n extends CountDownTimer {
        public n(long j, long j2) {
            super(j, j2);
        }

        public void onFinish() {
            Logger.i(e.this.a, "Recovered Controller | Global Controller Timer Finish");
            e.this.d(d9.c.k);
        }

        public void onTick(long j) {
            String a2 = e.this.a;
            Logger.i(a2, "Recovered Controller | Global Controller Timer Tick " + j);
        }
    }

    public class o implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5149b;
        final /* synthetic */ va c;
        final /* synthetic */ x9 d;

        public o(String str, String str2, va vaVar, x9 x9Var) {
            this.a = str;
            this.f5149b = str2;
            this.c = vaVar;
            this.d = x9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5149b, this.c, this.d);
            }
        }
    }

    public class p implements Runnable {
        final /* synthetic */ JSONObject a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ x9 f5150b;

        public p(JSONObject jSONObject, x9 x9Var) {
            this.a = jSONObject;
            this.f5150b = x9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5150b);
            }
        }
    }

    public class q implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ String f5151b;
        final /* synthetic */ va c;
        final /* synthetic */ w9 d;

        public q(String str, String str2, va vaVar, w9 w9Var) {
            this.a = str;
            this.f5151b = str2;
            this.c = vaVar;
            this.d = w9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5151b, this.c, this.d);
            }
        }
    }

    public class r implements Runnable {
        final /* synthetic */ String a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ w9 f5152b;

        public r(String str, w9 w9Var) {
            this.a = str;
            this.f5152b = w9Var;
        }

        public void run() {
            if (e.this.f5138b != null) {
                e.this.f5138b.a(this.a, this.f5152b);
            }
        }
    }

    public class s implements Runnable {
        final /* synthetic */ va a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Map f5153b;
        final /* synthetic */ w9 c;

        public s(va vaVar, Map map, w9 w9Var) {
            this.a = vaVar;
            this.f5153b = map;
            this.c = w9Var;
        }

        public void run() {
            th.a(hs.j, (Map<String, Object>) new oh().a(dc.v, this.a.f()).a(dc.w, uh.a(this.a, mh.e.Interstitial)).a(dc.x, Boolean.valueOf(uh.a(this.a))).a(dc.I, Long.valueOf(l0.a.b(this.a.h()))).a());
            if (e.this.f5138b != null) {
                e.this.f5138b.b(this.a, this.f5153b, this.c);
            }
        }
    }

    public e(Context context, g9 g9Var, wa waVar, pg pgVar, int i2, JSONObject jSONObject, String str, String str2, ro roVar) {
        pg pgVar2 = pgVar;
        this.k = roVar;
        this.e = new s8("NativeCommandExecutor");
        this.f = new s8("ControllerCommandsExecutor");
        this.g = pgVar2;
        this.i = new HashMap();
        this.j = new HashMap();
        String networkStorageDir = IronSourceStorageUtils.getNetworkStorageDir(context);
        gb a2 = gb.a(networkStorageDir, pgVar2, jSONObject);
        this.h = new sx(context, g9Var, waVar, i2, a2, networkStorageDir);
        a(context, g9Var, waVar, i2, a2, networkStorageDir, str, str2);
    }

    private l.a h() {
        return new C6604OooOoO0(this, 2);
    }

    private l.b i() {
        return new C6598OooOo(this, 1);
    }

    private void k() {
        Logger.i(this.a, "handleReadyState");
        this.c = mh.b.Ready;
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        m();
        this.f.c();
        this.f.a();
        l lVar = this.f5138b;
        if (lVar != null) {
            lVar.e();
        }
    }

    private boolean l() {
        return mh.b.Ready.equals(this.c);
    }

    private void m() {
        this.h.a(true);
        l lVar = this.f5138b;
        if (lVar != null) {
            lVar.a(this.h.i());
        }
    }

    public void destroy() {
        Logger.i(this.a, "destroy controller");
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        s8 s8Var = this.f;
        if (s8Var != null) {
            s8Var.b();
        }
        this.d = null;
        b((Runnable) new j());
    }

    @Deprecated
    public void e() {
    }

    public void f() {
        l lVar;
        if (l() && (lVar = this.f5138b) != null) {
            lVar.f();
        }
    }

    public mh.c g() {
        l lVar = this.f5138b;
        return lVar != null ? lVar.g() : mh.c.None;
    }

    public l j() {
        return this.f5138b;
    }

    /* access modifiers changed from: private */
    public v b(Context context, g9 g9Var, wa waVar, int i2, gb gbVar, String str, String str2, String str3) throws Throwable {
        Context context2 = context;
        th.a(hs.c);
        v vVar = new v(context, waVar, g9Var, this, this.g, i2, gbVar, str, h(), i(), str2, str3);
        xc xcVar = new xc(context2, gbVar, new wc(this.g.a()), new rn(gbVar.a()));
        vVar.a(new u(context2));
        vVar.a(new o(context2));
        vVar.a(new q(context2));
        vVar.a(new i(context2));
        vVar.a(new a(context2));
        vVar.a(new j(gbVar.a(), xcVar));
        vVar.a(new q3());
        vVar.a(new aa(context2, new z9()));
        return vVar;
    }

    private void e(String str) {
        IronSourceNetwork.updateInitFailed(new nh(1001, str));
    }

    public void c() {
        Logger.i(this.a, "handleControllerReady ");
        this.k.a(g());
        if (mh.c.Web.equals(g())) {
            th.a(hs.e, (Map<String, Object>) new oh().a(dc.y, String.valueOf(this.h.l())).a());
            IronSourceNetwork.updateInitSucceeded();
        }
        k();
    }

    public void d() {
        l lVar;
        if (l() && (lVar = this.f5138b) != null) {
            lVar.d();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c(Context context, g9 g9Var, wa waVar, int i2, gb gbVar, String str, String str2, String str3) {
        try {
            v b2 = b(context, g9Var, waVar, i2, gbVar, str, str2, str3);
            this.f5138b = b2;
            b2.a();
        } catch (Throwable th) {
            q9.d().a(th);
            d(Log.getStackTraceString(th));
        }
    }

    /* access modifiers changed from: private */
    public void d(String str) {
        th.a(hs.d, (Map<String, Object>) new oh().a(dc.A, str).a());
        this.c = mh.b.Loading;
        this.f5138b = new n(str, this.g);
        this.e.c();
        this.e.a();
        pg pgVar = this.g;
        if (pgVar != null) {
            pgVar.c(new l());
        }
    }

    public void b() {
        Logger.i(this.a, "handleControllerLoaded");
        this.c = mh.b.c;
        this.e.c();
        this.e.a();
    }

    public void a() {
    }

    public void b(Context context) {
        l lVar;
        if (l() && (lVar = this.f5138b) != null) {
            lVar.b(context);
        }
    }

    public void c(String str) {
        th.a(hs.y, (Map<String, Object>) new oh().a(dc.y, str).a());
        CountDownTimer countDownTimer = this.d;
        if (countDownTimer != null) {
            countDownTimer.cancel();
        }
        d(str);
    }

    public void a(Activity activity) {
        this.f5138b.a(activity);
    }

    public void b(va vaVar) {
        this.f.a(new f(vaVar));
    }

    public void a(Context context) {
        l lVar;
        if (l() && (lVar = this.f5138b) != null) {
            lVar.a(context);
        }
    }

    public void b(va vaVar, Map<String, String> map, w9 w9Var) {
        this.f.a(new s(vaVar, map, w9Var));
    }

    private void a(Context context, g9 g9Var, wa waVar, int i2, gb gbVar, String str, String str2, String str3) {
        int c2 = on.U().d().c();
        if (c2 > 0) {
            th.a(hs.B, (Map<String, Object>) new oh().a(dc.y, String.valueOf(c2)).a());
        }
        a((Runnable) new C6631HISPj7KHQ7(this, context, g9Var, waVar, i2, gbVar, str, str2, str3), (long) c2);
        this.d = new k(200000, 1000).start();
    }

    private void b(Runnable runnable) {
        a(runnable, 0);
    }

    private void a(mh.e eVar, va vaVar, String str, String str2) {
        String str3 = this.a;
        Logger.i(str3, "recoverWebController for product: " + eVar.toString());
        oh ohVar = new oh();
        ohVar.a(dc.w, eVar.toString());
        ohVar.a(dc.v, vaVar.f());
        th.a(hs.f4823b, (Map<String, Object>) ohVar.a());
        this.h.n();
        destroy();
        b((Runnable) new m(str, str2));
        this.d = new n(200000, 1000).start();
    }

    public void b(String str) {
        Logger.i(this.a, "handleControllerFailed ");
        oh ohVar = new oh();
        ohVar.a(dc.A, str);
        ohVar.a(dc.y, String.valueOf(this.h.l()));
        th.a(hs.o, (Map<String, Object>) ohVar.a());
        this.h.a(false);
        e(str);
        if (this.d != null) {
            Logger.i(this.a, "cancel timer mControllerReadyTimer");
            this.d.cancel();
        }
        d(str);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(qn qnVar) {
        l.b bVar = this.j.get(qnVar.d());
        if (bVar != null) {
            bVar.a(qnVar);
        }
    }

    public void b(JSONObject jSONObject) {
        this.f.a(new i(jSONObject));
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(f.a aVar) {
        l.a remove = this.i.remove(aVar.c());
        if (remove != null) {
            remove.a(aVar);
        }
    }

    public void a(f.c cVar, @Nullable l.a aVar) {
        this.f.a(new h(aVar, cVar));
    }

    public void a(va vaVar) {
        this.f.a(new C0144e(vaVar));
    }

    public void a(va vaVar, Map<String, String> map, v9 v9Var) {
        this.f.a(new g(vaVar, map, v9Var));
    }

    public void a(va vaVar, Map<String, String> map, w9 w9Var) {
        this.f.a(new b(vaVar, map, w9Var));
    }

    public void a(@NotNull ye yeVar) {
        hs.a aVar;
        oh ohVar;
        StringBuilder sb;
        af b2 = yeVar.b();
        if (b2 == af.SendEvent) {
            aVar = hs.A;
            ohVar = new oh();
            sb = new StringBuilder();
        } else if (b2 == af.NativeController) {
            n nVar = new n(yeVar.a(), this.g);
            this.f5138b = nVar;
            this.k.a(nVar.g());
            hs.a aVar2 = hs.d;
            oh ohVar2 = new oh();
            th.a(aVar2, (Map<String, Object>) ohVar2.a(dc.A, yeVar.a() + " : strategy: " + b2).a());
            aVar = hs.A;
            ohVar = new oh();
            sb = new StringBuilder();
        } else {
            return;
        }
        sb.append(yeVar.a());
        sb.append(" : strategy: ");
        sb.append(b2);
        th.a(aVar, (Map<String, Object>) ohVar.a(dc.y, sb.toString()).a());
    }

    public void a(Runnable runnable) {
        this.e.a(runnable);
    }

    private void a(Runnable runnable, long j2) {
        pg pgVar = this.g;
        if (pgVar != null) {
            pgVar.d(runnable, j2);
        } else {
            Logger.e(this.a, "mThreadManager = null");
        }
    }

    public void a(String str, l.b bVar) {
        this.j.put(str, bVar);
    }

    public void a(String str, w9 w9Var) {
        Logger.i(this.a, "load interstitial");
        this.f.a(new r(str, w9Var));
    }

    public void a(String str, String str2, va vaVar, v9 v9Var) {
        if (this.h.a(g(), this.c)) {
            a(mh.e.Banner, vaVar, str, str2);
        }
        this.f.a(new c(str, str2, vaVar, v9Var));
    }

    public void a(String str, String str2, va vaVar, w9 w9Var) {
        if (this.h.a(g(), this.c)) {
            a(mh.e.Interstitial, vaVar, str, str2);
        }
        this.f.a(new q(str, str2, vaVar, w9Var));
    }

    public void a(String str, String str2, va vaVar, x9 x9Var) {
        if (this.h.a(g(), this.c)) {
            a(mh.e.RewardedVideo, vaVar, str, str2);
        }
        this.f.a(new o(str, str2, vaVar, x9Var));
    }

    public void a(JSONObject jSONObject) {
    }

    public void a(JSONObject jSONObject, v9 v9Var) {
        this.f.a(new d(jSONObject, v9Var));
    }

    public void a(JSONObject jSONObject, w9 w9Var) {
        this.f.a(new a(jSONObject, w9Var));
    }

    public void a(JSONObject jSONObject, x9 x9Var) {
        this.f.a(new p(jSONObject, x9Var));
    }

    public boolean a(String str) {
        if (this.f5138b == null || !l()) {
            return false;
        }
        return this.f5138b.a(str);
    }
}
