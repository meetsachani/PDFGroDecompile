package com.ironsource.mediationsdk;

import android.content.Context;
import android.graphics.Rect;
import android.os.AsyncTask;
import android.text.TextUtils;
import android.util.Log;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.ac;
import com.ironsource.b8;
import com.ironsource.c8;
import com.ironsource.d8;
import com.ironsource.eg;
import com.ironsource.environment.ContextProvider;
import com.ironsource.environment.thread.IronSourceThreadManager;
import com.ironsource.ew;
import com.ironsource.fg;
import com.ironsource.h7;
import com.ironsource.ib;
import com.ironsource.ii;
import com.ironsource.jg;
import com.ironsource.m5;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.h;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.on;
import com.ironsource.q9;
import com.ironsource.r4;
import com.ironsource.t5;
import com.ironsource.wj;
import com.ironsource.xq;
import com.ironsource.y7;
import com.ironsource.ym;
import com.ironsource.z7;
import com.ironsource.zb;
import java.util.ArrayList;
import java.util.Date;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Timer;
import java.util.TimerTask;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CopyOnWriteArrayList;
import java.util.concurrent.TimeUnit;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.json.JSONObject;

public class w extends m implements xq, r4 {
    private ConcurrentHashMap<String, h.a> A;
    private long B;
    private final Object C;
    private ib D;
    private boolean E;
    private final long F;
    private final Runnable G;
    private final ii e;
    private final ii.a f;
    /* access modifiers changed from: private */
    public final jg g;
    private final jg.a h;
    /* access modifiers changed from: private */
    public k i;
    private i j;
    /* access modifiers changed from: private */
    public ym k;
    /* access modifiers changed from: private */
    public IronSourceBannerLayout l;
    /* access modifiers changed from: private */
    public h7 m;
    private int n;
    /* access modifiers changed from: private */
    public x o;
    /* access modifiers changed from: private */
    public int p;
    /* access modifiers changed from: private */
    public final ConcurrentHashMap<String, x> q;
    private CopyOnWriteArrayList<x> r;
    private String s;
    private JSONObject t;
    private String u;
    private int v;
    private e w;
    private m5 x;
    private h y;
    private ConcurrentHashMap<String, m5> z;

    public class a implements l.b {
        final /* synthetic */ h7 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ IronSourceBannerLayout f4987b;

        public a(h7 h7Var, IronSourceBannerLayout ironSourceBannerLayout) {
            this.a = h7Var;
            this.f4987b = ironSourceBannerLayout;
        }

