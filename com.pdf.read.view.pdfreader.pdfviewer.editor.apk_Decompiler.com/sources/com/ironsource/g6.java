package com.ironsource;

import android.content.Context;
import android.graphics.Rect;
import android.text.TextUtils;
import android.view.View;
import android.widget.FrameLayout;
import com.ironsource.environment.ContextProvider;
import com.ironsource.m2;
import com.ironsource.mediationsdk.AdapterUtils;
import com.ironsource.mediationsdk.ISBannerSize;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.IronSourceBannerLayout;
import com.ironsource.mediationsdk.IronSourceSegment;
import com.ironsource.mediationsdk.LoadWhileShowSupportState;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterBaseInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.AdapterSettingsInterface;
import com.ironsource.mediationsdk.adunit.adapter.internal.BaseAdAdapter;
import com.ironsource.mediationsdk.adunit.adapter.internal.listener.AdapterAdViewListener;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdData;
import com.ironsource.mediationsdk.i;
import com.ironsource.mediationsdk.l;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.n;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.p7;
import java.util.List;
import java.util.Map;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;
import org.json.JSONObject;

public class g6 extends p7<k6, AdapterAdViewListener> implements q1, f6 {
    private a7 K = N();
    private boolean L = false;
    private IronSourceBannerLayout M;
    private View N;
    private s7<?> O;
    private FrameLayout.LayoutParams P;
    /* access modifiers changed from: private */
    public final AtomicBoolean Q = new AtomicBoolean(true);
    private final AtomicBoolean R = new AtomicBoolean(false);

    public class a implements d8 {
        final /* synthetic */ s7 a;

        public a(s7 s7Var) {
            this.a = s7Var;
        }

        public void a() {
            ((k6) this.a).Q();
        }
    }

    public class b implements d8 {
        final /* synthetic */ s7 a;

        public b(s7 s7Var) {
            this.a = s7Var;
        }

        public void a() {
            ((k6) this.a).Q();
            g6 g6Var = g6.this;
            g6Var.s.i.j(g6Var.n());
            g6.this.Q.set(false);
            g6.this.W();
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("start binding timer after impression, expected interval = " + g6.this.o.h().b() + ", current timestamp = " + System.currentTimeMillis());
            g6.this.O().h();
        }
    }

