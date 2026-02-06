package com.ironsource.mediationsdk;

import android.app.Activity;
import android.content.Context;
import android.text.TextUtils;
import android.util.Log;
import com.ironsource.ac;
import com.ironsource.adqualitysdk.sdk.IronSourceAdQuality;
import com.ironsource.ah;
import com.ironsource.aj;
import com.ironsource.an;
import com.ironsource.b9;
import com.ironsource.bs;
import com.ironsource.co;
import com.ironsource.ds;
import com.ironsource.environment.ContextProvider;
import com.ironsource.eo;
import com.ironsource.ev;
import com.ironsource.f8;
import com.ironsource.fi;
import com.ironsource.fr;
import com.ironsource.fv;
import com.ironsource.g1;
import com.ironsource.g4;
import com.ironsource.g6;
import com.ironsource.gp;
import com.ironsource.h7;
import com.ironsource.hk;
import com.ironsource.j4;
import com.ironsource.jf;
import com.ironsource.jg;
import com.ironsource.jv;
import com.ironsource.kq;
import com.ironsource.lb;
import com.ironsource.le;
import com.ironsource.lg;
import com.ironsource.mb;
import com.ironsource.mediationsdk.IronSource;
import com.ironsource.mediationsdk.adquality.AdQualityBridge;
import com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener;
import com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener;
import com.ironsource.mediationsdk.demandOnly.f;
import com.ironsource.mediationsdk.demandOnly.h;
import com.ironsource.mediationsdk.demandOnly.k;
import com.ironsource.mediationsdk.events.ISErrorListener;
import com.ironsource.mediationsdk.impressionData.ImpressionDataListener;
import com.ironsource.mediationsdk.logger.IronLog;
import com.ironsource.mediationsdk.logger.IronSourceError;
import com.ironsource.mediationsdk.logger.IronSourceLogger;
import com.ironsource.mediationsdk.logger.IronSourceLoggerManager;
import com.ironsource.mediationsdk.logger.LogListener;
import com.ironsource.mediationsdk.metadata.MetaData;
import com.ironsource.mediationsdk.metadata.MetaDataUtils;
import com.ironsource.mediationsdk.model.InterstitialPlacement;
import com.ironsource.mediationsdk.model.NetworkSettings;
import com.ironsource.mediationsdk.model.Placement;
import com.ironsource.mediationsdk.s;
import com.ironsource.mediationsdk.sdk.InitializationListener;
import com.ironsource.mediationsdk.sdk.IronSourceInterface;
import com.ironsource.mediationsdk.sdk.LevelPlayInterstitialListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoBaseListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoListener;
import com.ironsource.mediationsdk.sdk.LevelPlayRewardedVideoManualListener;
import com.ironsource.mediationsdk.sdk.SegmentListener;
import com.ironsource.mediationsdk.server.HttpFunctions;
import com.ironsource.mediationsdk.server.ServerURL;
import com.ironsource.mediationsdk.utils.ErrorBuilder;
import com.ironsource.mediationsdk.utils.IronSourceAES;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.ironsource.mediationsdk.utils.IronSourceUtils;
import com.ironsource.mk;
import com.ironsource.on;
import com.ironsource.op;
import com.ironsource.pc;
import com.ironsource.pj;
import com.ironsource.pn;
import com.ironsource.q9;
import com.ironsource.qq;
import com.ironsource.qt;
import com.ironsource.sa;
import com.ironsource.sdk.controller.FeaturesManager;
import com.ironsource.se;
import com.ironsource.t8;
import com.ironsource.ta;
import com.ironsource.tn;
import com.ironsource.u6;
import com.ironsource.u7;
import com.ironsource.u8;
import com.ironsource.ug;
import com.ironsource.uj;
import com.ironsource.us;
import com.ironsource.vf;
import com.ironsource.wj;
import com.ironsource.wu;
import com.ironsource.xa;
import com.ironsource.xk;
import com.ironsource.yi;
import com.ironsource.yr;
import com.ironsource.zb;
import com.itextpdf.text.pdf.PdfBoolean;
import com.unity3d.mediation.LevelPlay;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONException;
import org.json.JSONObject;

public class p implements IronSourceInterface, op, sa, sa.b, sa.c, sa.a {
    private static boolean s0 = false;
    private Set<IronSource.AD_UNIT> A;
    private boolean B;
    private IronSourceSegment C;
    private final String D;
    private int E;
    private boolean F;
    private boolean G;
    private boolean H;
    private boolean I;
    private boolean J;
    private boolean K;
    private boolean L;
    private Boolean M;
    private IronSourceBannerLayout N;
    private String O;
    private Boolean P;
    private lg Q;
    private w R;
    private pj S;
    private yr T;
    private g6 U;
    private InitializationListener V;
    private gp W;
    private AtomicBoolean X;
    private boolean Y;
    private boolean Z;
    private final String a;
    private boolean a0;

    /* renamed from: b  reason: collision with root package name */
    private final String f4971b;
    private boolean b0;
    private final vf c;
    private boolean c0;
    private final vf.a d;
    private int d0;
    private final jg e;
    private final ConcurrentHashMap<String, h.d> e0;
    private final jf f;
    private final ConcurrentHashMap<String, h.b> f0;
    private final fi.a g;
    private final ConcurrentHashMap<String, h.d> g0;
    private IronSourceLoggerManager h;
    private f h0;
    private an i;
    private k i0;
    private com.ironsource.mediationsdk.logger.b j;
    private com.ironsource.mediationsdk.demandOnly.c j0;
    private AtomicBoolean k;
    private pc k0;
    private final Object l;
    private hk l0;
    private qt m;
    private se m0;
    private String n;
    private boolean n0;
    private String o;
    private AdQualityBridge o0;
    private String p;
    ISErrorListener p0;
    private String q;
    ug<ISDemandOnlyInterstitialListener> q0;
    private Map<String, String> r;
    ug<ISDemandOnlyRewardedVideoListener> r0;
    private String s;
    private AtomicBoolean t;
    private boolean u;
    private List<IronSource.AD_UNIT> v;
    private String w;
    private Context x;
    private Boolean y;
    private Set<IronSource.AD_UNIT> z;

    public class a implements ISErrorListener {
        public a() {
        }

        public void onError(Throwable th) {
            IronLog.INTERNAL.error(th.getMessage());
        }
    }

    public static /* synthetic */ class b {
        static final /* synthetic */ int[] a;

        /* renamed from: b  reason: collision with root package name */
        static final /* synthetic */ int[] f4972b;
        static final /* synthetic */ int[] c;

        /* JADX WARNING: Can't wrap try/catch for region: R(23:0|(2:1|2)|3|(2:5|6)|7|(2:9|10)|11|(2:13|14)|15|17|18|19|20|21|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Can't wrap try/catch for region: R(26:0|1|2|3|(2:5|6)|7|9|10|11|13|14|15|17|18|19|20|21|23|24|25|26|27|28|29|30|32) */
        /* JADX WARNING: Code restructure failed: missing block: B:33:?, code lost:
            return;
         */
        /* JADX WARNING: Failed to process nested try/catch */
        /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x0044 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:25:0x005f */
        /* JADX WARNING: Missing exception handler attribute for start block: B:27:0x0069 */
        /* JADX WARNING: Missing exception handler attribute for start block: B:29:0x0073 */
        static {
            /*
                com.ironsource.qq$b[] r0 = com.ironsource.qq.b.values()
                int r0 = r0.length
                int[] r0 = new int[r0]
                c = r0
                r1 = 1
                com.ironsource.qq$b r2 = com.ironsource.qq.b.CAPPED_PER_DELIVERY     // Catch:{ NoSuchFieldError -> 0x0012 }
                int r2 = r2.ordinal()     // Catch:{ NoSuchFieldError -> 0x0012 }
                r0[r2] = r1     // Catch:{ NoSuchFieldError -> 0x0012 }
            L_0x0012:
                r0 = 2
                int[] r2 = c     // Catch:{ NoSuchFieldError -> 0x001d }
                com.ironsource.qq$b r3 = com.ironsource.qq.b.CAPPED_PER_COUNT     // Catch:{ NoSuchFieldError -> 0x001d }
                int r3 = r3.ordinal()     // Catch:{ NoSuchFieldError -> 0x001d }
                r2[r3] = r0     // Catch:{ NoSuchFieldError -> 0x001d }
            L_0x001d:
                r2 = 3
                int[] r3 = c     // Catch:{ NoSuchFieldError -> 0x0028 }
                com.ironsource.qq$b r4 = com.ironsource.qq.b.CAPPED_PER_PACE     // Catch:{ NoSuchFieldError -> 0x0028 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0028 }
                r3[r4] = r2     // Catch:{ NoSuchFieldError -> 0x0028 }
            L_0x0028:
                r3 = 4
                int[] r4 = c     // Catch:{ NoSuchFieldError -> 0x0033 }
                com.ironsource.qq$b r5 = com.ironsource.qq.b.NOT_CAPPED     // Catch:{ NoSuchFieldError -> 0x0033 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0033 }
                r4[r5] = r3     // Catch:{ NoSuchFieldError -> 0x0033 }
            L_0x0033:
                com.ironsource.mediationsdk.s$d[] r4 = com.ironsource.mediationsdk.s.d.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                f4972b = r4
                com.ironsource.mediationsdk.s$d r5 = com.ironsource.mediationsdk.s.d.INIT_FAILED     // Catch:{ NoSuchFieldError -> 0x0044 }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x0044 }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x0044 }
            L_0x0044:
                int[] r4 = f4972b     // Catch:{ NoSuchFieldError -> 0x004e }
                com.ironsource.mediationsdk.s$d r5 = com.ironsource.mediationsdk.s.d.INIT_IN_PROGRESS     // Catch:{ NoSuchFieldError -> 0x004e }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x004e }
                r4[r5] = r0     // Catch:{ NoSuchFieldError -> 0x004e }
            L_0x004e:
                com.ironsource.mediationsdk.IronSource$AD_UNIT[] r4 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()
                int r4 = r4.length
                int[] r4 = new int[r4]
                a = r4
                com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ NoSuchFieldError -> 0x005f }
                int r5 = r5.ordinal()     // Catch:{ NoSuchFieldError -> 0x005f }
                r4[r5] = r1     // Catch:{ NoSuchFieldError -> 0x005f }
            L_0x005f:
                int[] r1 = a     // Catch:{ NoSuchFieldError -> 0x0069 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r4 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ NoSuchFieldError -> 0x0069 }
                int r4 = r4.ordinal()     // Catch:{ NoSuchFieldError -> 0x0069 }
                r1[r4] = r0     // Catch:{ NoSuchFieldError -> 0x0069 }
            L_0x0069:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x0073 }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ NoSuchFieldError -> 0x0073 }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x0073 }
                r0[r1] = r2     // Catch:{ NoSuchFieldError -> 0x0073 }
            L_0x0073:
                int[] r0 = a     // Catch:{ NoSuchFieldError -> 0x007d }
                com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD     // Catch:{ NoSuchFieldError -> 0x007d }
                int r1 = r1.ordinal()     // Catch:{ NoSuchFieldError -> 0x007d }
                r0[r1] = r3     // Catch:{ NoSuchFieldError -> 0x007d }
            L_0x007d:
                return
            */
            throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.b.<clinit>():void");
        }
    }

    public interface c {
        void a(String str);
    }

    public static class d {
        static volatile p a = new p((a) null);

        private d() {
        }
    }

    private p() {
        this(on.U().f(), on.O().b(), on.U().C(), on.U().v(), on.O().q());
    }

    private synchronized boolean A() {
        return this.u;
    }