        public void a() {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("placement = " + this.a.getPlacementName());
            l.b(this.f4987b);
            IronSourceBannerLayout unused = w.this.l = this.f4987b;
            h7 unused2 = w.this.m = this.a;
            jg h = w.this.g;
            Context applicationContext = ContextProvider.getInstance().getApplicationContext();
            h7 h7Var = this.a;
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            if (h.b(applicationContext, h7Var, ad_unit)) {
                ironLog.verbose("placement is capped");
                n a2 = n.a();
                a2.b(ad_unit, new IronSourceError(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED, "placement " + this.a.getPlacementName() + " is capped"));
                w.this.a(ac.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_LOAD_PLACEMENT_CAPPED)}});
                w.this.a(i.READY_TO_LOAD);
                return;
            }
            w.this.b(false);
        }

        public void a(String str) {
            IronLog ironLog = IronLog.API;
            ironLog.error("can't load banner - errorMessage = " + str);
        }
    }

    public class b implements l.b {
        final /* synthetic */ IronSourceBannerLayout a;

        public b(IronSourceBannerLayout ironSourceBannerLayout) {
            this.a = ironSourceBannerLayout;
        }

        public void a() {
            IronLog.INTERNAL.verbose("destroying banner");
            w.this.k.b();
            w.this.a(ac.BN_DESTROY, (Object[][]) null, w.this.o != null ? w.this.o.n() : w.this.p);
            w.this.h();
            this.a.a();
            IronSourceBannerLayout unused = w.this.l = null;
            h7 unused2 = w.this.m = null;
            w.this.a(i.READY_TO_LOAD);
        }

        public void a(String str) {
            IronLog ironLog = IronLog.API;
            ironLog.error("destroy banner failed - errorMessage = " + str);
        }
    }

    public class c implements Runnable {
        public c() {
        }

        public void run() {
            try {
                if (w.this.l == null) {
                    IronLog.INTERNAL.verbose("mIronSourceBanner is null");
                    w.this.a(ac.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL)}});
                } else if (w.this.o()) {
                    w.this.v();
                } else {
                    IronLog.INTERNAL.verbose("banner is not visible, reload skipped");
                    w.this.a(ac.BN_SKIP_RELOAD, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE)}});
                    w.this.k.a(TimeUnit.SECONDS.toMillis((long) w.this.i.f()));
                }
            } catch (Throwable th) {
                q9.d().a(th);
                w.this.a(ac.TROUBLESHOOTING_BN_RELOAD_EXCEPTION, new Object[][]{new Object[]{"reason", th.getMessage()}});
            }
        }
    }

    public class d implements Runnable {
        public d() {
        }

        public void run() {
            w.this.w();
            if (!w.this.y()) {
                w.this.a(ac.BN_AUCTION_REQUEST);
                HashMap hashMap = new HashMap();
                ArrayList arrayList = new ArrayList();
                StringBuilder sb = new StringBuilder();
                ArrayList arrayList2 = new ArrayList();
                w.this.b(hashMap, arrayList, sb, arrayList2);
                w.this.a((Map<String, Object>) hashMap, (List<String>) arrayList, sb, (List<y7>) arrayList2);
            }
        }
    }

    public class e implements b8.b {
        final /* synthetic */ Map a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ StringBuilder f4989b;
        final /* synthetic */ List c;

        public e(Map map, StringBuilder sb, List list) {
            this.a = map;
            this.f4989b = sb;
            this.c = list;
        }

        public void a(@NotNull List<c8> list, long j, @NotNull List<String> list2) {
            w.this.a(ac.BN_COLLECT_TOKENS_COMPLETED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j)}});
            for (c8 next : list) {
                if (next.a() != null) {
                    this.a.put(next.c(), next.a());
                    StringBuilder sb = this.f4989b;
                    sb.append(next.d());
                    sb.append(next.c());
                    sb.append(",");
                    ((x) w.this.q.get(next.c())).a(ac.BN_INSTANCE_COLLECT_TOKEN_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(next.e())}});
                } else {
                    ((x) w.this.q.get(next.c())).a(ac.BN_INSTANCE_COLLECT_TOKEN_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(next.e())}, new Object[]{"reason", next.b()}});
                }
            }
            for (String str : list2) {
                ((x) w.this.q.get(str)).a(ac.BN_INSTANCE_COLLECT_TOKEN_TIMED_OUT, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j)}});
            }
            w.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f4989b);
        }

        public void onFailure(String str) {
            w.this.a(ac.BN_COLLECT_TOKENS_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, str}});
            w.this.a((Map<String, Object>) this.a, (List<String>) this.c, this.f4989b);
        }
    }

    public class f implements Runnable {
        final /* synthetic */ NetworkSettings a;

        public f(NetworkSettings networkSettings) {
            this.a = networkSettings;
        }

        public void run() {
            w.this.a(this.a);
        }
    }

    public class g implements d8 {
        final /* synthetic */ x a;

        public g(x xVar) {
            this.a = xVar;
        }

        public void a() {
            this.a.D();
        }
    }

    public class h extends TimerTask {
        public h() {
        }

        public void run() {
            w.this.u();
        }
    }

    public enum i {
        NONE,
        READY_TO_LOAD,
        STARTED_LOADING,
        FIRST_AUCTION,
        AUCTION,
        LOADING,
        RELOADING,
        LOADED
    }

    public w(fg fgVar, eg egVar, List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        super(hashSet, ironSourceSegment);
        this.j = i.NONE;
        this.u = "";
        this.C = new Object();
        this.E = false;
        c cVar = new c();
        this.G = cVar;
        ii k2 = fgVar.k();
        this.e = k2;
        this.f = egVar.e();
        this.g = fgVar.C();
        this.h = egVar.m();
        long Wja3o2vx62 = OooOOO0.Wja3o2vx62();
        a(ac.BN_MANAGER_INIT_STARTED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, IronSourceConstants.PROG_BN_MANAGER_NAME}});
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("isAuctionEnabled = " + kVar.j());
        this.i = kVar;
        this.q = new ConcurrentHashMap<>();
        this.r = new CopyOnWriteArrayList<>();
        this.z = new ConcurrentHashMap<>();
        this.A = new ConcurrentHashMap<>();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        this.p = k2.a(ad_unit);
        n.a().a(ad_unit, this.i.d());
        if (this.i.j()) {
            this.w = new e(ad_unit, this.i.b(), this);
        }
        this.y = new h(list, this.i.b().c());
        a(list, kVar);
        this.B = OooOOO0.Wja3o2vx62();
        a(i.READY_TO_LOAD);
        this.F = kVar.g();
        this.k = new ym(cVar, com.ironsource.lifecycle.b.d(), new ew());
        a(ac.BN_MANAGER_INIT_ENDED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(new Date().getTime() - Wja3o2vx62)}});
    }

    private String b(m5 m5Var) {
        x xVar = this.q.get(m5Var.c());
        StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O((xVar == null ? !TextUtils.isEmpty(m5Var.k()) : xVar.p()) ? "2" : "1");
        OooOO0O.append(m5Var.c());
        return OooOO0O.toString();
    }

    private void f(x xVar) {
        String str;
        IronSourceBannerLayout ironSourceBannerLayout = this.l;
        if (ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed()) {
            IronSourceBannerLayout ironSourceBannerLayout2 = null;
            if (xVar.p()) {
                str = this.z.get(xVar.c()).k();
                xVar.c(str);
            } else {
                str = null;
            }
            JSONObject a2 = this.z.get(xVar.c()).a();
            try {
                ironSourceBannerLayout2 = this.l.b();
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.verbose("Failed to make copy of banner layout: " + e2.getMessage());
            }
            xVar.a(ironSourceBannerLayout2, this.m, str, a2);
        }
    }

    private List<m5> i() {
        CopyOnWriteArrayList copyOnWriteArrayList = new CopyOnWriteArrayList();
        for (x next : this.q.values()) {
            if (!next.p() && !this.g.b(ContextProvider.getInstance().getApplicationContext(), this.m, IronSource.AD_UNIT.BANNER)) {
                copyOnWriteArrayList.add(new m5(next.c()));
            }
        }
        return copyOnWriteArrayList;
    }

    private ISBannerSize j() {
        IronSourceBannerLayout ironSourceBannerLayout = this.l;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        if (this.l.getSize().isSmart()) {
            return AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? ISBannerSize.e : ISBannerSize.BANNER;
        }
        return this.l.getSize();
    }

    private ISBannerSize k() {
        IronSourceBannerLayout ironSourceBannerLayout = this.l;
        if (ironSourceBannerLayout != null) {
            return ironSourceBannerLayout.getSize();
        }
        return null;
    }

    private void m() {
        String str = this.r.isEmpty() ? "Empty waterfall" : "Mediation No fill";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("errorReason = ".concat(str));
        g((x) null);
        i iVar = i.LOADING;
        i iVar2 = i.READY_TO_LOAD;
        if (a(iVar, iVar2)) {
            a(ac.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 606}, new Object[]{"reason", str}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
        } else if (a(i.RELOADING, i.LOADED)) {
            a(ac.BN_CALLBACK_RELOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(606, str));
            this.k.a(TimeUnit.SECONDS.toMillis((long) this.i.f()));
        } else {
            a(iVar2);
            ironLog.error("wrong state = " + this.j);
        }
    }

    private void n() {
        String l2 = l();
        jg.a aVar = this.h;
        Context applicationContext = ContextProvider.getInstance().getApplicationContext();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        aVar.a(applicationContext, l2, ad_unit);
        if (this.g.b(ContextProvider.getInstance().getApplicationContext(), this.m, ad_unit)) {
            a(ac.BN_PLACEMENT_CAPPED);
        }
    }

    private boolean p() {
        i iVar = this.j;
        return iVar == i.RELOADING || iVar == i.AUCTION;
    }

    private boolean q() {
        boolean z2;
        synchronized (this.C) {
            z2 = this.j == i.LOADED;
        }
        return z2;
    }

    private boolean r() {
        boolean z2;
        synchronized (this.C) {
            try {
                i iVar = this.j;
                if (iVar != i.FIRST_AUCTION) {
                    if (iVar != i.AUCTION) {
                        z2 = false;
                    }
                }
                z2 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    private boolean s() {
        boolean z2;
        synchronized (this.C) {
            try {
                i iVar = this.j;
                if (iVar != i.LOADING) {
                    if (iVar != i.RELOADING) {
                        z2 = false;
                    }
                }
                z2 = true;
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }

    private void t() {
        try {
            for (int i2 = this.n; i2 < this.r.size(); i2++) {
                x xVar = this.r.get(i2);
                if (xVar.h()) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("loading smash - " + xVar.f());
                    this.n = i2 + 1;
                    f(xVar);
                    return;
                }
            }
            m();
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            a(ac.TROUBLESHOOTING_BN_INTERNAL_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, "loadNextSmash"}, new Object[]{"reason", Log.getStackTraceString(e2)}});
        }
    }

    /* access modifiers changed from: private */
    public void u() {
        IronLog.INTERNAL.verbose();
        AsyncTask.execute(new d());
    }

    /* access modifiers changed from: private */
    public void v() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("");
        if (a(i.LOADED, i.STARTED_LOADING)) {
            b(true);
            return;
        }
        ironLog.error("wrong state = " + this.j);
    }

    /* access modifiers changed from: private */
    public void w() {
        if (!this.A.isEmpty()) {
            this.y.a(this.A);
            this.A.clear();
        }
    }

    private void x() {
        List<m5> i2 = i();
        this.s = e();
        a(i2);
    }

    /* access modifiers changed from: private */
    public boolean y() {
        long a2 = l.a(this.B, this.i.h());
        if (a2 <= 0) {
            return false;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("waiting before auction - timeToWaitBeforeAuction = " + a2);
        new Timer().schedule(new h(), a2);
        return true;
    }

    public boolean o() {
        IronLog ironLog;
        String str;
        if (!this.l.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else if (!this.l.hasWindowFocus()) {
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        } else {
            boolean globalVisibleRect = this.l.getGlobalVisibleRect(new Rect());
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.verbose("visible = " + globalVisibleRect);
            return globalVisibleRect;
        }
        ironLog.verbose(str);
        return false;
    }

    /* access modifiers changed from: private */
    public void h() {
        if (this.o != null) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("mActiveSmash = " + this.o.f());
            this.o.t();
            this.o = null;
        }
    }

    private String l() {
        h7 h7Var = this.m;
        return h7Var != null ? h7Var.getPlacementName() : "";
    }

    public void c(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().c(this.d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(ac.BN_CALLBACK_LEAVE_APP, objArr, xVar.n());
    }

    public void d(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().f(this.d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(ac.BN_CALLBACK_PRESENT_SCREEN, objArr, xVar.n());
    }

    public void e(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().e(this.d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(ac.BN_CALLBACK_DISMISS_SCREEN, objArr, xVar.n());
    }

    public void g(x xVar) {
        Iterator<x> it2 = this.r.iterator();
        while (it2.hasNext()) {
            x next = it2.next();
            if (!next.equals(xVar)) {
                next.q();
            }
        }
    }

    private boolean g() {
        IronSourceBannerLayout ironSourceBannerLayout = this.l;
        return ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed();
    }

    private String a(List<m5> list) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("waterfall.size() = " + list.size());
        this.r.clear();
        this.z.clear();
        this.A.clear();
        StringBuilder sb = new StringBuilder();
        for (int i2 = 0; i2 < list.size(); i2++) {
            m5 m5Var = list.get(i2);
            a(m5Var);
            sb.append(b(m5Var));
            if (i2 != list.size() - 1) {
                sb.append(",");
            }
        }
        IronLog.INTERNAL.verbose("updateWaterfall() - next waterfall is " + sb.toString());
        return sb.toString();
    }

    public void a(int i2, String str, int i3, String str2, long j2) {
        String str3 = "Auction failed (error " + i2 + " - " + str + ")";
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(str3);
        IronSourceUtils.sendAutomationLog("BN: " + str3);
        if (r()) {
            this.u = str2;
            this.v = i3;
            this.t = null;
            if (this.i.b().n()) {
                ironLog.verbose("Moving to fallback waterfall");
                x();
            }
            a(ac.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}, new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2)}, new Object[]{"reason", str}});
            a(this.j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
            t();
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.j);
    }

    /* access modifiers changed from: private */
    public void a(ac acVar) {
        a(acVar, (Object[][]) null);
    }

    /* access modifiers changed from: private */
    public void a(ac acVar, Object[][] objArr) {
        a(acVar, objArr, this.p);
    }

    public w(List<NetworkSettings> list, k kVar, HashSet<ImpressionDataListener> hashSet, IronSourceSegment ironSourceSegment) {
        this(on.U(), on.O(), list, kVar, hashSet, ironSourceSegment);
    }

    /* access modifiers changed from: private */
    public void a(ac acVar, Object[][] objArr, int i2) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        try {
            ISBannerSize k2 = k();
            if (k2 != null) {
                a(mediationAdditionalData, k2);
            }
            if (this.m != null) {
                mediationAdditionalData.put("placement", l());
            }
            mediationAdditionalData.put("sessionDepth", i2);
            if (!TextUtils.isEmpty(this.s)) {
                mediationAdditionalData.put("auctionId", this.s);
            }
            JSONObject jSONObject = this.t;
            if (jSONObject != null && jSONObject.length() > 0) {
                mediationAdditionalData.put("genericParams", this.t);
            }
            if (b(acVar)) {
                mediationAdditionalData.put(IronSourceConstants.AUCTION_TRIALS, this.v);
                if (!TextUtils.isEmpty(this.u)) {
                    mediationAdditionalData.put(IronSourceConstants.AUCTION_FALLBACK, this.u);
                }
            }
            if (objArr != null) {
                for (Object[] objArr2 : objArr) {
                    mediationAdditionalData.put(objArr2[0].toString(), objArr2[1]);
                }
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(Log.getStackTraceString(e2));
        }
        wj.i().a(new zb(acVar, mediationAdditionalData));
    }

    public void b(x xVar) {
        Object[][] objArr;
        IronLog.INTERNAL.verbose(xVar.f());
        if (g()) {
            t5.a().b(this.d);
            objArr = null;
        } else {
            objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}};
        }
        a(ac.BN_CALLBACK_CLICK, objArr, xVar.n());
    }

    private void a(m5 m5Var) {
        x xVar = this.q.get(m5Var.c());
        if (xVar != null) {
            AbstractAdapter a2 = c.b().a(xVar.f4994b.h());
            if (a2 != null) {
                x xVar2 = new x(this.i, this, xVar.f4994b.h(), a2, this.p, this.s, this.t, this.v, this.u, p());
                xVar2.a(true);
                this.r.add(xVar2);
                this.z.put(xVar2.c(), m5Var);
                this.A.put(m5Var.c(), h.a.ISAuctionPerformanceDidntAttemptToLoad);
                return;
            }
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.error("could not find matching smash for auction response item - item = " + m5Var.c());
    }

    private void b(x xVar, View view, FrameLayout.LayoutParams layoutParams) {
        if (this.l != null) {
            xVar.E();
            l.a(this.l, view, layoutParams, (d8) new g(xVar));
        }
    }

    /* access modifiers changed from: private */
    public void b(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        if (!this.g.b(ContextProvider.getInstance().getApplicationContext(), this.m, IronSource.AD_UNIT.BANNER)) {
            for (x next : this.q.values()) {
                AdData createAdDataForNetworkAdapter = AdData.createAdDataForNetworkAdapter(next.d, IronSource.AD_UNIT.BANNER, (String) null, this.l);
                if (next.p()) {
                    list2.add(new y7(next.g(), next.c(), createAdDataForNetworkAdapter, next, (z7) null, (NetworkSettings) null));
                } else if (!next.p()) {
                    list.add(next.c());
                    sb.append(next.g() + next.c() + ",");
                }
            }
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        IronLog.INTERNAL.verbose();
        l.a(ironSourceBannerLayout, (l.b) new b(ironSourceBannerLayout));
    }

    /* access modifiers changed from: private */
    public void b(boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("current state = " + this.j);
        if (a(i.STARTED_LOADING, this.i.j() ? z2 ? i.AUCTION : i.FIRST_AUCTION : z2 ? i.RELOADING : i.LOADING)) {
            this.D = new ib();
            this.s = "";
            this.t = null;
            this.n = 0;
            this.p = this.e.a(IronSource.AD_UNIT.BANNER);
            a(z2 ? ac.BN_RELOAD : ac.BN_LOAD);
            if (this.i.j()) {
                u();
                return;
            }
            x();
            t();
            return;
        }
        ironLog.error("wrong state - " + this.j);
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, h7 h7Var) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose();
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        a(ad_unit);
        f();
        if (!a(i.READY_TO_LOAD, i.STARTED_LOADING)) {
            IronLog.API.error("can't load banner - loadBanner already called and still in progress");
        } else if (!n.a().b(ad_unit)) {
            l.a(ironSourceBannerLayout, h7Var, (l.b) new a(h7Var, ironSourceBannerLayout));
        } else {
            ironLog.verbose("can't load banner - already has pending invocation");
        }
    }

    private boolean b(ac acVar) {
        return acVar == ac.BN_CALLBACK_RELOAD_ERROR || acVar == ac.BN_CALLBACK_LOAD_SUCCESS || acVar == ac.BN_CALLBACK_LOAD_ERROR || acVar == ac.BN_CALLBACK_RELOAD_SUCCESS || acVar == ac.BN_CALLBACK_SHOW || acVar == ac.BN_CALLBACK_CLICK || acVar == ac.BN_CALLBACK_LEAVE_APP || acVar == ac.BN_AUCTION_FAILED || acVar == ac.BN_AUCTION_SUCCESS || acVar == ac.BN_AD_UNIT_CAPPED;
    }

    public void a(IronSourceError ironSourceError, x xVar, boolean z2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("error = " + ironSourceError);
        if (xVar.x() != this.s) {
            ironLog.error("invoked with auctionId: " + xVar.x() + " and the current id is " + this.s);
            ac acVar = ac.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE;
            Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 3};
            xVar.a(acVar, new Object[][]{objArr, new Object[]{"reason", "Wrong auction " + xVar.x() + " State - " + this.j}, new Object[]{IronSourceConstants.EVENTS_EXT1, xVar.c()}});
        } else if (s()) {
            this.A.put(xVar.c(), h.a.ISAuctionPerformanceFailedToLoad);
            t();
        } else {
            ironLog.warning("wrong state - mCurrentState = " + this.j);
        }
    }

    /* access modifiers changed from: private */
    public void a(NetworkSettings networkSettings) {
        IronLog ironLog = IronLog.INTERNAL;
        String providerInstanceName = networkSettings.getProviderInstanceName();
        String name = Thread.currentThread().getName();
        ironLog.verbose("Start initializing provider " + providerInstanceName + " on thread " + name);
        AbstractAdapter a2 = c.b().a(networkSettings, networkSettings.getBannerSettings(), false);
        if (a2 != null) {
            x xVar = new x(this.i, this, networkSettings, a2, this.p, p());
            this.q.put(xVar.c(), xVar);
        } else {
            ironLog.verbose(networkSettings.getProviderInstanceName() + " can't load adapter");
        }
        String providerInstanceName2 = networkSettings.getProviderInstanceName();
        String name2 = Thread.currentThread().getName();
        ironLog.verbose("Done initializing provider " + providerInstanceName2 + " on thread " + name2);
    }

    /* access modifiers changed from: private */
    public void a(i iVar) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("from '" + this.j + "' to '" + iVar + "'");
        synchronized (this.C) {
            this.j = iVar;
        }
    }

    public void a(x xVar) {
        m5 m5Var;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(xVar.f());
        if (q()) {
            if (this.i.j() && this.i.b().r() && (m5Var = this.z.get(xVar.c())) != null) {
                a(xVar, m5Var);
            }
            a(ac.BN_CALLBACK_SHOW);
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.j);
        String c2 = xVar.c();
        ac acVar = ac.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE;
        Object[] objArr = {IronSourceConstants.EVENTS_ERROR_CODE, 1};
        a(acVar, new Object[][]{objArr, new Object[]{"reason", "Wrong State - " + this.j}, new Object[]{IronSourceConstants.EVENTS_EXT1, c2}});
    }

    public void a(x xVar, View view, FrameLayout.LayoutParams layoutParams) {
        Object[][] objArr;
        x xVar2 = xVar;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("smash = " + xVar.f());
        if (xVar.x() != this.s) {
            ironLog.error("invoked with auctionId: " + xVar.x() + " and the current id is " + this.s);
            ac acVar = ac.TROUBLESHOOTING_BN_MANAGER_UNEXPECTED_STATE;
            Object[] objArr2 = {IronSourceConstants.EVENTS_ERROR_CODE, 2};
            xVar2.a(acVar, new Object[][]{objArr2, new Object[]{"reason", "Wrong auction id " + xVar.x() + " State - " + this.j}, new Object[]{IronSourceConstants.EVENTS_EXT1, xVar.c()}});
        } else if (s()) {
            x xVar3 = this.o;
            if (xVar3 != null) {
                xVar3.q();
            }
            g(xVar);
            this.o = xVar2;
            b(xVar, view, layoutParams);
            this.A.put(xVar.c(), h.a.ISAuctionPerformanceShowedSuccessfully);
            if (this.i.j()) {
                m5 m5Var = this.z.get(xVar.c());
                if (m5Var != null) {
                    a(m5Var.a(l()), m5Var.d());
                    this.w.a(m5Var, xVar.g(), this.x);
                    this.w.a((CopyOnWriteArrayList<y>) this.r, this.z, xVar.g(), this.x, m5Var);
                    if (!this.i.b().r()) {
                        a(xVar2, m5Var);
                    }
                } else {
                    String c2 = xVar.c();
                    StringBuilder OooOOO0 = C2371HISPj7KHQ7.OooOOO0("onLoadSuccess winner instance ", c2, " missing from waterfall. auctionId = ");
                    OooOOO0.append(this.s);
                    ironLog.error(OooOOO0.toString());
                    a(ac.TROUBLESHOOTING_BN_NOTIFICATIONS_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}, new Object[]{"reason", "Loaded missing"}, new Object[]{IronSourceConstants.EVENTS_EXT1, c2}});
                }
            }
            if (this.j == i.LOADING) {
                if (g()) {
                    t5.a().d(this.d);
                    objArr = new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}};
                } else {
                    objArr = new Object[][]{new Object[]{"reason", "banner is destroyed"}, new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}};
                }
                a(ac.BN_CALLBACK_LOAD_SUCCESS, objArr);
            } else {
                if (g()) {
                    t5.a().d(this.d);
                }
                IronSourceUtils.sendAutomationLog("bannerReloadSucceeded");
                a(ac.BN_CALLBACK_RELOAD_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(ib.a(this.D))}});
            }
            n();
            this.f.b(IronSource.AD_UNIT.BANNER);
            a(i.LOADED);
            this.k.a(TimeUnit.SECONDS.toMillis((long) this.i.f()));
        } else {
            ironLog.warning("wrong state - mCurrentState = " + this.j);
        }
    }

    private void a(x xVar, m5 m5Var) {
        this.w.a(m5Var, xVar.g(), this.x, l());
        a(this.z.get(xVar.c()), l());
    }

    private void a(List<NetworkSettings> list, k kVar) {
        ArrayList arrayList = new ArrayList();
        for (NetworkSettings fVar : list) {
            arrayList.add(new f(fVar));
        }
        IronSourceThreadManager.INSTANCE.executeTasks(kVar.c().l(), kVar.c().n(), arrayList);
    }

    public void a(List<m5> list, String str, m5 m5Var, JSONObject jSONObject, JSONObject jSONObject2, int i2, long j2, int i3, String str2) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auctionId = " + str);
        if (r()) {
            this.u = "";
            this.s = str;
            this.v = i2;
            this.x = m5Var;
            this.t = jSONObject;
            if (!TextUtils.isEmpty(str2)) {
                a(ac.TROUBLESHOOTING_AUCTION_SUCCESSFUL_RECOVERY_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i3)}, new Object[]{"reason", str2}});
            }
            IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
            a(jSONObject2, ad_unit);
            if (this.f4964b.a(ad_unit)) {
                a(ac.BN_AD_UNIT_CAPPED, new Object[][]{new Object[]{"auctionId", str}});
                i iVar = this.j;
                a(i.READY_TO_LOAD);
                if (iVar == i.FIRST_AUCTION) {
                    n.a().b(ad_unit, new IronSourceError(IronSourceError.ERROR_AD_FORMAT_CAPPED, "Ad unit is capped"));
                    return;
                }
                return;
            }
            a(ac.BN_AUCTION_SUCCESS, new Object[][]{new Object[]{IronSourceConstants.EVENTS_DURATION, Long.valueOf(j2)}});
            a(this.j == i.FIRST_AUCTION ? i.LOADING : i.RELOADING);
            a(ac.BN_AUCTION_RESPONSE_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, a(list)}});
            t();
            return;
        }
        ironLog.warning("wrong state - mCurrentState = " + this.j);
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("auction waterfallString = " + sb);
        if (map.size() == 0 && list.size() == 0) {
            a(ac.BN_AUCTION_FAILED, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}, new Object[]{IronSourceConstants.EVENTS_DURATION, 0}});
            if (a(i.AUCTION, i.LOADED)) {
                this.k.a(TimeUnit.SECONDS.toMillis((long) this.i.f()));
                return;
            }
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(1005, "No candidates available for auctioning"));
            a(ac.BN_CALLBACK_LOAD_ERROR, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1005}});
            a(i.READY_TO_LOAD);
            return;
        }
        a(ac.BN_AUCTION_REQUEST_WATERFALL, new Object[][]{new Object[]{IronSourceConstants.EVENTS_EXT1, sb.toString()}});
        e eVar = this.w;
        if (eVar != null) {
            eVar.a(ContextProvider.getInstance().getApplicationContext(), map, list, this.y, this.p, this.c, j());
            return;
        }
        ironLog.error("mAuctionHandler is null");
    }

    /* access modifiers changed from: private */
    public void a(Map<String, Object> map, List<String> list, StringBuilder sb, List<y7> list2) {
        if (list2.isEmpty()) {
            a(map, list, sb);
            return;
        }
        b8 b8Var = new b8();
        e eVar = new e(map, sb, list);
        a(ac.BN_COLLECT_TOKENS);
        b8Var.a(list2, (b8.b) eVar, this.F, TimeUnit.MILLISECONDS);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(org.json.JSONObject r8, com.ironsource.mediationsdk.ISBannerSize r9) {
        /*
            java.lang.String r0 = "ext1"
            java.lang.String r1 = " , Adaptive=true"
            java.lang.String r2 = r9.getDescription()     // Catch:{ Exception -> 0x001e }
            int r3 = r2.hashCode()     // Catch:{ Exception -> 0x001e }
            r4 = 4
            r5 = 2
            r6 = 1
            r7 = 3
            switch(r3) {
                case -387072689: goto L_0x003f;
                case 72205083: goto L_0x0035;
                case 79011241: goto L_0x002b;
                case 1951953708: goto L_0x0021;
                case 1999208305: goto L_0x0014;
                default: goto L_0x0013;
            }     // Catch:{ Exception -> 0x001e }
        L_0x0013:
            goto L_0x0049
        L_0x0014:
            java.lang.String r3 = "CUSTOM"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x0049
            r2 = r4
            goto L_0x004a
        L_0x001e:
            r8 = move-exception
            goto L_0x00b2
        L_0x0021:
            java.lang.String r3 = "BANNER"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x0049
            r2 = 0
            goto L_0x004a
        L_0x002b:
            java.lang.String r3 = "SMART"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x0049
            r2 = r7
            goto L_0x004a
        L_0x0035:
            java.lang.String r3 = "LARGE"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x0049
            r2 = r6
            goto L_0x004a
        L_0x003f:
            java.lang.String r3 = "RECTANGLE"
            boolean r2 = r2.equals(r3)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x0049
            r2 = r5
            goto L_0x004a
        L_0x0049:
            r2 = -1
        L_0x004a:
            java.lang.String r3 = "bannerAdSize"
            if (r2 == 0) goto L_0x008a
            if (r2 == r6) goto L_0x0086
            if (r2 == r5) goto L_0x0082
            if (r2 == r7) goto L_0x007d
            if (r2 == r4) goto L_0x0057
            goto L_0x008d
        L_0x0057:
            r2 = 6
            r8.put(r3, r2)     // Catch:{ Exception -> 0x001e }
            java.lang.String r2 = "custom_banner_size"
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001e }
            r3.<init>()     // Catch:{ Exception -> 0x001e }
            int r4 = r9.getWidth()     // Catch:{ Exception -> 0x001e }
            r3.append(r4)     // Catch:{ Exception -> 0x001e }
            java.lang.String r4 = "x"
            r3.append(r4)     // Catch:{ Exception -> 0x001e }
            int r4 = r9.getHeight()     // Catch:{ Exception -> 0x001e }
            r3.append(r4)     // Catch:{ Exception -> 0x001e }
            java.lang.String r3 = r3.toString()     // Catch:{ Exception -> 0x001e }
            r8.put(r2, r3)     // Catch:{ Exception -> 0x001e }
            goto L_0x008d
        L_0x007d:
            r2 = 5
            r8.put(r3, r2)     // Catch:{ Exception -> 0x001e }
            goto L_0x008d
        L_0x0082:
            r8.put(r3, r7)     // Catch:{ Exception -> 0x001e }
            goto L_0x008d
        L_0x0086:
            r8.put(r3, r5)     // Catch:{ Exception -> 0x001e }
            goto L_0x008d
        L_0x008a:
            r8.put(r3, r6)     // Catch:{ Exception -> 0x001e }
        L_0x008d:
            boolean r9 = r9.isAdaptive()     // Catch:{ Exception -> 0x001e }
            if (r9 == 0) goto L_0x00c2
            java.lang.String r9 = "Adaptive=true"
            boolean r2 = r8.has(r0)     // Catch:{ Exception -> 0x001e }
            if (r2 == 0) goto L_0x00ae
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x001e }
            r9.<init>()     // Catch:{ Exception -> 0x001e }
            java.lang.String r2 = r8.optString(r0)     // Catch:{ Exception -> 0x001e }
            r9.append(r2)     // Catch:{ Exception -> 0x001e }
            r9.append(r1)     // Catch:{ Exception -> 0x001e }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x001e }
        L_0x00ae:
            r8.put(r0, r9)     // Catch:{ Exception -> 0x001e }
            goto L_0x00c2
        L_0x00b2:
            com.ironsource.q9 r9 = com.ironsource.q9.d()
            r9.a((java.lang.Throwable) r8)
            com.ironsource.mediationsdk.logger.IronLog r9 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r8 = android.util.Log.getStackTraceString(r8)
            r9.error(r8)
        L_0x00c2:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.w.a(org.json.JSONObject, com.ironsource.mediationsdk.ISBannerSize):void");
    }

    private boolean a(i iVar, i iVar2) {
        boolean z2;
        synchronized (this.C) {
            try {
                if (this.j == iVar) {
                    IronLog ironLog = IronLog.INTERNAL;
                    ironLog.verbose("set state from '" + this.j + "' to '" + iVar2 + "'");
                    this.j = iVar2;
                    z2 = true;
                } else {
                    z2 = false;
                }
            } catch (Throwable th) {
                throw th;
            }
        }
        return z2;
    }
}