    public static /* synthetic */ class c {
        static final /* synthetic */ int[] a;

        /* JADX WARNING: Can't wrap try/catch for region: R(6:0|1|2|3|4|6) */
        /* JADX WARNING: Code restructure failed: missing block: B:7:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:3:0x0012 */
        static {
            /*
                com.ironsource.m2$a[] r0 = com.ironsource.m2.a.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                a = r0
                com.ironsource.m2$a r1 = com.ironsource.m2.a.MANUAL_WITH_AUTOMATIC_RELOAD     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r2 = 1
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.m2$a r1 = com.ironsource.m2.a.MANUAL_WITH_LOAD_ON_SHOW     // Catch:{ NoSuchFieldError -> 0x001d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2 = 2
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.g6.c.<clinit>():void");
        }
    }

    public g6(List<NetworkSettings> list, u6 u6Var, String str, xk xkVar, IronSourceSegment ironSourceSegment) {
        super(new h6(str, list, u6Var), xkVar, ironSourceSegment);
    }

    private void M() {
        int i = c.a[this.q.b().a().ordinal()];
        if (i == 1) {
            P().a();
        } else if (i == 2) {
            P().l();
            P().m();
            O().a();
            O().b();
        }
    }

    private a7 N() {
        return new a7(this.o.h(), this.o.g(), this);
    }

    /* access modifiers changed from: private */
    public a7 O() {
        return this.K;
    }

    private g7 P() {
        return (g7) this.q;
    }

    private ISBannerSize Q() {
        IronSourceBannerLayout ironSourceBannerLayout = this.M;
        if (ironSourceBannerLayout == null || ironSourceBannerLayout.getSize() == null) {
            return null;
        }
        return this.M.getSize().isSmart() ? AdapterUtils.isLargeScreen(ContextProvider.getInstance().getApplicationContext()) ? l.a() : ISBannerSize.BANNER : this.M.getSize();
    }

    private boolean S() {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(b(this.N + ", " + this.P + ", " + this.O));
        return (this.N == null || this.P == null || this.O == null) ? false : true;
    }

    private void U() {
        int i = c.a[this.q.b().a().ordinal()];
        if (i == 1) {
            P().k();
        } else if (i == 2) {
            P().r();
        }
    }

    private void V() {
        int i = c.a[this.q.b().a().ordinal()];
        if (i == 1) {
            P().k();
        } else if (i == 2) {
            P().q();
        }
    }

    /* access modifiers changed from: private */
    public void W() {
        this.O = null;
        this.N = null;
        this.P = null;
    }

    public boolean R() {
        IronLog ironLog;
        String str;
        if (!this.M.isShown()) {
            ironLog = IronLog.INTERNAL;
            str = "banner or one of its parents are INVISIBLE or GONE";
        } else if (!this.M.hasWindowFocus()) {
            ironLog = IronLog.INTERNAL;
            str = "banner has no window focus";
        } else {
            boolean globalVisibleRect = this.M.getGlobalVisibleRect(new Rect());
            IronLog ironLog2 = IronLog.INTERNAL;
            ironLog2.verbose("visible = " + globalVisibleRect);
            return globalVisibleRect;
        }
        ironLog.verbose(str);
        return false;
    }

    public void T() {
        IronSourceBannerLayout ironSourceBannerLayout = this.M;
        if (ironSourceBannerLayout != null) {
            a(ironSourceBannerLayout);
        }
    }

    public LoadWhileShowSupportState a(NetworkSettings networkSettings, AdapterBaseInterface adapterBaseInterface) {
        return ((AdapterSettingsInterface) adapterBaseInterface).getBannerLoadWhileShowSupportedState(networkSettings);
    }

    /* renamed from: b */
    public k6 a(NetworkSettings networkSettings, BaseAdAdapter<?, AdapterAdViewListener> baseAdAdapter, int i, String str, m5 m5Var) {
        IronSource.AD_UNIT ad_unit = IronSource.AD_UNIT.BANNER;
        String o = this.o.o();
        JSONObject jSONObject = this.g;
        int i2 = this.e;
        return new k6(this, new k1(ad_unit, o, i, jSONObject, str, i2, this.f, networkSettings, this.o.n()), baseAdAdapter, this.M, this.i, v(), m5Var, this);
    }

    public void d(s7<?> s7Var) {
        IronLog.INTERNAL.verbose(b(s7Var.k()));
        this.t.b(s7Var.f());
    }

    public void e() {
        if (!R()) {
            IronLog.INTERNAL.verbose("banner is not visible, binding skipped");
            O().h();
            this.s.f.b(IronSourceError.ERROR_BN_BINDING_SKIP_INVISIBLE);
        } else if (S()) {
            IronLog ironLog = IronLog.INTERNAL;
            ironLog.verbose("done binding timer, binding view now, current timestamp = " + System.currentTimeMillis());
            c(this.O, this.N, this.P);
        } else {
            IronLog.INTERNAL.verbose("Cannot bind banner view after interval, the next ad is not ready yet");
            this.Q.set(true);
        }
    }

    public void f() {
        if (!R()) {
            IronLog.INTERNAL.verbose("banner is not visible, starting the impression timeout timer again");
            O().e();
        } else if (this.R.compareAndSet(false, true)) {
            IronLog.INTERNAL.verbose("banner impression timeout reached, reloading banner manually");
            U();
            this.s.j.b("banner impression timeout reached, reloading banner manually");
        }
    }

    public j2 g() {
        return new b7();
    }

    public o2 h() {
        return new g7(this.o.h(), this);
    }

    public String l() {
        return "BN";
    }

    public String o() {
        return IronSourceConstants.OPW_BN_MANAGER_NAME;
    }

    public boolean v() {
        return this.L;
    }

    public AdData a(NetworkSettings networkSettings, String str) {
        return AdData.createAdDataForNetworkAdapter(b(networkSettings), this.o.b(), str, this.M);
    }

    public JSONObject b(NetworkSettings networkSettings) {
        return networkSettings.getBannerSettings();
    }

    public void c(s7<?> s7Var) {
        IronLog.INTERNAL.verbose(b(s7Var.k()));
        this.t.e(s7Var.f());
    }

    public void g(s7<?> s7Var) {
    }

    public void h(s7<?> s7Var) {
    }

    private void c(s7<?> s7Var, View view, FrameLayout.LayoutParams layoutParams) {
        if (a(p7.f.READY_TO_SHOW, p7.f.SHOWING)) {
            this.R.set(false);
            O().e();
            ((k6) s7Var).R();
            l.a(this.M, view, layoutParams, (d8) new b(s7Var));
            return;
        }
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("wrong state = " + this.p);
    }

    public void b() {
        boolean z;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose(i());
        try {
            if (this.M == null) {
                ironLog.error("mIronSourceBanner is null");
                this.s.f.b(IronSourceError.ERROR_BN_RELOAD_SKIP_BANNER_LAYOUT_IS_NULL);
            } else if (R()) {
                synchronized (this.x) {
                    if (a(p7.f.SHOWING, p7.f.READY_TO_LOAD)) {
                        ironLog.verbose("start reload");
                        z = true;
                        this.L = true;
                    } else {
                        ironLog.error("wrong state = " + this.p);
                        z = false;
                    }
                }
                if (z) {
                    a(this.M, this.i);
                }
            } else {
                if (this.o.h().a() == m2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
                    ironLog.verbose("banner is not visible, reload skipped");
                    this.s.f.b(IronSourceError.ERROR_BN_RELOAD_SKIP_INVISIBLE);
                }
                U();
            }
        } catch (Throwable th) {
            q9.d().a(th);
            this.s.j.c(th.getMessage());
        }
    }

    public Map<String, Object> a(z1 z1Var) {
        Map<String, Object> a2 = super.a(z1Var);
        if (b(this.M)) {
            l.a(a2, this.M.getSize());
        }
        if (this.i != null) {
            a2.put("placement", n());
        }
        return a2;
    }

    public void b(s7<?> s7Var) {
        super.b(s7Var);
        if (!P().o()) {
            return;
        }
        if (this.R.compareAndSet(false, true)) {
            O().b();
            U();
            return;
        }
        IronLog.INTERNAL.verbose("Impression already recorded as receive, it can occur from network onAdOpened or from impression timeout timer - loading next ad already in progress");
    }

    private void b(s7<?> s7Var, View view, FrameLayout.LayoutParams layoutParams) {
        ((k6) s7Var).R();
        l.a(this.M, view, layoutParams, (d8) new a(s7Var));
    }

    public void a(int i, String str, boolean z) {
        if (v()) {
            if (!z) {
                this.s.f.a(ib.a(this.n), i, str);
                n.a().b(this.o.b(), new IronSourceError(i, str));
            }
            if (v()) {
                a(p7.f.SHOWING);
                V();
                return;
            }
            return;
        }
        super.a(i, str, z);
    }

    public void a(Context context, i iVar, r4 r4Var) {
        if (this.c != null) {
            iVar.a(Q());
            this.c.a(context, iVar, r4Var);
            return;
        }
        IronLog.INTERNAL.error(b("mAuctionHandler is null"));
    }

    public boolean b(IronSourceBannerLayout ironSourceBannerLayout) {
        return ironSourceBannerLayout != null && !ironSourceBannerLayout.isDestroyed();
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        try {
            if (!b(ironSourceBannerLayout)) {
                IronLog.API.error("destroy banner failed - errorMessage = ".concat("can't destroy banner - ".concat(ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed")));
                return;
            }
            IronLog.INTERNAL.verbose("destroying banner");
            M();
            k6 k6Var = (k6) this.a.d();
            if (k6Var != null) {
                this.s.f.a(k6Var.r() != null ? k6Var.r().intValue() : this.C.a(this.o.b()));
                k6Var.P();
                this.a.a((s7<?>) null);
                this.a.b((s7<?>) null);
            }
            l.a(ironSourceBannerLayout);
            this.M = null;
            this.i = null;
            this.L = false;
            if (P().o()) {
                this.Q.set(true);
                this.R.set(false);
                W();
            }
            a(p7.f.READY_TO_LOAD);
        } catch (Throwable th) {
            StringBuilder OyIbF7L6XB = C5436HISPj7KHQ7.OyIbF7L6XB("destroyBanner - exception = ", th);
            OyIbF7L6XB.append(th.getLocalizedMessage());
            OyIbF7L6XB.append(" state = ");
            OyIbF7L6XB.append(this.p);
            String sb = OyIbF7L6XB.toString();
            IronLog.INTERNAL.error(b(sb));
            c2 c2Var = this.s;
            if (c2Var != null) {
                c2Var.j.g(sb);
            }
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, Placement placement) {
        String str;
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placement = " + placement);
        int i = 510;
        if (!b(ironSourceBannerLayout)) {
            str = "can't load banner - ".concat(ironSourceBannerLayout == null ? "banner is null" : "banner is destroyed");
        } else if (placement == null || TextUtils.isEmpty(placement.getPlacementName())) {
            str = "can't load banner - ".concat(placement == null ? "placement is null" : "placement name is empty");
            i = y1.b(this.o.b());
        } else if (this.E.b(ContextProvider.getInstance().getApplicationContext(), placement, this.o.b())) {
            str = OooOOO0.OooO00o("placement ", placement.getPlacementName(), " is capped");
            i = y1.f(this.o.b());
        } else {
            str = null;
        }
        if (!TextUtils.isEmpty(str)) {
            IronLog.API.error(b(str));
            a(i, str, false);
            return;
        }
        l.b(ironSourceBannerLayout);
        this.M = ironSourceBannerLayout;
        this.i = placement;
        A();
    }

    public void a(s7<?> s7Var) {
        IronLog.INTERNAL.verbose(b(s7Var.k()));
        this.t.f(s7Var.f());
    }

    public void a(s7<?> s7Var, View view, FrameLayout.LayoutParams layoutParams) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("mState = " + this.p);
        super.e(s7Var);
        if (this.o.h().a() == m2.a.MANUAL_WITH_AUTOMATIC_RELOAD) {
            if (a(p7.f.READY_TO_SHOW, p7.f.SHOWING)) {
                this.a.a(s7Var);
                this.a.b(s7Var);
                b(s7Var, view, layoutParams);
                P().k();
            } else {
                return;
            }
        } else if (P().o()) {
            this.a.b(s7Var);
            if (this.Q.get()) {
                c(s7Var, view, layoutParams);
            } else {
                this.O = s7Var;
                this.N = view;
                this.P = layoutParams;
            }
        } else {
            return;
        }
        this.t.c(s7Var.f());
    }
}