    private boolean B() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.c() == null || this.m.c().d() == null) ? false : true;
    }

    private boolean C() {
        return B() && E();
    }

    private boolean E() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.j() == null || this.m.j().b() == null || this.m.j().b().size() <= 0) ? false : true;
    }

    private boolean F() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.c() == null || this.m.c().e() == null) ? false : true;
    }

    private boolean G() {
        return F() && H();
    }

    private boolean H() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.j() == null || this.m.j().c() == null || this.m.j().c().isEmpty()) ? false : true;
    }

    private boolean J() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.c() == null || this.m.c().f() == null) ? false : true;
    }

    private boolean K() {
        return J() && L();
    }

    private boolean L() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.j() == null || this.m.j().d() == null || this.m.j().d().size() <= 0) ? false : true;
    }

    private void R() {
        if (this.V != null && this.X.compareAndSet(false, true)) {
            IronLog.CALLBACK.verbose("onInitializationCompleted()");
            on.U().z().a(new zb(ac.TROUBLESHOOTING_INIT_COMPLETED, IronSourceUtils.getMediationAdditionalData(false)));
            this.V.onInitializationComplete();
        }
    }

    private void T() {
        ConcurrentHashMap<String, List<String>> c2 = xk.b().c();
        if (c2.containsKey(com.ironsource.mediationsdk.metadata.a.c)) {
            String str = (String) c2.get(com.ironsource.mediationsdk.metadata.a.c).get(0);
            if (!TextUtils.isEmpty(str)) {
                xa.a.b(!MetaDataUtils.getMetaDataBooleanValue(str));
            }
        }
    }

    private void U() {
        if (this.H) {
            W();
            return;
        }
        boolean h2 = this.m.c().c().d().h();
        this.c0 = h2;
        if (h2) {
            V();
        } else {
            c0();
        }
    }

    private void V() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.m.j().a());
        if (a2.size() > 0) {
            this.U = new g6(a2, this.m.c().c(), IronSourceUtils.getUserIdForNetworks(), xk.b(), this.C);
            s();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private void W() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.m.j().a().size(); i2++) {
            String str = this.m.j().a().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.f0) {
                try {
                    u6 c2 = this.m.c().c();
                    ta.a aVar = new ta.a("Mediation");
                    if (c2.k()) {
                        aVar.a("isOneFlow", 1);
                    }
                    this.j0 = new com.ironsource.mediationsdk.demandOnly.c(arrayList, c2, k(), l(), new ta.b(wj.i(), aVar));
                } catch (Throwable th) {
                    while (true) {
                        throw th;
                    }
                }
            }
            for (h.b next : this.f0.values()) {
                this.j0.a(next.g(), next.c());
            }
            this.f0.clear();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private void X() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Interstitial started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.m.j().b().size(); i2++) {
            String str = this.m.j().b().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.e0) {
                this.h0 = a((List<NetworkSettings>) arrayList);
            }
            for (h.d a2 : this.e0.values()) {
                this.h0.a(a2);
            }
            this.e0.clear();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, false, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.INTERSTITIAL, false);
    }

    private void Y() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in demand only mode", 0);
        ArrayList arrayList = new ArrayList();
        for (int i2 = 0; i2 < this.m.j().d().size(); i2++) {
            String str = this.m.j().d().get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList.add(this.m.k().b(str));
            }
        }
        if (!arrayList.isEmpty()) {
            synchronized (this.g0) {
                this.i0 = b((List<NetworkSettings>) arrayList);
            }
            if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
                return;
            }
            for (h.d a2 : this.g0.values()) {
                this.i0.a(a2);
            }
            this.g0.clear();
            return;
        }
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private void Z() {
        if (this.G) {
            X();
        } else {
            a0();
        }
    }

    private int a(bs bsVar) {
        return (this.a0 || this.Y || !bsVar.k().e()) ? 1 : 2;
    }

    private void a0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.m.j().b());
        if (a2.size() > 0) {
            pj pjVar = new pj(a2, this.m.c().d(), IronSourceUtils.getUserIdForNetworks(), xk.b(), this.C);
            this.S = pjVar;
            Boolean bool = this.y;
            if (bool != null) {
                pjVar.a(this.x, bool.booleanValue());
            }
            if (this.b0) {
                this.b0 = false;
                this.S.A();
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_IS_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.INTERSTITIAL, false);
    }

    private void b0() {
        this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Rewarded Video started in programmatic mode", 0);
        List<NetworkSettings> a2 = a(this.m.j().d());
        if (a2.size() > 0) {
            q qVar = new q(a2, this.m.c().f(), k(), IronSourceUtils.getUserIdForNetworks(), xk.b().a(), this.C);
            this.Q = qVar;
            Boolean bool = this.y;
            if (bool != null) {
                qVar.shouldTrackNetworkState(this.x, bool.booleanValue());
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.d0);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        b(ac.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private void c0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.m.j().a());
        if (a2.size() > 0) {
            this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "Banner started in programmatic mode", 0);
            this.R = new w(a2, new k(k(), IronSourceUtils.getUserIdForNetworks(), this.m.c().c()), xk.b().a(), this.C);
            s();
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_BN_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.BANNER, false);
    }

    private void d0() {
        if (this.F) {
            Y();
            return;
        }
        bs f2 = this.m.c().f();
        this.a0 = f2.k().h();
        this.d0 = a(f2);
        if (this.Y || this.a0) {
            e0();
        } else {
            b0();
        }
    }

    private void e0() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.m.j().d());
        if (a2.size() > 0) {
            yr yrVar = new yr(a2, this.m.c().f(), IronSourceUtils.getUserIdForNetworks(), this.Y, xk.b(), this.C);
            this.T = yrVar;
            Boolean bool = this.y;
            if (bool != null) {
                yrVar.a(this.x, bool.booleanValue());
            }
            if (this.Z && this.Y) {
                this.Z = false;
                this.T.A();
                return;
            }
            return;
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, this.d0);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        b(ac.TROUBLESHOOTING_RV_INIT_FAILED, mediationAdditionalData);
        a(IronSource.AD_UNIT.REWARDED_VIDEO, false);
    }

    private InterstitialPlacement f() {
        uj d2 = this.m.c().d();
        if (d2 != null) {
            return d2.a();
        }
        return null;
    }

    private h7 g(String str) {
        u6 c2 = this.m.c().c();
        if (c2 == null) {
            return new lb();
        }
        if (TextUtils.isEmpty(str)) {
            return c2.i();
        }
        h7 a2 = c2.a(str);
        return a2 != null ? a2 : c2.i();
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.qq.b h(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.qt r0 = r4.m
            if (r0 == 0) goto L_0x004c
            com.ironsource.u8 r0 = r0.c()
            if (r0 == 0) goto L_0x004c
            com.ironsource.qt r0 = r4.m
            com.ironsource.u8 r0 = r0.c()
            com.ironsource.uj r0 = r0.d()
            if (r0 != 0) goto L_0x0017
            goto L_0x004c
        L_0x0017:
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.i(r5)     // Catch:{ Exception -> 0x0030 }
            if (r5 != 0) goto L_0x0042
            com.ironsource.mediationsdk.model.InterstitialPlacement r5 = r4.f()     // Catch:{ Exception -> 0x002e }
            if (r5 != 0) goto L_0x0042
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.h     // Catch:{ Exception -> 0x002e }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ Exception -> 0x002e }
            r3 = 3
            r1.log(r2, r0, r3)     // Catch:{ Exception -> 0x002e }
            goto L_0x0042
        L_0x002e:
            r0 = move-exception
            goto L_0x0032
        L_0x0030:
            r0 = move-exception
            r5 = 0
        L_0x0032:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r0 = r0.toString()
            r1.error(r0)
        L_0x0042:
            if (r5 != 0) goto L_0x0047
            com.ironsource.qq$b r5 = com.ironsource.qq.b.NOT_CAPPED
            return r5
        L_0x0047:
            com.ironsource.qq$b r5 = r4.a((com.ironsource.mediationsdk.model.InterstitialPlacement) r5)
            return r5
        L_0x004c:
            com.ironsource.qq$b r5 = com.ironsource.qq.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.h(java.lang.String):com.ironsource.qq$b");
    }

    private InterstitialPlacement i(String str) {
        uj d2 = this.m.c().d();
        if (d2 != null) {
            return d2.a(str);
        }
        return null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:18:0x0044  */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0047  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private com.ironsource.qq.b k(java.lang.String r5) {
        /*
            r4 = this;
            com.ironsource.qt r0 = r4.m
            if (r0 == 0) goto L_0x004c
            com.ironsource.u8 r0 = r0.c()
            if (r0 == 0) goto L_0x004c
            com.ironsource.qt r0 = r4.m
            com.ironsource.u8 r0 = r0.c()
            com.ironsource.bs r0 = r0.f()
            if (r0 != 0) goto L_0x0017
            goto L_0x004c
        L_0x0017:
            com.ironsource.mediationsdk.model.Placement r5 = r4.l(r5)     // Catch:{ Exception -> 0x0030 }
            if (r5 != 0) goto L_0x0042
            com.ironsource.mediationsdk.model.Placement r5 = r4.g()     // Catch:{ Exception -> 0x002e }
            if (r5 != 0) goto L_0x0042
            java.lang.String r0 = "Default placement was not found"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r1 = r4.h     // Catch:{ Exception -> 0x002e }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ Exception -> 0x002e }
            r3 = 3
            r1.log(r2, r0, r3)     // Catch:{ Exception -> 0x002e }
            goto L_0x0042
        L_0x002e:
            r0 = move-exception
            goto L_0x0032
        L_0x0030:
            r0 = move-exception
            r5 = 0
        L_0x0032:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r0)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r0 = r0.toString()
            r1.error(r0)
        L_0x0042:
            if (r5 != 0) goto L_0x0047
            com.ironsource.qq$b r5 = com.ironsource.qq.b.NOT_CAPPED
            return r5
        L_0x0047:
            com.ironsource.qq$b r5 = r4.a((com.ironsource.mediationsdk.model.Placement) r5)
            return r5
        L_0x004c:
            com.ironsource.qq$b r5 = com.ironsource.qq.b.NOT_CAPPED
            return r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.k(java.lang.String):com.ironsource.qq$b");
    }

    private Placement l(String str) {
        bs f2 = this.m.c().f();
        if (f2 != null) {
            return f2.a(str);
        }
        return null;
    }

    private synchronized gp o() {
        return this.W;
    }

    private t8 r(String str) {
        IronSourceError ironSourceError;
        String str2;
        t8 t8Var = new t8();
        if (str != null) {
            if (a(str, 5, 10)) {
                if (!q(str)) {
                    str2 = "should contain only english characters and numbers";
                }
                return t8Var;
            }
            str2 = "length should be between 5-10 characters";
            ironSourceError = ErrorBuilder.buildInvalidCredentialsError("appKey", str, str2);
        } else {
            ironSourceError = new IronSourceError(506, "Init Fail - appKey is missing");
        }
        t8Var.a(ironSourceError);
        return t8Var;
    }

    private void s() {
        if (this.M.booleanValue()) {
            IronLog.INTERNAL.verbose("load banner after init");
            this.M = Boolean.FALSE;
            a(this.N, this.O);
            this.N = null;
            this.O = null;
        }
    }

    private void t() {
        this.h = IronSourceLoggerManager.getLogger(0);
        com.ironsource.mediationsdk.logger.b bVar = new com.ironsource.mediationsdk.logger.b((LogListener) null, 1);
        this.j = bVar;
        this.h.addLogger(bVar);
        this.i = new an();
    }

    private boolean u() {
        try {
            IronLog.INTERNAL.verbose("AdQuality SDK exist: ".concat(IronSourceAdQuality.class.getName()));
            return true;
        } catch (Throwable th) {
            q9.d().a(th);
            IronLog.INTERNAL.verbose("No AdQuality SDK found");
            return false;
        }
    }

    private boolean v() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.c() == null || this.m.c().b() == null || this.m.c().b().b() == null) ? false : true;
    }

    private boolean w() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.c() == null || this.m.c().c() == null) ? false : true;
    }

    private boolean x() {
        return w() && y();
    }

    private boolean y() {
        qt qtVar = this.m;
        return (qtVar == null || qtVar.j() == null || this.m.j().a() == null || this.m.j().a().size() <= 0) ? false : true;
    }

    public boolean D() {
        boolean z2;
        try {
            if (this.G) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Interstitial was initialized in demand only mode. Use isISDemandOnlyInterstitialReady instead", 3);
                return false;
            }
            pj pjVar = this.S;
            boolean z3 = pjVar != null && pjVar.u();
            try {
                wj.i().a(new zb(z3 ? ac.IS_CHECK_READY_TRUE : ac.IS_CHECK_READY_FALSE, IronSourceUtils.getMediationAdditionalData(false, true, 1)));
                this.h.log(IronSourceLogger.IronSourceTag.API, "isInterstitialReady():" + z3, 1);
                return z3;
            } catch (Throwable th) {
                Throwable th2 = th;
                z2 = z3;
                th = th2;
                q9.d().a(th);
                IronSourceLoggerManager ironSourceLoggerManager = this.h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.log(ironSourceTag, "isInterstitialReady():" + z2, 1);
                this.h.logException(ironSourceTag, "isInterstitialReady()", th);
                return false;
            }
        } catch (Throwable th3) {
            th = th3;
            z2 = false;
            q9.d().a(th);
            IronSourceLoggerManager ironSourceLoggerManager2 = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag2 = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager2.log(ironSourceTag2, "isInterstitialReady():" + z2, 1);
            this.h.logException(ironSourceTag2, "isInterstitialReady()", th);
            return false;
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0033, code lost:
        if (r3.u() != false) goto L_0x0035;
     */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0053 A[Catch:{ all -> 0x0056 }] */
    /* JADX WARNING: Removed duplicated region for block: B:30:0x005b A[Catch:{ all -> 0x0056 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean I() {
        /*
            r9 = this;
            java.lang.String r0 = "isRewardedVideoAvailable():"
            r1 = 1
            r2 = 0
            boolean r3 = r9.F     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0017
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r9.h     // Catch:{ all -> 0x0013 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0013 }
            java.lang.String r5 = "Rewarded Video was initialized in demand only mode. Use isISDemandOnlyRewardedVideoAvailable instead"
            r6 = 3
            r3.log(r4, r5, r6)     // Catch:{ all -> 0x0013 }
            return r2
        L_0x0013:
            r3 = move-exception
            r4 = r2
            goto L_0x007c
        L_0x0017:
            boolean r3 = r9.Y     // Catch:{ all -> 0x0013 }
            if (r3 != 0) goto L_0x002b
            boolean r3 = r9.a0     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0020
            goto L_0x002b
        L_0x0020:
            com.ironsource.lg r3 = r9.Q     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0037
            boolean r3 = r3.d()     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0037
            goto L_0x0035
        L_0x002b:
            com.ironsource.yr r3 = r9.T     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0037
            boolean r3 = r3.u()     // Catch:{ all -> 0x0013 }
            if (r3 == 0) goto L_0x0037
        L_0x0035:
            r3 = r1
            goto L_0x0038
        L_0x0037:
            r3 = r2
        L_0x0038:
            org.json.JSONObject r4 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r2)     // Catch:{ all -> 0x0056 }
            java.lang.String r5 = "programmatic"
            int r6 = r9.d0     // Catch:{ all -> 0x0056 }
            java.lang.Integer r6 = java.lang.Integer.valueOf(r6)     // Catch:{ all -> 0x0056 }
            java.lang.Object[] r5 = new java.lang.Object[]{r5, r6}     // Catch:{ all -> 0x0056 }
            java.lang.Object[][] r5 = new java.lang.Object[][]{r5}     // Catch:{ all -> 0x0056 }
            r9.a((org.json.JSONObject) r4, (java.lang.Object[][]) r5)     // Catch:{ all -> 0x0056 }
            com.ironsource.zb r5 = new com.ironsource.zb     // Catch:{ all -> 0x0056 }
            if (r3 == 0) goto L_0x005b
            com.ironsource.ac r6 = com.ironsource.ac.RV_API_HAS_AVAILABILITY_TRUE     // Catch:{ all -> 0x0056 }
            goto L_0x005d
        L_0x0056:
            r4 = move-exception
            r8 = r4
            r4 = r3
            r3 = r8
            goto L_0x007c
        L_0x005b:
            com.ironsource.ac r6 = com.ironsource.ac.RV_API_HAS_AVAILABILITY_FALSE     // Catch:{ all -> 0x0056 }
        L_0x005d:
            r5.<init>((com.ironsource.ac) r6, (org.json.JSONObject) r4)     // Catch:{ all -> 0x0056 }
            com.ironsource.ds r4 = com.ironsource.ds.i()     // Catch:{ all -> 0x0056 }
            r4.a((com.ironsource.zb) r5)     // Catch:{ all -> 0x0056 }
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r9.h     // Catch:{ all -> 0x0056 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r5 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0056 }
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ all -> 0x0056 }
            r6.<init>(r0)     // Catch:{ all -> 0x0056 }
            r6.append(r3)     // Catch:{ all -> 0x0056 }
            java.lang.String r6 = r6.toString()     // Catch:{ all -> 0x0056 }
            r4.log(r5, r6, r1)     // Catch:{ all -> 0x0056 }
            r2 = r3
            goto L_0x009d
        L_0x007c:
            com.ironsource.q9 r5 = com.ironsource.q9.d()
            r5.a((java.lang.Throwable) r3)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r9.h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r6 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.StringBuilder r7 = new java.lang.StringBuilder
            r7.<init>(r0)
            r7.append(r4)
            java.lang.String r0 = r7.toString()
            r5.log(r6, r0, r1)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r0 = r9.h
            java.lang.String r1 = "isRewardedVideoAvailable()"
            r0.logException(r6, r1, r3)
        L_0x009d:
            return r2
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.I():boolean");
    }

    public boolean M() {
        return A();
    }

    public void N() {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadInterstitial()", 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("Interstitial was initialized in demand only mode. Use loadISDemandOnlyInterstitial instead", "Interstitial"));
            } else if (!this.J) {
                this.h.log(ironSourceTag, "init() must be called before loadInterstitial()", 3);
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() must be called before loadInterstitial()", "Interstitial"));
            } else {
                s.d a2 = s.c().a();
                if (a2 == s.d.INIT_FAILED) {
                    this.h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                } else if (a2 == s.d.INIT_IN_PROGRESS) {
                    if (s.c().d()) {
                        this.h.log(ironSourceTag, "init() had failed", 3);
                        n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                        return;
                    }
                    this.b0 = true;
                } else if (!C()) {
                    this.h.log(ironSourceTag, "No interstitial configurations found", 3);
                    n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("the server response does not contain interstitial data", "Interstitial"));
                } else {
                    pj pjVar = this.S;
                    if (pjVar == null) {
                        this.b0 = true;
                    } else {
                        pjVar.A();
                    }
                }
            }
        } catch (Throwable th) {
            q9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "loadInterstitial()", th);
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, new IronSourceError(510, th.getMessage()));
        }
    }

    public void O() {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "loadRewardedVideo()", 1);
        try {
            if (this.F) {
                this.h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use loadISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else if (!this.Y && !this.n0) {
                this.h.log(ironSourceTag, "Rewarded Video is not initiated with manual load", 3);
            } else if (!this.I) {
                this.h.log(ironSourceTag, "init() must be called before loadRewardedVideo()", 3);
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() must be called before loadRewardedVideo()", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            } else {
                s.d a2 = s.c().a();
                if (a2 == s.d.INIT_FAILED) {
                    this.h.log(ironSourceTag, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                } else if (a2 == s.d.INIT_IN_PROGRESS) {
                    if (s.c().d()) {
                        this.h.log(ironSourceTag, "init() had failed", 3);
                        n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                        return;
                    }
                    this.Z = true;
                } else if (!K()) {
                    this.h.log(ironSourceTag, "No rewarded video configurations found", 3);
                    n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("the server response does not contain rewarded video data", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                } else {
                    yr yrVar = this.T;
                    if (yrVar == null) {
                        this.Z = true;
                    } else {
                        yrVar.A();
                    }
                }
            }
        } catch (Throwable th) {
            q9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "loadRewardedVideo()", th);
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, new IronSourceError(510, th.getMessage()));
        }
    }

    public void P() {
        pj pjVar = this.S;
        if (pjVar != null) {
            pjVar.a((jv) null);
        }
        yr yrVar = this.T;
        if (yrVar != null) {
            yrVar.a((jv) null);
        }
        g6 g6Var = this.U;
        if (g6Var != null) {
            g6Var.a((jv) null);
        }
        this.n0 = false;
    }

    public void Q() {
        IronLog.API.info("removing all impression data listeners");
        xk.b().d();
        lg lgVar = this.Q;
        if (lgVar != null) {
            lgVar.c();
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.c();
        }
    }

    public void S() {
        if (!s0) {
            s0 = true;
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
            try {
                mediationAdditionalData.put("status", PdfBoolean.FALSE);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_ERROR_CODE, 1);
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog.INTERNAL.error(e2.toString());
            }
            on.U().z().a(new zb(ac.FIRST_INSTANCE_RESULT, mediationAdditionalData));
        }
    }

    public IronSourceBannerLayout b(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBanner()", 1);
        if (activity == null) {
            this.h.log(ironSourceTag, "createBanner() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new IronSourceBannerLayout(activity, iSBannerSize);
    }

    public co c() {
        IronLog.INTERNAL.verbose();
        List<NetworkSettings> a2 = a(this.m.j().c());
        if (a2.size() > 0) {
            return new co(a2, this.m.c().e(), IronSourceUtils.getUserIdForNetworks(), xk.b(), this.C);
        }
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false, true, 1);
        a(mediationAdditionalData, new Object[][]{new Object[]{IronSourceConstants.EVENTS_ERROR_CODE, 1010}});
        a(ac.TROUBLESHOOTING_NT_INIT_FAILED, mediationAdditionalData);
        return null;
    }

    public void clearRewardedVideoServerParameters() {
        this.r = null;
    }

    public Boolean d() {
        return this.P;
    }

    public qt e() {
        return this.m;
    }

    public String getAdvertiserId(Context context) {
        String p2 = this.c.p(context);
        on.U().z().a(new zb(ac.GET_ADVERTISING_ID, IronSourceUtils.getMediationAdditionalData(false)));
        return !TextUtils.isEmpty(p2) ? p2 : "";
    }

    public InterstitialPlacement getInterstitialPlacementInfo(String str) {
        InterstitialPlacement interstitialPlacement;
        try {
            interstitialPlacement = i(str);
            if (interstitialPlacement == null) {
                try {
                    this.h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    interstitialPlacement = f();
                } catch (Exception e2) {
                    e = e2;
                    q9.d().a((Throwable) e);
                    return interstitialPlacement;
                }
            }
            IronSourceLoggerManager ironSourceLoggerManager = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "getPlacementInfo(placement: " + str + "):" + interstitialPlacement, 1);
        } catch (Exception e3) {
            e = e3;
            interstitialPlacement = null;
            q9.d().a((Throwable) e);
            return interstitialPlacement;
        }
        return interstitialPlacement;
    }

    public Placement getRewardedVideoPlacementInfo(String str) {
        Placement placement;
        try {
            placement = l(str);
            if (placement == null) {
                try {
                    this.h.log(IronSourceLogger.IronSourceTag.API, "Placement is not valid, please make sure you are using the right placements, using the default placement.", 2);
                    placement = g();
                } catch (Exception e2) {
                    e = e2;
                    q9.d().a((Throwable) e);
                    return placement;
                }
            }
            IronSourceLoggerManager ironSourceLoggerManager = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "getPlacementInfo(placement: " + str + "):" + placement, 1);
        } catch (Exception e3) {
            e = e3;
            placement = null;
            q9.d().a((Throwable) e);
            return placement;
        }
        return placement;
    }

    public eo j(String str) {
        tn e2 = this.m.c().e();
        if (e2 == null) {
            return null;
        }
        if (TextUtils.isEmpty(str)) {
            return e2.e();
        }
        eo a2 = e2.a(str);
        return a2 != null ? a2 : e2.e();
    }

    public List<IronSource.AD_UNIT> m() {
        ArrayList arrayList = new ArrayList();
        Set<IronSource.AD_UNIT> set = this.z;
        if (set != null) {
            arrayList.addAll(set);
        }
        return arrayList;
    }

    public String n() {
        return this.s;
    }

    public Map<String, String> p() {
        return this.r;
    }

    public IronSourceSegment q() {
        return this.C;
    }

    public void removeInterstitialListener() {
        this.h.log(IronSourceLogger.IronSourceTag.API, "removeInterstitialListener()", 1);
        ah.a().a((LevelPlayInterstitialListener) null);
    }

    public void removeRewardedVideoListener() {
        this.h.log(IronSourceLogger.IronSourceTag.API, "removeRewardedVideoListener()", 1);
        fr.a().a((LevelPlayRewardedVideoBaseListener) null);
    }

    public void setAdaptersDebug(boolean z2) {
        c.b().a(z2);
    }

    public boolean setDynamicUserId(String str) {
        try {
            t8 t8Var = new t8();
            a(str, t8Var);
            if (t8Var.b()) {
                this.q = str;
                on.U().z().a(new zb(ac.SET_USER_ID, IronSourceUtils.getJsonForUserId(true)));
                return true;
            }
            IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.API, t8Var.a().toString(), 2);
            return false;
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, OooOOO0.OooO0Oo(new StringBuilder(), this.a, ":setDynamicUserId(dynamicUserId:", str, ")"), e2);
            return false;
        }
    }

    public void setMediationType(String str) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.INTERNAL;
            ironSourceLoggerManager.log(ironSourceTag, this.a + ":setMediationType(mediationType:" + str + ")", 1);
            if (!a(str, 1, 64) || !q(str)) {
                this.h.log(ironSourceTag, " mediationType value is invalid - should be alphanumeric and 1-64 chars in length", 1);
                return;
            }
            this.s = str;
            this.l0.f(str);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, OooOOO0.OooO0Oo(new StringBuilder(), this.a, ":setMediationType(mediationType:", str, ")"), e2);
        }
    }

    public void setRewardedVideoServerParameters(Map<String, String> map) {
        if (map != null) {
            try {
                if (map.size() != 0) {
                    this.h.log(IronSourceLogger.IronSourceTag.API, this.a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", 1);
                    this.r = new HashMap(map);
                    zb zbVar = new zb(ac.SET_RV_SERVER_PARAMS, IronSourceUtils.getMediationAdditionalData(false));
                    zbVar.a(IronSourceConstants.EVENTS_EXT1, map.toString());
                    ds.i().a(zbVar);
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronSourceLoggerManager ironSourceLoggerManager = this.h;
                IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
                ironSourceLoggerManager.logException(ironSourceTag, this.a + ":setRewardedVideoServerParameters(params:" + map.toString() + ")", e2);
            }
        }
    }

    public void shouldTrackNetworkState(Context context, boolean z2) {
        this.x = context;
        this.y = Boolean.valueOf(z2);
        pj pjVar = this.S;
        if (pjVar != null) {
            pjVar.a(context, z2);
        }
        if (this.a0) {
            yr yrVar = this.T;
            if (yrVar != null) {
                yrVar.a(context, z2);
            }
        } else {
            lg lgVar = this.Q;
            if (lgVar != null) {
                lgVar.shouldTrackNetworkState(context, z2);
            }
        }
        on.U().z().a(new zb(ac.SHOULD_TRACK_NETWORK_STATE, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public boolean z() {
        return this.F || this.G || this.H;
    }

    public /* synthetic */ p(a aVar) {
        this();
    }

    private k b(List<NetworkSettings> list) {
        bs f2 = this.m.c().f();
        ta.a aVar = new ta.a("Mediation");
        if (f2.d()) {
            aVar.a("isOneFlow", 1);
        }
        return new k(list, f2, c.b(), this.r0, k(), l(), new ta.b(ds.i(), aVar));
    }

    private void e(Activity activity) {
        ContextProvider.getInstance().updateActivity(activity);
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("activity is updated to: " + activity.hashCode());
    }

    private Placement g() {
        bs f2 = this.m.c().f();
        if (f2 != null) {
            return f2.a();
        }
        return null;
    }

    private ta h() {
        return new ta.b(ds.i(), new ta.a("IronSource"));
    }

    public static p j() {
        return d.a;
    }

    private boolean q(String str) {
        if (str == null) {
            return false;
        }
        return str.matches("^[a-zA-Z0-9]*$");
    }

    public ISDemandOnlyBannerLayout a(Activity activity, ISBannerSize iSBannerSize) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "createBannerForDemandOnly()", 1);
        if (activity == null) {
            this.h.log(ironSourceTag, "createBannerForDemandOnly() : Activity cannot be null", 3);
            return null;
        }
        ContextProvider.getInstance().updateActivity(activity);
        return new ISDemandOnlyBannerLayout(activity, iSBannerSize);
    }

    public void c(Activity activity) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showInterstitial()", 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                ah.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (!B()) {
                ah.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            } else {
                InterstitialPlacement f2 = f();
                if (f2 != null) {
                    c(activity, f2.getPlacementName());
                } else {
                    ah.a().a(new IronSourceError(1020, "showInterstitial error: empty default placement in response"), (AdInfo) null);
                }
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "showInterstitial()", e2);
            ah.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    public void d(Activity activity) {
        if (!J()) {
            fr.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", 3);
            return;
        }
        Placement g2 = g();
        if (g2 == null) {
            this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showRewardedVideo error: empty default placement in response", 3);
            fr.a().a(new IronSourceError(IronSourceError.ERROR_RV_EMPTY_DEFAULT_PLACEMENT, "showRewardedVideo error: empty default placement in response"), (AdInfo) null);
            return;
        }
        f(activity, g2.getPlacementName());
    }

    public void f(Activity activity, String str) {
        String OooO00o = OooOOO0.OooO00o("showRewardedVideo(", str, ")");
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, OooO00o, 1);
        try {
            if (this.F) {
                this.h.log(ironSourceTag, "Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", 3);
                fr.a().a(ErrorBuilder.buildInitFailedError("Rewarded Video was initialized in demand only mode. Use showISDemandOnlyRewardedVideo instead", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else if (!J()) {
                fr.a().a(ErrorBuilder.buildInitFailedError("showRewardedVideo can't be called before the Rewarded Video ad unit initialization completed successfully", IronSourceConstants.REWARDED_VIDEO_AD_UNIT), (AdInfo) null);
            } else {
                e(activity, str);
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, OooO00o, e2);
            fr.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    public String i() {
        return this.q;
    }

    public String k() {
        return this.n;
    }

    public String l() {
        return this.o;
    }

    public boolean m(String str) {
        if (!w()) {
            return false;
        }
        h7 h7Var = null;
        try {
            h7Var = this.m.c().c().a(str);
            if (h7Var == null && (h7Var = this.m.c().c().i()) == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Banner default placement was not found", 3);
                return false;
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        if (h7Var == null) {
            return false;
        }
        return a(h7Var);
    }

    public boolean n(String str) {
        boolean z2 = false;
        if (this.G) {
            return false;
        }
        if (h(str) != qq.b.NOT_CAPPED) {
            z2 = true;
        }
        if (z2) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.G, true, 1);
            try {
                mediationAdditionalData.put("placement", str);
                mediationAdditionalData.put(IronSourceConstants.EVENTS_PROGRAMMATIC, 1);
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
            }
            wj.i().a(new zb(ac.IS_CHECK_CAPPED_TRUE, mediationAdditionalData));
        }
        return z2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x0015, code lost:
        if (r0 != 3) goto L_0x0017;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean o(java.lang.String r4) {
        /*
            r3 = this;
            com.ironsource.qq$b r0 = r3.k(r4)
            if (r0 == 0) goto L_0x0017
            int[] r1 = com.ironsource.mediationsdk.p.b.c
            int r0 = r0.ordinal()
            r0 = r1[r0]
            r1 = 1
            if (r0 == r1) goto L_0x0018
            r2 = 2
            if (r0 == r2) goto L_0x0018
            r2 = 3
            if (r0 == r2) goto L_0x0018
        L_0x0017:
            r1 = 0
        L_0x0018:
            r3.a((boolean) r1, (java.lang.String) r4)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.o(java.lang.String):boolean");
    }

    public void p(String str) {
        IronLog ironLog = IronLog.API;
        ironLog.verbose("userId = " + str);
        this.o = str;
        on.U().z().a(new zb(ac.SET_USER_ID, IronSourceUtils.getJsonForUserId(false)));
        AdQualityBridge adQualityBridge = this.o0;
        if (adQualityBridge != null) {
            adQualityBridge.changeUserId(str);
        }
    }

    public String r() {
        return this.w;
    }

    public p(vf vfVar, vf.a aVar, jg jgVar, jf jfVar, fi.a aVar2) {
        this.a = getClass().getName();
        this.f4971b = "!SDK-VERSION-STRING!:com.ironsource:mediationsdk:​8.10.0";
        this.l = new Object();
        this.m = null;
        this.n = null;
        this.o = "";
        this.p = null;
        this.q = null;
        this.r = null;
        this.s = null;
        this.u = false;
        this.y = null;
        this.B = true;
        this.D = "sessionDepth";
        this.P = null;
        this.n0 = false;
        this.c = vfVar;
        this.d = aVar;
        this.e = jgVar;
        this.f = jfVar;
        this.g = aVar2;
        t();
        this.k = new AtomicBoolean();
        this.z = new HashSet();
        this.A = new HashSet();
        this.G = false;
        this.F = false;
        this.H = false;
        this.t = new AtomicBoolean(true);
        this.X = new AtomicBoolean(false);
        this.E = 0;
        this.I = false;
        this.J = false;
        this.K = false;
        this.L = false;
        this.w = IronSourceUtils.getSessionId();
        this.M = Boolean.FALSE;
        this.b0 = false;
        this.O = null;
        this.Q = null;
        this.V = null;
        this.W = null;
        this.R = null;
        this.Y = false;
        this.e0 = new ConcurrentHashMap<>();
        this.g0 = new ConcurrentHashMap<>();
        this.f0 = new ConcurrentHashMap<>();
        this.h0 = null;
        this.i0 = null;
        this.j0 = null;
        this.d0 = 1;
        this.k0 = new pc();
        hk hkVar = new hk();
        this.l0 = hkVar;
        this.m0 = new se(hkVar);
        this.p0 = new a();
        this.o0 = null;
        this.q0 = new ug.a();
        this.r0 = new ug.b();
    }

    private f a(List<NetworkSettings> list) {
        uj d2 = this.m.c().d();
        ta.a aVar = new ta.a("Mediation");
        if (d2.j()) {
            aVar.a("isOneFlow", 1);
        }
        return new f(list, d2, c.b(), this.q0, k(), l(), new ta.b(wj.i(), aVar));
    }

    private void d(Activity activity, String str) {
        try {
            InterstitialPlacement i2 = i(str);
            if (i2 == null) {
                i2 = f();
            }
            if (i2 == null) {
                this.h.log(IronSourceLogger.IronSourceTag.INTERNAL, "showProgrammaticInterstitial error: empty default placement in response", 3);
                ah.a().a(new IronSourceError(1020, "showProgrammaticInterstitial error: empty default placement in response"), (AdInfo) null);
                return;
            }
            if (activity != null) {
                e(activity);
            } else if (ContextProvider.getInstance().getCurrentActiveActivity() == null) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "Activity must be provided in showInterstitial when initializing SDK with context", 3);
                ah.a().a(new IronSourceError(510, "Activity must be provided in showInterstitial when initializing SDK with context"), (AdInfo) null);
                return;
            }
            this.S.a(activity, new Placement(i2));
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "showProgrammaticInterstitial()", e2);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:15:0x003d  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0041  */
    /* JADX WARNING: Removed duplicated region for block: B:26:0x006e  */
    /* JADX WARNING: Removed duplicated region for block: B:27:0x0072  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void e(android.app.Activity r7, java.lang.String r8) {
        /*
            r6 = this;
            r0 = 3
            r1 = 0
            com.ironsource.mediationsdk.model.Placement r8 = r6.l(r8)     // Catch:{ Exception -> 0x0029 }
            if (r8 != 0) goto L_0x000f
            com.ironsource.mediationsdk.model.Placement r8 = r6.g()     // Catch:{ Exception -> 0x000d }
            goto L_0x000f
        L_0x000d:
            r2 = move-exception
            goto L_0x002b
        L_0x000f:
            if (r8 != 0) goto L_0x003b
            java.lang.String r2 = "showProgrammaticRewardedVideo error: empty default placement in response"
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.h     // Catch:{ Exception -> 0x000d }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.INTERNAL     // Catch:{ Exception -> 0x000d }
            r3.log(r4, r2, r0)     // Catch:{ Exception -> 0x000d }
            com.ironsource.mediationsdk.logger.IronSourceError r3 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ Exception -> 0x000d }
            r4 = 1021(0x3fd, float:1.431E-42)
            r3.<init>(r4, r2)     // Catch:{ Exception -> 0x000d }
            com.ironsource.fr r2 = com.ironsource.fr.a()     // Catch:{ Exception -> 0x000d }
            r2.a((com.ironsource.mediationsdk.logger.IronSourceError) r3, (com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo) r1)     // Catch:{ Exception -> 0x000d }
            return
        L_0x0029:
            r2 = move-exception
            r8 = r1
        L_0x002b:
            com.ironsource.q9 r3 = com.ironsource.q9.d()
            r3.a((java.lang.Throwable) r2)
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r4 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r5 = "showProgrammaticRewardedVideo()"
            r3.logException(r4, r5, r2)
        L_0x003b:
            if (r7 == 0) goto L_0x0041
            r6.e((android.app.Activity) r7)
            goto L_0x0062
        L_0x0041:
            com.ironsource.environment.ContextProvider r2 = com.ironsource.environment.ContextProvider.getInstance()
            android.app.Activity r2 = r2.getCurrentActiveActivity()
            if (r2 != 0) goto L_0x0062
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "Activity must be provided in showRewardedVideo when initializing SDK with context"
            r7.log(r8, r2, r0)
            com.ironsource.fr r7 = com.ironsource.fr.a()
            java.lang.String r8 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r2, r8)
            r7.a((com.ironsource.mediationsdk.logger.IronSourceError) r8, (com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo) r1)
            return
        L_0x0062:
            com.ironsource.yr r2 = r6.T
            if (r2 == 0) goto L_0x0072
            boolean r3 = r6.Y
            if (r3 != 0) goto L_0x006e
            boolean r3 = r6.a0
            if (r3 == 0) goto L_0x0072
        L_0x006e:
            r2.a((android.app.Activity) r7, (com.ironsource.mediationsdk.model.Placement) r8)
            goto L_0x0091
        L_0x0072:
            com.ironsource.lg r2 = r6.Q
            if (r2 == 0) goto L_0x007a
            r2.a(r7, r8)
            goto L_0x0091
        L_0x007a:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r7 = r6.h
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r8 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API
            java.lang.String r2 = "showProgrammaticRewardedVideo - show called before init completed, managers not initiated yet"
            r7.log(r8, r2, r0)
            com.ironsource.mediationsdk.logger.IronSourceError r7 = new com.ironsource.mediationsdk.logger.IronSourceError
            r8 = 1023(0x3ff, float:1.434E-42)
            r7.<init>(r8, r2)
            com.ironsource.fr r8 = com.ironsource.fr.a()
            r8.a((com.ironsource.mediationsdk.logger.IronSourceError) r7, (com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo) r1)
        L_0x0091:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.e(android.app.Activity, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:20:0x00a2, code lost:
        return r9;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public com.ironsource.qt b(android.content.Context r7, java.lang.String r8, com.ironsource.mediationsdk.p.c r9) {
        /*
            r6 = this;
            java.lang.Object r0 = r6.l
            monitor-enter(r0)
            com.ironsource.qt r1 = r6.m     // Catch:{ all -> 0x000e }
            if (r1 == 0) goto L_0x0011
            com.ironsource.qt r7 = new com.ironsource.qt     // Catch:{ all -> 0x000e }
            r7.<init>(r1)     // Catch:{ all -> 0x000e }
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return r7
        L_0x000e:
            r7 = move-exception
            goto L_0x00a3
        L_0x0011:
            com.ironsource.qt r9 = r6.a((android.content.Context) r7, (java.lang.String) r8, (com.ironsource.mediationsdk.p.c) r9)     // Catch:{ all -> 0x000e }
            r1 = 1
            if (r9 == 0) goto L_0x001e
            boolean r2 = r9.p()     // Catch:{ all -> 0x000e }
            if (r2 != 0) goto L_0x0073
        L_0x001e:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r9 = com.ironsource.mediationsdk.logger.IronSourceLoggerManager.getLogger()     // Catch:{ all -> 0x000e }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r2 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.INTERNAL     // Catch:{ all -> 0x000e }
            java.lang.String r3 = "Null or invalid response. Trying to get cached response"
            r4 = 0
            r9.log(r2, r3, r4)     // Catch:{ all -> 0x000e }
            java.lang.String r9 = r6.k()     // Catch:{ all -> 0x000e }
            com.ironsource.qt r9 = r6.a((android.content.Context) r7, (java.lang.String) r9)     // Catch:{ all -> 0x000e }
            if (r9 == 0) goto L_0x0073
            java.lang.String r3 = r6.k()     // Catch:{ all -> 0x000e }
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildUsingCachedConfigurationError(r3, r8)     // Catch:{ all -> 0x000e }
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r3 = r6.h     // Catch:{ all -> 0x000e }
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ all -> 0x000e }
            r5.<init>()     // Catch:{ all -> 0x000e }
            java.lang.String r8 = r8.toString()     // Catch:{ all -> 0x000e }
            r5.append(r8)     // Catch:{ all -> 0x000e }
            java.lang.String r8 = ": "
            r5.append(r8)     // Catch:{ all -> 0x000e }
            java.lang.String r8 = r9.toString()     // Catch:{ all -> 0x000e }
            r5.append(r8)     // Catch:{ all -> 0x000e }
            java.lang.String r8 = r5.toString()     // Catch:{ all -> 0x000e }
            r3.log(r2, r8, r1)     // Catch:{ all -> 0x000e }
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r4)     // Catch:{ all -> 0x000e }
            com.ironsource.zb r2 = new com.ironsource.zb     // Catch:{ all -> 0x000e }
            com.ironsource.ac r3 = com.ironsource.ac.USING_CACHE_FOR_INIT_EVENT     // Catch:{ all -> 0x000e }
            r2.<init>((com.ironsource.ac) r3, (org.json.JSONObject) r8)     // Catch:{ all -> 0x000e }
            com.ironsource.fg r8 = com.ironsource.on.U()     // Catch:{ all -> 0x000e }
            com.ironsource.u3 r8 = r8.z()     // Catch:{ all -> 0x000e }
            r8.a((com.ironsource.zb) r2)     // Catch:{ all -> 0x000e }
        L_0x0073:
            if (r9 == 0) goto L_0x00a1
            r6.m = r9     // Catch:{ all -> 0x000e }
            java.lang.String r8 = r9.toString()     // Catch:{ all -> 0x000e }
            com.ironsource.mediationsdk.utils.IronSourceUtils.saveLastResponse(r7, r8)     // Catch:{ all -> 0x000e }
            com.ironsource.qt r8 = r6.m     // Catch:{ all -> 0x000e }
            r6.b((com.ironsource.qt) r8, (android.content.Context) r7)     // Catch:{ all -> 0x000e }
            com.ironsource.wj r7 = com.ironsource.wj.i()     // Catch:{ all -> 0x000e }
            r7.c((boolean) r1)     // Catch:{ all -> 0x000e }
            com.ironsource.ds r7 = com.ironsource.ds.i()     // Catch:{ all -> 0x000e }
            r7.c((boolean) r1)     // Catch:{ all -> 0x000e }
            com.ironsource.kq r7 = com.ironsource.kq.P     // Catch:{ all -> 0x000e }
            r7.c((boolean) r1)     // Catch:{ all -> 0x000e }
            com.ironsource.fg r7 = com.ironsource.on.U()     // Catch:{ all -> 0x000e }
            com.ironsource.u3 r7 = r7.z()     // Catch:{ all -> 0x000e }
            r7.c((boolean) r1)     // Catch:{ all -> 0x000e }
        L_0x00a1:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            return r9
        L_0x00a3:
            monitor-exit(r0)     // Catch:{ all -> 0x000e }
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.b(android.content.Context, java.lang.String, com.ironsource.mediationsdk.p$c):com.ironsource.qt");
    }

    public void c(Activity activity, String str) {
        String OooO00o = OooOOO0.OooO00o("showInterstitial(", str, ")");
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, OooO00o, 1);
        try {
            if (this.G) {
                this.h.log(ironSourceTag, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead", 3);
                ah.a().a(new IronSourceError(510, "Interstitial was initialized in demand only mode. Use showISDemandOnlyInterstitial instead"), (AdInfo) null);
            } else if (!B()) {
                ah.a().a(ErrorBuilder.buildInitFailedError("showInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"), (AdInfo) null);
            } else {
                d(activity, str);
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            this.h.logException(IronSourceLogger.IronSourceTag.API, OooO00o, e2);
            ah.a().a(new IronSourceError(510, e2.getMessage()), (AdInfo) null);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:81:0x01c3, code lost:
        return null;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized com.ironsource.mediationsdk.logger.IronSourceError a(android.content.Context r9, java.lang.String r10, boolean r11, com.ironsource.mediationsdk.sdk.InitializationListener r12, com.ironsource.gp r13, com.ironsource.mediationsdk.IronSource.AD_UNIT... r14) {
        /*
            r8 = this;
            monitor-enter(r8)
            com.ironsource.mediationsdk.logger.IronLog r0 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0020 }
            java.lang.String r1 = "GitHash: 7a75ab7"
            r0.verbose(r1)     // Catch:{ all -> 0x0020 }
            java.lang.String r0 = "Init Failed - provided context is null"
            boolean r0 = com.ironsource.mk.a((java.lang.Object) r9, (java.lang.String) r0)     // Catch:{ all -> 0x0020 }
            if (r0 != 0) goto L_0x0023
            java.lang.String r9 = "Provided context is null"
            r8.d((java.lang.String) r9)     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "Provided context is null"
            r11 = 2000(0x7d0, float:2.803E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x0020:
            r9 = move-exception
            goto L_0x022c
        L_0x0023:
            com.ironsource.fi$a r0 = r8.g     // Catch:{ all -> 0x0020 }
            r0.a(r9)     // Catch:{ all -> 0x0020 }
            boolean r2 = r9 instanceof android.app.Activity     // Catch:{ all -> 0x0020 }
            if (r2 == 0) goto L_0x0032
            r0 = r9
            android.app.Activity r0 = (android.app.Activity) r0     // Catch:{ all -> 0x0020 }
            r8.e((android.app.Activity) r0)     // Catch:{ all -> 0x0020 }
        L_0x0032:
            if (r12 == 0) goto L_0x0036
            r8.V = r12     // Catch:{ all -> 0x0020 }
        L_0x0036:
            java.util.concurrent.atomic.AtomicBoolean r12 = r8.t     // Catch:{ all -> 0x0020 }
            r0 = 0
            r1 = 1
            if (r12 == 0) goto L_0x01c4
            boolean r12 = r12.compareAndSet(r1, r0)     // Catch:{ all -> 0x0020 }
            if (r12 == 0) goto L_0x01c4
            com.ironsource.et r12 = com.ironsource.et.a     // Catch:{ all -> 0x0020 }
            if (r13 != 0) goto L_0x0048
            r3 = r1
            goto L_0x0049
        L_0x0048:
            r3 = r0
        L_0x0049:
            r12.a((boolean) r3)     // Catch:{ all -> 0x0020 }
            if (r14 == 0) goto L_0x0051
            int r12 = r14.length     // Catch:{ all -> 0x0020 }
            if (r12 != 0) goto L_0x006e
        L_0x0051:
            if (r13 != 0) goto L_0x006e
            com.ironsource.mediationsdk.IronSource$AD_UNIT[] r12 = com.ironsource.mediationsdk.IronSource.AD_UNIT.values()     // Catch:{ all -> 0x0020 }
            int r3 = r12.length     // Catch:{ all -> 0x0020 }
            r4 = r0
        L_0x0059:
            if (r4 >= r3) goto L_0x0065
            r5 = r12[r4]     // Catch:{ all -> 0x0020 }
            java.util.Set<com.ironsource.mediationsdk.IronSource$AD_UNIT> r6 = r8.z     // Catch:{ all -> 0x0020 }
            r6.add(r5)     // Catch:{ all -> 0x0020 }
            int r4 = r4 + 1
            goto L_0x0059
        L_0x0065:
            r8.I = r1     // Catch:{ all -> 0x0020 }
            r8.J = r1     // Catch:{ all -> 0x0020 }
            r8.K = r1     // Catch:{ all -> 0x0020 }
            r8.L = r1     // Catch:{ all -> 0x0020 }
            goto L_0x00a9
        L_0x006e:
            int r12 = r14.length     // Catch:{ all -> 0x0020 }
            r3 = r0
        L_0x0070:
            if (r3 >= r12) goto L_0x00a9
            r4 = r14[r3]     // Catch:{ all -> 0x0020 }
            java.util.Set<com.ironsource.mediationsdk.IronSource$AD_UNIT> r5 = r8.z     // Catch:{ all -> 0x0020 }
            r5.add(r4)     // Catch:{ all -> 0x0020 }
            java.util.Set<com.ironsource.mediationsdk.IronSource$AD_UNIT> r5 = r8.A     // Catch:{ all -> 0x0020 }
            r5.add(r4)     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ all -> 0x0020 }
            boolean r5 = r4.equals(r5)     // Catch:{ all -> 0x0020 }
            if (r5 == 0) goto L_0x0088
            r8.J = r1     // Catch:{ all -> 0x0020 }
        L_0x0088:
            com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x0020 }
            boolean r5 = r4.equals(r5)     // Catch:{ all -> 0x0020 }
            if (r5 == 0) goto L_0x0092
            r8.K = r1     // Catch:{ all -> 0x0020 }
        L_0x0092:
            com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.NATIVE_AD     // Catch:{ all -> 0x0020 }
            boolean r5 = r4.equals(r5)     // Catch:{ all -> 0x0020 }
            if (r5 == 0) goto L_0x009c
            r8.L = r1     // Catch:{ all -> 0x0020 }
        L_0x009c:
            com.ironsource.mediationsdk.IronSource$AD_UNIT r5 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x0020 }
            boolean r4 = r4.equals(r5)     // Catch:{ all -> 0x0020 }
            if (r4 == 0) goto L_0x00a6
            r8.I = r1     // Catch:{ all -> 0x0020 }
        L_0x00a6:
            int r3 = r3 + 1
            goto L_0x0070
        L_0x00a9:
            com.ironsource.mediationsdk.logger.IronLog r12 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0020 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0020 }
            r3.<init>()     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = "init(appKey:"
            r3.append(r4)     // Catch:{ all -> 0x0020 }
            r3.append(r10)     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = ")"
            r3.append(r4)     // Catch:{ all -> 0x0020 }
            java.lang.String r3 = r3.toString()     // Catch:{ all -> 0x0020 }
            r12.info(r3)     // Catch:{ all -> 0x0020 }
            com.ironsource.t8 r12 = r8.r(r10)     // Catch:{ all -> 0x0020 }
            boolean r3 = r12.b()     // Catch:{ all -> 0x0020 }
            if (r3 == 0) goto L_0x00d0
            r8.n = r10     // Catch:{ all -> 0x0020 }
        L_0x00d0:
            java.lang.String r10 = r8.n     // Catch:{ all -> 0x0020 }
            com.ironsource.qt r10 = r8.a((android.content.Context) r9, (java.lang.String) r10)     // Catch:{ all -> 0x0020 }
            if (r10 == 0) goto L_0x00ef
            com.ironsource.mediationsdk.logger.IronLog r3 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0020 }
            java.lang.String r4 = "init cache exists"
            r3.verbose(r4)     // Catch:{ all -> 0x0020 }
            com.ironsource.u8 r10 = r10.c()     // Catch:{ all -> 0x0020 }
            com.ironsource.z3 r10 = r10.b()     // Catch:{ all -> 0x0020 }
            com.ironsource.j4 r10 = r10.f()     // Catch:{ all -> 0x0020 }
            r8.a((com.ironsource.j4) r10)     // Catch:{ all -> 0x0020 }
            goto L_0x00f6
        L_0x00ef:
            com.ironsource.mediationsdk.logger.IronLog r10 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL     // Catch:{ all -> 0x0020 }
            java.lang.String r3 = "init cache does not exist"
            r10.verbose(r3)     // Catch:{ all -> 0x0020 }
        L_0x00f6:
            com.ironsource.environment.ContextProvider r10 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ all -> 0x0020 }
            android.content.Context r3 = r9.getApplicationContext()     // Catch:{ all -> 0x0020 }
            r10.updateAppContext(r3)     // Catch:{ all -> 0x0020 }
            com.ironsource.vf$a r10 = r8.d     // Catch:{ all -> 0x0020 }
            android.content.Context r3 = r9.getApplicationContext()     // Catch:{ all -> 0x0020 }
            java.util.concurrent.TimeUnit r4 = java.util.concurrent.TimeUnit.HOURS     // Catch:{ all -> 0x0020 }
            com.ironsource.xa r5 = com.ironsource.xa.a     // Catch:{ all -> 0x0020 }
            int r5 = r5.d()     // Catch:{ all -> 0x0020 }
            long r5 = (long) r5     // Catch:{ all -> 0x0020 }
            long r4 = r4.toMillis(r5)     // Catch:{ all -> 0x0020 }
            r10.a(r3, r4)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r10 = r8.l0     // Catch:{ all -> 0x0020 }
            java.lang.String r3 = com.unity3d.mediation.LevelPlay.getSdkVersion()     // Catch:{ all -> 0x0020 }
            r10.g(r3)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r10 = r8.l0     // Catch:{ all -> 0x0020 }
            com.ironsource.og r3 = com.ironsource.ng.a()     // Catch:{ all -> 0x0020 }
            r10.a((com.ironsource.og) r3)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r10 = r8.l0     // Catch:{ all -> 0x0020 }
            boolean r3 = com.ironsource.mediationsdk.utils.IronSourceUtils.isGooglePlayInstalled(r9)     // Catch:{ all -> 0x0020 }
            r10.b((boolean) r3)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r10 = r8.l0     // Catch:{ all -> 0x0020 }
            int r3 = com.ironsource.i1.a()     // Catch:{ all -> 0x0020 }
            r10.a((int) r3)     // Catch:{ all -> 0x0020 }
            r8.T()     // Catch:{ all -> 0x0020 }
            r8.c((android.content.Context) r9)     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = r8.n     // Catch:{ all -> 0x0020 }
            r7 = 0
            if (r10 != 0) goto L_0x017a
            com.ironsource.mediationsdk.s r9 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x0020 }
            r9.f()     // Catch:{ all -> 0x0020 }
            java.util.Set<com.ironsource.mediationsdk.IronSource$AD_UNIT> r9 = r8.z     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r10 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x0020 }
            boolean r9 = r9.contains(r10)     // Catch:{ all -> 0x0020 }
            if (r9 == 0) goto L_0x015e
            com.ironsource.fr r9 = com.ironsource.fr.a()     // Catch:{ all -> 0x0020 }
            r9.a((boolean) r0, (com.ironsource.mediationsdk.adunit.adapter.utility.AdInfo) r7)     // Catch:{ all -> 0x0020 }
        L_0x015e:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r9 = com.ironsource.mediationsdk.logger.IronSourceLoggerManager.getLogger()     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r10 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceError r11 = r12.a()     // Catch:{ all -> 0x0020 }
            java.lang.String r11 = r11.toString()     // Catch:{ all -> 0x0020 }
            r9.log(r10, r11, r1)     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "App key is null"
            r11 = 2010(0x7da, float:2.817E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x017a:
            com.ironsource.hk r10 = r8.l0     // Catch:{ all -> 0x0020 }
            r10.a((android.content.Context) r9)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r9 = r8.l0     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = r8.n     // Catch:{ all -> 0x0020 }
            r9.c((java.lang.String) r10)     // Catch:{ all -> 0x0020 }
            com.ironsource.hk r9 = r8.l0     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = r8.w     // Catch:{ all -> 0x0020 }
            r9.h(r10)     // Catch:{ all -> 0x0020 }
            boolean r9 = r8.B     // Catch:{ all -> 0x0020 }
            if (r9 == 0) goto L_0x01c2
            org.json.JSONObject r5 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r11)     // Catch:{ all -> 0x0020 }
            if (r14 == 0) goto L_0x01b0
            int r9 = r14.length     // Catch:{ all -> 0x0020 }
            r10 = r0
        L_0x0199:
            if (r10 >= r9) goto L_0x01b0
            r12 = r14[r10]     // Catch:{ all -> 0x0020 }
            java.lang.String r12 = r12.toString()     // Catch:{ Exception -> 0x01a5 }
            r5.put(r12, r1)     // Catch:{ Exception -> 0x01a5 }
            goto L_0x01ad
        L_0x01a5:
            r12 = move-exception
            com.ironsource.q9 r3 = com.ironsource.q9.d()     // Catch:{ all -> 0x0020 }
            r3.a((java.lang.Throwable) r12)     // Catch:{ all -> 0x0020 }
        L_0x01ad:
            int r10 = r10 + 1
            goto L_0x0199
        L_0x01b0:
            int r9 = r8.E     // Catch:{ all -> 0x0020 }
            int r4 = r9 + 1
            r8.E = r4     // Catch:{ all -> 0x0020 }
            if (r13 == 0) goto L_0x01ba
            r6 = r1
            goto L_0x01bb
        L_0x01ba:
            r6 = r0
        L_0x01bb:
            r1 = r8
            r3 = r11
            r1.a((boolean) r2, (boolean) r3, (int) r4, (org.json.JSONObject) r5, (boolean) r6)     // Catch:{ all -> 0x0020 }
            r8.B = r0     // Catch:{ all -> 0x0020 }
        L_0x01c2:
            monitor-exit(r8)
            return r7
        L_0x01c4:
            if (r14 == 0) goto L_0x01d8
            if (r13 == 0) goto L_0x01c9
            r0 = r1
        L_0x01c9:
            r8.a((boolean) r2, (boolean) r11, (boolean) r0, (com.ironsource.mediationsdk.IronSource.AD_UNIT[]) r14)     // Catch:{ all -> 0x0020 }
            boolean r9 = r8.A()     // Catch:{ all -> 0x0020 }
            if (r9 == 0) goto L_0x01e2
            if (r11 != 0) goto L_0x01e2
            r8.R()     // Catch:{ all -> 0x0020 }
            goto L_0x01e2
        L_0x01d8:
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r9 = r8.h     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r10 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0020 }
            java.lang.String r11 = "Multiple calls to init without ad units are not allowed"
            r12 = 3
            r9.log(r10, r11, r12)     // Catch:{ all -> 0x0020 }
        L_0x01e2:
            com.ironsource.et r9 = com.ironsource.et.a     // Catch:{ all -> 0x0020 }
            com.ironsource.dt r9 = r9.b()     // Catch:{ all -> 0x0020 }
            boolean r10 = r8.A()     // Catch:{ all -> 0x0020 }
            if (r10 == 0) goto L_0x01fe
            com.ironsource.qt r9 = r8.m     // Catch:{ all -> 0x0020 }
            r8.a((com.ironsource.qt) r9)     // Catch:{ all -> 0x0020 }
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "Already finished init"
            r11 = 2040(0x7f8, float:2.859E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x01fe:
            com.ironsource.dt r10 = com.ironsource.dt.INIT_FAILED     // Catch:{ all -> 0x0020 }
            if (r9 != r10) goto L_0x020d
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "Legacy init failed"
            r11 = 2060(0x80c, float:2.887E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x020d:
            com.ironsource.dt r10 = com.ironsource.dt.NOT_INIT     // Catch:{ all -> 0x0020 }
            if (r9 == r10) goto L_0x0221
            if (r13 == 0) goto L_0x0216
            r8.a((com.ironsource.gp) r13)     // Catch:{ all -> 0x0020 }
        L_0x0216:
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "Old Api init in progress"
            r11 = 2030(0x7ee, float:2.845E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x0221:
            com.ironsource.mediationsdk.logger.IronSourceError r9 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0020 }
            java.lang.String r10 = "Already called new init"
            r11 = 2020(0x7e4, float:2.83E-42)
            r9.<init>(r11, r10)     // Catch:{ all -> 0x0020 }
            monitor-exit(r8)
            return r9
        L_0x022c:
            monitor-exit(r8)
            throw r9
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(android.content.Context, java.lang.String, boolean, com.ironsource.mediationsdk.sdk.InitializationListener, com.ironsource.gp, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):com.ironsource.mediationsdk.logger.IronSourceError");
    }

    public String b() {
        String str;
        if (!this.L) {
            str = "init() must be called first";
        } else {
            s c2 = s.c();
            int i2 = b.f4972b[c2.a().ordinal()];
            if (i2 != 1) {
                if (i2 != 2) {
                    str = "";
                } else if (!c2.d()) {
                    str = "init() not finished yet";
                }
            }
            str = "init() had failed";
        }
        return (G() || !str.isEmpty()) ? str : "No Native Ad configurations found";
    }

    public void d(String str) {
        try {
            IronSourceLoggerManager ironSourceLoggerManager = this.h;
            IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
            ironSourceLoggerManager.log(ironSourceTag, "onInitFailed(reason:" + str + ")", 1);
            IronSourceUtils.sendAutomationLog("Mediation init failed");
            if (this.i != null) {
                for (IronSource.AD_UNIT a2 : this.z) {
                    a(a2, true);
                }
            }
            gp o2 = o();
            if (o2 != null) {
                o2.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_FAILED, "Legacy init failed"));
            }
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
    }

    public synchronized boolean e(String str) {
        f fVar;
        fVar = this.h0;
        return fVar != null && fVar.b(str);
    }

    @Nullable
    private IronSourceError a(s.d dVar) {
        if (!this.K) {
            return new IronSourceError(510, "ironSource SDK was not initialized");
        }
        if (!this.H) {
            return new IronSourceError(510, "ironSource SDK was not initialized using Demand Only mode");
        }
        if (dVar == s.d.INIT_FAILED) {
            return new IronSourceError(510, "ironSource initialization failed");
        }
        if (dVar != s.d.INIT_IN_PROGRESS || !s.c().d()) {
            return null;
        }
        return new IronSourceError(510, "ironSource initialization in progress");
    }

    private boolean d(qt qtVar) {
        com.ironsource.mediationsdk.adquality.a a2 = qtVar.c().a();
        return this.o0 == null && a2 != null && a2.b() && AdQualityBridge.adQualityAvailable();
    }

    public void b(Activity activity) {
        IronLog ironLog = IronLog.API;
        ironLog.info("onResume()");
        try {
            if (FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                ironLog.info("onResume() is disabled");
            } else {
                ContextProvider.getInstance().onResume(activity);
            }
        } catch (Throwable th) {
            this.h.logException(IronSourceLogger.IronSourceTag.API, "onResume()", th);
            q9.d().a(th);
        }
    }

    public qq.b a(InterstitialPlacement interstitialPlacement) {
        return this.e.a(ContextProvider.getInstance().getApplicationContext(), interstitialPlacement, IronSource.AD_UNIT.INTERSTITIAL);
    }

    public synchronized void b(Activity activity, String str) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.r0.a(str));
    }

    public qq.b a(Placement placement) {
        return this.e.a(ContextProvider.getInstance().getApplicationContext(), placement, IronSource.AD_UNIT.REWARDED_VIDEO);
    }

    public synchronized void b(Activity activity, String str, String str2) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).a(true).a(str2).b(), this.q0.a(str));
    }

    public qt a(Context context, String str) {
        if (aj.a(context)) {
            f8 c2 = aj.c(context);
            String d2 = c2.d();
            String f2 = c2.f();
            String e2 = c2.e();
            if (d2.equals(str)) {
                qt qtVar = new qt(context, d2, f2, e2);
                qtVar.a(qt.a.CACHE);
                return qtVar;
            }
        }
        return null;
    }

    public void b(@NotNull Context context) {
        ev evVar = ev.a;
        evVar.b();
        if (!A()) {
            evVar.a((int) IronSourceConstants.errorCode_TEST_SUITE_SDK_NOT_INITIALIZED);
            IronLog.API.error("TestSuite cannot be launched, SDK not initialized");
        } else if (!c(this.m)) {
            evVar.a((int) IronSourceConstants.errorCode_TEST_SUITE_DISABLED);
            IronLog.API.error("TestSuite cannot be launched, Please contact your account manager to enable it");
        } else if (!IronSourceUtils.isNetworkConnected(context)) {
            evVar.a((int) IronSourceConstants.errorCode_TEST_SUITE_NO_NETWORK_CONNECTIVITY);
            IronLog.API.error("TestSuite cannot be launched, No network connectivity");
        } else {
            pj pjVar = this.S;
            if (pjVar != null) {
                pjVar.J();
            }
            yr yrVar = this.T;
            if (yrVar != null) {
                yrVar.J();
            }
            g6 g6Var = this.U;
            if (g6Var != null) {
                g6Var.J();
                this.U.T();
            }
            new fv().a(context, k(), this.m.i(), LevelPlay.getSdkVersion(), this.m.c().g().b(), d(), this.Y);
            this.n0 = true;
            evVar.c();
        }
    }

    private qt a(Context context, String str, c cVar) {
        qt qtVar = null;
        if (!IronSourceUtils.isNetworkConnected(context)) {
            return null;
        }
        try {
            String advertiserId = getAdvertiserId(context);
            if (TextUtils.isEmpty(advertiserId)) {
                advertiserId = this.c.M(context);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "using custom identifier", 1);
            }
            String str2 = advertiserId;
            IronSourceSegment ironSourceSegment = this.C;
            String sendPostRequest = HttpFunctions.sendPostRequest(ServerURL.buildInitURL(context, k(), str, str2, n(), this.Y, ironSourceSegment != null ? ironSourceSegment.getSegmentData() : null, z()), yi.a().toString(), cVar);
            if (sendPostRequest == null) {
                IronLog.INTERNAL.warning("serverResponseString is null");
                return null;
            }
            if (IronSourceUtils.isEncryptedResponse()) {
                IronLog ironLog = IronLog.INTERNAL;
                ironLog.verbose("encrypt");
                JSONObject jSONObject = new JSONObject(sendPostRequest);
                String optString = jSONObject.optString(qt.n, (String) null);
                if (TextUtils.isEmpty(optString)) {
                    ironLog.warning("encryptedResponse is empty - return null");
                    return null;
                }
                sendPostRequest = a(optString, Boolean.valueOf(jSONObject.optBoolean("compression", false)));
                if (TextUtils.isEmpty(sendPostRequest)) {
                    ironLog.warning("encoded response invalid - return null");
                    S();
                    return null;
                }
            }
            qt qtVar2 = new qt(context, k(), str, sendPostRequest);
            try {
                qtVar2.a(qt.a.SERVER);
                if (qtVar2.p()) {
                    return qtVar2;
                }
                IronLog.INTERNAL.warning("response invalid - return null");
                return null;
            } catch (Exception e2) {
                e = e2;
                qtVar = qtVar2;
                q9.d().a((Throwable) e);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.warning("exception = " + e);
                return qtVar;
            }
        } catch (Exception e3) {
            e = e3;
            q9.d().a((Throwable) e);
            IronLog ironLog22 = IronLog.INTERNAL;
            ironLog22.warning("exception = " + e);
            return qtVar;
        }
    }

    private void b(ac acVar, JSONObject jSONObject) {
        ds.i().a(new zb(acVar, jSONObject));
    }

    public synchronized boolean f(String str) {
        k kVar;
        kVar = this.i0;
        return kVar != null && kVar.a(str);
    }

    private void b(IronSource.AD_UNIT ad_unit) {
        int i2 = b.a[ad_unit.ordinal()];
        if (i2 == 1) {
            d0();
        } else if (i2 == 2) {
            Z();
        } else if (i2 == 3) {
            U();
        }
    }

    private void c(Context context) {
        AtomicBoolean atomicBoolean = this.k;
        if (atomicBoolean != null && atomicBoolean.compareAndSet(false, true)) {
            wu.a().a(new le(context));
            on.U().z().a(context, this.C);
            wj.i().a(context, this.C);
            ds.i().a(context, this.C);
            kq.P.a(context, this.C);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:14:0x003c, code lost:
        r3 = r3.c().b().k();
     */
    @org.jetbrains.annotations.Nullable
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String a(@org.jetbrains.annotations.NotNull android.content.Context r7) {
        /*
            r6 = this;
            com.ironsource.ta r0 = r6.h()
            r1 = 0
            com.ironsource.et r2 = com.ironsource.et.a     // Catch:{ Exception -> 0x0089 }
            com.ironsource.dt r2 = r2.a()     // Catch:{ Exception -> 0x0089 }
            com.ironsource.ac r3 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_IN_INIT_STATUS     // Catch:{ Exception -> 0x0086 }
            r0.a((com.ironsource.ac) r3, (com.ironsource.dt) r2)     // Catch:{ Exception -> 0x0086 }
            if (r7 != 0) goto L_0x001f
            com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ Exception -> 0x0086 }
            java.lang.String r3 = "bidding data cannot be retrieved, context required"
            r7.error(r3)     // Catch:{ Exception -> 0x0086 }
            com.ironsource.ac r7 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_WITHOUT_CONTEXT     // Catch:{ Exception -> 0x0086 }
            r0.a((com.ironsource.ac) r7, (com.ironsource.dt) r1)     // Catch:{ Exception -> 0x0086 }
            return r1
        L_0x001f:
            com.ironsource.dt r3 = com.ironsource.dt.NOT_INIT     // Catch:{ Exception -> 0x0086 }
            if (r2 != r3) goto L_0x0030
            com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ Exception -> 0x0086 }
            java.lang.String r3 = "bidding data cannot be retrieved, SDK not initialized"
            r7.error(r3)     // Catch:{ Exception -> 0x0086 }
            com.ironsource.ac r7 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_NO_INIT_RETURNED_NULL     // Catch:{ Exception -> 0x0086 }
            r0.a((com.ironsource.ac) r7, (com.ironsource.dt) r1)     // Catch:{ Exception -> 0x0086 }
            return r1
        L_0x0030:
            com.ironsource.mediationsdk.s r3 = com.ironsource.mediationsdk.s.c()     // Catch:{ Exception -> 0x0086 }
            r3.g()     // Catch:{ Exception -> 0x0086 }
            com.ironsource.qt r3 = r6.m     // Catch:{ Exception -> 0x0086 }
            r4 = 1
            if (r3 == 0) goto L_0x004f
            com.ironsource.u8 r3 = r3.c()     // Catch:{ Exception -> 0x0086 }
            com.ironsource.z3 r3 = r3.b()     // Catch:{ Exception -> 0x0086 }
            com.ironsource.jw r3 = r3.k()     // Catch:{ Exception -> 0x0086 }
            if (r3 == 0) goto L_0x004f
            boolean r3 = r3.e()     // Catch:{ Exception -> 0x0086 }
            goto L_0x0050
        L_0x004f:
            r3 = r4
        L_0x0050:
            com.ironsource.hk r5 = r6.l0     // Catch:{ Exception -> 0x0086 }
            r5.b((android.content.Context) r7)     // Catch:{ Exception -> 0x0086 }
            com.ironsource.iw r5 = new com.ironsource.iw     // Catch:{ Exception -> 0x0086 }
            r5.<init>()     // Catch:{ Exception -> 0x0086 }
            org.json.JSONObject r7 = r5.a((android.content.Context) r7)     // Catch:{ Exception -> 0x0086 }
            com.ironsource.mediationsdk.d r5 = com.ironsource.mediationsdk.d.b()     // Catch:{ Exception -> 0x0086 }
            r5.a((org.json.JSONObject) r7, (boolean) r4)     // Catch:{ Exception -> 0x0086 }
            if (r3 == 0) goto L_0x0071
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = com.ironsource.mediationsdk.utils.IronSourceAES.compressAndEncrypt(r7)     // Catch:{ Exception -> 0x0086 }
        L_0x006f:
            r1 = r7
            goto L_0x007a
        L_0x0071:
            java.lang.String r7 = r7.toString()     // Catch:{ Exception -> 0x0086 }
            java.lang.String r7 = com.ironsource.mediationsdk.utils.IronSourceAES.encrypt(r7)     // Catch:{ Exception -> 0x0086 }
            goto L_0x006f
        L_0x007a:
            boolean r7 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x0086 }
            if (r7 == 0) goto L_0x0091
            com.ironsource.ac r7 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_RETURNED_NULL     // Catch:{ Exception -> 0x0086 }
            r0.a((com.ironsource.ac) r7, (com.ironsource.dt) r2)     // Catch:{ Exception -> 0x0086 }
            goto L_0x0091
        L_0x0086:
            r7 = r1
            r1 = r2
            goto L_0x008a
        L_0x0089:
            r7 = r1
        L_0x008a:
            com.ironsource.ac r2 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_ENRICH_TOKEN_ERROR
            r0.a((com.ironsource.ac) r2, (com.ironsource.dt) r1)
            r2 = r1
            r1 = r7
        L_0x0091:
            com.ironsource.ac r7 = com.ironsource.ac.TROUBLESHOOTING_DO_GET_BIDDING_DATA_CALLED_TOKEN_RETURNED
            r0.a((com.ironsource.ac) r7, (com.ironsource.dt) r2)
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(android.content.Context):java.lang.String");
    }

    public String a(String str, qq.b bVar) {
        if (bVar == null) {
            return null;
        }
        int i2 = b.c[bVar.ordinal()];
        if (i2 == 1 || i2 == 2 || i2 == 3) {
            return OooOOO0.OooO00o("placement ", str, " is capped");
        }
        return null;
    }

    public void b(IronSourceBannerLayout ironSourceBannerLayout) {
        a(ironSourceBannerLayout, "");
    }

    public void c(String str) {
        this.h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            com.ironsource.mediationsdk.demandOnly.c cVar = this.j0;
            if (cVar != null) {
                cVar.a(str);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "destroyISDemandOnlyBanner()", th);
        }
    }

    private void c(boolean z2) {
        hk hkVar;
        us usVar;
        if (z2) {
            hkVar = this.l0;
            usVar = us.EXTERNAL_MEDIATION_INIT;
        } else {
            hkVar = this.l0;
            usVar = us.LEVEL_PLAY_INIT;
        }
        hkVar.a(usVar);
    }

    public void b(@NotNull ImpressionDataListener impressionDataListener) {
        if (mk.a((Object) impressionDataListener, "addImpressionDataListener - listener is null")) {
            xk.b().a(impressionDataListener);
            lg lgVar = this.Q;
            if (lgVar != null) {
                lgVar.b(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.b(impressionDataListener);
            }
            IronLog.API.info("add impression data listener to ".concat(impressionDataListener.getClass().getSimpleName()));
        }
    }

    private void b(qt qtVar) {
        this.j.setDebugLevel(qtVar.c().b().h().b());
        this.h.setLoggerDebugLevel("console", qtVar.c().b().h().a());
    }

    private boolean c(qt qtVar) {
        return qtVar != null && qtVar.o();
    }

    public void b(qt qtVar, Context context) {
        b(qtVar);
        a(qtVar, context);
    }

    public void b(String str) {
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "showDemandOnlyInterstitial() instanceId=" + str, 1);
        ISDemandOnlyInterstitialListener a2 = this.q0.a(str);
        try {
            if (!this.G) {
                IronLog.API.error("Interstitial was initialized in mediation mode. Use showInterstitial instead");
                a2.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was initialized in mediation mode. Use showInterstitial instead"));
                return;
            }
            f fVar = this.h0;
            if (fVar == null) {
                IronLog.API.error("Interstitial was not initiated");
                a2.onInterstitialAdShowFailed(str, new IronSourceError(IronSourceError.ERROR_CODE_INIT_FAILED, "Interstitial was not initiated"));
                return;
            }
            fVar.a(str);
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.API.error(e2.getMessage());
            if (a2 != null) {
                a2.onInterstitialAdShowFailed(str, ErrorBuilder.buildInitFailedError("showISDemandOnlyInterstitial can't be called before the Interstitial ad unit initialization completed successfully", "Interstitial"));
            }
        }
    }

    public void b(@NotNull String str, @NotNull JSONObject jSONObject) {
        c.b().b(new v(str, jSONObject));
    }

    private String a(String str, Boolean bool) {
        return bool.booleanValue() ? IronSourceAES.decryptAndDecompress(mb.b().c(), str) : IronSourceAES.decode(mb.b().c(), str);
    }

    private synchronized void b(boolean z2) {
        this.u = z2;
    }

    private boolean b(h.b bVar) {
        synchronized (this.f0) {
            try {
                if (this.j0 != null) {
                    return false;
                }
                this.f0.put(bVar.c(), bVar);
                return true;
            } catch (Throwable th) {
                throw th;
            }
        }
    }

    public HashSet<String> a(String str, String str2) {
        qt qtVar = this.m;
        return qtVar == null ? new HashSet<>() : qtVar.k().a(str, str2);
    }

    private boolean b(List<IronSource.AD_UNIT> list, boolean z2, u8 u8Var) {
        IronLog.INTERNAL.verbose();
        try {
            this.j.a(u8Var.b().h().d());
            this.v = list;
            b(true);
            this.h.log(IronSourceLogger.IronSourceTag.API, "onInitSuccess()", 1);
            IronSourceUtils.sendAutomationLog("init success");
            if (z2) {
                JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(false);
                try {
                    mediationAdditionalData.put("revived", true);
                } catch (JSONException e2) {
                    q9.d().a((Throwable) e2);
                    IronLog.INTERNAL.error(e2.toString());
                }
                on.U().z().a(new zb(ac.FIRST_INSTANCE_RESULT, mediationAdditionalData));
            }
            int b2 = u8Var.b().f().b();
            if (b2 >= 0) {
                b9 b9Var = new b9();
                b9Var.a(b2);
                b9Var.a(b2, this.m.k().d());
            }
            wj.i().h();
            ds.i().h();
            on.U().z().h();
            c.b().b(k(), l());
            for (IronSource.AD_UNIT ad_unit : IronSource.AD_UNIT.values()) {
                if (this.z.contains(ad_unit)) {
                    if (list.contains(ad_unit)) {
                        b(ad_unit);
                    } else {
                        a(ad_unit, false);
                    }
                }
            }
            R();
            gp o2 = o();
            if (o2 != null) {
                o2.a(this.m);
            }
            return true;
        } catch (Exception e3) {
            q9.d().a((Throwable) e3);
            IronLog.INTERNAL.error(e3.toString());
            gp o3 = o();
            if (o3 != null) {
                o3.onInitFailed(new IronSourceError(IronSourceError.ERROR_LEGACY_INIT_POST_FAILED, "onInitSuccess() had failed"));
            }
            return false;
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:24:0x004a A[Catch:{ all -> 0x000d }] */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00a2 A[Catch:{ all -> 0x000d }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized java.util.List<com.ironsource.mediationsdk.IronSource.AD_UNIT> a(android.content.Context r5, java.lang.String r6, boolean r7, com.ironsource.mediationsdk.IronSource.AD_UNIT... r8) {
        /*
            r4 = this;
            monitor-enter(r4)
            java.util.ArrayList r6 = new java.util.ArrayList     // Catch:{ all -> 0x000d }
            r6.<init>()     // Catch:{ all -> 0x000d }
            r0 = 1
            if (r8 == 0) goto L_0x0010
            int r1 = r8.length     // Catch:{ all -> 0x000d }
            if (r1 != 0) goto L_0x0046
            goto L_0x0010
        L_0x000d:
            r5 = move-exception
            goto L_0x00b9
        L_0x0010:
            if (r7 == 0) goto L_0x0046
            boolean r7 = r4.I     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x001c
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x000d }
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r7)     // Catch:{ all -> 0x000d }
            goto L_0x0023
        L_0x001c:
            r4.F = r0     // Catch:{ all -> 0x000d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x000d }
            r6.add(r7)     // Catch:{ all -> 0x000d }
        L_0x0023:
            boolean r7 = r4.J     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x002d
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ all -> 0x000d }
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r7)     // Catch:{ all -> 0x000d }
            goto L_0x0034
        L_0x002d:
            r4.G = r0     // Catch:{ all -> 0x000d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ all -> 0x000d }
            r6.add(r7)     // Catch:{ all -> 0x000d }
        L_0x0034:
            boolean r7 = r4.K     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x003e
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x000d }
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r7)     // Catch:{ all -> 0x000d }
            goto L_0x00a0
        L_0x003e:
            r4.H = r0     // Catch:{ all -> 0x000d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r7 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x000d }
            r6.add(r7)     // Catch:{ all -> 0x000d }
            goto L_0x00a0
        L_0x0046:
            int r7 = r8.length     // Catch:{ all -> 0x000d }
            r1 = 0
        L_0x0048:
            if (r1 >= r7) goto L_0x00a0
            r2 = r8[r1]     // Catch:{ all -> 0x000d }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = com.ironsource.mediationsdk.IronSource.AD_UNIT.INTERSTITIAL     // Catch:{ all -> 0x000d }
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x0067
            boolean r3 = r4.J     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x005c
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r2)     // Catch:{ all -> 0x000d }
            goto L_0x0067
        L_0x005c:
            r4.G = r0     // Catch:{ all -> 0x000d }
            boolean r3 = r6.contains(r2)     // Catch:{ all -> 0x000d }
            if (r3 != 0) goto L_0x0067
            r6.add(r2)     // Catch:{ all -> 0x000d }
        L_0x0067:
            com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = com.ironsource.mediationsdk.IronSource.AD_UNIT.REWARDED_VIDEO     // Catch:{ all -> 0x000d }
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x0082
            boolean r3 = r4.I     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x0077
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r2)     // Catch:{ all -> 0x000d }
            goto L_0x0082
        L_0x0077:
            r4.F = r0     // Catch:{ all -> 0x000d }
            boolean r3 = r6.contains(r2)     // Catch:{ all -> 0x000d }
            if (r3 != 0) goto L_0x0082
            r6.add(r2)     // Catch:{ all -> 0x000d }
        L_0x0082:
            com.ironsource.mediationsdk.IronSource$AD_UNIT r3 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x000d }
            boolean r3 = r2.equals(r3)     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x009d
            boolean r3 = r4.K     // Catch:{ all -> 0x000d }
            if (r3 == 0) goto L_0x0092
            r4.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r2)     // Catch:{ all -> 0x000d }
            goto L_0x009d
        L_0x0092:
            r4.H = r0     // Catch:{ all -> 0x000d }
            boolean r3 = r6.contains(r2)     // Catch:{ all -> 0x000d }
            if (r3 != 0) goto L_0x009d
            r6.add(r2)     // Catch:{ all -> 0x000d }
        L_0x009d:
            int r1 = r1 + 1
            goto L_0x0048
        L_0x00a0:
            if (r5 == 0) goto L_0x00b7
            boolean r7 = r5 instanceof android.app.Activity     // Catch:{ all -> 0x000d }
            if (r7 == 0) goto L_0x00ac
            r7 = r5
            android.app.Activity r7 = (android.app.Activity) r7     // Catch:{ all -> 0x000d }
            r4.e((android.app.Activity) r7)     // Catch:{ all -> 0x000d }
        L_0x00ac:
            com.ironsource.environment.ContextProvider r7 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ all -> 0x000d }
            android.content.Context r5 = r5.getApplicationContext()     // Catch:{ all -> 0x000d }
            r7.updateAppContext(r5)     // Catch:{ all -> 0x000d }
        L_0x00b7:
            monitor-exit(r4)
            return r6
        L_0x00b9:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(android.content.Context, java.lang.String, boolean, com.ironsource.mediationsdk.IronSource$AD_UNIT[]):java.util.List");
    }

    private List<NetworkSettings> a(ArrayList<String> arrayList) {
        ArrayList arrayList2 = new ArrayList();
        for (int i2 = 0; i2 < arrayList.size(); i2++) {
            String str = arrayList.get(i2);
            if (!TextUtils.isEmpty(str)) {
                arrayList2.add(this.m.k().b(str));
            }
        }
        return arrayList2;
    }

    public void a() {
        if (this.M.booleanValue()) {
            this.M = Boolean.FALSE;
            n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_WHILE_LONG_INITIATION, "init() had failed"));
            this.N = null;
            this.O = null;
        }
        if (this.b0) {
            this.b0 = false;
            n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
        }
        if (this.Z) {
            this.Z = false;
            n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
        }
        synchronized (this.e0) {
            try {
                for (h.d c2 : this.e0.values()) {
                    String c3 = c2.c();
                    this.q0.a(c3).onInterstitialAdLoadFailed(c3, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                }
                this.e0.clear();
            } finally {
                while (true) {
                }
            }
        }
        synchronized (this.g0) {
            try {
                for (h.d c4 : this.g0.values()) {
                    String c5 = c4.c();
                    this.r0.a(c5).onRewardedVideoAdLoadFailed(c5, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                }
                this.g0.clear();
            } finally {
                while (true) {
                }
            }
        }
        synchronized (this.f0) {
            try {
                for (h.b next : this.f0.values()) {
                    ISDemandOnlyBannerLayout g2 = next.g();
                    if (g2 != null) {
                        g2.getListener().a(next.c(), ErrorBuilder.buildInitFailedError("init() had failed", "Banner"));
                    }
                }
                this.f0.clear();
            } finally {
            }
        }
    }

    public void a(long j2, qt.a aVar) {
        JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z());
        try {
            mediationAdditionalData.put(IronSourceConstants.EVENTS_DURATION, j2);
            mediationAdditionalData.put("sessionDepth", this.E);
            mediationAdditionalData.put(IronSourceConstants.EVENTS_EXT1, aVar.a());
        } catch (Exception e2) {
            q9.d().a((Throwable) e2);
            IronLog.INTERNAL.error(e2.toString());
        }
        on.U().z().a(new zb(ac.INIT_COMPLETE, mediationAdditionalData));
    }

    public void a(Activity activity) {
        try {
            if (!FeaturesManager.getInstance().getStopUseOnResumeAndPause()) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "onPause()", 1);
                ContextProvider.getInstance().onPause(activity);
            }
        } catch (Throwable th) {
            q9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "onPause()", th);
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x003b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(android.app.Activity r5, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout r6, java.lang.String r7) {
        /*
            r4 = this;
            monitor-enter(r4)
            com.ironsource.mediationsdk.demandOnly.h$c r0 = new com.ironsource.mediationsdk.demandOnly.h$c     // Catch:{ all -> 0x0038 }
            r0.<init>()     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.b(r7)     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((android.app.Activity) r5)     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout) r6)     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r1)     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.demandOnly.h$b r0 = r0.a()     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = r0.a()     // Catch:{ all -> 0x0038 }
            r2 = 3
            if (r1 == 0) goto L_0x003c
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r4.h     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r0 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0038 }
            java.lang.String r3 = r1.getErrorMessage()     // Catch:{ all -> 0x0038 }
            r5.log(r0, r3, r2)     // Catch:{ all -> 0x0038 }
            if (r6 == 0) goto L_0x003a
            com.ironsource.s5 r5 = r6.getListener()     // Catch:{ all -> 0x0038 }
            r5.a(r7, r1)     // Catch:{ all -> 0x0038 }
            goto L_0x003a
        L_0x0038:
            r5 = move-exception
            goto L_0x009c
        L_0x003a:
            monitor-exit(r4)
            return
        L_0x003c:
            com.ironsource.mediationsdk.s r1 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.s$d r1 = r1.a()     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = r4.a((com.ironsource.mediationsdk.s.d) r1)     // Catch:{ all -> 0x0038 }
            if (r1 == 0) goto L_0x005e
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r4.h     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r0 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0038 }
            java.lang.String r3 = r1.getErrorMessage()     // Catch:{ all -> 0x0038 }
            r5.log(r0, r3, r2)     // Catch:{ all -> 0x0038 }
            com.ironsource.s5 r5 = r6.getListener()     // Catch:{ all -> 0x0038 }
            r5.a(r7, r1)     // Catch:{ all -> 0x0038 }
            monitor-exit(r4)
            return
        L_0x005e:
            com.ironsource.environment.ContextProvider r1 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ all -> 0x0038 }
            r1.updateActivity(r5)     // Catch:{ all -> 0x0038 }
            boolean r5 = r4.a((com.ironsource.mediationsdk.demandOnly.h.b) r0)     // Catch:{ all -> 0x0038 }
            if (r5 == 0) goto L_0x006d
            monitor-exit(r4)
            return
        L_0x006d:
            boolean r5 = r4.x()     // Catch:{ all -> 0x0038 }
            if (r5 != 0) goto L_0x008d
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r5 = r4.h     // Catch:{ all -> 0x0038 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r0 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0038 }
            java.lang.String r1 = "No banner configurations found"
            r5.log(r0, r1, r2)     // Catch:{ all -> 0x0038 }
            com.ironsource.s5 r5 = r6.getListener()     // Catch:{ all -> 0x0038 }
            java.lang.String r6 = "the server response does not contain banner data"
            java.lang.String r0 = "Banner"
            com.ironsource.mediationsdk.logger.IronSourceError r6 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r6, r0)     // Catch:{ all -> 0x0038 }
            r5.a(r7, r6)     // Catch:{ all -> 0x0038 }
            monitor-exit(r4)
            return
        L_0x008d:
            boolean r5 = r4.b((com.ironsource.mediationsdk.demandOnly.h.b) r0)     // Catch:{ all -> 0x0038 }
            if (r5 == 0) goto L_0x0095
            monitor-exit(r4)
            return
        L_0x0095:
            com.ironsource.mediationsdk.demandOnly.c r5 = r4.j0     // Catch:{ all -> 0x0038 }
            r5.a(r6, r7)     // Catch:{ all -> 0x0038 }
            monitor-exit(r4)
            return
        L_0x009c:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(android.app.Activity, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout, java.lang.String):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0044, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(@org.jetbrains.annotations.NotNull android.app.Activity r4, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout r5, java.lang.String r6, java.lang.String r7) {
        /*
            r3 = this;
            monitor-enter(r3)
            com.ironsource.mediationsdk.demandOnly.h$c r0 = new com.ironsource.mediationsdk.demandOnly.h$c     // Catch:{ all -> 0x0041 }
            r0.<init>()     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.b(r6)     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((android.app.Activity) r4)     // Catch:{ all -> 0x0041 }
            r1 = 1
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((boolean) r1)     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((java.lang.String) r7)     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout) r5)     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.IronSource$AD_UNIT r1 = com.ironsource.mediationsdk.IronSource.AD_UNIT.BANNER     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$c r0 = r0.a((com.ironsource.mediationsdk.IronSource.AD_UNIT) r1)     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.demandOnly.h$b r0 = r0.a()     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = r0.a()     // Catch:{ all -> 0x0041 }
            r2 = 3
            if (r1 == 0) goto L_0x0045
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r3.h     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r7 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = r1.getErrorMessage()     // Catch:{ all -> 0x0041 }
            r4.log(r7, r0, r2)     // Catch:{ all -> 0x0041 }
            if (r5 == 0) goto L_0x0043
            com.ironsource.s5 r4 = r5.getListener()     // Catch:{ all -> 0x0041 }
            r4.a(r6, r1)     // Catch:{ all -> 0x0041 }
            goto L_0x0043
        L_0x0041:
            r4 = move-exception
            goto L_0x00a5
        L_0x0043:
            monitor-exit(r3)
            return
        L_0x0045:
            com.ironsource.mediationsdk.s r1 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.s$d r1 = r1.a()     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = r3.a((com.ironsource.mediationsdk.s.d) r1)     // Catch:{ all -> 0x0041 }
            if (r1 == 0) goto L_0x0067
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r3.h     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r7 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = r1.getErrorMessage()     // Catch:{ all -> 0x0041 }
            r4.log(r7, r0, r2)     // Catch:{ all -> 0x0041 }
            com.ironsource.s5 r4 = r5.getListener()     // Catch:{ all -> 0x0041 }
            r4.a(r6, r1)     // Catch:{ all -> 0x0041 }
            monitor-exit(r3)
            return
        L_0x0067:
            com.ironsource.environment.ContextProvider r1 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ all -> 0x0041 }
            r1.updateActivity(r4)     // Catch:{ all -> 0x0041 }
            boolean r4 = r3.a((com.ironsource.mediationsdk.demandOnly.h.b) r0)     // Catch:{ all -> 0x0041 }
            if (r4 == 0) goto L_0x0076
            monitor-exit(r3)
            return
        L_0x0076:
            boolean r4 = r3.x()     // Catch:{ all -> 0x0041 }
            if (r4 != 0) goto L_0x0096
            com.ironsource.mediationsdk.logger.IronSourceLoggerManager r4 = r3.h     // Catch:{ all -> 0x0041 }
            com.ironsource.mediationsdk.logger.IronSourceLogger$IronSourceTag r7 = com.ironsource.mediationsdk.logger.IronSourceLogger.IronSourceTag.API     // Catch:{ all -> 0x0041 }
            java.lang.String r0 = "No banner configurations found"
            r4.log(r7, r0, r2)     // Catch:{ all -> 0x0041 }
            com.ironsource.s5 r4 = r5.getListener()     // Catch:{ all -> 0x0041 }
            java.lang.String r5 = "the server response does not contain banner data"
            java.lang.String r7 = "Banner"
            com.ironsource.mediationsdk.logger.IronSourceError r5 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r5, r7)     // Catch:{ all -> 0x0041 }
            r4.a(r6, r5)     // Catch:{ all -> 0x0041 }
            monitor-exit(r3)
            return
        L_0x0096:
            boolean r4 = r3.b((com.ironsource.mediationsdk.demandOnly.h.b) r0)     // Catch:{ all -> 0x0041 }
            if (r4 == 0) goto L_0x009e
            monitor-exit(r3)
            return
        L_0x009e:
            com.ironsource.mediationsdk.demandOnly.c r4 = r3.j0     // Catch:{ all -> 0x0041 }
            r4.a(r5, r6, r7)     // Catch:{ all -> 0x0041 }
            monitor-exit(r3)
            return
        L_0x00a5:
            monitor-exit(r3)
            throw r4
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(android.app.Activity, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyBannerLayout, java.lang.String, java.lang.String):void");
    }

    public synchronized void a(Activity activity, String str) {
        a(new h.c().b(str).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(IronSource.AD_UNIT.INTERSTITIAL).b(), this.q0.a(str));
    }

    public synchronized void a(Activity activity, String str, String str2) {
        a(new h.c().b(str).a(str2).a(activity, ContextProvider.getInstance().getCurrentActiveActivity()).a(true).a(IronSource.AD_UNIT.REWARDED_VIDEO).b(), this.r0.a(str));
    }

    public synchronized void a(Context context, String str, boolean z2, InitializationListener initializationListener, IronSource.AD_UNIT... ad_unitArr) {
        c(z2);
        if (a(context, str, z2, initializationListener, (gp) null, ad_unitArr) == null) {
            s.c().a((op) this);
            s.c().a((op) this.k0);
            s.c().a(context, str, this.o, ad_unitArr);
        }
    }

    public synchronized void a(Context context, String str, IronSource.AD_UNIT... ad_unitArr) {
        List<IronSource.AD_UNIT> a2 = a(context, str, true, ad_unitArr);
        if (!a2.isEmpty()) {
            a(context, str, true, (InitializationListener) null, (IronSource.AD_UNIT[]) a2.toArray(new IronSource.AD_UNIT[a2.size()]));
        }
    }

    private void a(ac acVar, JSONObject jSONObject) {
        wj.i().a(new zb(acVar, jSONObject));
    }

    private synchronized void a(gp gpVar) {
        this.W = gpVar;
    }

    private void a(j4 j4Var) {
        xa xaVar = xa.a;
        xaVar.c(j4Var.g());
        xaVar.a(j4Var.f());
        xaVar.a(j4Var.j());
        this.f.a(j4Var);
    }

    private void a(IronSource.AD_UNIT ad_unit) {
        String str = ad_unit + " ad unit has already been initialized";
        this.h.log(IronSourceLogger.IronSourceTag.API, str, 3);
        IronSourceUtils.sendAutomationLog(str);
    }

    public void a(IronSource.AD_UNIT ad_unit, @Nullable jv jvVar) {
        g6 g6Var;
        yr yrVar;
        pj pjVar;
        if (this.n0) {
            if (ad_unit == IronSource.AD_UNIT.INTERSTITIAL && (pjVar = this.S) != null) {
                pjVar.a(jvVar);
            }
            if (ad_unit == IronSource.AD_UNIT.REWARDED_VIDEO && (yrVar = this.T) != null) {
                yrVar.a(jvVar);
            }
            if (ad_unit == IronSource.AD_UNIT.BANNER && (g6Var = this.U) != null) {
                g6Var.a(jvVar);
            }
        }
    }

    public void a(IronSource.AD_UNIT ad_unit, WaterfallConfiguration waterfallConfiguration) {
        if (ad_unit == null) {
            IronLog.API.error("AdUnit should not be null.");
            return;
        }
        IronLog.API.info(C2371HISPj7KHQ7.OooO00o("(", ad_unit.name(), ", ", waterfallConfiguration == null ? "NULL" : waterfallConfiguration.toString(), ")"));
        zb zbVar = new zb(ac.SET_WATERFALL_CONFIGURATION, IronSourceUtils.getMediationAdditionalData(false));
        zbVar.a(IronSourceConstants.EVENTS_EXT1, waterfallConfiguration == null ? "" : waterfallConfiguration.toJsonString());
        on.U().z().a(zbVar, ad_unit);
        this.l0.a(ad_unit, waterfallConfiguration);
    }

    private void a(IronSource.AD_UNIT ad_unit, boolean z2) {
        ConcurrentHashMap concurrentHashMap;
        int i2 = b.a[ad_unit.ordinal()];
        if (i2 != 1) {
            if (i2 != 2) {
                if (i2 == 3) {
                    if (this.H) {
                        for (h.b next : this.f0.values()) {
                            ISDemandOnlyBannerLayout g2 = next.g();
                            if (g2 != null) {
                                g2.getListener().a(next.c(), ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Banner"));
                            }
                        }
                        concurrentHashMap = this.f0;
                    } else if (this.M.booleanValue()) {
                        this.M = Boolean.FALSE;
                        n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_INIT_FAILED_AFTER_LOAD, "init() had failed"));
                        this.N = null;
                        this.O = null;
                        return;
                    } else {
                        return;
                    }
                } else {
                    return;
                }
            } else if (this.G) {
                for (h.d c2 : this.e0.values()) {
                    String c3 = c2.c();
                    this.q0.a(c3).onInterstitialAdLoadFailed(c3, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", "Interstitial"));
                }
                concurrentHashMap = this.e0;
            } else if (this.b0) {
                this.b0 = false;
                n.a().b(IronSource.AD_UNIT.INTERSTITIAL, ErrorBuilder.buildInitFailedError("init() had failed", "Interstitial"));
                return;
            } else {
                return;
            }
        } else if (this.F) {
            for (h.d c4 : this.g0.values()) {
                String c5 = c4.c();
                this.r0.a(c5).onRewardedVideoAdLoadFailed(c5, ErrorBuilder.buildInitFailedError("initISDemandOnly() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
            }
            concurrentHashMap = this.g0;
        } else if (this.Y) {
            if (this.Z) {
                this.Z = false;
                n.a().b(IronSource.AD_UNIT.REWARDED_VIDEO, ErrorBuilder.buildInitFailedError("init() had failed", IronSourceConstants.REWARDED_VIDEO_AD_UNIT));
                return;
            }
            return;
        } else if (z2 || J() || this.A.contains(ad_unit)) {
            fr.a().a(false, (AdInfo) null);
            return;
        } else {
            return;
        }
        concurrentHashMap.clear();
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout) {
        g6 g6Var;
        this.h.log(IronSourceLogger.IronSourceTag.API, "destroyBanner()", 1);
        try {
            if (!this.c0 || (g6Var = this.U) == null) {
                w wVar = this.R;
                if (wVar != null) {
                    wVar.a(ironSourceBannerLayout);
                    return;
                }
                return;
            }
            g6Var.a(ironSourceBannerLayout);
        } catch (Throwable th) {
            q9.d().a(th);
            this.h.logException(IronSourceLogger.IronSourceTag.API, "destroyBanner()", th);
        }
    }

    public void a(IronSourceBannerLayout ironSourceBannerLayout, String str) {
        IronLog ironLog = IronLog.INTERNAL;
        ironLog.verbose("placementName = " + str);
        if (this.H) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildInitFailedError("Banner was initialized in demand only mode. Use loadISDemandOnlyBanner instead", "Banner"));
        } else if (ironSourceBannerLayout == null || ironSourceBannerLayout.isDestroyed()) {
            String concat = "loadBanner can't be called - ".concat(ironSourceBannerLayout == null ? "banner layout is null " : "banner layout is destroyed");
            this.h.log(IronSourceLogger.IronSourceTag.API, concat, 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError(concat));
        } else if (!this.K) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "init() must be called before loadBanner()", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.buildLoadFailedError("init() must be called before loadBanner()"));
        } else if (!ironSourceBannerLayout.getSize().getDescription().equals(l.f) || (ironSourceBannerLayout.getSize().getWidth() > 0 && ironSourceBannerLayout.getSize().getHeight() > 0)) {
            s.d a2 = s.c().a();
            if (a2 == s.d.INIT_FAILED) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(600, "Init() had failed"));
            } else if (a2 == s.d.INIT_IN_PROGRESS) {
                if (s.c().d()) {
                    this.h.log(IronSourceLogger.IronSourceTag.API, "init() had failed", 3);
                    n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_AFTER_LONG_INITIATION, "Init() had failed"));
                    return;
                }
                this.N = ironSourceBannerLayout;
                this.M = Boolean.TRUE;
                this.O = str;
            } else if (!x()) {
                this.h.log(IronSourceLogger.IronSourceTag.API, "No banner configurations found", 3);
                n.a().b(IronSource.AD_UNIT.BANNER, new IronSourceError(IronSourceError.ERROR_BN_LOAD_NO_CONFIG, "the server response does not contain banner data"));
            } else {
                w wVar = this.R;
                if (wVar == null && this.U == null) {
                    this.N = ironSourceBannerLayout;
                    this.M = Boolean.TRUE;
                    this.O = str;
                } else if (this.c0) {
                    this.U.a(ironSourceBannerLayout, new Placement(g(str)));
                } else {
                    wVar.a(ironSourceBannerLayout, g(str));
                }
            }
        } else {
            this.h.log(IronSourceLogger.IronSourceTag.API, "loadBanner: Unsupported banner size. Height and width must be bigger than 0", 3);
            n.a().b(IronSource.AD_UNIT.BANNER, ErrorBuilder.unsupportedBannerSize(""));
        }
    }

    public void a(IronSourceSegment ironSourceSegment) {
        this.C = ironSourceSegment;
        yr yrVar = this.T;
        if (yrVar != null) {
            yrVar.a(ironSourceSegment);
        }
        lg lgVar = this.Q;
        if (lgVar != null) {
            lgVar.a(ironSourceSegment);
        }
        pj pjVar = this.S;
        if (pjVar != null) {
            pjVar.a(ironSourceSegment);
        }
        w wVar = this.R;
        if (wVar != null) {
            wVar.a(ironSourceSegment);
        }
        g6 g6Var = this.U;
        if (g6Var != null) {
            g6Var.a(ironSourceSegment);
        }
        AdQualityBridge adQualityBridge = this.o0;
        if (adQualityBridge != null) {
            adQualityBridge.setSegment(ironSourceSegment);
        }
        wj.i().a(this.C);
        ds.i().a(this.C);
        kq.P.a(this.C);
        on.U().z().a(this.C);
    }

    public void a(ISDemandOnlyInterstitialListener iSDemandOnlyInterstitialListener) {
        this.q0.a(iSDemandOnlyInterstitialListener);
    }

    public void a(ISDemandOnlyRewardedVideoListener iSDemandOnlyRewardedVideoListener) {
        this.r0.a(iSDemandOnlyRewardedVideoListener);
    }

    /*  JADX ERROR: IndexOutOfBoundsException in pass: RegionMakerVisitor
        java.lang.IndexOutOfBoundsException: Index: 0, Size: 0
        	at java.util.ArrayList.rangeCheck(ArrayList.java:659)
        	at java.util.ArrayList.get(ArrayList.java:435)
        	at jadx.core.dex.nodes.InsnNode.getArg(InsnNode.java:101)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:611)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverseMonitorExits(RegionMaker.java:619)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:561)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:693)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processIf(RegionMaker.java:698)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:123)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMaker.processMonitorEnter(RegionMaker.java:598)
        	at jadx.core.dex.visitors.regions.RegionMaker.traverse(RegionMaker.java:133)
        	at jadx.core.dex.visitors.regions.RegionMaker.makeRegion(RegionMaker.java:86)
        	at jadx.core.dex.visitors.regions.RegionMakerVisitor.visit(RegionMakerVisitor.java:49)
        */
    private synchronized void a(com.ironsource.mediationsdk.demandOnly.h.d r8, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener r9) {
        /*
            r7 = this;
            java.lang.String r0 = "instanceId="
            monitor-enter(r7)
            java.lang.String r1 = r8.c()     // Catch:{ all -> 0x0151 }
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0151 }
            java.lang.StringBuilder r3 = new java.lang.StringBuilder     // Catch:{ all -> 0x0151 }
            r3.<init>(r0)     // Catch:{ all -> 0x0151 }
            r3.append(r1)     // Catch:{ all -> 0x0151 }
            java.lang.String r0 = r3.toString()     // Catch:{ all -> 0x0151 }
            r2.info(r0)     // Catch:{ all -> 0x0151 }
            r0 = 510(0x1fe, float:7.15E-43)
            boolean r3 = r7.J     // Catch:{ all -> 0x002d }
            if (r3 != 0) goto L_0x0030
            java.lang.String r8 = "initISDemandOnly() must be called before loadISDemandOnlyInterstitial()"
            r2.error(r8)     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.logger.IronSourceError r2 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x002d }
            r2.<init>(r0, r8)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r2)     // Catch:{ all -> 0x002d }
            monitor-exit(r7)
            return
        L_0x002d:
            r8 = move-exception
            goto L_0x0133
        L_0x0030:
            boolean r3 = r7.G     // Catch:{ all -> 0x002d }
            if (r3 != 0) goto L_0x0043
            java.lang.String r8 = "Interstitial was initialized in mediation mode. Use loadInterstitial instead"
            r2.error(r8)     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.logger.IronSourceError r2 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x002d }
            r2.<init>(r0, r8)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r2)     // Catch:{ all -> 0x002d }
            monitor-exit(r7)
            return
        L_0x0043:
            com.ironsource.mediationsdk.s r3 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.s$d r3 = r3.a()     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.s$d r4 = com.ironsource.mediationsdk.s.d.INIT_FAILED     // Catch:{ all -> 0x002d }
            if (r3 != r4) goto L_0x0061
            java.lang.String r8 = "init() had failed"
            r2.error(r8)     // Catch:{ all -> 0x002d }
            java.lang.String r8 = "init() had failed"
            java.lang.String r2 = "Interstitial"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r2)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r8)     // Catch:{ all -> 0x002d }
            monitor-exit(r7)
            return
        L_0x0061:
            com.ironsource.mediationsdk.logger.IronSourceError r4 = r8.a()     // Catch:{ all -> 0x002d }
            r5 = 1
            if (r4 == 0) goto L_0x008e
            int r3 = r4.getErrorCode()     // Catch:{ all -> 0x002d }
            r6 = 1060(0x424, float:1.485E-42)
            if (r3 != r6) goto L_0x0082
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x002d }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x002d }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x002d }
            com.ironsource.ac r3 = com.ironsource.ac.TROUBLESHOOTING_DO_CALLED_IS_LOAD_WITH_NO_ACTIVITY     // Catch:{ all -> 0x002d }
            r7.b((com.ironsource.ac) r3, (org.json.JSONObject) r8)     // Catch:{ all -> 0x002d }
        L_0x0082:
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x002d }
            r2.error(r8)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r4)     // Catch:{ all -> 0x002d }
            monitor-exit(r7)
            return
        L_0x008e:
            android.app.Activity r4 = r8.e()     // Catch:{ all -> 0x002d }
            r7.e((android.app.Activity) r4)     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.s$d r4 = com.ironsource.mediationsdk.s.d.INIT_IN_PROGRESS     // Catch:{ all -> 0x002d }
            if (r3 != r4) goto L_0x00e2
            com.ironsource.mediationsdk.s r3 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x002d }
            boolean r3 = r3.d()     // Catch:{ all -> 0x002d }
            if (r3 == 0) goto L_0x00b4
            java.lang.String r8 = "init() had failed"
            r2.error(r8)     // Catch:{ all -> 0x002d }
            java.lang.String r8 = "init() had failed"
            java.lang.String r2 = "Interstitial"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r2)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r8)     // Catch:{ all -> 0x002d }
            goto L_0x00dd
        L_0x00b4:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r2 = r7.e0     // Catch:{ all -> 0x002d }
            monitor-enter(r2)     // Catch:{ all -> 0x002d }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r3 = r7.e0     // Catch:{ all -> 0x00df }
            java.lang.String r4 = r8.c()     // Catch:{ all -> 0x00df }
            r3.put(r4, r8)     // Catch:{ all -> 0x00df }
            monitor-exit(r2)     // Catch:{ all -> 0x00df }
            java.lang.String r2 = r8.c()     // Catch:{ all -> 0x002d }
            boolean r2 = android.text.TextUtils.isEmpty(r2)     // Catch:{ all -> 0x002d }
            if (r2 != 0) goto L_0x00dd
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x002d }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x002d }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x002d }
            com.ironsource.ac r2 = com.ironsource.ac.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS     // Catch:{ all -> 0x002d }
            r7.a((com.ironsource.ac) r2, (org.json.JSONObject) r8)     // Catch:{ all -> 0x002d }
        L_0x00dd:
            monitor-exit(r7)
            return
        L_0x00df:
            r8 = move-exception
            monitor-exit(r2)     // Catch:{ all -> 0x00df }
            throw r8     // Catch:{ all -> 0x002d }
        L_0x00e2:
            boolean r3 = r7.C()     // Catch:{ all -> 0x002d }
            if (r3 != 0) goto L_0x00fa
            java.lang.String r8 = "No interstitial configurations found"
            r2.error(r8)     // Catch:{ all -> 0x002d }
            java.lang.String r8 = "the server response does not contain interstitial data"
            java.lang.String r2 = "Interstitial"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r2)     // Catch:{ all -> 0x002d }
            r9.onInterstitialAdLoadFailed(r1, r8)     // Catch:{ all -> 0x002d }
            monitor-exit(r7)
            return
        L_0x00fa:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r2 = r7.e0     // Catch:{ all -> 0x002d }
            monitor-enter(r2)     // Catch:{ all -> 0x002d }
            com.ironsource.mediationsdk.demandOnly.f r3 = r7.h0     // Catch:{ all -> 0x0127 }
            if (r3 != 0) goto L_0x012c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r3 = r7.e0     // Catch:{ all -> 0x0127 }
            java.lang.String r4 = r8.c()     // Catch:{ all -> 0x0127 }
            r3.put(r4, r8)     // Catch:{ all -> 0x0127 }
            java.lang.String r3 = r8.b()     // Catch:{ all -> 0x0127 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0127 }
            if (r3 != 0) goto L_0x0129
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x0127 }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x0127 }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x0127 }
            com.ironsource.ac r3 = com.ironsource.ac.TROUBLESHOOTING_DO_IAB_IS_LOAD_FAILED_INIT_IN_PROGRESS     // Catch:{ all -> 0x0127 }
            r7.a((com.ironsource.ac) r3, (org.json.JSONObject) r8)     // Catch:{ all -> 0x0127 }
            goto L_0x0129
        L_0x0127:
            r8 = move-exception
            goto L_0x0131
        L_0x0129:
            monitor-exit(r2)     // Catch:{ all -> 0x0127 }
            monitor-exit(r7)
            return
        L_0x012c:
            monitor-exit(r2)     // Catch:{ all -> 0x0127 }
            r3.a((com.ironsource.mediationsdk.demandOnly.h.d) r8)     // Catch:{ all -> 0x002d }
            goto L_0x014f
        L_0x0131:
            monitor-exit(r2)     // Catch:{ all -> 0x0127 }
            throw r8     // Catch:{ all -> 0x002d }
        L_0x0133:
            com.ironsource.q9 r2 = com.ironsource.q9.d()     // Catch:{ all -> 0x0151 }
            r2.a((java.lang.Throwable) r8)     // Catch:{ all -> 0x0151 }
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0151 }
            java.lang.String r3 = r8.getMessage()     // Catch:{ all -> 0x0151 }
            r2.error(r3)     // Catch:{ all -> 0x0151 }
            com.ironsource.mediationsdk.logger.IronSourceError r2 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0151 }
            java.lang.String r8 = r8.getMessage()     // Catch:{ all -> 0x0151 }
            r2.<init>(r0, r8)     // Catch:{ all -> 0x0151 }
            r9.onInterstitialAdLoadFailed(r1, r2)     // Catch:{ all -> 0x0151 }
        L_0x014f:
            monitor-exit(r7)
            return
        L_0x0151:
            r8 = move-exception
            monitor-exit(r7)
            throw r8
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(com.ironsource.mediationsdk.demandOnly.h$d, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyInterstitialListener):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:57:0x011b, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.ironsource.mediationsdk.demandOnly.h.d r8, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener r9) {
        /*
            r7 = this;
            java.lang.String r0 = r8.c()
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.API
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "instanceId="
            r2.<init>(r3)
            r2.append(r0)
            java.lang.String r2 = r2.toString()
            r1.info(r2)
            r2 = 510(0x1fe, float:7.15E-43)
            boolean r3 = r7.I     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x002e
            java.lang.String r8 = "initISDemandOnly() must be called before loadDemandOnlyRewardedVideo()"
            r1.error(r8)     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x002b }
            r1.<init>(r2, r8)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r1)     // Catch:{ all -> 0x002b }
            return
        L_0x002b:
            r8 = move-exception
            goto L_0x0123
        L_0x002e:
            boolean r3 = r7.F     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x0040
            java.lang.String r8 = "Rewarded video was initialized in mediation mode"
            r1.error(r8)     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x002b }
            r1.<init>(r2, r8)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r1)     // Catch:{ all -> 0x002b }
            return
        L_0x0040:
            com.ironsource.mediationsdk.s r3 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.s$d r3 = r3.a()     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.s$d r4 = com.ironsource.mediationsdk.s.d.INIT_FAILED     // Catch:{ all -> 0x002b }
            if (r3 != r4) goto L_0x005d
            java.lang.String r8 = "init() had failed"
            r1.error(r8)     // Catch:{ all -> 0x002b }
            java.lang.String r8 = "init() had failed"
            java.lang.String r1 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r1)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r8)     // Catch:{ all -> 0x002b }
            return
        L_0x005d:
            com.ironsource.mediationsdk.logger.IronSourceError r4 = r8.a()     // Catch:{ all -> 0x002b }
            r5 = 1
            if (r4 == 0) goto L_0x0089
            int r3 = r4.getErrorCode()     // Catch:{ all -> 0x002b }
            r6 = 1060(0x424, float:1.485E-42)
            if (r3 != r6) goto L_0x007e
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x002b }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x002b }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x002b }
            com.ironsource.ac r3 = com.ironsource.ac.TROUBLESHOOTING_DO_CALLED_RV_LOAD_WITH_NO_ACTIVITY     // Catch:{ all -> 0x002b }
            r7.b((com.ironsource.ac) r3, (org.json.JSONObject) r8)     // Catch:{ all -> 0x002b }
        L_0x007e:
            java.lang.String r8 = r4.toString()     // Catch:{ all -> 0x002b }
            r1.error(r8)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r4)     // Catch:{ all -> 0x002b }
            return
        L_0x0089:
            android.app.Activity r4 = r8.e()     // Catch:{ all -> 0x002b }
            r7.e((android.app.Activity) r4)     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.s$d r4 = com.ironsource.mediationsdk.s.d.INIT_IN_PROGRESS     // Catch:{ all -> 0x002b }
            if (r3 != r4) goto L_0x00d8
            com.ironsource.mediationsdk.s r3 = com.ironsource.mediationsdk.s.c()     // Catch:{ all -> 0x002b }
            boolean r3 = r3.d()     // Catch:{ all -> 0x002b }
            if (r3 == 0) goto L_0x00af
            java.lang.String r8 = "init() had failed"
            r1.error(r8)     // Catch:{ all -> 0x002b }
            java.lang.String r8 = "init() had failed"
            java.lang.String r1 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r1)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r8)     // Catch:{ all -> 0x002b }
            goto L_0x00d4
        L_0x00af:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r1 = r7.g0     // Catch:{ all -> 0x002b }
            monitor-enter(r1)     // Catch:{ all -> 0x002b }
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r3 = r7.g0     // Catch:{ all -> 0x00d5 }
            r3.put(r0, r8)     // Catch:{ all -> 0x00d5 }
            monitor-exit(r1)     // Catch:{ all -> 0x00d5 }
            java.lang.String r1 = r8.b()     // Catch:{ all -> 0x002b }
            boolean r1 = android.text.TextUtils.isEmpty(r1)     // Catch:{ all -> 0x002b }
            if (r1 != 0) goto L_0x00d4
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x002b }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x002b }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x002b }
            com.ironsource.ac r1 = com.ironsource.ac.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS     // Catch:{ all -> 0x002b }
            r7.b((com.ironsource.ac) r1, (org.json.JSONObject) r8)     // Catch:{ all -> 0x002b }
        L_0x00d4:
            return
        L_0x00d5:
            r8 = move-exception
            monitor-exit(r1)     // Catch:{ all -> 0x00d5 }
            throw r8     // Catch:{ all -> 0x002b }
        L_0x00d8:
            boolean r3 = r7.K()     // Catch:{ all -> 0x002b }
            if (r3 != 0) goto L_0x00ef
            java.lang.String r8 = "No rewarded video configurations found"
            r1.error(r8)     // Catch:{ all -> 0x002b }
            java.lang.String r8 = "the server response does not contain rewarded video data"
            java.lang.String r1 = "Rewarded Video"
            com.ironsource.mediationsdk.logger.IronSourceError r8 = com.ironsource.mediationsdk.utils.ErrorBuilder.buildInitFailedError(r8, r1)     // Catch:{ all -> 0x002b }
            r9.onRewardedVideoAdLoadFailed(r0, r8)     // Catch:{ all -> 0x002b }
            return
        L_0x00ef:
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r1 = r7.g0     // Catch:{ all -> 0x002b }
            monitor-enter(r1)     // Catch:{ all -> 0x002b }
            com.ironsource.mediationsdk.demandOnly.k r3 = r7.i0     // Catch:{ all -> 0x0118 }
            if (r3 != 0) goto L_0x011c
            java.util.concurrent.ConcurrentHashMap<java.lang.String, com.ironsource.mediationsdk.demandOnly.h$d> r3 = r7.g0     // Catch:{ all -> 0x0118 }
            r3.put(r0, r8)     // Catch:{ all -> 0x0118 }
            java.lang.String r3 = r8.b()     // Catch:{ all -> 0x0118 }
            boolean r3 = android.text.TextUtils.isEmpty(r3)     // Catch:{ all -> 0x0118 }
            if (r3 != 0) goto L_0x011a
            java.lang.String r8 = r8.b()     // Catch:{ all -> 0x0118 }
            boolean r8 = android.text.TextUtils.isEmpty(r8)     // Catch:{ all -> 0x0118 }
            r8 = r8 ^ r5
            org.json.JSONObject r8 = com.ironsource.mediationsdk.utils.IronSourceUtils.getMediationAdditionalData(r5, r8, r5)     // Catch:{ all -> 0x0118 }
            com.ironsource.ac r3 = com.ironsource.ac.TROUBLESHOOTING_DO_IAB_RV_LOAD_FAILED_INIT_IN_PROGRESS     // Catch:{ all -> 0x0118 }
            r7.b((com.ironsource.ac) r3, (org.json.JSONObject) r8)     // Catch:{ all -> 0x0118 }
            goto L_0x011a
        L_0x0118:
            r8 = move-exception
            goto L_0x0121
        L_0x011a:
            monitor-exit(r1)     // Catch:{ all -> 0x0118 }
            return
        L_0x011c:
            monitor-exit(r1)     // Catch:{ all -> 0x0118 }
            r3.a((com.ironsource.mediationsdk.demandOnly.h.d) r8)     // Catch:{ all -> 0x002b }
            goto L_0x013f
        L_0x0121:
            monitor-exit(r1)     // Catch:{ all -> 0x0118 }
            throw r8     // Catch:{ all -> 0x002b }
        L_0x0123:
            com.ironsource.q9 r1 = com.ironsource.q9.d()
            r1.a((java.lang.Throwable) r8)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.API
            java.lang.String r3 = r8.getMessage()
            r1.error(r3)
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError
            java.lang.String r8 = r8.getMessage()
            r1.<init>(r2, r8)
            r9.onRewardedVideoAdLoadFailed(r0, r1)
        L_0x013f:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(com.ironsource.mediationsdk.demandOnly.h$d, com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener):void");
    }

    public void a(@NotNull ImpressionDataListener impressionDataListener) {
        if (mk.a((Object) impressionDataListener, "removeImpressionDataListener - listener is null")) {
            xk.b().b(impressionDataListener);
            lg lgVar = this.Q;
            if (lgVar != null) {
                lgVar.a(impressionDataListener);
            }
            w wVar = this.R;
            if (wVar != null) {
                wVar.a(impressionDataListener);
            }
        }
    }

    public void a(LogListener logListener) {
        if (logListener == null) {
            this.h.log(IronSourceLogger.IronSourceTag.API, "setLogListener(LogListener:null)", 1);
            return;
        }
        this.j.a(logListener);
        IronSourceLoggerManager ironSourceLoggerManager = this.h;
        IronSourceLogger.IronSourceTag ironSourceTag = IronSourceLogger.IronSourceTag.API;
        ironSourceLoggerManager.log(ironSourceTag, "setLogListener(LogListener:" + logListener.getClass().getSimpleName() + ")", 1);
        on.U().z().a(new zb(ac.SET_LOG_LISTENER, IronSourceUtils.getMediationAdditionalData(false)));
    }

    public void a(LevelPlayInterstitialListener levelPlayInterstitialListener) {
        IronLog.API.info();
        ah.a().a(levelPlayInterstitialListener);
    }

    public void a(LevelPlayRewardedVideoListener levelPlayRewardedVideoListener) {
        IronLog.API.info();
        fr.a().a((LevelPlayRewardedVideoBaseListener) levelPlayRewardedVideoListener);
    }

    public synchronized void a(LevelPlayRewardedVideoManualListener levelPlayRewardedVideoManualListener) {
        String str;
        try {
            IronLog ironLog = IronLog.API;
            ironLog.info();
            if (!this.I) {
                if (levelPlayRewardedVideoManualListener == null) {
                    this.Y = false;
                    str = "Disabling rewarded video manual mode";
                } else {
                    this.Y = true;
                    str = "Enabling rewarded video manual mode";
                }
                ironLog.info(str);
            }
            fr.a().a((LevelPlayRewardedVideoBaseListener) levelPlayRewardedVideoManualListener);
        } catch (Throwable th) {
            throw th;
        }
    }

    public void a(SegmentListener segmentListener) {
        an anVar = this.i;
        if (anVar != null) {
            anVar.a(segmentListener);
            s.c().a((SegmentListener) this.i);
        }
    }

    private void a(qt qtVar) {
        if (u() && d(qtVar)) {
            AdQualityBridge adQualityBridge = new AdQualityBridge(ContextProvider.getInstance().getApplicationContext(), k(), l(), new g1(), qtVar.c().b().h().a());
            this.o0 = adQualityBridge;
            IronSourceSegment ironSourceSegment = this.C;
            if (ironSourceSegment != null) {
                adQualityBridge.setSegment(ironSourceSegment);
            }
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:36:0x0116  */
    /* JADX WARNING: Removed duplicated region for block: B:38:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(com.ironsource.qt r15, android.content.Context r16) {
        /*
            r14 = this;
            r6 = r16
            boolean r0 = r14.v()
            r7 = 0
            if (r0 == 0) goto L_0x001a
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.z3 r0 = r0.b()
            com.ironsource.g4 r0 = r0.b()
            boolean r0 = r0.l()
            goto L_0x001b
        L_0x001a:
            r0 = r7
        L_0x001b:
            boolean r1 = r14.J()
            if (r1 == 0) goto L_0x0033
            com.ironsource.u8 r1 = r15.c()
            com.ironsource.bs r1 = r1.f()
            com.ironsource.g4 r1 = r1.m()
            boolean r1 = r1.l()
            r8 = r1
            goto L_0x0034
        L_0x0033:
            r8 = r7
        L_0x0034:
            boolean r1 = r14.B()
            if (r1 == 0) goto L_0x004c
            com.ironsource.u8 r1 = r15.c()
            com.ironsource.uj r1 = r1.d()
            com.ironsource.g4 r1 = r1.i()
            boolean r1 = r1.l()
            r9 = r1
            goto L_0x004d
        L_0x004c:
            r9 = r7
        L_0x004d:
            boolean r1 = r14.w()
            if (r1 == 0) goto L_0x0065
            com.ironsource.u8 r1 = r15.c()
            com.ironsource.u6 r1 = r1.c()
            com.ironsource.g4 r1 = r1.g()
            boolean r1 = r1.l()
            r10 = r1
            goto L_0x0066
        L_0x0065:
            r10 = r7
        L_0x0066:
            boolean r1 = r14.F()
            if (r1 == 0) goto L_0x007e
            com.ironsource.u8 r1 = r15.c()
            com.ironsource.tn r1 = r1.e()
            com.ironsource.g4 r1 = r1.g()
            boolean r1 = r1.l()
            r11 = r1
            goto L_0x007f
        L_0x007e:
            r11 = r7
        L_0x007f:
            com.ironsource.u8 r1 = r15.c()
            com.ironsource.z3 r1 = r1.b()
            com.ironsource.lq r12 = r1.i()
            boolean r13 = r12.i()
            if (r0 == 0) goto L_0x00ad
            com.ironsource.fg r0 = com.ironsource.on.U()
            com.ironsource.u3 r1 = r0.z()
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.z3 r0 = r0.b()
            com.ironsource.g4 r2 = r0.b()
            r5 = 1
            r0 = r14
            r3 = r16
            r4 = r15
            r0.a((com.ironsource.u7) r1, (com.ironsource.g4) r2, (android.content.Context) r3, (com.ironsource.qt) r4, (boolean) r5)
        L_0x00ad:
            if (r8 == 0) goto L_0x00c8
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.bs r0 = r0.f()
            com.ironsource.g4 r2 = r0.m()
            com.ironsource.ds r1 = com.ironsource.ds.i()
            r5 = 1
            r0 = r14
            r3 = r16
            r4 = r15
            r0.a((com.ironsource.u7) r1, (com.ironsource.g4) r2, (android.content.Context) r3, (com.ironsource.qt) r4, (boolean) r5)
            goto L_0x00cf
        L_0x00c8:
            com.ironsource.ds r0 = com.ironsource.ds.i()
            r0.b((boolean) r7)
        L_0x00cf:
            if (r9 == 0) goto L_0x00ea
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.uj r0 = r0.d()
            com.ironsource.g4 r2 = r0.i()
        L_0x00dd:
            com.ironsource.wj r1 = com.ironsource.wj.i()
            r5 = 1
            r0 = r14
            r3 = r16
            r4 = r15
            r0.a((com.ironsource.u7) r1, (com.ironsource.g4) r2, (android.content.Context) r3, (com.ironsource.qt) r4, (boolean) r5)
            goto L_0x010f
        L_0x00ea:
            if (r10 == 0) goto L_0x00f9
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.u6 r0 = r0.c()
            com.ironsource.g4 r2 = r0.g()
            goto L_0x00dd
        L_0x00f9:
            if (r11 == 0) goto L_0x0108
            com.ironsource.u8 r0 = r15.c()
            com.ironsource.tn r0 = r0.e()
            com.ironsource.g4 r2 = r0.g()
            goto L_0x00dd
        L_0x0108:
            com.ironsource.wj r0 = com.ironsource.wj.i()
            r0.b((boolean) r7)
        L_0x010f:
            com.ironsource.kq r0 = com.ironsource.kq.P
            r0.b((boolean) r13)
            if (r13 == 0) goto L_0x0139
            java.lang.String r1 = r12.j()
            r0.b((java.lang.String) r1, (android.content.Context) r6)
            int[] r1 = r12.l()
            r0.c((int[]) r1, (android.content.Context) r6)
            int[] r1 = r12.k()
            r0.a((int[]) r1, (android.content.Context) r6)
            boolean r1 = r12.g()
            r0.a((boolean) r1)
            int r1 = r12.h()
            r0.d((int) r1)
        L_0x0139:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(com.ironsource.qt, android.content.Context):void");
    }

    private void a(u7 u7Var, g4 g4Var, Context context, qt qtVar, boolean z2) {
        u7Var.b(z2);
        u7Var.a(g4Var.c(), context);
        u7Var.b(g4Var.d(), context);
        u7Var.b(g4Var.f());
        u7Var.a(g4Var.e());
        u7Var.c(g4Var.a());
        u7Var.c(g4Var.i(), context);
        u7Var.a(g4Var.h(), context);
        u7Var.b(g4Var.j(), context);
        u7Var.d(g4Var.g(), context);
        u7Var.a(qtVar.c().b().j());
        u7Var.a(g4Var.k());
        u7Var.d(g4Var.b());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:25:0x006d, code lost:
        return;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public synchronized void a(java.lang.String r5) {
        /*
            r4 = this;
            java.lang.String r0 = "instanceId="
            monitor-enter(r4)
            com.ironsource.mediationsdk.logger.IronLog r1 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0031 }
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ all -> 0x0031 }
            r2.<init>(r0)     // Catch:{ all -> 0x0031 }
            r2.append(r5)     // Catch:{ all -> 0x0031 }
            java.lang.String r0 = r2.toString()     // Catch:{ all -> 0x0031 }
            r1.info(r0)     // Catch:{ all -> 0x0031 }
            com.ironsource.ug<com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener> r0 = r4.r0     // Catch:{ all -> 0x0031 }
            java.lang.Object r0 = r0.a((java.lang.String) r5)     // Catch:{ all -> 0x0031 }
            com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener r0 = (com.ironsource.mediationsdk.demandOnly.ISDemandOnlyRewardedVideoListener) r0     // Catch:{ all -> 0x0031 }
            boolean r2 = r4.F     // Catch:{ Exception -> 0x0033 }
            r3 = 508(0x1fc, float:7.12E-43)
            if (r2 != 0) goto L_0x0035
            java.lang.String r2 = "Rewarded video was initialized in mediation mode. Use showRewardedVideo instead"
            r1.error(r2)     // Catch:{ Exception -> 0x0033 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ Exception -> 0x0033 }
            r1.<init>(r3, r2)     // Catch:{ Exception -> 0x0033 }
            r0.onRewardedVideoAdShowFailed(r5, r1)     // Catch:{ Exception -> 0x0033 }
            monitor-exit(r4)
            return
        L_0x0031:
            r5 = move-exception
            goto L_0x006e
        L_0x0033:
            r1 = move-exception
            goto L_0x004c
        L_0x0035:
            com.ironsource.mediationsdk.demandOnly.k r2 = r4.i0     // Catch:{ Exception -> 0x0033 }
            if (r2 != 0) goto L_0x0048
            java.lang.String r2 = "Rewarded video was not initiated"
            r1.error(r2)     // Catch:{ Exception -> 0x0033 }
            com.ironsource.mediationsdk.logger.IronSourceError r1 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ Exception -> 0x0033 }
            r1.<init>(r3, r2)     // Catch:{ Exception -> 0x0033 }
            r0.onRewardedVideoAdShowFailed(r5, r1)     // Catch:{ Exception -> 0x0033 }
            monitor-exit(r4)
            return
        L_0x0048:
            r2.b(r5)     // Catch:{ Exception -> 0x0033 }
            goto L_0x006c
        L_0x004c:
            com.ironsource.q9 r2 = com.ironsource.q9.d()     // Catch:{ all -> 0x0031 }
            r2.a((java.lang.Throwable) r1)     // Catch:{ all -> 0x0031 }
            com.ironsource.mediationsdk.logger.IronLog r2 = com.ironsource.mediationsdk.logger.IronLog.API     // Catch:{ all -> 0x0031 }
            java.lang.String r3 = r1.getMessage()     // Catch:{ all -> 0x0031 }
            r2.error(r3)     // Catch:{ all -> 0x0031 }
            if (r0 == 0) goto L_0x006c
            com.ironsource.mediationsdk.logger.IronSourceError r2 = new com.ironsource.mediationsdk.logger.IronSourceError     // Catch:{ all -> 0x0031 }
            java.lang.String r1 = r1.getMessage()     // Catch:{ all -> 0x0031 }
            r3 = 510(0x1fe, float:7.15E-43)
            r2.<init>(r3, r1)     // Catch:{ all -> 0x0031 }
            r0.onRewardedVideoAdShowFailed(r5, r2)     // Catch:{ all -> 0x0031 }
        L_0x006c:
            monitor-exit(r4)
            return
        L_0x006e:
            monitor-exit(r4)
            throw r5
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(java.lang.String):void");
    }

    private void a(String str, t8 t8Var) {
        if (!a(str, 1, 128)) {
            t8Var.a(ErrorBuilder.buildInvalidKeyValueError(IronSourceConstants.EVENTS_DYNAMIC_USER_ID, "dynamicUserId is invalid, should be between 1-128 chars in length."));
        }
    }

    public void a(String str, List<String> list) {
        String checkMetaDataKeyValidity = MetaDataUtils.checkMetaDataKeyValidity(str);
        String checkMetaDataValueValidity = MetaDataUtils.checkMetaDataValueValidity(list);
        if (checkMetaDataKeyValidity.length() > 0) {
            IronLog.API.verbose(checkMetaDataKeyValidity);
        } else if (checkMetaDataValueValidity.length() > 0) {
            IronLog.API.verbose(checkMetaDataValueValidity);
        } else {
            MetaData formatMetaData = MetaDataUtils.formatMetaData(str, list);
            String metaDataKey = formatMetaData.getMetaDataKey();
            List<String> metaDataValue = formatMetaData.getMetaDataValue();
            if (!MetaDataUtils.isMediationOnlyKey(metaDataKey)) {
                c.b().c(metaDataKey, metaDataValue);
            } else if (!A() || !MetaDataUtils.isMediationKeysBeforeInit(metaDataKey)) {
                xk.b().a(metaDataKey, metaDataValue);
            } else {
                IronLog ironLog = IronLog.API;
                ironLog.error("setMetaData with key = " + metaDataKey + " must to be called before init");
            }
            try {
                ConcurrentHashMap<String, List<String>> d2 = c.b().d();
                d2.putAll(xk.b().c());
                JSONObject jSONObject = new JSONObject();
                for (Map.Entry next : d2.entrySet()) {
                    jSONObject.put((String) next.getKey(), next.getValue());
                }
                this.m0.a(jSONObject);
                this.l0.a(jSONObject);
            } catch (JSONException e2) {
                q9.d().a((Throwable) e2);
                IronLog ironLog2 = IronLog.INTERNAL;
                ironLog2.error("got the following error " + e2.getMessage());
            }
            on.U().z().a(new zb(A() ? ac.SET_META_DATA_AFTER_INIT : ac.SET_META_DATA, IronSourceUtils.getJsonForMetaData(str, list, metaDataValue)));
        }
    }

    public void a(String str, JSONObject jSONObject) {
        if (mk.a((Object) jSONObject, "setAdRevenueData - impressionData is null") && mk.a((Object) str, "setAdRevenueData - dataSource is null")) {
            this.k0.a(str, jSONObject);
        }
    }

    public void a(List<IronSource.AD_UNIT> list, boolean z2, u8 u8Var) {
        a(this.m);
        b(list, z2, u8Var);
    }

    private void a(JSONObject jSONObject, Object[][] objArr) {
        if (objArr != null) {
            try {
                for (Object[] objArr2 : objArr) {
                    jSONObject.put(objArr2[0].toString(), objArr2[1]);
                }
            } catch (Exception e2) {
                q9.d().a((Throwable) e2);
                IronSourceLoggerManager.getLogger().log(IronSourceLogger.IronSourceTag.INTERNAL, "IronSourceObject addToDictionary: " + Log.getStackTraceString(e2), 3);
            }
        }
    }

    public void a(boolean z2) {
        this.P = Boolean.valueOf(z2);
        c.b().b(z2);
        this.l0.a(z2);
        on.U().z().a(new zb(z2 ? ac.CONSENT_TRUE_CODE : ac.CONSENT_FALSE_CODE, IronSourceUtils.getMediationAdditionalData(false)));
    }

    private void a(boolean z2, String str) {
        if (z2) {
            JSONObject mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(this.F, true, this.d0);
            if (str != null) {
                a(mediationAdditionalData, new Object[][]{new Object[]{"placement", str}});
            }
            b(ac.RV_API_IS_CAPPED_TRUE, mediationAdditionalData);
        }
    }

    /* JADX WARNING: Removed duplicated region for block: B:16:0x0059 A[Catch:{ Exception -> 0x0026 }] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private void a(boolean r6, boolean r7, int r8, org.json.JSONObject r9, boolean r10) {
        /*
            r5 = this;
            java.lang.String r0 = ",cachedUserAgent="
            java.lang.String r1 = ",Activity="
            java.lang.StringBuilder r2 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0026 }
            r2.<init>()     // Catch:{ Exception -> 0x0026 }
            r3 = 1
            if (r7 == 0) goto L_0x0028
            com.ironsource.environment.ContextProvider r6 = com.ironsource.environment.ContextProvider.getInstance()     // Catch:{ Exception -> 0x0026 }
            android.app.Activity r6 = r6.getCurrentActiveActivity()     // Catch:{ Exception -> 0x0026 }
            if (r6 == 0) goto L_0x0018
            r6 = r3
            goto L_0x0019
        L_0x0018:
            r6 = 0
        L_0x0019:
            java.lang.StringBuilder r4 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0026 }
            r4.<init>(r1)     // Catch:{ Exception -> 0x0026 }
            r4.append(r6)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = r4.toString()     // Catch:{ Exception -> 0x0026 }
            goto L_0x0031
        L_0x0026:
            r6 = move-exception
            goto L_0x0064
        L_0x0028:
            if (r6 != 0) goto L_0x0034
            java.lang.String r6 = ","
            r2.append(r6)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = "init_context_flow"
        L_0x0031:
            r2.append(r6)     // Catch:{ Exception -> 0x0026 }
        L_0x0034:
            com.ironsource.vf r6 = r5.c     // Catch:{ Exception -> 0x0026 }
            boolean r6 = r6.r()     // Catch:{ Exception -> 0x0026 }
            java.lang.StringBuilder r1 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x0026 }
            r1.<init>(r0)     // Catch:{ Exception -> 0x0026 }
            r1.append(r6)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = r1.toString()     // Catch:{ Exception -> 0x0026 }
            r2.append(r6)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = "ext1"
            java.lang.String r0 = r2.toString()     // Catch:{ Exception -> 0x0026 }
            r9.put(r6, r0)     // Catch:{ Exception -> 0x0026 }
            java.lang.String r6 = "sessionDepth"
            r9.put(r6, r8)     // Catch:{ Exception -> 0x0026 }
            if (r10 == 0) goto L_0x0074
            if (r7 == 0) goto L_0x005e
            java.lang.String r6 = "isMultipleAdObjects"
            goto L_0x0060
        L_0x005e:
            java.lang.String r6 = "isMultipleAdUnits"
        L_0x0060:
            r9.put(r6, r3)     // Catch:{ Exception -> 0x0026 }
            goto L_0x0074
        L_0x0064:
            com.ironsource.q9 r7 = com.ironsource.q9.d()
            r7.a((java.lang.Throwable) r6)
            com.ironsource.mediationsdk.logger.IronLog r7 = com.ironsource.mediationsdk.logger.IronLog.INTERNAL
            java.lang.String r6 = r6.toString()
            r7.error(r6)
        L_0x0074:
            com.ironsource.zb r6 = new com.ironsource.zb
            com.ironsource.ac r7 = com.ironsource.ac.FIRST_INSTANCE
            r6.<init>((com.ironsource.ac) r7, (org.json.JSONObject) r9)
            com.ironsource.fg r7 = com.ironsource.on.U()
            com.ironsource.u3 r7 = r7.z()
            r7.a((com.ironsource.zb) r6)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.ironsource.mediationsdk.p.a(boolean, boolean, int, org.json.JSONObject, boolean):void");
    }

    private synchronized void a(boolean z2, boolean z3, boolean z4, IronSource.AD_UNIT... ad_unitArr) {
        JSONObject mediationAdditionalData;
        try {
            int i2 = 0;
            for (IronSource.AD_UNIT ad_unit : ad_unitArr) {
                if (ad_unit.equals(IronSource.AD_UNIT.INTERSTITIAL)) {
                    this.J = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.BANNER)) {
                    this.K = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.REWARDED_VIDEO)) {
                    this.I = true;
                } else if (ad_unit.equals(IronSource.AD_UNIT.NATIVE_AD)) {
                    this.L = true;
                }
            }
            if (s.c().a() != s.d.INIT_FAILED) {
                if (!A()) {
                    mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z3);
                    int length = ad_unitArr.length;
                    while (i2 < length) {
                        IronSource.AD_UNIT ad_unit2 = ad_unitArr[i2];
                        if (!this.z.contains(ad_unit2)) {
                            this.z.add(ad_unit2);
                            this.A.add(ad_unit2);
                            try {
                                mediationAdditionalData.put(ad_unit2.toString(), true);
                            } catch (Exception e2) {
                                q9.d().a((Throwable) e2);
                                IronLog.INTERNAL.error(e2.toString());
                            }
                        } else {
                            this.h.log(IronSourceLogger.IronSourceTag.API, ad_unit2 + " ad unit has started initializing.", 3);
                        }
                        i2++;
                    }
                } else if (this.v != null) {
                    try {
                        new pn().a(this.m.c().b().e().b(), z());
                    } catch (Exception e3) {
                        q9.d().a((Throwable) e3);
                        IronLog.INTERNAL.error(e3.toString());
                    }
                    mediationAdditionalData = IronSourceUtils.getMediationAdditionalData(z3);
                    for (IronSource.AD_UNIT ad_unit3 : ad_unitArr) {
                        if (!this.z.contains(ad_unit3)) {
                            this.z.add(ad_unit3);
                            this.A.add(ad_unit3);
                            try {
                                mediationAdditionalData.put(ad_unit3.toString(), true);
                            } catch (Exception e4) {
                                q9.d().a((Throwable) e4);
                                IronLog.INTERNAL.error(e4.toString());
                            }
                            List<IronSource.AD_UNIT> list = this.v;
                            if (list == null || !list.contains(ad_unit3)) {
                                a(ad_unit3, false);
                            } else {
                                b(ad_unit3);
                            }
                        } else {
                            a(ad_unit3);
                        }
                    }
                } else {
                    return;
                }
                JSONObject jSONObject = mediationAdditionalData;
                int i3 = 1 + this.E;
                this.E = i3;
                a(z2, z3, i3, jSONObject, z4);
            } else if (this.i != null) {
                int length2 = ad_unitArr.length;
                while (i2 < length2) {
                    IronSource.AD_UNIT ad_unit4 = ad_unitArr[i2];
                    if (!this.z.contains(ad_unit4)) {
                        a(ad_unit4, true);
                    }
                    i2++;
                }
            }
        } catch (Exception e5) {
            q9.d().a((Throwable) e5);
            IronLog.INTERNAL.error(e5.toString());
        } catch (Throwable th) {
            throw th;
        }
    }

    public boolean a(h7 h7Var) {
        return this.e.b(ContextProvider.getInstance().getApplicationContext(), h7Var, IronSource.AD_UNIT.BANNER);
    }

    private boolean a(h.b bVar) {
        if (s.c().a() != s.d.INIT_IN_PROGRESS) {
            return false;
        }
        synchronized (this.f0) {
            this.f0.put(bVar.c(), bVar);
        }
        return true;
    }

    private boolean a(String str, int i2, int i3) {
        return str != null && str.length() >= i2 && str.length() <= i3;
    }

    public boolean a(boolean z2, qt qtVar) {
        a(qtVar);
        if (A()) {
            return true;
        }
        synchronized (this.l) {
            this.m = qtVar;
        }
        return b(qtVar.g(), z2, qtVar.c());
    }
}
