package com.inmobi.media;

import android.content.Context;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import android.util.SparseArray;
import androidx.core.app.NotificationCompat;
import androidx.recyclerview.widget.RecyclerView;
import com.google.android.gms.common.internal.ServiceSpecificExtraArgs;
import com.iab.omid.library.inmobi.Omid;
import com.inmobi.ads.AdMetaInfo;
import com.inmobi.ads.InMobiAdRequestStatus;
import com.inmobi.ads.WatermarkData;
import com.inmobi.commons.core.configs.AdConfig;
import com.inmobi.commons.core.configs.TelemetryConfig;
import com.ironsource.mediationsdk.utils.IronSourceConstants;
import com.mbridge.msdk.playercommon.exoplayer2.C;
import java.io.UnsupportedEncodingException;
import java.lang.ref.WeakReference;
import java.net.URLEncoder;
import java.util.ArrayList;
import java.util.BitSet;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Timer;
import java.util.TreeSet;
import java.util.concurrent.ScheduledExecutorService;
import kotlin.Pair;
import kotlin.Unit;
import kotlin.collections.EmptyList;
import kotlin.collections.HISPj7KHQ7;
import kotlin.jvm.functions.Function0;
import kotlin.jvm.functions.Function1;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o0oo0OOO.C6530OooOO0o;
import oOOO0O0O.o0oo0OOO.C6533OooOOOO;
import oOOO0O0O.o0oo0OOO.C6534OooOOOo;
import oOOO0O0O.o0oo0OOO.C6571SJowARcXwM;
import oOOO0O0O.oO0oO0.OooOO0;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import oOOO0O0O.oO0oOO0O.C8256OooO0oO;
import oOOO0O0O.oO0oOOoO.C8301R7N8DF4OVS;
import oOOO0O0O.oO0oOo00.C8337OooOOo0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public abstract class Q0 extends C5741ab implements Z1, C6065wc, C5863id, Z {
    public static final /* synthetic */ int L = 0;
    public boolean A;
    public String B;
    public final A C = A.a;
    public N D;
    public K5 E;
    public Y6 F;
    public final Handler G = new Handler(Looper.getMainLooper());
    public final LinkedHashMap H = new LinkedHashMap();
    public final S0 I = new S0(this);
    public WatermarkData J;
    public final J0 K = new J0(this);
    public byte a;

    /* renamed from: b  reason: collision with root package name */
    public AdConfig f4407b;
    public WeakReference c;
    public Ec d;
    public A0 e;
    public WeakReference f;
    public ArrayList g = new ArrayList();
    public C6018t7 h;
    public HashMap i;
    public C5810f5 j;
    public byte k;
    public Handler l;
    public boolean m;
    public Ya n;
    public boolean o;
    public boolean p;
    public boolean q;
    public boolean r;
    public C6062w9 s;
    public Y t;
    public C6067x0 u;
    public C6093yc v;
    public int w;
    public int x;
    public long y = -1;
    public TreeSet z = new TreeSet();

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0060, code lost:
        r0 = r0.o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public Q0(@org.jetbrains.annotations.NotNull android.content.Context r3, @org.jetbrains.annotations.NotNull com.inmobi.media.Y r4, @org.jetbrains.annotations.Nullable com.inmobi.media.E0 r5) {
        /*
            r2 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r3, r0)
            java.lang.String r0 = "adPlacement"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r4, r0)
            r2.<init>()
            java.util.ArrayList r0 = new java.util.ArrayList
            r0.<init>()
            r2.g = r0
            r0 = -1
            r2.y = r0
            java.util.TreeSet r0 = new java.util.TreeSet
            r0.<init>()
            r2.z = r0
            com.inmobi.media.A r0 = com.inmobi.media.A.a
            r2.C = r0
            android.os.Handler r0 = new android.os.Handler
            android.os.Looper r1 = android.os.Looper.getMainLooper()
            r0.<init>(r1)
            r2.G = r0
            java.util.LinkedHashMap r0 = new java.util.LinkedHashMap
            r0.<init>()
            r2.H = r0
            com.inmobi.media.S0 r0 = new com.inmobi.media.S0
            r0.<init>(r2)
            r2.I = r0
            com.inmobi.media.J0 r0 = new com.inmobi.media.J0
            r0.<init>(r2)
            r2.K = r0
            r2.toString()
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r3)
            r2.c = r0
            r2.t = r4
            java.lang.ref.WeakReference r3 = new java.lang.ref.WeakReference
            r3.<init>(r5)
            r2.f = r3
            com.inmobi.media.N r4 = new com.inmobi.media.N
            java.lang.String r5 = r2.q()
            com.inmobi.media.x0 r0 = r2.u
            if (r0 == 0) goto L_0x006b
            java.lang.Boolean r0 = r0.o()
            if (r0 == 0) goto L_0x006b
            boolean r0 = r0.booleanValue()
            goto L_0x006c
        L_0x006b:
            r0 = 0
        L_0x006c:
            r4.<init>(r3, r5, r0)
            r2.D = r4
            r2.n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.<init>(android.content.Context, com.inmobi.media.Y, com.inmobi.media.E0):void");
    }

    public static /* synthetic */ void R() {
    }

    public static /* synthetic */ void U() {
    }

    public static final /* synthetic */ String e() {
        return "Q0";
    }

    public final int A() {
        return this.x;
    }

    public long A0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "timeSincePodShow ", this));
        }
        if (this.A) {
            return System.currentTimeMillis() - this.y;
        }
        return -1;
    }

    @NotNull
    public final TreeSet<Integer> B() {
        return this.z;
    }

    public final C5878jd B0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "trySetTheLocalVideoDescriptor ", this));
        }
        C5834h m2 = m();
        if (m2 == null) {
            throw new IllegalStateException("No ad");
        } else if (!(m2 instanceof C6061w8)) {
            return null;
        } else {
            C6061w8 w8Var = (C6061w8) m2;
            C5864j b2 = Db.a().b(w8Var.a);
            if (b2 == null || !b2.a()) {
                throw new IllegalStateException("Asset not available in cache");
            }
            String str = b2.c;
            String str2 = w8Var.f4587b;
            String str3 = w8Var.c;
            ArrayList arrayList = w8Var.d;
            ArrayList arrayList2 = w8Var.e;
            AdConfig adConfig = this.f4407b;
            C8255OooO0o0.OooOO0(adConfig);
            return new C5878jd(str, str2, str3, arrayList, arrayList2, adConfig.getVastVideo());
        }
    }

    public final long C() {
        return this.y;
    }

    public final void C0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", "ad unloaded");
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).d("Q0", "AdUnit " + this + " state - UNLOADED");
        }
        d((byte) 8);
    }

    @Nullable
    public final Handler D() {
        return this.l;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0019, code lost:
        r0 = r0.u();
     */
    @org.jetbrains.annotations.NotNull
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String E() {
        /*
            r4 = this;
            com.inmobi.media.f5 r0 = r4.j
            if (r0 == 0) goto L_0x0013
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "markupType getter "
            java.lang.String r3 = "Q0"
            java.lang.String r1 = com.inmobi.media.C0.a(r3, r1, r2, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r3, r1)
        L_0x0013:
            com.inmobi.media.h r0 = r4.m()
            if (r0 == 0) goto L_0x001f
            java.lang.String r0 = r0.u()
            if (r0 != 0) goto L_0x0021
        L_0x001f:
            java.lang.String r0 = "unknown"
        L_0x0021:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.E():java.lang.String");
    }

    @Nullable
    public Integer F() {
        return null;
    }

    @Nullable
    public final C6018t7 G() {
        return this.h;
    }

    @Nullable
    public final C6062w9 H() {
        return this.s;
    }

    @NotNull
    public final Y I() {
        return this.t;
    }

    public abstract byte J();

    @Nullable
    public String K() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getPodAdContext ", this));
        }
        if (this.A) {
            return this.B;
        }
        return null;
    }

    @Nullable
    public final String L() {
        return c(0);
    }

    @Nullable
    public final Map<String, String> M() {
        return this.t.f();
    }

    @NotNull
    public JSONArray N() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getRenderableAdIndexes ", this));
        }
        JSONArray jSONArray = new JSONArray();
        Iterator it2 = this.z.iterator();
        while (it2.hasNext()) {
            Integer num = (Integer) it2.next();
            C8255OooO0o0.OooOO0(num);
            jSONArray.put(num.intValue());
        }
        return jSONArray;
    }

    public long O() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getShowTimeStamp ", this));
        }
        if (this.A) {
            return this.y;
        }
        return -1;
    }

    @NotNull
    public final Unit P() {
        E0 r2 = r();
        long currentTimeMillis = System.currentTimeMillis();
        if (a(r2, currentTimeMillis)) {
            return Unit.INSTANCE;
        }
        this.r = true;
        if (this.s == null) {
            this.s = new C6062w9(this);
        }
        A a2 = this.C;
        int hashCode = hashCode();
        C6029u4 u4Var = new C6029u4(this, currentTimeMillis, this.j);
        a2.getClass();
        A.a(hashCode, u4Var);
        return Unit.INSTANCE;
    }

    public final byte Q() {
        return this.a;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:6:0x0012, code lost:
        r0 = (r0 = (com.inmobi.media.C5834h) oOOO0O0O.oO0oO0.OooOO0.o0000((r0 = r0.f()))).w();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final java.lang.String S() {
        /*
            r1 = this;
            com.inmobi.media.x0 r0 = r1.u
            if (r0 == 0) goto L_0x0018
            java.util.LinkedList r0 = r0.f()
            if (r0 == 0) goto L_0x0018
            java.lang.Object r0 = oOOO0O0O.oO0oO0.OooOO0.o0000(r0)
            com.inmobi.media.h r0 = (com.inmobi.media.C5834h) r0
            if (r0 == 0) goto L_0x0018
            java.lang.String r0 = r0.w()
            if (r0 != 0) goto L_0x001a
        L_0x0018:
            java.lang.String r0 = ""
        L_0x001a:
            return r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.S():java.lang.String");
    }

    public final byte T() {
        return this.k;
    }

    public final void V() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleInterActive ", this));
        }
        A a2 = this.C;
        int hashCode = hashCode();
        I0 i0 = new I0(this);
        a2.getClass();
        A.a(hashCode, i0);
    }

    public final boolean W() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "hasAdExpired ", this));
        }
        C5834h m2 = m();
        if (m2 == null) {
            return false;
        }
        AdConfig adConfig = this.f4407b;
        C8255OooO0o0.OooOO0(adConfig);
        return m2.a(adConfig.getCacheConfig(q()).getTimeToLive());
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0004, code lost:
        r0 = r0.getRendering();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean X() {
        /*
            r2 = this;
            com.inmobi.commons.core.configs.AdConfig r0 = r2.f4407b
            if (r0 == 0) goto L_0x0018
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r0 = r0.getRendering()
            if (r0 == 0) goto L_0x0018
            boolean r0 = r0.getEnablePubMuteControl()
            r1 = 1
            if (r0 != r1) goto L_0x0018
            boolean r0 = com.inmobi.media.Kb.o()
            if (r0 == 0) goto L_0x0018
            goto L_0x0019
        L_0x0018:
            r1 = 0
        L_0x0019:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.X():boolean");
    }

    public final boolean Y() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "isBlockingStateForLoadWithResponse getter " + this + " state=" + this.a);
        }
        if (!C6015t4.a.a()) {
            g();
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.GDPR_COMPLIANCE_ENFORCED), true, 2141);
            return true;
        } else if (f0()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "Some of the dependency libraries for ");
                a2.append(q());
                a2.append(" not found");
                ((C5825g5) f5Var2).b("Q0", a2.toString());
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES), true, 2007);
            return true;
        } else {
            byte b2 = this.a;
            if (b2 == 1) {
                C5810f5 f5Var3 = this.j;
                if (f5Var3 != null) {
                    ((C5825g5) f5Var3).b("Q0", "load with reasponse called while loading");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOAD_WITH_RESPONSE_CALLED_WHILE_LOADING), false, 2001);
                return true;
            } else if (b2 != 7) {
                return false;
            } else {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b("Q0", "ad active before load");
                }
                b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_ACTIVE), false, 2003);
                return true;
            }
        }
    }

    public final boolean Z() {
        return this.o;
    }

    public abstract /* synthetic */ void a(int i2, @NotNull Ya ya);

    public void a(@NotNull Ya ya, boolean z2) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "onRenderProcessGone didCrash=" + z2 + " state=" + this.a);
        }
        byte b2 = this.a;
        if (b2 == 0) {
            short s2 = z2 ? (short) 2214 : 2213;
            m0();
            ya.a(z2, s2);
        } else if (b2 == 1) {
            short s3 = z2 ? (short) 2216 : 2215;
            m0();
            b(s3);
            E0 r2 = r();
            if (r2 != null) {
                r2.a(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } else if (b2 == 3) {
            ya.a(z2, z2 ? (short) 2226 : 2225);
        } else if (b2 == 2) {
            m0();
            b(z2 ? (short) 2218 : 2217);
            E0 r3 = r();
            if (r3 != null) {
                r3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
            }
        } else if (b2 != 4 && b2 != 6 && b2 != 7 && b2 == 8) {
            ya.a(z2, z2 ? (short) 2240 : 2241);
        }
    }

    public final boolean a0() {
        return this.m;
    }

    public abstract /* synthetic */ void b();

    public final boolean b0() {
        return this.A;
    }

    @Nullable
    public final String c(int i2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getPubContent ", this));
        }
        if (i2 > 0 && !this.A) {
            return "";
        }
        C5834h a2 = a(i2);
        if (a2 != null) {
            return a2.x();
        }
        return null;
    }

    public void c0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "load  ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.c = SystemClock.elapsedRealtime();
        a((Function0) new K0(this), (Function1) new L0(this));
    }

    public final void d(byte b2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "from ");
            a2.append(this.a);
            a2.append(" to ");
            a2.append(b2);
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).d("Q0", a2.toString());
        }
        this.a = b2;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:40:0x00d5, code lost:
        r6 = (r6 = r6.f()).get(r5);
     */
    /* JADX WARNING: Removed duplicated region for block: B:34:0x00bb  */
    /* JADX WARNING: Removed duplicated region for block: B:50:0x00f4 A[RETURN] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x00f5  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void d0() throws java.lang.IllegalStateException {
        /*
            r8 = this;
            com.inmobi.media.f5 r0 = r8.j
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "Q0"
            if (r0 == 0) goto L_0x0013
            java.lang.String r3 = "loadAd_ "
            java.lang.String r3 = com.inmobi.media.C0.a(r2, r1, r3, r8)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r2, r3)
        L_0x0013:
            com.inmobi.media.h r0 = r8.m()
            r3 = 0
            if (r0 != 0) goto L_0x001b
            goto L_0x0021
        L_0x001b:
            boolean r4 = r8.W()
            if (r4 == 0) goto L_0x0022
        L_0x0021:
            r0 = r3
        L_0x0022:
            if (r0 == 0) goto L_0x010e
            java.lang.String r4 = r0.u()
            int r5 = r4.hashCode()
            r6 = -1084172778(0xffffffffbf60d616, float:-0.8782667)
            if (r5 == r6) goto L_0x004e
            r6 = 3213227(0x3107ab, float:4.50269E-39)
            if (r5 == r6) goto L_0x0045
            r6 = 1236050372(0x49aca1c4, float:1414200.5)
            if (r5 == r6) goto L_0x003c
            goto L_0x0056
        L_0x003c:
            java.lang.String r5 = "htmlUrl"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00b0
            goto L_0x0056
        L_0x0045:
            java.lang.String r5 = "html"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x00b0
            goto L_0x0056
        L_0x004e:
            java.lang.String r5 = "inmobiJson"
            boolean r4 = r4.equals(r5)
            if (r4 != 0) goto L_0x0088
        L_0x0056:
            com.inmobi.media.f5 r3 = r8.j
            if (r3 == 0) goto L_0x0070
            java.lang.String r4 = "Can not handle fallback for"
            java.lang.StringBuilder r1 = com.inmobi.media.C5871j6.a(r2, r1, r4)
            java.lang.String r4 = r0.u()
            r1.append(r4)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.b(r2, r1)
        L_0x0070:
            java.lang.IllegalStateException r1 = new java.lang.IllegalStateException
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Can not handle fallback for markup type: "
            r2.<init>(r3)
            java.lang.String r0 = r0.u()
            r2.append(r0)
            java.lang.String r0 = r2.toString()
            r1.<init>(r0)
            throw r1
        L_0x0088:
            com.inmobi.media.f5 r4 = r8.j
            if (r4 == 0) goto L_0x00a2
            java.lang.String r5 = "Loading ad with impressionId : "
            java.lang.StringBuilder r1 = com.inmobi.media.C5871j6.a(r2, r1, r5)
            java.lang.String r5 = r0.s()
            r1.append(r5)
            java.lang.String r1 = r1.toString()
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            r4.a(r2, r1)
        L_0x00a2:
            com.inmobi.media.x0 r1 = r8.u
            if (r1 == 0) goto L_0x00b0
            com.inmobi.commons.core.configs.AdConfig r2 = r8.f4407b
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            com.inmobi.media.f5 r4 = r8.j
            r1.a((com.inmobi.commons.core.configs.AdConfig) r2, (com.inmobi.media.C5863id) r8, (com.inmobi.media.C5810f5) r4)
        L_0x00b0:
            java.lang.String r1 = "win_beacon"
            java.util.List r0 = r0.c(r1)
            boolean r2 = r8.A
            r4 = 1
            if (r2 == 0) goto L_0x00f2
            com.inmobi.media.x0 r2 = r8.u
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            java.util.LinkedList r2 = r2.f()
            int r2 = r2.size()
            r5 = r4
        L_0x00c9:
            if (r5 >= r2) goto L_0x00f2
            com.inmobi.media.x0 r6 = r8.u
            if (r6 == 0) goto L_0x00e2
            java.util.LinkedList r6 = r6.f()
            if (r6 == 0) goto L_0x00e2
            java.lang.Object r6 = r6.get(r5)
            com.inmobi.media.h r6 = (com.inmobi.media.C5834h) r6
            if (r6 == 0) goto L_0x00e2
            java.util.List r6 = r6.c(r1)
            goto L_0x00e3
        L_0x00e2:
            r6 = r3
        L_0x00e3:
            if (r6 == 0) goto L_0x00ef
            boolean r7 = r0 instanceof java.util.LinkedList
            if (r7 == 0) goto L_0x00ef
            r7 = r0
            java.util.LinkedList r7 = (java.util.LinkedList) r7
            r7.addAll(r6)
        L_0x00ef:
            int r5 = r5 + 1
            goto L_0x00c9
        L_0x00f2:
            if (r0 != 0) goto L_0x00f5
            return
        L_0x00f5:
            java.util.Iterator r0 = r0.iterator()
        L_0x00f9:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x010d
            java.lang.Object r1 = r0.next()
            java.lang.String r1 = (java.lang.String) r1
            com.inmobi.media.u2 r2 = com.inmobi.media.C6027u2.a
            com.inmobi.media.f5 r3 = r8.j
            r2.a((java.lang.String) r1, (boolean) r4, (com.inmobi.media.C5810f5) r3)
            goto L_0x00f9
        L_0x010d:
            return
        L_0x010e:
            java.lang.IllegalStateException r0 = new java.lang.IllegalStateException
            java.lang.String r1 = "Unable to get topAd"
            r0.<init>(r1)
            throw r0
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.d0():void");
    }

    public final void e0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "makeUnitActive ", this));
        }
        this.o = false;
    }

    public final void f(@NotNull E0 e0) {
        C8255OooO0o0.OooOOO0(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onLoadSuccess ", this));
        }
        AdMetaInfo l2 = l();
        if (l2 == null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "load success - ad unit null");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2107);
            return;
        }
        b((byte) 1);
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("Q0", "callback - onAdLoadSucceeded");
        }
        e0.c(l2);
    }

    public boolean f0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "missingPrerequisitesForAd ", this));
        }
        try {
            C8256OooO0oO.Wja3o2vx62(RecyclerView.class).getSimpleName();
            C8256OooO0oO.Wja3o2vx62(C1653OooO0O0.class).getSimpleName();
            return false;
        } catch (NoClassDefFoundError unused) {
            return true;
        }
    }

    public final void g(int i2) {
        this.w = i2;
    }

    public void g0() {
        S0 s0 = this.I;
        s0.getClass();
        s0.h = SystemClock.elapsedRealtime();
    }

    public final void h(int i2) {
        this.x = i2;
    }

    @NotNull
    public final S h0() {
        String str;
        Integer num;
        Integer num2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "prepareAdRequest ", this));
        }
        Context t2 = t();
        C5992r9 r9Var = null;
        C6020t9 t9Var = t2 != null ? new C6020t9(t2, this.j) : null;
        AdConfig adConfig = this.f4407b;
        String url = adConfig != null ? adConfig.getUrl() : null;
        AdConfig adConfig2 = this.f4407b;
        C8255OooO0o0.OooOO0(adConfig2);
        Kc kc = new Kc(adConfig2.getIncludeIdParams());
        ArrayList a2 = Db.a().a();
        if (a2.isEmpty()) {
            str = null;
        } else {
            JSONArray jSONArray = new JSONArray();
            Iterator it2 = a2.iterator();
            while (it2.hasNext()) {
                try {
                    jSONArray.put(URLEncoder.encode(((C5864j) it2.next()).f4515b, C.UTF8_NAME));
                } catch (UnsupportedEncodingException unused) {
                }
            }
            str = jSONArray.toString();
        }
        Y y2 = this.t;
        if (t9Var != null) {
            if (!t9Var.d) {
                C5810f5 f5Var2 = t9Var.f4571b;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("NovatiqDataHandler", "Novatiq disabled. skip");
                }
                r9Var = new C5992r9(HISPj7KHQ7.BsUTWEAMAI());
            } else {
                r9Var = new C5992r9(HISPj7KHQ7.cWbN6pumKk(new Pair("n-h-id", t9Var.c)));
            }
        }
        C5992r9 r9Var2 = r9Var;
        C5810f5 f5Var3 = this.j;
        AdConfig adConfig3 = this.f4407b;
        S s2 = new S(url, kc, str, y2, r9Var2, f5Var3, adConfig3 != null ? adConfig3.getApplyGzipReq() : false);
        s2.C = this.t.i();
        s2.B = q();
        s2.A = "unifiedSdkJson";
        s2.D = o();
        Y6 y6 = this.F;
        int i2 = 15000;
        s2.p = (y6 == null || (num2 = y6.d) == null) ? 15000 : num2.intValue();
        Y6 y62 = this.F;
        if (!(y62 == null || (num = y62.d) == null)) {
            i2 = num.intValue();
        }
        s2.q = i2;
        s2.o = X();
        return s2;
    }

    public final void i() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireAdServedBeacon ", this));
        }
        C6066x k2 = k();
        if (k2 != null) {
            k2.a((byte) 2, (Map) null);
        }
    }

    @NotNull
    public Ec i0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "provideTimeoutConfigurations ", this));
        }
        Ec ec = this.d;
        C8255OooO0o0.OooOO0(ec);
        return ec;
    }

    @Nullable
    public final AdConfig j() {
        return this.f4407b;
    }

    public abstract void j0();

    @Nullable
    public final C6066x k() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adMarkupContainer getter ", this));
        }
        byte b2 = this.a;
        String E2 = E();
        int hashCode = E2.hashCode();
        if (hashCode != -1084172778) {
            if (hashCode != 3213227) {
                if (!(hashCode != 1236050372 || !E2.equals("htmlUrl") || b2 == 0 || 1 == b2 || 3 == b2 || 8 == b2)) {
                    return w();
                }
            } else if (!(!E2.equals("html") || b2 == 0 || 1 == b2 || 3 == b2 || 8 == b2)) {
                return w();
            }
        } else if (!(!E2.equals("inmobiJson") || b2 == 0 || 1 == b2 || 3 == b2 || 2 == b2)) {
            return this.h;
        }
        return null;
    }

    public void k0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "resetContainersForNextAd ", this));
        }
        C6018t7 t7Var = this.h;
        if (t7Var != null) {
            t7Var.b();
        }
        this.h = null;
        int size = this.g.size();
        int i2 = this.x;
        if (size > i2 && this.g.get(i2) != null) {
            a(this.x, false);
        }
    }

    @Nullable
    public final AdMetaInfo l() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adMetaInfo getter ", this));
        }
        C5834h m2 = m();
        if (m2 != null) {
            return m2.d();
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0010, code lost:
        r0 = r0.s();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.inmobi.media.C6031u6 l0() {
        /*
            r13 = this;
            com.inmobi.media.u6 r11 = new com.inmobi.media.u6
            com.inmobi.media.Y r0 = r13.t
            long r1 = r0.l()
            com.inmobi.media.h r0 = r13.u()
            java.lang.String r3 = ""
            if (r0 == 0) goto L_0x0019
            java.lang.String r0 = r0.s()
            if (r0 != 0) goto L_0x0017
            goto L_0x0019
        L_0x0017:
            r4 = r0
            goto L_0x001a
        L_0x0019:
            r4 = r3
        L_0x001a:
            com.inmobi.media.Y r0 = r13.t
            java.lang.String r0 = r0.m()
            java.lang.String r5 = java.lang.String.valueOf(r0)
            java.lang.String r6 = r13.q()
            java.lang.String r7 = r13.E()
            com.inmobi.media.h r0 = r13.u()
            if (r0 == 0) goto L_0x003b
            java.lang.String r0 = r0.p()
            if (r0 != 0) goto L_0x0039
            goto L_0x003b
        L_0x0039:
            r8 = r0
            goto L_0x003c
        L_0x003b:
            r8 = r3
        L_0x003c:
            com.inmobi.media.h r0 = r13.u()
            if (r0 == 0) goto L_0x004b
            java.lang.String r0 = r0.w()
            if (r0 != 0) goto L_0x0049
            goto L_0x004b
        L_0x0049:
            r9 = r0
            goto L_0x004c
        L_0x004b:
            r9 = r3
        L_0x004c:
            com.inmobi.media.x0 r0 = r13.u
            if (r0 == 0) goto L_0x005c
            java.lang.Boolean r0 = r0.o()
            if (r0 == 0) goto L_0x005c
            boolean r0 = r0.booleanValue()
        L_0x005a:
            r10 = r0
            goto L_0x005e
        L_0x005c:
            r0 = 0
            goto L_0x005a
        L_0x005e:
            com.inmobi.media.h r0 = r13.u()
            if (r0 == 0) goto L_0x006d
            java.lang.String r0 = r0.t()
            if (r0 != 0) goto L_0x006b
            goto L_0x006d
        L_0x006b:
            r12 = r0
            goto L_0x006e
        L_0x006d:
            r12 = r3
        L_0x006e:
            r0 = r11
            r3 = r4
            r4 = r5
            r5 = r6
            r6 = r7
            r7 = r8
            r8 = r9
            r9 = r10
            r10 = r12
            r0.<init>(r1, r3, r4, r5, r6, r7, r8, r9, r10)
            return r11
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.l0():com.inmobi.media.u6");
    }

    @Nullable
    public final C5834h m() {
        return a(0);
    }

    public final void m0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        d((byte) 3);
        b((byte) 1);
    }

    @Nullable
    public final String n() {
        C6067x0 x0Var = this.u;
        if (x0Var != null) {
            return x0Var.c();
        }
        return null;
    }

    /* JADX WARNING: type inference failed for: r0v1, types: [com.inmobi.commons.core.configs.Config] */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Unknown variable types count: 1 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void n0() {
        /*
            r4 = this;
            r4.toString()
            java.lang.String r0 = com.inmobi.media.Kb.b()
            java.util.LinkedHashMap r1 = com.inmobi.media.K2.a
            java.lang.String r1 = "ads"
            r2 = 0
            com.inmobi.commons.core.configs.Config r0 = com.inmobi.media.I2.a(r1, r0, r2)
            boolean r1 = r0 instanceof com.inmobi.commons.core.configs.AdConfig
            if (r1 == 0) goto L_0x0017
            r2 = r0
            com.inmobi.commons.core.configs.AdConfig r2 = (com.inmobi.commons.core.configs.AdConfig) r2
        L_0x0017:
            r4.f4407b = r2
            com.inmobi.media.f5 r0 = r4.j
            if (r0 == 0) goto L_0x002c
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "timeOutConfiguration getter "
            java.lang.String r3 = "Q0"
            java.lang.String r1 = com.inmobi.media.C0.a(r3, r1, r2, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r3, r1)
        L_0x002c:
            com.inmobi.commons.core.configs.AdConfig r0 = r4.f4407b
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r0)
            com.inmobi.media.Ec r0 = r0.getTimeouts()
            r4.d = r0
            r0 = 0
            r4.d((byte) r0)
            com.inmobi.media.A0 r1 = new com.inmobi.media.A0
            com.inmobi.media.Y r2 = r4.t
            r1.<init>(r4, r4, r2)
            r4.e = r1
            java.util.HashMap r1 = new java.util.HashMap
            r1.<init>()
            r4.i = r1
            r1 = -1
            r4.k = r1
            android.os.Handler r1 = new android.os.Handler
            android.os.Looper r2 = android.os.Looper.getMainLooper()
            r1.<init>(r2)
            r4.l = r1
            r4.m = r0
            com.inmobi.media.yc r0 = new com.inmobi.media.yc
            r0.<init>(r4)
            r4.v = r0
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.n0():void");
    }

    public HashMap o() {
        return new HashMap();
    }

    public final boolean o0() {
        Unit unit;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "shouldBlockLoadAd ", this));
        }
        C5834h m2 = m();
        if (m2 != null && 4 == this.a && !W()) {
            E0 r2 = r();
            if (r2 != null) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("Q0", "ad is ready - load success");
                }
                f(r2);
                unit = Unit.INSTANCE;
            } else {
                unit = null;
            }
            if (unit == null) {
                b(2188);
            }
            return true;
        } else if (m2 == null) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2131);
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("Q0", "ad no longer available");
            }
            return true;
        } else if (2 != this.a) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2132);
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "ad no longer available. state - ");
                a2.append(this.a);
                ((C5825g5) f5Var4).b("Q0", a2.toString());
            }
            return true;
        } else if (!W()) {
            return false;
        } else {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.AD_NO_LONGER_AVAILABLE), true, 2133);
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                ((C5825g5) f5Var5).b("Q0", "ad is expired");
            }
            return true;
        }
    }

    @NotNull
    public final A0 p() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "adStore getter ", this));
        }
        if (this.e == null) {
            this.e = new A0(this, this, this.t);
        }
        A0 a0 = this.e;
        C8255OooO0o0.OooOO0(a0);
        return a0;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x000e, code lost:
        r0 = r2.f4407b;
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean p0() {
        /*
            r2 = this;
            com.inmobi.media.Y r0 = r2.t
            java.lang.String r0 = r0.m()
            java.lang.String r1 = "AB"
            boolean r0 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r0, r1)
            if (r0 == 0) goto L_0x001a
            com.inmobi.commons.core.configs.AdConfig r0 = r2.f4407b
            if (r0 == 0) goto L_0x001a
            boolean r0 = r0.getSkipNetCheckHB()
            r1 = 1
            if (r0 != r1) goto L_0x001a
            goto L_0x001b
        L_0x001a:
            r1 = 0
        L_0x001b:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.p0():boolean");
    }

    @NotNull
    public abstract String q();

    public void q0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "signalAvailabilityChange ", this));
        }
    }

    @Nullable
    public final E0 r() {
        C5810f5 f5Var;
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "adUnitEventListener getter ", this));
        }
        E0 e0 = (E0) this.f.get();
        if (e0 == null && (f5Var = this.j) != null) {
            ((C5825g5) f5Var).b("InMobi", "Listener was garbage collected. Unable to give callback");
        }
        return e0;
    }

    public void r0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "signalSuccess ", this));
        }
    }

    @NotNull
    public final S0 s() {
        return this.I;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r0v6, resolved type: java.lang.Object} */
    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r1v4, resolved type: com.inmobi.media.Ya} */
    /* JADX WARNING: Code restructure failed: missing block: B:11:0x002e, code lost:
        r0 = (r0 = r0.f()).get(r8.w);
     */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void s0() {
        /*
            r8 = this;
            java.lang.String r0 = "Loading ad with impressionId : "
            com.inmobi.media.f5 r1 = r8.j
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "Q0"
            if (r1 == 0) goto L_0x0015
            java.lang.String r4 = "startLoadingHTMLAd "
            java.lang.String r4 = com.inmobi.media.C0.a(r3, r2, r4, r8)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.c(r3, r4)
        L_0x0015:
            r1 = 0
            int r4 = r8.w     // Catch:{ Exception -> 0x003d }
            r8.e((int) r4)     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.f5 r4 = r8.j     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x004d
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d }
            r5.<init>(r0)     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.x0 r0 = r8.u     // Catch:{ Exception -> 0x003d }
            if (r0 == 0) goto L_0x0040
            java.util.LinkedList r0 = r0.f()     // Catch:{ Exception -> 0x003d }
            if (r0 == 0) goto L_0x0040
            int r6 = r8.w     // Catch:{ Exception -> 0x003d }
            java.lang.Object r0 = r0.get(r6)     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.h r0 = (com.inmobi.media.C5834h) r0     // Catch:{ Exception -> 0x003d }
            if (r0 == 0) goto L_0x0040
            java.lang.String r0 = r0.s()     // Catch:{ Exception -> 0x003d }
            goto L_0x0041
        L_0x003d:
            r0 = move-exception
            goto L_0x00ca
        L_0x0040:
            r0 = r1
        L_0x0041:
            r5.append(r0)     // Catch:{ Exception -> 0x003d }
            java.lang.String r0 = r5.toString()     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ Exception -> 0x003d }
            r4.a(r3, r0)     // Catch:{ Exception -> 0x003d }
        L_0x004d:
            java.util.ArrayList r0 = r8.g     // Catch:{ Exception -> 0x003d }
            int r4 = r8.w     // Catch:{ Exception -> 0x003d }
            java.lang.Object r0 = r0.get(r4)     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.Ya r0 = (com.inmobi.media.Ya) r0     // Catch:{ Exception -> 0x003d }
            java.lang.String r4 = r8.E()     // Catch:{ Exception -> 0x003d }
            java.lang.String r5 = "html"
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r5)     // Catch:{ Exception -> 0x003d }
            java.lang.String r6 = "htmlUrl"
            java.lang.String r7 = "loading into weview for "
            if (r5 == 0) goto L_0x008c
            com.inmobi.media.f5 r4 = r8.j     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x0080
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d }
            r5.<init>(r7)     // Catch:{ Exception -> 0x003d }
            java.lang.String r7 = r8.E()     // Catch:{ Exception -> 0x003d }
            r5.append(r7)     // Catch:{ Exception -> 0x003d }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ Exception -> 0x003d }
            r4.a(r3, r5)     // Catch:{ Exception -> 0x003d }
        L_0x0080:
            if (r0 == 0) goto L_0x00b6
            int r4 = r8.w     // Catch:{ Exception -> 0x003d }
            java.lang.String r4 = r8.c((int) r4)     // Catch:{ Exception -> 0x003d }
            r0.c((java.lang.String) r4)     // Catch:{ Exception -> 0x003d }
            goto L_0x00b6
        L_0x008c:
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r6)     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x00b6
            com.inmobi.media.f5 r4 = r8.j     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x00ab
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003d }
            r5.<init>(r7)     // Catch:{ Exception -> 0x003d }
            java.lang.String r7 = r8.E()     // Catch:{ Exception -> 0x003d }
            r5.append(r7)     // Catch:{ Exception -> 0x003d }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x003d }
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4     // Catch:{ Exception -> 0x003d }
            r4.a(r3, r5)     // Catch:{ Exception -> 0x003d }
        L_0x00ab:
            if (r0 == 0) goto L_0x00b6
            int r4 = r8.w     // Catch:{ Exception -> 0x003d }
            java.lang.String r4 = r8.c((int) r4)     // Catch:{ Exception -> 0x003d }
            r0.d((java.lang.String) r4)     // Catch:{ Exception -> 0x003d }
        L_0x00b6:
            r4 = 1
            r8.a((boolean) r4, (com.inmobi.media.Ya) r0)     // Catch:{ Exception -> 0x003d }
            if (r0 == 0) goto L_0x0106
            java.lang.String r4 = r8.E()     // Catch:{ Exception -> 0x003d }
            boolean r4 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r4, r6)     // Catch:{ Exception -> 0x003d }
            if (r4 == 0) goto L_0x0106
            r8.k(r0)     // Catch:{ Exception -> 0x003d }
            goto L_0x0106
        L_0x00ca:
            com.inmobi.media.f5 r4 = r8.j
            if (r4 == 0) goto L_0x00dd
            java.lang.String r5 = "Loading ad markup into container encountered an unexpected error: "
            java.lang.StringBuilder r2 = com.inmobi.media.C5871j6.a(r3, r2, r5)
            java.lang.String r2 = com.inmobi.media.Ed.a(r0, r2)
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            r4.a(r3, r2)
        L_0x00dd:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r0)
            int r0 = r8.w
            if (r0 < 0) goto L_0x0101
            java.util.ArrayList r2 = r8.g
            int r2 = r2.size()
            if (r0 >= r2) goto L_0x0101
            java.util.ArrayList r0 = r8.g
            int r1 = r8.w
            java.lang.Object r0 = r0.get(r1)
            r1 = r0
            com.inmobi.media.Ya r1 = (com.inmobi.media.Ya) r1
        L_0x0101:
            r0 = 2135(0x857, float:2.992E-42)
            r8.a((com.inmobi.media.Ya) r1, (short) r0)
        L_0x0106:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.s0():void");
    }

    @Nullable
    public final Context t() {
        WeakReference weakReference = this.c;
        if (weakReference != null) {
            return (Context) weakReference.get();
        }
        return null;
    }

    public final void t0() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadCalled ", this));
        }
        HashMap hashMap = new HashMap();
        c(hashMap);
        c("AdLoadCalled", (Map<String, Object>) hashMap);
    }

    public final C5834h u() {
        return this.A ? a(this.w) : m();
    }

    public final void u0() {
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "submitAdLoadSuccessfulEvent ADunit markuptype : ");
            a2.append(E());
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).c("Q0", a2.toString());
        }
        HashMap hashMap = new HashMap();
        long j2 = this.I.c;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        hashMap.put("markupType", E());
        C5834h u2 = u();
        if (!(u2 == null || (p2 = u2.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        K5 k5 = this.E;
        if (k5 != null) {
            hashMap.put("retryCount", Integer.valueOf(k5.f4373b));
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdLoadSuccessful", (Map<String, Object>) hashMap);
    }

    @NotNull
    public final A v() {
        return this.C;
    }

    public final void v0() {
        String p2;
        Boolean o2;
        HashMap hashMap = new HashMap();
        c(hashMap);
        hashMap.put("markupType", E());
        long j2 = this.I.h;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        hashMap.put("metadataBlob", S());
        K5 k5 = this.E;
        if (k5 != null) {
            hashMap.put("retryCount", Integer.valueOf(k5.f4373b));
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        C5834h u2 = u();
        if (!(u2 == null || (p2 = u2.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        c("ParseSuccess", (Map<String, Object>) hashMap);
    }

    @Nullable
    public Ya w() {
        if (this.g.size() <= 0 || this.x >= this.g.size()) {
            return null;
        }
        return (Ya) this.g.get(this.x);
    }

    public final void w0() {
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowCalled ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.e = SystemClock.elapsedRealtime();
        HashMap hashMap = new HashMap();
        hashMap.put("markupType", E());
        long j2 = this.I.i;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        C5834h a2 = this.A ? a(this.x) : m();
        if (!(a2 == null || (p2 = a2.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdShowCalled", (Map<String, Object>) hashMap);
    }

    @Nullable
    public final Ya x() {
        return this.n;
    }

    public final void x0() {
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowSuccess ", this));
        }
        HashMap hashMap = new HashMap();
        long j2 = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        hashMap.put("markupType", E());
        C5834h a2 = this.A ? a(this.x) : m();
        if (!(a2 == null || (p2 = a2.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c("AdShowSuccessful", (Map<String, Object>) hashMap);
    }

    @Nullable
    public final C6067x0 y() {
        return this.u;
    }

    public final void y0() {
        HashMap hashMap = new HashMap();
        c(hashMap);
        c("AdGetSignalsCalled", (Map<String, Object>) hashMap);
    }

    public final int z() {
        return this.w;
    }

    public final void z0() {
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "submitRenderSuccessEvent ADunit markuptype : ");
            a2.append(E());
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).c("Q0", a2.toString());
        }
        HashMap hashMap = new HashMap();
        long j2 = this.I.g;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        hashMap.put("markupType", E());
        C5834h a3 = this.A ? a(this.x) : m();
        if (!(a3 == null || (p2 = a3.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        K5 k5 = this.E;
        if (k5 != null) {
            hashMap.put("retryCount", Integer.valueOf(k5.f4373b));
        }
        hashMap.put("plType", Byte.valueOf(J()));
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("RenderSuccess", (Map<String, Object>) hashMap);
    }

    public final void e(@Nullable C6067x0 x0Var) {
        this.u = x0Var;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        r2 = r2.o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void g(@org.jetbrains.annotations.Nullable com.inmobi.media.E0 r5) {
        /*
            r4 = this;
            com.inmobi.media.f5 r0 = r4.j
            if (r0 == 0) goto L_0x0013
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "adUnitEventListener setter "
            java.lang.String r3 = "Q0"
            java.lang.String r1 = com.inmobi.media.C0.a(r3, r1, r2, r4)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r3, r1)
        L_0x0013:
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r5)
            r4.f = r0
            com.inmobi.media.N r5 = new com.inmobi.media.N
            java.lang.String r1 = r4.q()
            com.inmobi.media.x0 r2 = r4.u
            if (r2 == 0) goto L_0x002f
            java.lang.Boolean r2 = r2.o()
            if (r2 == 0) goto L_0x002f
            boolean r2 = r2.booleanValue()
            goto L_0x0030
        L_0x002f:
            r2 = 0
        L_0x0030:
            r5.<init>(r0, r1, r2)
            r4.D = r5
            com.inmobi.media.f5 r0 = r4.j
            if (r0 == 0) goto L_0x003b
            r5.f = r0
        L_0x003b:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.g(com.inmobi.media.E0):void");
    }

    public void h(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdReady ", this));
        }
        if (this.o || t() == null) {
            b(2186);
            return;
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new C6533OooOOOO(this, ya, 1));
        } else {
            b(2187);
        }
    }

    public void j(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        byte b2 = this.a;
        if (b2 == 2) {
            C0();
            b((byte) 1);
            E0 r2 = r();
            InMobiAdRequestStatus inMobiAdRequestStatus = new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR);
            if (r2 != null) {
                r2.a(this, inMobiAdRequestStatus);
            } else {
                C5810f5 f5Var = this.j;
                if (f5Var != null) {
                    ((C5825g5) f5Var).a();
                }
            }
            b(2238);
            ya.b();
        } else if (b2 == 4) {
            n(ya);
            ya.b();
            b((byte) 4);
        } else if (b2 == 6 || b2 == 7) {
            o(ya);
        } else {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "onUnloadCalled - invalid state - ");
                a2.append(this.a);
                ((C5825g5) f5Var2).b("Q0", a2.toString());
            }
        }
    }

    public void m(Ya ya) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "Render view signaled ad ready, for index ");
            a2.append(this.g.indexOf(ya));
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).a("Q0", a2.toString());
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("Q0", "==== CHECKPOINT REACHED - LOAD SUCCESS ====");
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).b();
        }
    }

    public void n(@NotNull Ya ya) {
        int l2;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "onAdUnloadedAfterLoadSuccess");
        }
        if (!this.A || (l2 = l(ya)) <= this.x) {
            C0();
        } else {
            this.z.remove(Integer.valueOf(l2));
        }
    }

    public void o(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "onAdUnloadedAfterShowSuccess");
        }
        ya.a();
        b((byte) 4);
    }

    public final void b(boolean z2) {
        this.m = z2;
    }

    /* JADX WARNING: Removed duplicated region for block: B:32:0x008c A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:35:0x0096 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:48:0x0129 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:51:0x0138 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:54:0x0144 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:57:0x0161 A[Catch:{ Exception -> 0x003a }] */
    /* JADX WARNING: Removed duplicated region for block: B:65:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void e(int r22) {
        /*
            r21 = this;
            r1 = r21
            r0 = r22
            com.inmobi.media.f5 r2 = r1.j
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "Q0"
            if (r2 == 0) goto L_0x0017
            java.lang.String r5 = "initializeHtmlAdContainer "
            java.lang.String r5 = com.inmobi.media.C0.a(r4, r3, r5, r1)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.a(r4, r5)
        L_0x0017:
            android.content.Context r7 = r21.t()
            if (r7 != 0) goto L_0x001e
            return
        L_0x001e:
            java.util.ArrayList r2 = r1.g     // Catch:{ Exception -> 0x003a }
            java.lang.Object r2 = r2.get(r0)     // Catch:{ Exception -> 0x003a }
            if (r2 == 0) goto L_0x003d
            java.util.ArrayList r2 = r1.g     // Catch:{ Exception -> 0x003a }
            java.lang.Object r2 = r2.get(r0)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.Ya r2 = (com.inmobi.media.Ya) r2     // Catch:{ Exception -> 0x003a }
            if (r2 == 0) goto L_0x018c
            java.util.concurrent.atomic.AtomicBoolean r2 = r2.D     // Catch:{ Exception -> 0x003a }
            boolean r2 = r2.get()     // Catch:{ Exception -> 0x003a }
            r5 = 1
            if (r2 != r5) goto L_0x018c
            goto L_0x003d
        L_0x003a:
            r0 = move-exception
            goto L_0x0165
        L_0x003d:
            com.inmobi.media.h r2 = r21.a((int) r22)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.bb r15 = r1.a((int) r0, (com.inmobi.media.C5834h) r2)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.Ya r5 = new com.inmobi.media.Ya     // Catch:{ Exception -> 0x003a }
            byte r8 = r21.J()     // Catch:{ Exception -> 0x003a }
            java.util.HashMap r6 = r1.i     // Catch:{ Exception -> 0x003a }
            r18 = 0
            if (r6 == 0) goto L_0x005d
            java.lang.Integer r9 = java.lang.Integer.valueOf(r22)     // Catch:{ Exception -> 0x003a }
            java.lang.Object r6 = r6.get(r9)     // Catch:{ Exception -> 0x003a }
            java.util.Set r6 = (java.util.Set) r6     // Catch:{ Exception -> 0x003a }
            r9 = r6
            goto L_0x005f
        L_0x005d:
            r9 = r18
        L_0x005f:
            com.inmobi.media.h r6 = r21.a((int) r22)     // Catch:{ Exception -> 0x003a }
            if (r6 == 0) goto L_0x006b
            java.lang.String r6 = r6.s()     // Catch:{ Exception -> 0x003a }
            r10 = r6
            goto L_0x006d
        L_0x006b:
            r10 = r18
        L_0x006d:
            if (r2 == 0) goto L_0x0078
            java.lang.String r6 = r2.t()     // Catch:{ Exception -> 0x003a }
            if (r6 != 0) goto L_0x0076
            goto L_0x0078
        L_0x0076:
            r12 = r6
            goto L_0x007b
        L_0x0078:
            java.lang.String r6 = "DEFAULT"
            goto L_0x0076
        L_0x007b:
            com.inmobi.media.f5 r13 = r1.j     // Catch:{ Exception -> 0x003a }
            r17 = 80
            r11 = 0
            r19 = 0
            r6 = r5
            r16 = r13
            r13 = r19
            r6.<init>(r7, r8, r9, r10, r11, r12, r13, r15, r16, r17)     // Catch:{ Exception -> 0x003a }
            if (r2 == 0) goto L_0x0090
            java.lang.String r18 = r2.p()     // Catch:{ Exception -> 0x003a }
        L_0x0090:
            r6 = r18
            com.inmobi.media.f5 r7 = r5.i     // Catch:{ Exception -> 0x003a }
            if (r7 == 0) goto L_0x00b6
            java.lang.String r8 = com.inmobi.media.Ya.P0     // Catch:{ Exception -> 0x003a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r8, r3)     // Catch:{ Exception -> 0x003a }
            java.lang.StringBuilder r9 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x003a }
            java.lang.String r10 = "creativeType "
            r9.<init>(r10)     // Catch:{ Exception -> 0x003a }
            r9.append(r5)     // Catch:{ Exception -> 0x003a }
            r10 = 32
            r9.append(r10)     // Catch:{ Exception -> 0x003a }
            r9.append(r6)     // Catch:{ Exception -> 0x003a }
            java.lang.String r9 = r9.toString()     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.g5 r7 = (com.inmobi.media.C5825g5) r7     // Catch:{ Exception -> 0x003a }
            r7.c(r8, r9)     // Catch:{ Exception -> 0x003a }
        L_0x00b6:
            r5.q0 = r6     // Catch:{ Exception -> 0x003a }
            if (r2 == 0) goto L_0x00c0
            java.lang.String r6 = r2.u()     // Catch:{ Exception -> 0x003a }
            if (r6 != 0) goto L_0x00c2
        L_0x00c0:
            java.lang.String r6 = "html"
        L_0x00c2:
            r5.setMarkupTypeAdUnit(r6)     // Catch:{ Exception -> 0x003a }
            java.util.ArrayList r6 = r1.g     // Catch:{ Exception -> 0x003a }
            r6.set(r0, r5)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.Y r6 = r1.t     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = r6.b()     // Catch:{ Exception -> 0x003a }
            java.lang.String r7 = "banner"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)     // Catch:{ Exception -> 0x003a }
            if (r6 != 0) goto L_0x00e6
            com.inmobi.media.Y r6 = r1.t     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = r6.b()     // Catch:{ Exception -> 0x003a }
            java.lang.String r7 = "audio"
            boolean r6 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r6, r7)     // Catch:{ Exception -> 0x003a }
            if (r6 == 0) goto L_0x00ef
        L_0x00e6:
            com.inmobi.media.Y r6 = r1.t     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = r6.a()     // Catch:{ Exception -> 0x003a }
            r5.setAdSize(r6)     // Catch:{ Exception -> 0x003a }
        L_0x00ef:
            com.inmobi.media.Y r6 = r1.t     // Catch:{ Exception -> 0x003a }
            java.lang.String r6 = r6.b()     // Catch:{ Exception -> 0x003a }
            r5.setAdType(r6)     // Catch:{ Exception -> 0x003a }
            boolean r6 = r1.b((com.inmobi.media.C5834h) r2)     // Catch:{ Exception -> 0x003a }
            r5.setImmersiveMode(r6)     // Catch:{ Exception -> 0x003a }
            com.inmobi.commons.core.configs.AdConfig r6 = r1.f4407b     // Catch:{ Exception -> 0x003a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ Exception -> 0x003a }
            r5.a((com.inmobi.media.C5741ab) r1, (com.inmobi.commons.core.configs.AdConfig) r6)     // Catch:{ Exception -> 0x003a }
            r5.setAdPodHandler(r1)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.Y r6 = r1.t     // Catch:{ Exception -> 0x003a }
            long r6 = r6.l()     // Catch:{ Exception -> 0x003a }
            r5.setPlacementId(r6)     // Catch:{ Exception -> 0x003a }
            boolean r0 = r21.b((int) r22)     // Catch:{ Exception -> 0x003a }
            r5.setAllowAutoRedirection(r0)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.Y r0 = r1.t     // Catch:{ Exception -> 0x003a }
            java.lang.String r0 = r0.e()     // Catch:{ Exception -> 0x003a }
            r5.setContentURL(r0)     // Catch:{ Exception -> 0x003a }
            com.inmobi.ads.AdMetaInfo r0 = r21.l()     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x0130
            java.lang.String r0 = r0.getCreativeID()     // Catch:{ Exception -> 0x003a }
            r5.setCreativeId(r0)     // Catch:{ Exception -> 0x003a }
        L_0x0130:
            com.inmobi.media.Y r0 = r1.t     // Catch:{ Exception -> 0x003a }
            boolean r0 = r0.p()     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x013b
            r5.e()     // Catch:{ Exception -> 0x003a }
        L_0x013b:
            java.util.LinkedHashMap r0 = r1.H     // Catch:{ Exception -> 0x003a }
            r5.setTelemetryManagerMap(r0)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.f5 r0 = r5.i     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x0151
            java.lang.String r6 = com.inmobi.media.Ya.P0     // Catch:{ Exception -> 0x003a }
            java.lang.String r7 = "initContextualData "
            java.lang.String r3 = com.inmobi.media.Wa.a(r5, r6, r3, r7)     // Catch:{ Exception -> 0x003a }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x003a }
            r0.c(r6, r3)     // Catch:{ Exception -> 0x003a }
        L_0x0151:
            com.inmobi.media.Z2 r0 = new com.inmobi.media.Z2     // Catch:{ Exception -> 0x003a }
            long r6 = r5.L     // Catch:{ Exception -> 0x003a }
            r0.<init>(r2, r6)     // Catch:{ Exception -> 0x003a }
            r5.I0 = r0     // Catch:{ Exception -> 0x003a }
            a((com.inmobi.media.C5834h) r2, (com.inmobi.media.Ya) r5)     // Catch:{ Exception -> 0x003a }
            com.inmobi.ads.WatermarkData r0 = r1.J     // Catch:{ Exception -> 0x003a }
            if (r0 == 0) goto L_0x018c
            r5.setWatermark(r0)     // Catch:{ Exception -> 0x003a }
            goto L_0x018c
        L_0x0165:
            java.util.ArrayList r2 = r1.g
            int r3 = r1.w
            java.lang.Object r2 = r2.get(r3)
            com.inmobi.media.Ya r2 = (com.inmobi.media.Ya) r2
            r3 = 2136(0x858, float:2.993E-42)
            r1.a((com.inmobi.media.Ya) r2, (short) r3)
            com.inmobi.media.f5 r2 = r1.j
            if (r2 == 0) goto L_0x017f
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r3 = "Exception while initializing WebView"
            r2.a(r4, r3, r0)
        L_0x017f:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r0)
        L_0x018c:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.e(int):void");
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0005, code lost:
        r0 = r0.getRendering();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean b(@org.jetbrains.annotations.Nullable com.inmobi.media.C5834h r7) {
        /*
            r6 = this;
            com.inmobi.commons.core.configs.AdConfig r0 = r6.f4407b
            r1 = 0
            if (r0 == 0) goto L_0x0010
            com.inmobi.commons.core.configs.AdConfig$RenderingConfig r0 = r0.getRendering()
            if (r0 == 0) goto L_0x0010
            boolean r0 = r0.getEnableImmersive()
            goto L_0x0011
        L_0x0010:
            r0 = r1
        L_0x0011:
            boolean r2 = com.inmobi.media.N3.i
            if (r7 == 0) goto L_0x0020
            com.inmobi.media.q0 r7 = r7.q()
            if (r7 == 0) goto L_0x0020
            boolean r7 = r7.a(r1)
            goto L_0x0021
        L_0x0020:
            r7 = r1
        L_0x0021:
            if (r0 == 0) goto L_0x0028
            if (r2 == 0) goto L_0x0028
            if (r7 == 0) goto L_0x0028
            r1 = 1
        L_0x0028:
            if (r1 != 0) goto L_0x002d
            r6.b((boolean) r0, (boolean) r2, (boolean) r7)
        L_0x002d:
            com.inmobi.media.f5 r3 = r6.j
            if (r3 == 0) goto L_0x0053
            java.lang.StringBuilder r4 = new java.lang.StringBuilder
            java.lang.String r5 = "Immersive support - config, device, adResponse - ("
            r4.<init>(r5)
            r4.append(r0)
            r0 = 32
            r4.append(r0)
            r4.append(r2)
            r4.append(r0)
            r0 = 41
            java.lang.String r7 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.OooO0oo(r4, r7, r0)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            java.lang.String r0 = "Q0"
            r3.a(r0, r7)
        L_0x0053:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.b(com.inmobi.media.h):boolean");
    }

    public final Set d(int i2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getViewabilityTrackers ", this));
        }
        HashMap hashMap = this.i;
        if (hashMap != null) {
            return (Set) hashMap.get(Integer.valueOf(i2));
        }
        return null;
    }

    public void i(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "RenderView visible, for index ");
            a2.append(this.g.indexOf(ya));
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).a("Q0", a2.toString());
        }
    }

    public int l(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", this));
        }
        if (!this.A) {
            return -1;
        }
        int indexOf = this.g.indexOf(ya);
        C5810f5 f5Var2 = this.j;
        if (f5Var2 == null) {
            return indexOf;
        }
        ((C5825g5) f5Var2).c("Q0", C6075x8.a("Q0", "TAG", "getCurrentRenderingPodAdIndex ", indexOf));
        return indexOf;
    }

    public final void c(boolean z2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setIsAssetReady ", this));
        }
        this.p = z2;
    }

    public final void h() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "destroyAllContainer ", this));
        }
        int size = this.g.size();
        for (int i2 = 0; i2 < size; i2++) {
            a(this, i2, false, 2, (Object) null);
        }
    }

    public final void d(@NotNull E0 e0) {
        C8255OooO0o0.OooOOO0(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdDisplayed ", this));
        }
        AdMetaInfo l2 = l();
        if (l2 == null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "callback onAdDisplayed failed. ad meta info is null");
            }
            a(e0, 85);
            return;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("Q0", "callback - onAdDisplayed");
        }
        e0.a(l2);
    }

    public void g() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "clear ", this));
        }
        if (!this.o) {
            this.o = true;
            Handler handler = this.l;
            if (handler != null) {
                handler.removeCallbacksAndMessages((Object) null);
            }
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", C0.a("Q0", "TAG", "clearAdPods ", this));
            }
            if (this.A) {
                h();
                this.g.clear();
                this.w = 0;
                this.x = 0;
                this.z.clear();
            }
            K5 k5 = this.E;
            if (k5 != null) {
                k5.f4373b = 0;
            }
            HashMap hashMap = this.i;
            if (hashMap != null) {
                hashMap.clear();
            }
            k0();
            d((byte) 0);
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).d("Q0", "AdUnit " + this + " state - CREATED");
            }
            A a2 = this.C;
            int hashCode = hashCode();
            a2.getClass();
            SparseArray sparseArray = A.f4327b;
            sparseArray.remove(hashCode);
            sparseArray.size();
            this.q = false;
            this.n = null;
            this.m = false;
            this.p = false;
            this.r = false;
            this.u = null;
            this.A = false;
        }
    }

    public void f(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "RenderView completed loading ad content, for index ");
            a2.append(this.g.indexOf(ya));
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).a("Q0", a2.toString());
        }
    }

    public final void c(@NotNull C6067x0 x0Var) {
        C8255OooO0o0.OooOOO0(x0Var, "adSet");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdFetchSuccessful ", this));
        }
        if (this.a == 1) {
            this.u = x0Var;
        }
        if (this.o || t() == null) {
            b(2185);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "adUnit is destroyed");
                return;
            }
            return;
        }
        a(x0Var);
    }

    public final void k(Ya ya) {
        List<String> c2;
        int indexOf = this.g.indexOf(ya);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", "fireLoadAdTokenUrlSuccessful : " + indexOf + ' ' + this);
        }
        C5834h a2 = a(indexOf);
        if (a2 != null && (c2 = a2.c(C5834h.LOAD_AD_TOKEN_URL)) != null) {
            for (String a3 : c2) {
                C6027u2.a.a(a3, true, this.j);
            }
        }
    }

    public final void f() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "checkInteractiveAndSignal ", this));
        }
        if (this.m && this.p && this.q) {
            r0();
        }
    }

    public final void b(boolean z2, boolean z3, boolean z4) {
        Pair<String, Short> a2 = a(z2, z3, z4);
        short shortValue = a2.component2().shortValue();
        HashMap OooO0oo = C3038OoooO.OooO0oo("reason", a2.component1());
        OooO0oo.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(shortValue));
        c("ImmersiveNotSupported", (Map<String, Object>) OooO0oo);
    }

    public static final void a(Context context, Q0 q0) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        H9 h9 = G9.a;
        AdConfig adConfig = q0.f4407b;
        h9.getClass();
        try {
            if (!Omid.isActive()) {
                Omid.activate(context);
            } else {
                h9.a(adConfig);
            }
        } catch (Exception e2) {
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void d(@NotNull C6067x0 x0Var) {
        C8255OooO0o0.OooOOO0(x0Var, "adSet");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAuctionNotClosed ", this));
        }
        if (!this.o && t() != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "handleAuctionNotClosed ", this));
            }
            if (this.a == 1) {
                this.u = x0Var;
                this.A = x0Var.n();
                E0 r2 = r();
                if (r2 != null) {
                    r2.a(this.t, x0Var);
                }
            }
        }
    }

    public final void f(int i2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "resetCurrentRenderingIndex ", this));
        }
        this.x = i2;
    }

    public void c(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "monetizationContext");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setMonetizationContext ", this));
        }
        this.t.b(str);
    }

    /* JADX WARNING: Removed duplicated region for block: B:25:0x00b7  */
    /* JADX WARNING: Removed duplicated region for block: B:36:0x00d6  */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x00dc  */
    /* JADX WARNING: Removed duplicated region for block: B:41:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static final void c(com.inmobi.media.Q0 r9) {
        /*
            com.inmobi.media.f5 r0 = r9.j
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "Q0"
            if (r0 == 0) goto L_0x0013
            java.lang.String r3 = "startAdFetchWorker "
            java.lang.String r3 = com.inmobi.media.C0.a(r2, r1, r3, r9)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r2, r3)
        L_0x0013:
            com.inmobi.media.S0 r0 = r9.I
            r0.getClass()
            long r3 = android.os.SystemClock.elapsedRealtime()
            r0.d = r3
            java.lang.String r0 = "AdUnit "
            com.inmobi.media.f5 r3 = r9.j
            if (r3 == 0) goto L_0x002f
            java.lang.String r4 = "doAdLoadWork "
            java.lang.String r4 = com.inmobi.media.C0.a(r2, r1, r4, r9)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.a(r2, r4)
        L_0x002f:
            r3 = -2
            r4 = 1
            r9.d((byte) r4)     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.f5 r5 = r9.j     // Catch:{ Exception -> 0x004f }
            if (r5 == 0) goto L_0x0051
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004f }
            r6.<init>(r0)     // Catch:{ Exception -> 0x004f }
            r6.append(r9)     // Catch:{ Exception -> 0x004f }
            java.lang.String r0 = " state - LOADING"
            r6.append(r0)     // Catch:{ Exception -> 0x004f }
            java.lang.String r0 = r6.toString()     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ Exception -> 0x004f }
            r5.d(r2, r0)     // Catch:{ Exception -> 0x004f }
            goto L_0x0051
        L_0x004f:
            r0 = move-exception
            goto L_0x0088
        L_0x0051:
            com.inmobi.media.f5 r0 = r9.j     // Catch:{ Exception -> 0x004f }
            if (r0 == 0) goto L_0x0068
            java.lang.StringBuilder r5 = new java.lang.StringBuilder     // Catch:{ Exception -> 0x004f }
            java.lang.String r6 = "printPublisherTestId "
            r5.<init>(r6)     // Catch:{ Exception -> 0x004f }
            r5.append(r9)     // Catch:{ Exception -> 0x004f }
            java.lang.String r5 = r5.toString()     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x004f }
            r0.c(r2, r5)     // Catch:{ Exception -> 0x004f }
        L_0x0068:
            com.inmobi.media.Jc r0 = com.inmobi.media.Jc.a     // Catch:{ Exception -> 0x004f }
            r0.d()     // Catch:{ Exception -> 0x004f }
            r0 = 0
            boolean r5 = r9.e((byte) r0)     // Catch:{ Exception -> 0x004f }
            if (r5 == 0) goto L_0x00b4
            com.inmobi.media.A r5 = r9.C     // Catch:{ Exception -> 0x004f }
            int r6 = r9.hashCode()     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.L r7 = new com.inmobi.media.L     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.f5 r8 = r9.j     // Catch:{ Exception -> 0x004f }
            r7.<init>(r9, r8)     // Catch:{ Exception -> 0x004f }
            r5.getClass()     // Catch:{ Exception -> 0x004f }
            com.inmobi.media.A.a(r6, r7)     // Catch:{ Exception -> 0x004f }
            goto L_0x00b5
        L_0x0088:
            com.inmobi.media.f5 r5 = r9.j
            if (r5 == 0) goto L_0x009b
            java.lang.String r6 = "Load failed with unexpected error: "
            java.lang.StringBuilder r1 = com.inmobi.media.C5871j6.a(r2, r1, r6)
            java.lang.String r1 = com.inmobi.media.Ed.a(r0, r1)
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5
            r5.b(r2, r1)
        L_0x009b:
            com.inmobi.media.w5 r1 = com.inmobi.media.C6058w5.a
            java.lang.String r1 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r1)
            com.inmobi.media.g6 r1 = com.inmobi.media.C6058w5.d
            r1.a((com.inmobi.media.C5777d2) r0)
            com.inmobi.ads.InMobiAdRequestStatus r0 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r1 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r0.<init>(r1)
            r1 = 2000(0x7d0, float:2.803E-42)
            r9.a((com.inmobi.ads.InMobiAdRequestStatus) r0, (boolean) r4, (short) r1)
        L_0x00b4:
            r0 = r3
        L_0x00b5:
            if (r0 == r3) goto L_0x00d6
            r1 = -1
            if (r0 == r1) goto L_0x00d3
            if (r0 == 0) goto L_0x00d0
            if (r0 == r4) goto L_0x00cd
            r1 = 2
            if (r0 == r1) goto L_0x00ca
            java.lang.String r1 = "Unknown return value ("
            java.lang.String r3 = ") from #doAdLoadWork()"
            java.lang.String r0 = oOOO0O0O.o000ooo0.OooOOO0.SJowARcXwM(r1, r0, r3)
            goto L_0x00d8
        L_0x00ca:
            java.lang.String r0 = "Already Loading"
            goto L_0x00d8
        L_0x00cd:
            java.lang.String r0 = "Returning pre-cached ad"
            goto L_0x00d8
        L_0x00d0:
            java.lang.String r0 = "Fresh ad requested"
            goto L_0x00d8
        L_0x00d3:
            java.lang.String r0 = "Ad request skipped as monetization is disabled"
            goto L_0x00d8
        L_0x00d6:
            java.lang.String r0 = "Loading an ad resulted in an unexpected error"
        L_0x00d8:
            com.inmobi.media.f5 r9 = r9.j
            if (r9 == 0) goto L_0x00e1
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9
            r9.c(r2, r0)
        L_0x00e1:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.c(com.inmobi.media.Q0):void");
    }

    public final boolean b(int i2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "getAllowAutoRedirectionForIndex " + this + " index - " + i2);
        }
        C5834h a2 = a(i2);
        return a2 != null && a2.i();
    }

    public final int b(String str) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "parseViewabilityResponseValue ", this));
        }
        if (C8337OooOOo0.o0ooOOo(str, "track_", false)) {
            str = str.substring(6);
            C8255OooO0o0.OooOO0o(str, "this as java.lang.String).substring(startIndex)");
        }
        try {
            return Integer.parseInt(str);
        } catch (NumberFormatException unused) {
            return -1;
        }
    }

    public void d(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "podAdContext");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setPodAdContext ", this));
        }
        if (this.A) {
            this.B = str;
        }
    }

    public static final /* synthetic */ void a(Q0 q0, C5834h hVar, Ya ya) {
        q0.getClass();
        a(hVar, ya);
    }

    public final void a(@Nullable AdConfig adConfig) {
        this.f4407b = adConfig;
    }

    public final void a(@Nullable Handler handler) {
        this.l = handler;
    }

    public final void a(@Nullable C6062w9 w9Var) {
        this.s = w9Var;
    }

    public static final void d(Q0 q0) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        if (6 == q0.a) {
            q0.a(true, 2158);
        }
    }

    public final void a(long j2) {
        this.y = j2;
    }

    public final void b(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus, boolean z2, short s2) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "requestStatus");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", "handleAdLoadFailure " + this + " errorCode - " + s2);
        }
        if (this.a == 1 && z2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", C6075x8.a("Q0", "TAG", "load failed - ", s2));
            }
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 r2 = r();
        if (r2 != null) {
            r2.a(this, inMobiAdRequestStatus);
        } else {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).a();
            }
        }
        if (s2 != 0) {
            b(s2);
        }
    }

    public final void a(@NotNull TreeSet<Integer> treeSet) {
        C8255OooO0o0.OooOOO0(treeSet, "<set-?>");
        this.z = treeSet;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:2:0x0021, code lost:
        r2 = r2.o();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull android.content.Context r12, @org.jetbrains.annotations.NotNull com.inmobi.media.Y r13, @org.jetbrains.annotations.Nullable com.inmobi.media.E0 r14) {
        /*
            r11 = this;
            java.lang.String r0 = "context"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            java.lang.String r0 = "adPlacement"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r0)
            r11.toString()
            r11.a((android.content.Context) r12)
            java.lang.ref.WeakReference r0 = new java.lang.ref.WeakReference
            r0.<init>(r14)
            r11.f = r0
            com.inmobi.media.N r14 = new com.inmobi.media.N
            java.lang.String r1 = r11.q()
            com.inmobi.media.x0 r2 = r11.u
            if (r2 == 0) goto L_0x002c
            java.lang.Boolean r2 = r2.o()
            if (r2 == 0) goto L_0x002c
            boolean r2 = r2.booleanValue()
            goto L_0x002d
        L_0x002c:
            r2 = 0
        L_0x002d:
            r14.<init>(r0, r1, r2)
            r11.D = r14
            r11.t = r13
            com.inmobi.media.f5 r13 = r11.j
            java.lang.String r14 = "Q0"
            if (r13 == 0) goto L_0x0047
            java.lang.String r0 = "TAG"
            java.lang.String r1 = "initTelemetry "
            java.lang.String r0 = com.inmobi.media.C0.a(r14, r0, r1, r11)
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            r13.a(r14, r0)
        L_0x0047:
            java.util.LinkedHashMap r13 = r11.H
            com.inmobi.media.S0 r0 = r11.I
            java.lang.String r1 = "AdImpressionSuccessful"
            r13.put(r1, r0)
            com.inmobi.media.f5 r13 = r11.j
            if (r13 == 0) goto L_0x005b
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "initInternetAvailabilityAdRetry"
            r13.c(r14, r0)
        L_0x005b:
            com.inmobi.commons.core.configs.AdConfig r13 = r11.f4407b
            if (r13 != 0) goto L_0x006c
            com.inmobi.media.f5 r13 = r11.j
            if (r13 == 0) goto L_0x006c
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "adConfig is null"
            r13.c(r14, r0)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x006c:
            com.inmobi.media.Y r13 = r11.t
            java.lang.String r13 = r13.m()
            if (r13 != 0) goto L_0x0081
            com.inmobi.media.f5 r13 = r11.j
            if (r13 == 0) goto L_0x0081
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "placement.placementType is null"
            r13.c(r14, r0)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x0081:
            com.inmobi.media.Y r13 = r11.t
            java.lang.String r13 = r13.b()
            if (r13 != 0) goto L_0x0096
            com.inmobi.media.f5 r13 = r11.j
            if (r13 == 0) goto L_0x0096
            com.inmobi.media.g5 r13 = (com.inmobi.media.C5825g5) r13
            java.lang.String r0 = "placement.adType is null"
            r13.c(r14, r0)
            kotlin.Unit r13 = kotlin.Unit.INSTANCE
        L_0x0096:
            com.inmobi.commons.core.configs.AdConfig r13 = r11.f4407b
            if (r13 == 0) goto L_0x023b
            com.inmobi.media.Y r14 = r11.t
            java.lang.String r14 = r14.m()
            if (r14 == 0) goto L_0x023b
            com.inmobi.media.Y r0 = r11.t
            java.lang.String r0 = r0.b()
            if (r0 == 0) goto L_0x023b
            com.inmobi.media.Ec r13 = r13.getTimeouts()
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$MediationConfig r13 = r13.X()
            java.lang.String r1 = com.inmobi.media.Lb.d()
            java.lang.String r2 = "mediationConfig"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r13, r2)
            java.lang.String r2 = "AB"
            boolean r2 = r14.equals(r2)
            java.lang.String r3 = "banner"
            java.lang.String r4 = "native"
            java.lang.String r5 = "int"
            java.lang.String r6 = "audio"
            r7 = 93166550(0x58d9bd6, float:1.3316821E-35)
            r8 = 104431(0x197ef, float:1.46339E-40)
            r9 = -1052618729(0xffffffffc1425017, float:-12.144553)
            r10 = -1396342996(0xffffffffacc57f2c, float:-5.6131957E-12)
            if (r2 == 0) goto L_0x013e
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$ABConfig r13 = r13.getABConfig()
            int r14 = r0.hashCode()
            if (r14 == r10) goto L_0x010c
            if (r14 == r9) goto L_0x0100
            if (r14 == r8) goto L_0x00f4
            if (r14 == r7) goto L_0x00e8
            goto L_0x0112
        L_0x00e8:
            boolean r14 = r0.equals(r6)
            if (r14 != 0) goto L_0x00ef
            goto L_0x0112
        L_0x00ef:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig r13 = r13.getAudio()
            goto L_0x011b
        L_0x00f4:
            boolean r14 = r0.equals(r5)
            if (r14 != 0) goto L_0x00fb
            goto L_0x0112
        L_0x00fb:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig r13 = r13.getInterstitial()
            goto L_0x011b
        L_0x0100:
            boolean r14 = r0.equals(r4)
            if (r14 != 0) goto L_0x0107
            goto L_0x0112
        L_0x0107:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig r13 = r13.getNative()
            goto L_0x011b
        L_0x010c:
            boolean r14 = r0.equals(r3)
            if (r14 != 0) goto L_0x0117
        L_0x0112:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig r13 = r13.getBanner()
            goto L_0x011b
        L_0x0117:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdABConfig r13 = r13.getBanner()
        L_0x011b:
            com.inmobi.media.Y6 r14 = new com.inmobi.media.Y6
            org.json.JSONObject r0 = r13.getRetryInterval()
            int r3 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getMaxRetries()
            int r4 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r13 = r13.getLoadTimeout()
            int r5 = com.inmobi.media.X6.a(r1, r13)
            r6 = 0
            r7 = 24
            r2 = r14
            r2.<init>((int) r3, (int) r4, (int) r5, (java.lang.Integer) r6, (int) r7)
            goto L_0x0232
        L_0x013e:
            java.lang.String r2 = "Preload"
            boolean r14 = r14.equals(r2)
            if (r14 == 0) goto L_0x01c2
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$PreloadConfig r13 = r13.getPreloadConfig()
            int r14 = r0.hashCode()
            if (r14 == r10) goto L_0x017b
            if (r14 == r9) goto L_0x016f
            if (r14 == r8) goto L_0x0163
            if (r14 == r7) goto L_0x0157
            goto L_0x0181
        L_0x0157:
            boolean r14 = r0.equals(r6)
            if (r14 != 0) goto L_0x015e
            goto L_0x0181
        L_0x015e:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig r13 = r13.getAudio()
            goto L_0x018a
        L_0x0163:
            boolean r14 = r0.equals(r5)
            if (r14 != 0) goto L_0x016a
            goto L_0x0181
        L_0x016a:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig r13 = r13.getInterstitial()
            goto L_0x018a
        L_0x016f:
            boolean r14 = r0.equals(r4)
            if (r14 != 0) goto L_0x0176
            goto L_0x0181
        L_0x0176:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig r13 = r13.getNative()
            goto L_0x018a
        L_0x017b:
            boolean r14 = r0.equals(r3)
            if (r14 != 0) goto L_0x0186
        L_0x0181:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig r13 = r13.getBanner()
            goto L_0x018a
        L_0x0186:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdPreloadConfig r13 = r13.getBanner()
        L_0x018a:
            com.inmobi.media.Y6 r14 = new com.inmobi.media.Y6
            org.json.JSONObject r0 = r13.getRetryInterval()
            int r3 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getMaxRetries()
            int r4 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getLoadTimeout()
            int r5 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getMuttTimeout()
            int r0 = com.inmobi.media.X6.a(r1, r0)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r0)
            org.json.JSONObject r13 = r13.getPreloadTimeout()
            int r13 = com.inmobi.media.X6.a(r1, r13)
            java.lang.Integer r7 = java.lang.Integer.valueOf(r13)
            r2 = r14
            r2.<init>((int) r3, (int) r4, (int) r5, (java.lang.Integer) r6, (java.lang.Integer) r7)
            goto L_0x0232
        L_0x01c2:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$NonABConfig r13 = r13.getNonABConfig()
            int r14 = r0.hashCode()
            if (r14 == r10) goto L_0x01f7
            if (r14 == r9) goto L_0x01eb
            if (r14 == r8) goto L_0x01df
            if (r14 == r7) goto L_0x01d3
            goto L_0x01fd
        L_0x01d3:
            boolean r14 = r0.equals(r6)
            if (r14 != 0) goto L_0x01da
            goto L_0x01fd
        L_0x01da:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig r13 = r13.getAudio()
            goto L_0x0206
        L_0x01df:
            boolean r14 = r0.equals(r5)
            if (r14 != 0) goto L_0x01e6
            goto L_0x01fd
        L_0x01e6:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig r13 = r13.getInterstitial()
            goto L_0x0206
        L_0x01eb:
            boolean r14 = r0.equals(r4)
            if (r14 != 0) goto L_0x01f2
            goto L_0x01fd
        L_0x01f2:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig r13 = r13.getNative()
            goto L_0x0206
        L_0x01f7:
            boolean r14 = r0.equals(r3)
            if (r14 != 0) goto L_0x0202
        L_0x01fd:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig r13 = r13.getBanner()
            goto L_0x0206
        L_0x0202:
            com.inmobi.unification.sdk.model.Initialization.TimeoutConfigurations$AdNonABConfig r13 = r13.getBanner()
        L_0x0206:
            com.inmobi.media.Y6 r14 = new com.inmobi.media.Y6
            org.json.JSONObject r0 = r13.getRetryInterval()
            int r3 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getMaxRetries()
            int r4 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r0 = r13.getLoadTimeout()
            int r5 = com.inmobi.media.X6.a(r1, r0)
            org.json.JSONObject r13 = r13.getMuttTimeout()
            int r13 = com.inmobi.media.X6.a(r1, r13)
            java.lang.Integer r6 = java.lang.Integer.valueOf(r13)
            r7 = 16
            r2 = r14
            r2.<init>((int) r3, (int) r4, (int) r5, (java.lang.Integer) r6, (int) r7)
        L_0x0232:
            com.inmobi.media.K5 r13 = new com.inmobi.media.K5
            r13.<init>(r14)
            r11.E = r13
            r11.F = r14
        L_0x023b:
            java.lang.Float r13 = com.inmobi.media.N3.h
            if (r13 == 0) goto L_0x0240
            goto L_0x024f
        L_0x0240:
            android.widget.TextView r13 = new android.widget.TextView
            r13.<init>(r12)
            float r12 = r13.getTextSize()
            java.lang.Float r12 = java.lang.Float.valueOf(r12)
            com.inmobi.media.N3.h = r12
        L_0x024f:
            r11.n0()
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(android.content.Context, com.inmobi.media.Y, com.inmobi.media.E0):void");
    }

    public final void d(boolean z2) {
        this.A = z2;
    }

    public void g(@NotNull Ya ya) {
        Handler handler;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onRenderViewSignaledAdFailed ", this));
        }
        if (!this.o && t() != null && (handler = this.l) != null) {
            handler.post(new C6533OooOOOO(this, ya, 0));
        }
    }

    public final void b(@NotNull C6067x0 x0Var) {
        C8255OooO0o0.OooOOO0(x0Var, "adSet");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "loadResponse ", this));
        }
        c(x0Var);
    }

    public void b(@Nullable E0 e0) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDisplayed ", this));
        }
    }

    public final void e(@NotNull E0 e0) {
        C8255OooO0o0.OooOOO0(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onFetchSuccess ", this));
        }
        v0();
        AdMetaInfo l2 = l();
        if (l2 == null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "ad meta info null. fail");
            }
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR), true, 2106);
            return;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).a("Q0", "callback - onAdFetchSuccess");
        }
        e0.b(l2);
    }

    public static final void b(Q0 q0, Ya ya) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(ya, "$renderView");
        q0.a(ya, 2137);
    }

    public void b(@NotNull Ya ya, short s2) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onRenderViewError ", this));
        }
        if (!this.o && t() != null) {
            try {
                Handler handler = this.l;
                if (handler != null) {
                    handler.post(new C6534OooOOOo(this, ya, s2));
                }
            } catch (Exception e2) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).b("Q0", Ed.a(e2, C5871j6.a("Q0", "TAG", "Loading ad markup into container encountered an unexpected error: ")));
                }
            }
        }
    }

    /* JADX WARNING: type inference failed for: r20v1 */
    /* JADX WARNING: type inference failed for: r5v17, types: [com.inmobi.media.t7] */
    /* JADX WARNING: type inference failed for: r5v18, types: [com.inmobi.media.A8] */
    /* JADX WARNING: Code restructure failed: missing block: B:18:0x006f, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0070, code lost:
        r19 = "TAG";
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x0074, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:22:0x0077, code lost:
        r0 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:39:0x0115, code lost:
        ((com.inmobi.media.C5825g5) r2).b("Q0", com.inmobi.media.Ed.a(r0, com.inmobi.media.C5871j6.a("Q0", r19, "Encountered unexpected error in loading ad markup into container: ")));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:41:0x0136, code lost:
        r2 = r1.j;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:42:0x0138, code lost:
        if (r2 != null) goto L_0x013a;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:43:0x013a, code lost:
        ((com.inmobi.media.C5825g5) r2).a("Q0", "Error while setting video descriptor", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:44:0x0141, code lost:
        return 83;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:45:0x0144, code lost:
        r2 = com.inmobi.media.C6058w5.a;
        com.inmobi.media.C6058w5.d.a(new com.inmobi.media.C5777d2(r0));
     */
    /* JADX WARNING: Code restructure failed: missing block: B:46:?, code lost:
        return 13;
     */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Multi-variable type inference failed */
    /* JADX WARNING: Removed duplicated region for block: B:20:0x0074 A[Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }, ExcHandler: IllegalStateException (r0v5 'e' java.lang.IllegalStateException A[CUSTOM_DECLARE, Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }]), Splitter:B:4:0x0021] */
    /* JADX WARNING: Removed duplicated region for block: B:22:0x0077 A[Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }, ExcHandler: JSONException (r0v3 'e' org.json.JSONException A[CUSTOM_DECLARE, Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }]), Splitter:B:4:0x0021] */
    /* JADX WARNING: Removed duplicated region for block: B:39:0x0115  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final short c(@org.jetbrains.annotations.NotNull com.inmobi.media.E0 r24) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            java.lang.String r2 = "adUnitEventListener"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r2)
            com.inmobi.media.f5 r2 = r1.j
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "Q0"
            if (r2 == 0) goto L_0x001c
            java.lang.String r5 = "loadMarkupInContainerNative "
            java.lang.String r5 = com.inmobi.media.C0.a(r4, r3, r5, r1)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.c(r4, r5)
        L_0x001c:
            java.lang.ref.WeakReference r2 = new java.lang.ref.WeakReference
            r2.<init>(r0)
            com.inmobi.media.P7 r0 = new com.inmobi.media.P7     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            byte r6 = r23.J()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            org.json.JSONObject r7 = new org.json.JSONObject     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            java.lang.String r5 = r23.L()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            r7.<init>(r5)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.commons.core.configs.AdConfig r8 = r1.f4407b     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r8)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.media.x0 r5 = r1.u     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            if (r5 != 0) goto L_0x003c
            r5 = 0
        L_0x003a:
            r9 = r5
            goto L_0x0047
        L_0x003c:
            boolean r9 = com.inmobi.media.C5964p9.a     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            org.json.JSONObject r5 = r5.h()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            java.util.HashMap r5 = com.inmobi.media.C5964p9.a((org.json.JSONObject) r5)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            goto L_0x003a
        L_0x0047:
            com.inmobi.media.jd r10 = r23.B0()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.media.f5 r11 = r1.j     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            r5 = r0
            r5.<init>((int) r6, (org.json.JSONObject) r7, (com.inmobi.commons.core.configs.AdConfig) r8, (java.util.HashMap) r9, (com.inmobi.media.C5878jd) r10, (com.inmobi.media.C5810f5) r11)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.media.h r5 = r23.m()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            boolean r6 = r0.f()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            if (r6 == 0) goto L_0x010e
            android.content.Context r6 = r23.t()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            if (r6 == 0) goto L_0x010e
            if (r5 == 0) goto L_0x010e
            com.inmobi.media.f5 r6 = r1.j     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            if (r6 == 0) goto L_0x007a
            java.lang.String r7 = "creating native ad container"
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            r6.a(r4, r7)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            goto L_0x007a
        L_0x006f:
            r0 = move-exception
            r19 = r3
            goto L_0x0111
        L_0x0074:
            r0 = move-exception
            goto L_0x0136
        L_0x0077:
            r0 = move-exception
            goto L_0x0144
        L_0x007a:
            android.content.Context r6 = r23.t()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            byte r7 = r23.J()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            java.lang.String r9 = r5.s()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            r15 = 0
            java.util.Set r10 = r1.d((int) r15)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.commons.core.configs.AdConfig r11 = r1.f4407b     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r11)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            com.inmobi.media.Y r8 = r1.t     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            long r12 = r8.l()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            boolean r14 = r1.b((int) r15)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            java.lang.String r8 = r5.o()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x006f }
            r19 = r3
            com.inmobi.media.Z2 r3 = new com.inmobi.media.Z2     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            com.inmobi.media.Y r15 = r1.t     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r16 = r14
            long r14 = r15.l()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r3.<init>(r5, r14)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            com.inmobi.media.u6 r17 = r23.l0()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            com.inmobi.media.f5 r15 = r1.j     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            java.lang.String r5 = "adImpressionId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r9, r5)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            java.lang.String r5 = "creativeId"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r8, r5)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            java.util.ArrayList r5 = r0.c()     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            java.lang.String r14 = "VIDEO"
            boolean r5 = r5.contains(r14)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            if (r5 == 0) goto L_0x00e7
            com.inmobi.media.A8 r20 = new com.inmobi.media.A8     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r5 = r20
            r18 = r8
            r8 = r0
            r14 = r16
            r22 = r15
            r21 = 0
            r15 = r18
            r16 = r3
            r18 = r22
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
        L_0x00e2:
            r0 = r20
            goto L_0x00fe
        L_0x00e5:
            r0 = move-exception
            goto L_0x0111
        L_0x00e7:
            r18 = r8
            r22 = r15
            r21 = 0
            com.inmobi.media.t7 r20 = new com.inmobi.media.t7     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r5 = r20
            r8 = r0
            r14 = r16
            r15 = r18
            r16 = r3
            r18 = r22
            r5.<init>(r6, r7, r8, r9, r10, r11, r12, r14, r15, r16, r17, r18)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            goto L_0x00e2
        L_0x00fe:
            com.inmobi.media.O0 r3 = new com.inmobi.media.O0     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r3.<init>(r1, r2)     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r0.w = r3     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r1.h = r0     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            java.util.LinkedHashMap r2 = r1.H     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r0.R = r2     // Catch:{ JSONException -> 0x0077, IllegalStateException -> 0x0074, Exception -> 0x00e5 }
            r15 = r21
            goto L_0x0152
        L_0x010e:
            r15 = 20
            goto L_0x0152
        L_0x0111:
            com.inmobi.media.f5 r2 = r1.j
            if (r2 == 0) goto L_0x0126
            java.lang.String r3 = "Encountered unexpected error in loading ad markup into container: "
            r5 = r19
            java.lang.StringBuilder r3 = com.inmobi.media.C5871j6.a(r4, r5, r3)
            java.lang.String r3 = com.inmobi.media.Ed.a(r0, r3)
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            r2.b(r4, r3)
        L_0x0126:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            java.lang.String r2 = "event"
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r2)
            com.inmobi.media.g6 r2 = com.inmobi.media.C6058w5.d
            r2.a((com.inmobi.media.C5777d2) r0)
            r15 = 88
            goto L_0x0152
        L_0x0136:
            com.inmobi.media.f5 r2 = r1.j
            if (r2 == 0) goto L_0x0141
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2
            java.lang.String r3 = "Error while setting video descriptor"
            r2.a(r4, r3, r0)
        L_0x0141:
            r15 = 83
            goto L_0x0152
        L_0x0144:
            com.inmobi.media.w5 r2 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r2 = new com.inmobi.media.d2
            r2.<init>(r0)
            com.inmobi.media.g6 r0 = com.inmobi.media.C6058w5.d
            r0.a((com.inmobi.media.C5777d2) r2)
            r15 = 13
        L_0x0152:
            return r15
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.c(com.inmobi.media.E0):short");
    }

    /* JADX WARNING: Removed duplicated region for block: B:28:0x0054  */
    /* JADX WARNING: Removed duplicated region for block: B:45:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final boolean e(byte r10) {
        /*
            r9 = this;
            java.lang.String r0 = "yc"
            com.inmobi.media.f5 r1 = r9.j
            java.lang.String r2 = "Q0"
            if (r1 == 0) goto L_0x0015
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "startTimer "
            java.lang.String r3 = com.inmobi.media.C0.a(r2, r3, r4, r9)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r2, r3)
        L_0x0015:
            r1 = 0
            r3 = 1
            if (r10 != 0) goto L_0x0027
            com.inmobi.media.Y6 r2 = r9.F
            if (r2 == 0) goto L_0x0040
            java.lang.Integer r2 = r2.d
            if (r2 == 0) goto L_0x0040
            int r2 = r2.intValue()
        L_0x0025:
            long r4 = (long) r2
            goto L_0x0050
        L_0x0027:
            if (r10 != r3) goto L_0x0030
            com.inmobi.media.Y6 r2 = r9.F
            if (r2 == 0) goto L_0x0040
            int r2 = r2.c
            goto L_0x0025
        L_0x0030:
            r4 = 2
            if (r10 != r4) goto L_0x0043
            com.inmobi.media.Y6 r2 = r9.F
            if (r2 == 0) goto L_0x0040
            java.lang.Integer r2 = r2.e
            if (r2 == 0) goto L_0x0040
            int r2 = r2.intValue()
            goto L_0x0025
        L_0x0040:
            r4 = 15000(0x3a98, double:7.411E-320)
            goto L_0x0050
        L_0x0043:
            r4 = 4
            if (r10 != r4) goto L_0x00a2
            com.inmobi.media.Ec r2 = r9.d
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)
            int r2 = r2.Y()
            goto L_0x0025
        L_0x0050:
            com.inmobi.media.yc r2 = r9.v
            if (r2 == 0) goto L_0x00a1
            java.util.HashMap r6 = r2.f4595b
            java.lang.Byte r7 = java.lang.Byte.valueOf(r10)
            boolean r6 = r6.containsKey(r7)
            if (r6 == 0) goto L_0x007a
            java.util.HashMap r6 = r2.f4595b
            java.lang.Byte r7 = java.lang.Byte.valueOf(r10)
            java.lang.Object r6 = r6.get(r7)
            java.util.Timer r6 = (java.util.Timer) r6
            if (r6 == 0) goto L_0x007a
            r6.cancel()
            java.util.HashMap r6 = r2.f4595b
            java.lang.Byte r7 = java.lang.Byte.valueOf(r10)
            r6.remove(r7)
        L_0x007a:
            java.util.Timer r6 = new java.util.Timer     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            r6.<init>(r0)     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            java.lang.Byte r7 = java.lang.Byte.valueOf(r10)     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            java.util.HashMap r8 = r2.f4595b     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            r8.put(r7, r6)     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            com.inmobi.media.xc r7 = new com.inmobi.media.xc     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            r7.<init>(r2, r10)     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            r6.schedule(r7, r4)     // Catch:{ OutOfMemoryError -> 0x0097, InternalError -> 0x0092 }
            r1 = r3
            goto L_0x00a1
        L_0x0092:
            r10 = move-exception
            r10.toString()
            goto L_0x00a1
        L_0x0097:
            java.lang.String r4 = "Could not execute timer due to OutOfMemory."
            com.inmobi.media.I6.a((byte) r3, (java.lang.String) r0, (java.lang.String) r4)
            com.inmobi.media.Q0 r0 = r2.a
            r0.c((byte) r10)
        L_0x00a1:
            return r1
        L_0x00a2:
            com.inmobi.media.f5 r10 = r9.j
            if (r10 == 0) goto L_0x00ad
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10
            java.lang.String r0 = "Invalid value for timeOutScenario passed!. Please pass a valid value"
            r10.b(r2, r0)
        L_0x00ad:
            return r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.e(byte):boolean");
    }

    public void b(@NotNull HashMap<Object, Object> hashMap) {
        C8255OooO0o0.OooOOO0(hashMap, "rewards");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdRewardActionCompleted ", this));
        }
        if (!this.o && t() != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", "Ad reward action completed. Params:" + hashMap);
            }
            E0 r2 = r();
            if (r2 != null) {
                r2.b((Map) hashMap);
            }
        }
    }

    public final void b(short s2) {
        long j2;
        long j3;
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadFailedEvent ", this));
        }
        HashMap hashMap = new HashMap();
        if (s2 == 2138 || s2 == 2109) {
            j3 = this.I.d;
            ScheduledExecutorService scheduledExecutorService = Xc.a;
            j2 = SystemClock.elapsedRealtime();
        } else if (s2 == 2139) {
            j3 = this.I.g;
            ScheduledExecutorService scheduledExecutorService2 = Xc.a;
            j2 = SystemClock.elapsedRealtime();
        } else {
            j3 = this.I.c;
            ScheduledExecutorService scheduledExecutorService3 = Xc.a;
            j2 = SystemClock.elapsedRealtime();
        }
        hashMap.put("latency", Long.valueOf(j2 - j3));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s2));
        hashMap.put("markupType", E());
        C5834h u2 = u();
        if (!(u2 == null || (p2 = u2.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        K5 k5 = this.E;
        if (k5 != null) {
            hashMap.put("retryCount", Integer.valueOf(k5.f4373b));
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("AdLoadFailed", (Map<String, Object>) hashMap);
    }

    public final void b(@NotNull Map<String, Object> map) {
        Boolean o2;
        String p2;
        C8255OooO0o0.OooOOO0(map, "payload");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitServerError ", this));
        }
        if (this.e != null) {
            if (map.get("reason") == null) {
                map.put("reason", "");
            }
            C5834h u2 = u();
            if (!(u2 == null || (p2 = u2.p()) == null)) {
                map.put("creativeType", "\"" + p2 + '\"');
            }
            K5 k5 = this.E;
            if (k5 != null) {
                map.put("retryCount", Integer.valueOf(k5.f4373b));
            }
            C6067x0 x0Var = this.u;
            if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
                map.put("isRewarded", o2);
            }
            c((Map) map);
            A0 a0 = this.e;
            C8255OooO0o0.OooOO0(a0);
            a0.a((Map) map);
        }
    }

    public static final void c(Q0 q0, Ya ya) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(ya, "$renderView");
        q0.m(ya);
    }

    public void c() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdScreenDisplayFailed ", this));
        }
        if (!this.o && t() != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "Ad failed to display");
            }
            Handler handler = this.l;
            if (handler != null) {
                handler.post(new C6571SJowARcXwM(this, 2));
            }
        }
    }

    public void a(@NotNull Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "setContext ", this));
        }
        this.c = new WeakReference(context);
    }

    public final void c(HashMap hashMap) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "constructTelemetryPayload ", this));
        }
        hashMap.put("adType", q());
        hashMap.put("networkType", E3.q());
        hashMap.put("plId", Long.valueOf(this.t.l()));
        String m2 = this.t.m();
        if (m2 != null) {
            hashMap.put("plType", m2);
        }
    }

    public final void b(long j2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsSucceeded ", this));
        }
        this.r = false;
        HashMap hashMap = new HashMap();
        hashMap.put("adType", q());
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - j2));
        hashMap.put("networkType", E3.q());
        c("AdGetSignalsSucceeded", (Map<String, Object>) hashMap);
    }

    public final void a(@NotNull C5810f5 f5Var) {
        C8255OooO0o0.OooOOO0(f5Var, "logger");
        this.j = f5Var;
        A0 p2 = p();
        p2.getClass();
        p2.f = f5Var;
        N n2 = this.D;
        n2.getClass();
        n2.f = f5Var;
    }

    public final void c(short s2) {
        C5834h hVar;
        Boolean o2;
        String p2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdShowFailed ", this));
        }
        HashMap hashMap = new HashMap();
        long j2 = this.I.e;
        ScheduledExecutorService scheduledExecutorService = Xc.a;
        hashMap.put("latency", Long.valueOf(SystemClock.elapsedRealtime() - j2));
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s2));
        hashMap.put("markupType", E());
        if (this.A) {
            hVar = a(this.x);
        } else {
            hVar = m();
        }
        if (!(hVar == null || (p2 = hVar.p()) == null)) {
            hashMap.put("creativeType", "\"" + p2 + '\"');
        }
        C6067x0 x0Var = this.u;
        if (!(x0Var == null || (o2 = x0Var.o()) == null)) {
            hashMap.put("isRewarded", o2);
        }
        if (S().length() > 0) {
            hashMap.put("metadataBlob", S());
        }
        c(hashMap);
        c((Map) hashMap);
        c("AdShowFailed", (Map<String, Object>) hashMap);
    }

    public final C5756bb a(int i2, C5834h hVar) {
        String str;
        String str2;
        String str3;
        Boolean o2;
        String w2;
        LinkedHashMap linkedHashMap = K2.a;
        C5801eb ebVar = new C5801eb(((TelemetryConfig) V4.a("telemetry", "null cannot be cast to non-null type com.inmobi.commons.core.configs.TelemetryConfig", (J2) null)).getMaxTemplateEvents());
        Y y2 = this.t;
        String E2 = E();
        if (hVar == null || (w2 = hVar.w()) == null) {
            str = "";
        } else {
            str = w2;
        }
        K5 k5 = this.E;
        int i3 = k5 != null ? k5.f4373b : 0;
        C5834h u2 = u();
        if (u2 == null || (str2 = u2.p()) == null) {
            str2 = "";
        }
        C5834h u3 = u();
        if (u3 == null || (str3 = u3.o()) == null) {
            str3 = "";
        }
        C6067x0 x0Var = this.u;
        return new C5756bb(y2, E2, str, i3, str2, str3, (x0Var == null || (o2 = x0Var.o()) == null) ? false : o2.booleanValue(), i2, this.I.j, ebVar);
    }

    /* JADX WARNING: Can't fix incorrect switch cases order */
    /* JADX WARNING: Code restructure failed: missing block: B:13:0x0059, code lost:
        if (r5.equals("ServerNoFill") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:15:0x0062, code lost:
        if (r5.equals("AdLoadFailed") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x006b, code lost:
        if (r5.equals("AdLoadSuccessful") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x0072, code lost:
        if (r5.equals("ServerError") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x0079, code lost:
        if (r5.equals("ServerFill") == false) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:23:0x0082, code lost:
        if (r5.equals("RenderSuccess") != false) goto L_0x0084;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:24:0x0084, code lost:
        r0 = r4.E;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:25:0x0086, code lost:
        if (r0 == null) goto L_0x0093;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:26:0x0088, code lost:
        r6.put("retryCount", java.lang.Integer.valueOf(r0.f4373b));
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void b(@org.jetbrains.annotations.NotNull java.lang.String r5, @org.jetbrains.annotations.NotNull java.util.Map<java.lang.String, java.lang.Object> r6) {
        /*
            r4 = this;
            java.lang.String r0 = "eventType"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r5, r0)
            java.lang.String r0 = "kv"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r6, r0)
            com.inmobi.media.f5 r0 = r4.j
            java.lang.String r1 = "Q0"
            if (r0 == 0) goto L_0x002d
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "onTelemetryEvent "
            r2.<init>(r3)
            r2.append(r4)
            java.lang.String r3 = " adState="
            r2.append(r3)
            byte r3 = r4.a
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r1, r2)
        L_0x002d:
            byte r0 = r4.a
            r2 = 3
            if (r0 == r2) goto L_0x00b5
            r2 = 8
            if (r0 == r2) goto L_0x00b5
            com.inmobi.media.f5 r0 = r4.j
            if (r0 == 0) goto L_0x0047
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "addRetryCountToTelemetryEvent event - "
            java.lang.String r2 = com.inmobi.media.C5886k6.a(r1, r2, r3, r5)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r1, r2)
        L_0x0047:
            int r0 = r5.hashCode()
            java.lang.String r1 = "ServerFill"
            java.lang.String r2 = "ServerError"
            switch(r0) {
                case -1959333523: goto L_0x007c;
                case 167123846: goto L_0x0075;
                case 885222501: goto L_0x006e;
                case 925075267: goto L_0x0065;
                case 1881615718: goto L_0x005c;
                case 1925668903: goto L_0x0053;
                default: goto L_0x0052;
            }
        L_0x0052:
            goto L_0x0093
        L_0x0053:
            java.lang.String r0 = "ServerNoFill"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x0084
            goto L_0x0093
        L_0x005c:
            java.lang.String r0 = "AdLoadFailed"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x0084
            goto L_0x0093
        L_0x0065:
            java.lang.String r0 = "AdLoadSuccessful"
            boolean r0 = r5.equals(r0)
            if (r0 != 0) goto L_0x0084
            goto L_0x0093
        L_0x006e:
            boolean r0 = r5.equals(r2)
            if (r0 != 0) goto L_0x0084
            goto L_0x0093
        L_0x0075:
            boolean r0 = r5.equals(r1)
            if (r0 != 0) goto L_0x0084
            goto L_0x0093
        L_0x007c:
            java.lang.String r0 = "RenderSuccess"
            boolean r0 = r5.equals(r0)
            if (r0 == 0) goto L_0x0093
        L_0x0084:
            com.inmobi.media.K5 r0 = r4.E
            if (r0 == 0) goto L_0x0093
            int r0 = r0.f4373b
            java.lang.Integer r0 = java.lang.Integer.valueOf(r0)
            java.lang.String r3 = "retryCount"
            r6.put(r3, r0)
        L_0x0093:
            boolean r0 = r5.equals(r1)
            if (r0 == 0) goto L_0x009b
            r0 = 1
            goto L_0x009f
        L_0x009b:
            boolean r0 = r5.equals(r2)
        L_0x009f:
            if (r0 == 0) goto L_0x00b2
            com.inmobi.media.h r0 = r4.u()
            if (r0 == 0) goto L_0x00b2
            java.lang.String r0 = r0.p()
            if (r0 == 0) goto L_0x00b2
            java.lang.String r1 = "creativeType"
            r6.put(r1, r0)
        L_0x00b2:
            r4.c((java.lang.String) r5, (java.util.Map<java.lang.String, java.lang.Object>) r6)
        L_0x00b5:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.b(java.lang.String, java.util.Map):void");
    }

    public final void b(byte b2) {
        Timer timer;
        C6093yc ycVar;
        Timer timer2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "cancelTimer ", this));
        }
        if (!(b2 != 1 || (ycVar = this.v) == null || (timer2 = (Timer) ycVar.f4595b.get((byte) 2)) == null)) {
            timer2.cancel();
            ycVar.f4595b.remove((byte) 2);
        }
        C6093yc ycVar2 = this.v;
        if (ycVar2 != null && (timer = (Timer) ycVar2.f4595b.get(Byte.valueOf(b2))) != null) {
            timer.cancel();
            ycVar2.f4595b.remove(Byte.valueOf(b2));
        }
    }

    @NotNull
    public final Pair<String, Short> a(boolean z2, boolean z3, boolean z4) {
        Short sh;
        StringBuilder sb = new StringBuilder("Immersive not supported on");
        BitSet bitSet = new BitSet(3);
        ArrayList arrayList = new ArrayList();
        if (!z2) {
            arrayList.add(" config");
            bitSet.set(0);
        }
        if (!z3) {
            arrayList.add(" device");
            bitSet.set(1);
        }
        if (!z4) {
            arrayList.add(" ad");
            bitSet.set(2);
        }
        sb.append(OooOO0.o0000O0O(arrayList, ",", (String) null, (String) null, (Function1) null, 62));
        if (bitSet.get(0) && bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2202;
        } else if (bitSet.get(0) && bitSet.get(1)) {
            sh = (short) 2200;
        } else if (bitSet.get(0) && bitSet.get(2)) {
            sh = (short) 2199;
        } else if (bitSet.get(1) && bitSet.get(2)) {
            sh = (short) 2201;
        } else if (bitSet.get(0)) {
            sh = (short) 2196;
        } else if (bitSet.get(1)) {
            sh = (short) 2197;
        } else {
            sh = bitSet.get(2) ? (short) (short) 2198 : null;
        }
        short shortValue = sh != null ? sh.shortValue() : -1;
        if (shortValue == -1) {
            return new Pair<>("Invalid Reason", (short) -1);
        }
        return new Pair<>(sb.toString(), Short.valueOf(shortValue));
    }

    public final void c(Map map) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "updateIdsInTelemetryPayload ", this));
        }
        C5834h m2 = m();
        if (m2 != null) {
            map.put("creativeId", "\"" + m2.o() + '\"');
            map.put("impressionId", "\"" + m2.s() + '\"');
        }
    }

    public final void c(@NotNull String str, @NotNull Map<String, Object> map) {
        C8255OooO0o0.OooOOO0(str, "eventType");
        C8255OooO0o0.OooOOO0(map, "kv");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitTelemetryEvent ", this));
        }
        C5862ic icVar = C5862ic.a;
        C5862ic.b(str, map, C5922mc.SDK);
    }

    public final void b(int i2, boolean z2) {
        Ya ya;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireAdPodShowResult ", this));
        }
        ArrayList arrayList = this.g;
        C8255OooO0o0.OooOOO0(arrayList, "list");
        if (i2 >= 0 && i2 < arrayList.size() && (ya = (Ya) this.g.get(i2)) != null) {
            ya.b(z2);
        }
    }

    public void c(byte b2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", C0.a("Q0", "TAG", "onOOM ", this));
        }
        if (b2 == 0) {
            a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY), 2110);
        } else if (b2 == 2 || b2 == 1) {
            byte b3 = this.a;
            if (b3 == 0 || 1 == b3 || 2 == b3) {
                C5810f5 f5Var2 = this.j;
                if (f5Var2 != null) {
                    ((C5825g5) f5Var2).a("Q0", "onOOM INTERNAL_LOAD_TIME_OUT or PRE_LOAD_TIME_OUT");
                }
                this.G.removeCallbacksAndMessages((Object) null);
                m0();
                b(2112);
                E0 r2 = r();
                if (r2 != null) {
                    r2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.LOW_MEMORY));
                }
            }
        } else if (b2 == 4) {
            E0 r3 = r();
            if (r3 != null) {
                r3.g();
            }
        } else if (b2 == 3) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).a("Q0", C6075x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b2));
            }
        } else {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).a("Q0", C6075x8.a("Q0", "TAG", "OOM Timeout scenario ignored for : ", b2));
            }
        }
    }

    public void b(@NotNull Ya ya) {
        List<String> c2;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireClickTracker ", this));
        }
        C5834h a2 = a(this.g.indexOf(ya));
        if (((a2 != null ? a2.p() : null) == null || !C8255OooO0o0.OooO0o(a2.p(), "video")) && a2 != null && (c2 = a2.c("click")) != null) {
            for (String a3 : c2) {
                C6027u2.a.a(a3, true, this.j);
            }
        }
    }

    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Missing exception handler attribute for start block: B:21:0x0052 */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static void a(com.inmobi.media.C5834h r2, com.inmobi.media.Ya r3) {
        /*
            if (r2 == 0) goto L_0x0085
            com.inmobi.adquality.models.AdQualityControl r2 = r2.e()
            if (r2 == 0) goto L_0x0085
            if (r3 == 0) goto L_0x0085
            com.inmobi.media.n0 r3 = r3.getAdQualityManager()
            if (r3 == 0) goto L_0x0085
            java.lang.String r0 = "adQuality session setup"
            r3.a((java.lang.String) r0)
            com.inmobi.commons.core.configs.AdConfig$AdQualityConfig r0 = r3.a
            boolean r0 = r0.getEnabled()
            if (r0 != 0) goto L_0x0023
            java.lang.String r2 = "config kill switch - false. ad quality will skip"
            r3.a((java.lang.String) r2)
            goto L_0x0085
        L_0x0023:
            java.util.concurrent.atomic.AtomicBoolean r0 = r3.c
            boolean r0 = r0.get()
            if (r0 == 0) goto L_0x0031
            java.lang.String r2 = "session already started. skip"
            r3.a((java.lang.String) r2)
            goto L_0x0085
        L_0x0031:
            java.lang.String r0 = "verifying control flags"
            r3.a((java.lang.String) r0)
            java.lang.String r0 = r2.getBeacon()
            if (r0 == 0) goto L_0x0083
            int r0 = r0.length()
            if (r0 != 0) goto L_0x0083
            java.lang.String r2 = "no beacon received. aborting..."
            r3.a((java.lang.String) r2)
            java.util.concurrent.ScheduledExecutorService r2 = com.inmobi.media.C5790e0.a
            if (r2 == 0) goto L_0x0065
            r2.shutdown()
            r2.shutdownNow()     // Catch:{ InterruptedException -> 0x0052 }
            goto L_0x0065
        L_0x0052:
            r2.shutdownNow()     // Catch:{ Exception -> 0x0056 }
            goto L_0x005e
        L_0x0056:
            r2 = move-exception
            java.lang.String r0 = "AdQualityComponent"
            java.lang.String r1 = "shutdown fail"
            android.util.Log.e(r0, r1, r2)
        L_0x005e:
            java.lang.Thread r2 = java.lang.Thread.currentThread()
            r2.interrupt()
        L_0x0065:
            java.lang.String r2 = "session end - cleanup"
            r3.a((java.lang.String) r2)
            r2 = 0
            r3.g = r2
            java.util.concurrent.CopyOnWriteArrayList r2 = r3.f
            r2.clear()
            java.util.concurrent.atomic.AtomicBoolean r2 = r3.c
            r0 = 0
            r2.set(r0)
            java.util.concurrent.atomic.AtomicBoolean r2 = r3.d
            r2.set(r0)
            java.lang.String r2 = "ad quality session is already in progress. skipping..."
            r3.a((java.lang.String) r2)
            goto L_0x0085
        L_0x0083:
            r3.g = r2
        L_0x0085:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.h, com.inmobi.media.Ya):void");
    }

    public void c(@NotNull Ya ya) {
        List<String> c2;
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "fireImpressionTracker ", this));
        }
        C5834h a2 = a(this.g.indexOf(ya));
        if (((a2 != null ? a2.p() : null) == null || !C8255OooO0o0.OooO0o(a2.p(), "video")) && a2 != null && (c2 = a2.c("impression")) != null) {
            for (String b2 : c2) {
                C5995rc telemetryOnAdImpression = ya.getTelemetryOnAdImpression();
                telemetryOnAdImpression.getClass();
                telemetryOnAdImpression.e = "adResponseTracker";
                C6027u2.a.b(b2, true, (X1) new M(this.D, telemetryOnAdImpression), this.j);
            }
        }
    }

    @Nullable
    public final C5834h a(int i2) {
        Iterable iterable;
        LinkedList<C5834h> f2;
        LinkedList<C5834h> f3;
        toString();
        C6067x0 x0Var = this.u;
        if (x0Var == null || (f3 = x0Var.f()) == null) {
            iterable = EmptyList.INSTANCE;
        } else {
            iterable = new C8301R7N8DF4OVS(0, f3.size() - 1, 1);
        }
        if (OooOO0.o00000(iterable, Integer.valueOf(i2))) {
            C6067x0 x0Var2 = this.u;
            if (!(x0Var2 == null || (f2 = x0Var2.f()) == null)) {
                return f2.get(i2);
            }
        } else {
            C6067x0 x0Var3 = this.u;
            if (x0Var3 != null) {
                return x0Var3.p();
            }
        }
        return null;
    }

    public final void a(@NotNull E0 e0, short s2) {
        C8255OooO0o0.OooOOO0(e0, ServiceSpecificExtraArgs.CastExtraArgs.LISTENER);
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAdShowFailed ", this));
        }
        c(s2);
        e0.d();
    }

    public void a(int i2, @NotNull Ya ya, @Nullable Context context) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder OooOO0 = C2371HISPj7KHQ7.OooOO0(i2, "Show pod ad with index : ", " from creative: ");
            OooOO0.append(this.g.indexOf(ya));
            OooOO0.append(' ');
            OooOO0.append(this);
            ((C5825g5) f5Var).c("Q0", OooOO0.toString());
        }
        if (i2 >= 0) {
            this.x = i2;
        } else {
            this.x++;
        }
    }

    public void a(@NotNull Ya ya, @Nullable Context context) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "closeCurrentPodAd ", this));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:123:0x026c, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:124:0x026d, code lost:
        r3 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:125:0x0272, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:126:0x0273, code lost:
        r3 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:128:0x0279, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:129:0x027a, code lost:
        r3 = com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_ERROR_CODE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:134:0x0283, code lost:
        ((com.inmobi.media.C5825g5) r4).a("Q0", "Invalid Base64 encoding in received ad.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:137:0x0298, code lost:
        r4 = new java.util.HashMap();
        r4.put(r3, (short) 2121);
        r0 = r0.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:138:0x02aa, code lost:
        if (r0 != null) goto L_0x02ac;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:139:0x02ac, code lost:
        r4.put(r16, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:140:0x02b1, code lost:
        b((java.util.Map<java.lang.String, java.lang.Object>) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:143:0x02b9, code lost:
        ((com.inmobi.media.C5825g5) r4).a("Q0", "Exception while parsing received ad.", r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:146:0x02ce, code lost:
        r4 = new java.util.HashMap();
        r4.put(r3, (short) 2120);
        r0 = r0.getMessage();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:147:0x02e0, code lost:
        if (r0 != null) goto L_0x02e2;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:148:0x02e2, code lost:
        r4.put(r5, r0);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:149:0x02e5, code lost:
        b((java.util.Map<java.lang.String, java.lang.Object>) r4);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:16:0x0065, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:17:0x0066, code lost:
        r3 = com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_ERROR_CODE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:19:0x006a, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:20:0x006b, code lost:
        r3 = com.ironsource.mediationsdk.utils.IronSourceConstants.EVENTS_ERROR_CODE;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:21:0x006c, code lost:
        r5 = r16;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:33:0x00be, code lost:
        r0 = e;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:34:0x00bf, code lost:
        r3 = r18;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:51:0x0119, code lost:
        r5 = (r5 = r5.getViewability()).getOmidConfig();
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:29:0x0096, B:109:0x0244] */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [B:29:0x0096, B:116:0x0251] */
    /* JADX WARNING: Failed to process nested try/catch */
    /* JADX WARNING: Removed duplicated region for block: B:134:0x0283  */
    /* JADX WARNING: Removed duplicated region for block: B:137:0x0298  */
    /* JADX WARNING: Removed duplicated region for block: B:143:0x02b9  */
    /* JADX WARNING: Removed duplicated region for block: B:146:0x02ce  */
    /* JADX WARNING: Removed duplicated region for block: B:153:0x02ed  */
    /* JADX WARNING: Removed duplicated region for block: B:16:0x0065 A[Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }, ExcHandler: IllegalArgumentException (e java.lang.IllegalArgumentException), Splitter:B:5:0x004b] */
    /* JADX WARNING: Removed duplicated region for block: B:33:0x00be A[Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }, ExcHandler: IllegalArgumentException (e java.lang.IllegalArgumentException), PHI: r18 
      PHI: (r18v2 java.lang.Object) = (r18v0 java.lang.Object), (r18v0 java.lang.Object), (r18v0 java.lang.Object), (r18v0 java.lang.Object), (r18v0 java.lang.Object), (r18v3 java.lang.Object) binds: [B:109:0x0244, B:110:?, B:116:0x0251, B:113:0x024a, B:114:?, B:29:0x0096] A[DONT_GENERATE, DONT_INLINE], Splitter:B:29:0x0096] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public boolean a(@org.jetbrains.annotations.NotNull @androidx.annotation.NonNull com.inmobi.media.C5834h r24, int r25, boolean r26) {
        /*
            r23 = this;
            r1 = r23
            r0 = r24
            java.lang.String r3 = "reason"
            java.lang.String r4 = "tracking"
            java.lang.String r5 = "viewability"
            java.lang.String r6 = "creativeType"
            java.lang.String r7 = "omidEnabled"
            java.lang.String r8 = "omsdkInfo"
            java.lang.String r9 = "metaInfo"
            java.lang.String r10 = "unknown"
            java.lang.String r11 = "errorCode"
            java.lang.String r12 = "Read out OMID params: "
            java.lang.String r13 = "OMID enable - "
            java.lang.String r14 = "ad"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r0, r14)
            com.inmobi.media.f5 r14 = r1.j
            java.lang.String r15 = "Q0"
            if (r14 == 0) goto L_0x0045
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            r16 = r3
            java.lang.String r3 = "didParseAdResponseAndExtractData "
            r2.<init>(r3)
            r2.append(r1)
            java.lang.String r3 = " - index - "
            r2.append(r3)
            r3 = r25
            r2.append(r3)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            r14.c(r15, r2)
            goto L_0x0049
        L_0x0045:
            r16 = r3
            r3 = r25
        L_0x0049:
            java.lang.String r2 = "web"
            org.json.JSONObject r14 = r24.c()     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            java.lang.String r3 = r24.u()     // Catch:{ JSONException -> 0x0279, IllegalArgumentException -> 0x0065 }
            boolean r3 = r10.equals(r3)     // Catch:{ JSONException -> 0x027c, IllegalArgumentException -> 0x0065 }
            if (r3 == 0) goto L_0x0086
            com.inmobi.media.f5 r0 = r1.j     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            if (r0 == 0) goto L_0x0071
            java.lang.String r2 = "unknown markup type. fail"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            r0.b(r15, r2)     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            goto L_0x0071
        L_0x0065:
            r0 = move-exception
            r3 = r11
        L_0x0067:
            r2 = 0
            goto L_0x027f
        L_0x006a:
            r0 = move-exception
            r3 = r11
        L_0x006c:
            r5 = r16
        L_0x006e:
            r2 = 0
            goto L_0x02b5
        L_0x0071:
            if (r26 == 0) goto L_0x0084
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            r0.<init>()     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            r2 = 2163(0x873, float:3.031E-42)
            java.lang.Short r2 = java.lang.Short.valueOf(r2)     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            r0.put(r11, r2)     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
            r1.b((java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ JSONException -> 0x006a, IllegalArgumentException -> 0x0065 }
        L_0x0084:
            r2 = 0
            return r2
        L_0x0086:
            java.lang.String r3 = r24.x()     // Catch:{ JSONException -> 0x0279, IllegalArgumentException -> 0x0065 }
            int r17 = r3.length()     // Catch:{ JSONException -> 0x0279, IllegalArgumentException -> 0x0065 }
            if (r17 <= 0) goto L_0x0242
            r17 = r10
            java.lang.String r10 = "@__imm_aft@"
            r18 = r11
            com.inmobi.media.S0 r11 = r1.I     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r19 = r4
            r20 = r5
            long r4 = r11.f     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.concurrent.ScheduledExecutorService r11 = com.inmobi.media.Xc.a     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            long r21 = android.os.SystemClock.elapsedRealtime()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            long r21 = r21 - r4
            java.lang.String r4 = java.lang.String.valueOf(r21)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5 = 0
            java.lang.String r3 = oOOO0O0O.oO0oOo00.C8337OooOOo0.o00oO0o(r3, r10, r4, r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r0.f(r3)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            com.inmobi.media.f5 r0 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r0 == 0) goto L_0x00c8
            java.lang.String r3 = "parsing of pub content success"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r0.a(r15, r3)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            goto L_0x00c8
        L_0x00be:
            r0 = move-exception
        L_0x00bf:
            r3 = r18
            goto L_0x0067
        L_0x00c2:
            r0 = move-exception
        L_0x00c3:
            r5 = r16
            r3 = r18
            goto L_0x006e
        L_0x00c8:
            android.content.Context r0 = com.inmobi.media.Kb.d()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashMap r3 = r1.i     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r25)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.Object r3 = r3.get(r4)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r3 != 0) goto L_0x00ec
            java.lang.Integer r3 = java.lang.Integer.valueOf(r25)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashMap r4 = r1.i     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashSet r5 = new java.util.HashSet     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.<init>()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r4.put(r3, r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x00ec:
            java.util.HashMap r3 = r1.i     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r3)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.Integer r4 = java.lang.Integer.valueOf(r25)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.Object r3 = r3.get(r4)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.Set r3 = (java.util.Set) r3     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r4 = 1
            if (r3 == 0) goto L_0x0235
            boolean r5 = r3.isEmpty()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0235
            com.inmobi.media.f5 r5 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x010f
            java.lang.String r10 = "empty trackers"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.c(r15, r10)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x010f:
            com.inmobi.commons.core.configs.AdConfig r5 = r1.f4407b     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0128
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r5 = r5.getViewability()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0128
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r5 = r5.getOmidConfig()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0128
            boolean r5 = r5.isOmidEnabled()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.Boolean r5 = java.lang.Boolean.valueOf(r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            goto L_0x0129
        L_0x0128:
            r5 = 0
        L_0x0129:
            com.inmobi.media.f5 r10 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r10 == 0) goto L_0x013e
            java.lang.StringBuilder r11 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r11.<init>(r13)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r11.append(r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r11 = r11.toString()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            com.inmobi.media.g5 r10 = (com.inmobi.media.C5825g5) r10     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r10.c(r15, r11)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x013e:
            java.lang.Boolean r10 = java.lang.Boolean.TRUE     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            boolean r5 = oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooO0o(r5, r10)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x01dd
            if (r14 == 0) goto L_0x01dd
            boolean r5 = r14.has(r9)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 != r4) goto L_0x01dd
            com.inmobi.media.f5 r5 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0159
            java.lang.String r10 = "checking meta info"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.c(r15, r10)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x0159:
            org.json.JSONObject r5 = r14.getJSONObject(r9)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            boolean r9 = r5.has(r8)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r9 == 0) goto L_0x01dd
            com.inmobi.media.f5 r9 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r9 == 0) goto L_0x016e
            java.lang.String r10 = "checking OMSDK meta info"
            com.inmobi.media.g5 r9 = (com.inmobi.media.C5825g5) r9     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r9.c(r15, r10)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x016e:
            org.json.JSONObject r8 = r5.getJSONObject(r8)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            boolean r9 = r8.has(r7)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r9 == 0) goto L_0x01dd
            boolean r7 = r8.getBoolean(r7)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r7 == 0) goto L_0x01dd
            boolean r7 = r5.has(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r7 == 0) goto L_0x0189
            java.lang.String r10 = r5.getString(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            goto L_0x018b
        L_0x0189:
            r10 = r17
        L_0x018b:
            android.os.Handler r5 = r1.l     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0198
            oOOO0O0O.o0oo0OOO.OooOO0o r6 = new oOOO0O0O.o0oo0OOO.OooOO0o     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r7 = 3
            r6.<init>((int) r7, (android.content.Context) r0, (java.lang.Object) r1)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.post(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x0198:
            com.inmobi.media.Hc r0 = new com.inmobi.media.Hc     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5 = 3
            r0.<init>(r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r5 = "isolateVerificationScripts"
            boolean r5 = r8.optBoolean(r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r6 = "customReferenceData"
            java.lang.String r6 = r8.optString(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r7 = "macros"
            org.json.JSONObject r7 = r8.optJSONObject(r7)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r9 = "impressionType"
            int r8 = r8.optInt(r9)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            byte r8 = (byte) r8     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashMap r5 = com.inmobi.media.G0.a(r10, r6, r5, r7, r8)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r0.f4360b = r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            com.inmobi.media.f5 r5 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x01da
            java.lang.StringBuilder r6 = new java.lang.StringBuilder     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r6.<init>(r12)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashMap r7 = r0.f4360b     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r6.append(r7)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r6 = r6.toString()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.c(r15, r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x01da:
            r3.add(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x01dd:
            if (r14 == 0) goto L_0x021e
            r0 = r20
            boolean r5 = r14.has(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 != r4) goto L_0x021e
            com.inmobi.media.f5 r5 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x01f2
            java.lang.String r6 = "checking viewability info"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.c(r15, r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x01f2:
            org.json.JSONArray r0 = r14.getJSONArray(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.lang.String r5 = "getJSONArray(...)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r0, r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            java.util.HashMap r0 = r1.a((org.json.JSONArray) r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r0 == 0) goto L_0x021e
            boolean r5 = r0.isEmpty()     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0208
            goto L_0x021e
        L_0x0208:
            com.inmobi.media.f5 r5 = r1.j     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r5 == 0) goto L_0x0213
            java.lang.String r6 = "checking for inmobi trackers"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.c(r15, r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x0213:
            com.inmobi.media.Hc r5 = new com.inmobi.media.Hc     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r6 = 2
            r5.<init>(r6)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r5.f4360b = r0     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r3.add(r5)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x021e:
            if (r14 == 0) goto L_0x0235
            r0 = r19
            boolean r3 = r14.has(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r3 != r4) goto L_0x0235
            java.lang.String r0 = r14.getString(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            boolean r0 = r2.equals(r0)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            if (r0 == 0) goto L_0x0235
            r2 = 0
            r1.k = r2     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x0235:
            r14 = r4
            goto L_0x02e9
        L_0x0238:
            r0 = move-exception
            r18 = r11
            goto L_0x00bf
        L_0x023d:
            r0 = move-exception
            r18 = r11
            goto L_0x00c3
        L_0x0242:
            r18 = r11
            com.inmobi.media.f5 r0 = r1.j     // Catch:{ JSONException -> 0x0272, IllegalArgumentException -> 0x00be }
            if (r0 == 0) goto L_0x024f
            java.lang.String r2 = "empty punContent - fail"
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
            r0.a(r15, r2)     // Catch:{ JSONException -> 0x00c2, IllegalArgumentException -> 0x00be }
        L_0x024f:
            if (r26 == 0) goto L_0x0264
            java.util.HashMap r0 = new java.util.HashMap     // Catch:{ JSONException -> 0x026c, IllegalArgumentException -> 0x00be }
            r0.<init>()     // Catch:{ JSONException -> 0x026c, IllegalArgumentException -> 0x00be }
            r2 = 2162(0x872, float:3.03E-42)
            java.lang.Short r2 = java.lang.Short.valueOf(r2)     // Catch:{ JSONException -> 0x026c, IllegalArgumentException -> 0x00be }
            r3 = r18
            r0.put(r3, r2)     // Catch:{ JSONException -> 0x0269, IllegalArgumentException -> 0x0266 }
            r1.b((java.util.Map<java.lang.String, java.lang.Object>) r0)     // Catch:{ JSONException -> 0x0269, IllegalArgumentException -> 0x0266 }
        L_0x0264:
            r2 = 0
            goto L_0x0271
        L_0x0266:
            r0 = move-exception
            goto L_0x0067
        L_0x0269:
            r0 = move-exception
            goto L_0x006c
        L_0x026c:
            r0 = move-exception
            r3 = r18
            goto L_0x006c
        L_0x0271:
            return r2
        L_0x0272:
            r0 = move-exception
            r3 = r18
        L_0x0275:
            r2 = 0
            r5 = r16
            goto L_0x02b5
        L_0x0279:
            r0 = move-exception
            r3 = r11
            goto L_0x0275
        L_0x027c:
            r0 = move-exception
            r3 = r11
            goto L_0x0275
        L_0x027f:
            com.inmobi.media.f5 r4 = r1.j
            if (r4 == 0) goto L_0x028a
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r5 = "Invalid Base64 encoding in received ad."
            r4.a(r15, r5, r0)
        L_0x028a:
            com.inmobi.media.w5 r4 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r4 = new com.inmobi.media.d2
            r4.<init>(r0)
            com.inmobi.media.g6 r5 = com.inmobi.media.C6058w5.d
            r5.a((com.inmobi.media.C5777d2) r4)
            if (r26 == 0) goto L_0x02e8
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r5 = 2121(0x849, float:2.972E-42)
            java.lang.Short r5 = java.lang.Short.valueOf(r5)
            r4.put(r3, r5)
            java.lang.String r0 = r0.getMessage()
            if (r0 == 0) goto L_0x02b1
            r5 = r16
            r4.put(r5, r0)
        L_0x02b1:
            r1.b((java.util.Map<java.lang.String, java.lang.Object>) r4)
            goto L_0x02e8
        L_0x02b5:
            com.inmobi.media.f5 r4 = r1.j
            if (r4 == 0) goto L_0x02c0
            com.inmobi.media.g5 r4 = (com.inmobi.media.C5825g5) r4
            java.lang.String r6 = "Exception while parsing received ad."
            r4.a(r15, r6, r0)
        L_0x02c0:
            com.inmobi.media.w5 r4 = com.inmobi.media.C6058w5.a
            com.inmobi.media.d2 r4 = new com.inmobi.media.d2
            r4.<init>(r0)
            com.inmobi.media.g6 r6 = com.inmobi.media.C6058w5.d
            r6.a((com.inmobi.media.C5777d2) r4)
            if (r26 == 0) goto L_0x02e8
            java.util.HashMap r4 = new java.util.HashMap
            r4.<init>()
            r6 = 2120(0x848, float:2.971E-42)
            java.lang.Short r6 = java.lang.Short.valueOf(r6)
            r4.put(r3, r6)
            java.lang.String r0 = r0.getMessage()
            if (r0 == 0) goto L_0x02e5
            r4.put(r5, r0)
        L_0x02e5:
            r1.b((java.util.Map<java.lang.String, java.lang.Object>) r4)
        L_0x02e8:
            r14 = r2
        L_0x02e9:
            com.inmobi.media.f5 r0 = r1.j
            if (r0 == 0) goto L_0x0300
            java.lang.StringBuilder r2 = new java.lang.StringBuilder
            java.lang.String r3 = "Parsing result - "
            r2.<init>(r3)
            r2.append(r14)
            java.lang.String r2 = r2.toString()
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.a(r15, r2)
        L_0x0300:
            return r14
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.h, int, boolean):boolean");
    }

    public final HashMap a(JSONArray jSONArray) {
        JSONObject jSONObject;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "parseInMobiViewabilityParams ", this));
        }
        try {
            int length = jSONArray.length();
            int i2 = 0;
            while (true) {
                if (i2 >= length) {
                    jSONObject = null;
                    break;
                }
                JSONObject jSONObject2 = jSONArray.getJSONObject(i2);
                if (jSONObject2.has("inmobi")) {
                    jSONObject = jSONObject2.getJSONObject("inmobi");
                    break;
                }
                i2++;
            }
            if (jSONObject == null) {
                return null;
            }
            HashMap hashMap = new HashMap();
            String optString = jSONObject.optString("time");
            C8255OooO0o0.OooOO0o(optString, "optString(...)");
            int b2 = b(optString);
            if (b2 != -1) {
                hashMap.put("time", Integer.valueOf(b2));
            }
            String optString2 = jSONObject.optString("view");
            C8255OooO0o0.OooOO0o(optString2, "optString(...)");
            int b3 = b(optString2);
            if (b3 != -1) {
                hashMap.put("view", Integer.valueOf(b3));
            }
            String optString3 = jSONObject.optString("pixel");
            C8255OooO0o0.OooOO0o(optString3, "optString(...)");
            int b4 = b(optString3);
            if (b4 != -1) {
                hashMap.put("pixel", Integer.valueOf(b4));
            }
            int optInt = jSONObject.optInt("type");
            if (optInt != -1) {
                hashMap.put("type", Integer.valueOf(optInt));
                if (optInt == 2) {
                    JSONArray optJSONArray = jSONObject.optJSONArray("frame");
                    if (optJSONArray == null || optJSONArray.length() != 4) {
                        hashMap.put("frame", new JSONArray("[0,0,0,0]"));
                    } else {
                        JSONArray optJSONArray2 = jSONObject.optJSONArray("frame");
                        C8255OooO0o0.OooOO0o(optJSONArray2, "optJSONArray(...)");
                        hashMap.put("frame", optJSONArray2);
                    }
                }
            }
            return hashMap;
        } catch (JSONException e2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", D0.a(e2, C5871j6.a("Q0", "TAG", "Exception while parsing MoatParams from response : ")));
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(new C5777d2(e2));
            return null;
        }
    }

    public void a(@NotNull Y y2, boolean z2, short s2) {
        C8255OooO0o0.OooOOO0(y2, "placement");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAssetAvailabilityChanged ", this));
        }
        if (!this.o && t() != null) {
            if (s2 != 0) {
                b(s2);
            }
            a(y2, z2);
        }
    }

    public void a(Y y2, boolean z2) {
        C8255OooO0o0.OooOOO0(y2, "placement");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAssetAvailabilityChanged ", this));
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("Q0", "Asset availability changed (" + z2 + ") for placement ID (" + y2 + ')');
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:7:0x002b, code lost:
        r1 = r1.f();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public void a(com.inmobi.media.C6067x0 r12) {
        /*
            r11 = this;
            java.lang.String r0 = "adSet"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r12, r0)
            com.inmobi.media.f5 r0 = r11.j
            java.lang.String r1 = "TAG"
            java.lang.String r2 = "Q0"
            if (r0 == 0) goto L_0x0018
            java.lang.String r3 = "handleAdFetchSuccessful "
            java.lang.String r3 = com.inmobi.media.C0.a(r2, r1, r3, r11)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r2, r3)
        L_0x0018:
            byte r0 = r11.a
            r3 = 1
            if (r0 != r3) goto L_0x00a4
            r11.u = r12
            boolean r0 = r12.n()
            r11.A = r0
            java.util.ArrayList r0 = new java.util.ArrayList
            com.inmobi.media.x0 r1 = r11.u
            if (r1 == 0) goto L_0x0036
            java.util.LinkedList r1 = r1.f()
            if (r1 == 0) goto L_0x0036
            int r1 = r1.size()
            goto L_0x0037
        L_0x0036:
            r1 = 0
        L_0x0037:
            r0.<init>(r1)
            r11.g = r0
            com.inmobi.media.x0 r0 = r11.u
            if (r0 == 0) goto L_0x005d
            java.util.LinkedList r0 = r0.f()
            if (r0 == 0) goto L_0x005d
            java.util.Iterator r0 = r0.iterator()
        L_0x004a:
            boolean r1 = r0.hasNext()
            if (r1 == 0) goto L_0x005d
            java.lang.Object r1 = r0.next()
            com.inmobi.media.h r1 = (com.inmobi.media.C5834h) r1
            java.util.ArrayList r1 = r11.g
            r4 = 0
            r1.add(r4)
            goto L_0x004a
        L_0x005d:
            com.inmobi.media.h r7 = r12.p()
            if (r7 != 0) goto L_0x007b
            com.inmobi.media.f5 r12 = r11.j
            if (r12 == 0) goto L_0x006e
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            java.lang.String r0 = "top ad is null. failed."
            r12.b(r2, r0)
        L_0x006e:
            com.inmobi.ads.InMobiAdRequestStatus r12 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r0 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r12.<init>(r0)
            r0 = 2119(0x847, float:2.97E-42)
            r11.b((com.inmobi.ads.InMobiAdRequestStatus) r12, (boolean) r3, (short) r0)
            goto L_0x00c8
        L_0x007b:
            com.inmobi.media.f5 r0 = r11.j
            if (r0 == 0) goto L_0x0086
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            java.lang.String r1 = "starting executor. parsing ad response"
            r0.a(r2, r1)
        L_0x0086:
            com.inmobi.media.A r0 = r11.C
            int r1 = r11.hashCode()
            com.inmobi.media.N9 r2 = new com.inmobi.media.N9
            com.inmobi.ads.InMobiAdRequestStatus r9 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r3 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r9.<init>(r3)
            com.inmobi.media.f5 r10 = r11.j
            r5 = r2
            r6 = r11
            r8 = r12
            r5.<init>(r6, r7, r8, r9, r10)
            r0.getClass()
            com.inmobi.media.A.a(r1, r2)
            goto L_0x00c8
        L_0x00a4:
            com.inmobi.media.f5 r12 = r11.j
            if (r12 == 0) goto L_0x00bc
            java.lang.String r0 = "incorrect state - "
            java.lang.StringBuilder r0 = com.inmobi.media.C5871j6.a(r2, r1, r0)
            byte r1 = r11.a
            r0.append(r1)
            java.lang.String r0 = r0.toString()
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            r12.b(r2, r0)
        L_0x00bc:
            com.inmobi.ads.InMobiAdRequestStatus r12 = new com.inmobi.ads.InMobiAdRequestStatus
            com.inmobi.ads.InMobiAdRequestStatus$StatusCode r0 = com.inmobi.ads.InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR
            r12.<init>(r0)
            r0 = 2118(0x846, float:2.968E-42)
            r11.b((com.inmobi.ads.InMobiAdRequestStatus) r12, (boolean) r3, (short) r0)
        L_0x00c8:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.x0):void");
    }

    public boolean a(@NotNull Ya ya) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C5810f5 f5Var = this.j;
        if (f5Var == null) {
            return false;
        }
        ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "hasNextAdInAdPod ", this));
        return false;
    }

    public void a(byte b2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onTimeOut ", this));
        }
        if (b2 == 0) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "AdRequestTimeOut by timer, Adstate=");
                a2.append(this.a);
                ((C5825g5) f5Var2).a("Q0", a2.toString());
            }
            if (this.a != 3) {
                a(this.t, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT), 2109);
            }
        } else if (b2 == 2 || b2 == 1) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                StringBuilder a3 = C5871j6.a("Q0", "TAG", "Internal LoadTimeOut by timer, Adstate=");
                a3.append(this.a);
                ((C5825g5) f5Var3).a("Q0", a3.toString());
            }
            if (this.a != 3) {
                this.G.removeCallbacksAndMessages((Object) null);
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    StringBuilder a4 = C5871j6.a("Q0", "TAG", "adUnitEventListener=");
                    a4.append(r());
                    a4.append(", Adstate=");
                    a4.append(this.a);
                    ((C5825g5) f5Var4).a("Q0", a4.toString());
                }
                byte b3 = this.a;
                if (2 == b3) {
                    m0();
                    b(C5964p9.a(false) == null ? (short) 2139 : 2203);
                    E0 r2 = r();
                    if (r2 != null) {
                        r2.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INTERNAL_ERROR));
                    }
                } else if (1 == b3) {
                    m0();
                    b(2138);
                    E0 r3 = r();
                    if (r3 != null) {
                        r3.a(this, new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.REQUEST_TIMED_OUT));
                    }
                }
            }
        } else if (b2 == 4) {
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                ((C5825g5) f5Var5).a("Q0", "Show RequestTimeOut by show timer");
            }
            E0 r4 = r();
            if (r4 != null) {
                r4.g();
            }
        } else if (b2 == 3) {
            C5810f5 f5Var6 = this.j;
            if (f5Var6 != null) {
                ((C5825g5) f5Var6).a("Q0", "Bitmap TimeOut not handled here");
            }
        } else {
            C5810f5 f5Var7 = this.j;
            if (f5Var7 != null) {
                ((C5825g5) f5Var7).a("Q0", "Unknown TimeOut ignored");
            }
        }
    }

    public void a(boolean z2, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onDidParseAfterFetch ", this));
        }
        if (z2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", "Ad fetch successful");
            }
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).d("Q0", "AdUnit " + this + " state - AVAILABLE");
            }
            d((byte) 2);
            return;
        }
        C5810f5 f5Var4 = this.j;
        if (f5Var4 != null) {
            ((C5825g5) f5Var4).b("Q0", "onComplete parse success");
        }
        b(inMobiAdRequestStatus, true, 0);
    }

    public final void a(@NotNull Y y2, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus, short s2) {
        C8255OooO0o0.OooOOO0(y2, "placement");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "requestStatus");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onAdFetchFailed ", this));
        }
        if (this.o || t() == null || this.a == 3) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "callback ignored - isDestroyed - ");
                a2.append(this.o);
                a2.append(" context - ");
                a2.append(t());
                a2.append(" state- ");
                a2.append(this.a);
                ((C5825g5) f5Var2).b("Q0", a2.toString());
                return;
            }
            return;
        }
        C5810f5 f5Var3 = this.j;
        if (f5Var3 != null) {
            ((C5825g5) f5Var3).c("Q0", C0.a("Q0", "TAG", "handleMarkupFetchFailure ", this));
        }
        try {
            if (C8255OooO0o0.OooO0o(this.t, y2) && this.a == 1) {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).b("Q0", "Failed to fetch ad for placement id: " + y2 + ", reason - " + inMobiAdRequestStatus.getMessage());
                }
                String str = "MarkupFetch failed reason is: " + inMobiAdRequestStatus.getMessage();
                C5810f5 f5Var5 = this.j;
                if (f5Var5 != null) {
                    ((C5825g5) f5Var5).b("Q0", str);
                }
                C5810f5 f5Var6 = this.j;
                if (f5Var6 != null) {
                    ((C5825g5) f5Var6).d("Q0", "AdUnit " + this + " state - FAILED");
                }
                d((byte) 3);
                b((byte) 1);
                if (s2 != 0) {
                    a(s2);
                }
                E0 r2 = r();
                if (r2 != null) {
                    r2.a(inMobiAdRequestStatus);
                    return;
                }
                C5810f5 f5Var7 = this.j;
                if (f5Var7 != null) {
                    ((C5825g5) f5Var7).a();
                }
            }
        } catch (Exception e2) {
            C5810f5 f5Var8 = this.j;
            if (f5Var8 != null) {
                ((C5825g5) f5Var8).a("Q0", "onAdFetchFailed with error: ", e2);
            }
            C6058w5 w5Var = C6058w5.a;
            C6058w5.d.a(C5765c5.a(e2, NotificationCompat.CATEGORY_EVENT));
        }
    }

    public final void a(boolean z2, short s2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", "handleAdShowFailure " + this + " errorCode - " + s2);
        }
        if (z2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 4);
        }
        E0 r2 = r();
        if (r2 != null) {
            r2.d();
        }
        if (s2 != 0) {
            c(s2);
        }
    }

    public final void a(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus, boolean z2, short s2) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "requestStatus");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", "handleAdFetchFailure " + this + " errorCode - " + s2);
        }
        if (this.a == 3 && z2) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
            }
            d((byte) 3);
            b((byte) 1);
        }
        E0 r2 = r();
        if (r2 != null) {
            r2.a(this, inMobiAdRequestStatus);
        }
        if (s2 != 0) {
            a(s2);
        }
    }

    public final void a(@Nullable Map<String, String> map) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", "setPublisherSuppliedExtras " + this + " - " + map);
        }
        this.t.a(map);
    }

    public final void a(@NotNull JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(jSONObject, "responseJson");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAuctionClosed ", this));
        }
        new Handler(Looper.getMainLooper()).post(new C6530OooOO0o(2, (Object) this, (Object) jSONObject));
    }

    public static final void a(Q0 q0, JSONObject jSONObject) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(jSONObject, "$responseJson");
        A a2 = q0.C;
        int hashCode = q0.hashCode();
        C6054w1 w1Var = new C6054w1(q0, jSONObject, q0.j);
        a2.getClass();
        A.a(hashCode, w1Var);
    }

    public final void a(Function0 function0, Function1 function1) {
        C8255OooO0o0.OooOOO0(function0, "onSuccess");
        C8255OooO0o0.OooOOO0(function1, "onMaxRetryReached");
        C5810f5 f5Var = this.j;
        Object obj = null;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "loadWithRetry ");
            K5 k5 = this.E;
            a2.append(k5 != null ? Integer.valueOf(k5.f4373b) : null);
            ((C5825g5) f5Var).c("Q0", a2.toString());
        }
        K5 k52 = this.E;
        if (k52 != null) {
            C5764c4 a3 = C5964p9.a(false);
            if (a3 == null) {
                obj = M9.a;
            } else {
                int i2 = k52.f4373b + 1;
                k52.f4373b = i2;
                if (i2 >= k52.a.f4444b) {
                    obj = new O6(a3);
                } else {
                    obj = C6091ya.a;
                }
            }
        }
        if (obj instanceof O6) {
            function1.invoke(((O6) obj).a);
        } else if (obj instanceof M9) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).c("Q0", "load with retry success");
            }
            function0.invoke();
        } else if (obj instanceof C6091ya) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).c("Q0", "load failed, retrying");
            }
            Handler handler = this.G;
            C3429HISPj7KHQ7 hISPj7KHQ7 = new C3429HISPj7KHQ7(this, 22, function0, function1);
            Y6 y6 = this.F;
            handler.postDelayed(hISPj7KHQ7, y6 != null ? (long) y6.a : 1000);
        } else if (obj == null) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).c("Q0", "shouldProceedToLoad result null. starting as if we have internet.");
            }
            function0.invoke();
        }
    }

    public static final void a(Q0 q0, Function0 function0, Function1 function1) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(function0, "$onSuccess");
        C8255OooO0o0.OooOOO0(function1, "$onMaxRetryReached");
        C5810f5 f5Var = q0.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "Loading from retry Handler ");
            K5 k5 = q0.E;
            a2.append(k5 != null ? Integer.valueOf(k5.f4373b) : null);
            ((C5825g5) f5Var).c("Q0", a2.toString());
        }
        q0.a(function0, function1);
    }

    public void a(@Nullable byte[] bArr) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "load response ", this));
        }
        S0 s0 = this.I;
        s0.getClass();
        s0.c = SystemClock.elapsedRealtime();
        S0 s02 = this.I;
        s02.getClass();
        s02.h = SystemClock.elapsedRealtime();
        if (Y()) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", "isBlockingStateForLoadWithResponse - blocking");
            }
        } else if (bArr == null || bArr.length == 0) {
            b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.INVALID_RESPONSE_IN_LOAD), true, 2143);
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).a("Q0", "null response. failing");
            }
        } else {
            if (this.s == null) {
                this.s = new C6062w9(this);
            }
            N0 n0 = new N0(this, bArr);
            if (p0()) {
                C5810f5 f5Var4 = this.j;
                if (f5Var4 != null) {
                    ((C5825g5) f5Var4).a("Q0", "skipping internet check on load(byte[])");
                }
                n0.invoke();
                return;
            }
            C5810f5 f5Var5 = this.j;
            if (f5Var5 != null) {
                ((C5825g5) f5Var5).a("Q0", "starting load with retry");
            }
            a((Function0) n0, (Function1) new M0(this));
        }
    }

    public final void a(@NotNull InMobiAdRequestStatus inMobiAdRequestStatus, short s2) {
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "requestStatus");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).b("Q0", "loadResponseFailed " + this + " errorCode - " + s2);
        }
        b(inMobiAdRequestStatus, true, s2);
    }

    public final boolean a(@Nullable E0 e0, long j2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "isBlockingStateForGetSignals ", this));
        }
        if (this.r) {
            I6.a((byte) 2, "InMobi", "getSignals() call is already in progress. Please wait for its execution to get complete");
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "getSignals() call is already in progress. Please wait for its execution to get complete");
            }
            return true;
        } else if (!f0()) {
            return false;
        } else {
            if (e0 != null) {
                e0.b(new InMobiAdRequestStatus(InMobiAdRequestStatus.StatusCode.MISSING_REQUIRED_DEPENDENCIES));
            }
            a(2007, j2);
            return true;
        }
    }

    public final void a(@NotNull WeakReference<E0> weakReference, short s2, @NotNull InMobiAdRequestStatus inMobiAdRequestStatus) {
        C8255OooO0o0.OooOOO0(weakReference, "listenerWeakReference");
        C8255OooO0o0.OooOOO0(inMobiAdRequestStatus, "status");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", C0.a("Q0", "TAG", "onLoadAdMarkupFailed ", this));
        }
        d((byte) 3);
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).d("Q0", "AdUnit " + this + " state - FAILED");
        }
        b((byte) 1);
        if (this.o) {
            C5810f5 f5Var3 = this.j;
            if (f5Var3 != null) {
                ((C5825g5) f5Var3).b("Q0", "AdUnit destroyed while onLoadAdMarkupFailed");
                return;
            }
            return;
        }
        E0 e0 = weakReference.get();
        if (e0 == null) {
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                ((C5825g5) f5Var4).b("Q0", "Listener was garbage collected.Unable to give callback");
            }
        } else if ("int".equals(q())) {
            a(e0, s2);
        } else {
            b(s2);
            e0.a(this, inMobiAdRequestStatus);
        }
    }

    public final void a(@NotNull WatermarkData watermarkData) {
        C8255OooO0o0.OooOOO0(watermarkData, "watermarkData");
        this.J = watermarkData;
        Ya w2 = w();
        if (w2 != null) {
            w2.setWatermark(watermarkData);
        }
    }

    public static /* synthetic */ void a(Q0 q0, int i2, boolean z2, int i3, Object obj) {
        if (obj == null) {
            if ((i3 & 2) != 0) {
                z2 = true;
            }
            q0.a(i2, z2);
            return;
        }
        throw new UnsupportedOperationException("Super calls with default arguments not supported in this target, function: destroyContainer");
    }

    public final void a(int i2, boolean z2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", "Destroying container for index " + i2 + ' ' + this);
        }
        ArrayList arrayList = this.g;
        C8255OooO0o0.OooOOO0(arrayList, "list");
        if (i2 >= 0 && i2 < arrayList.size()) {
            Ya ya = (Ya) this.g.get(i2);
            if (ya != null) {
                ya.t0.set(z2);
                ya.stopLoading();
                ya.b();
            }
            this.g.set(i2, (Object) null);
        }
    }

    public void a(@NotNull Ya ya, @NotNull String str, @NotNull Map<String, String> map) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        C8255OooO0o0.OooOOO0(str, "trackerName");
        C8255OooO0o0.OooOOO0(map, "macros");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).a("Q0", "fireLandingPageTracker " + str + ' ' + this);
        }
        C5834h a2 = a(this.g.indexOf(ya));
        if (a2 != null) {
            List<String> c2 = a2.c(str);
            if (c2 != null) {
                Iterator<String> it2 = c2.iterator();
                while (it2.hasNext()) {
                    String next = it2.next();
                    for (Map.Entry next2 : map.entrySet()) {
                        next = C8337OooOOo0.o00oO0o(next, (String) next2.getKey(), (String) next2.getValue(), false);
                    }
                    C6027u2.a.a(next, true, this.j);
                }
                return;
            }
            return;
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("Q0", "fireLandingPageTracker failed");
        }
    }

    public void a(@NotNull String str) {
        C8255OooO0o0.OooOOO0(str, "log");
        E0 r2 = r();
        if (r2 != null) {
            r2.a(str);
        }
    }

    public final void a(@NotNull Ya ya, int i2) {
        C8255OooO0o0.OooOOO0(ya, "renderView");
        this.g.add(i2, ya);
        this.z.add(Integer.valueOf(i2));
    }

    public void a(@Nullable E0 e0) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "handleAdScreenDismissed ", this));
        }
    }

    public void a(Ya ya, short s2) {
        List<String> c2;
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            StringBuilder a2 = C5871j6.a("Q0", "TAG", "Render view signaled ad failed, for index ");
            a2.append(this.g.indexOf(ya));
            a2.append(' ');
            a2.append(this);
            ((C5825g5) f5Var).b("Q0", a2.toString());
        }
        if (ya != null && C8255OooO0o0.OooO0o(ya.getMarkupType(), "htmlUrl")) {
            int indexOf = this.g.indexOf(ya);
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).b("Q0", "fireLoadAdTokenUrlFailed : " + indexOf + ' ' + this);
            }
            C5834h a3 = a(indexOf);
            if (a3 != null && (c2 = a3.c(C5834h.LOAD_AD_TOKEN_URL_FAILURE)) != null) {
                for (String a4 : c2) {
                    C6027u2.a.a(a4, true, this.j);
                }
            }
        }
    }

    public static final void a(Q0 q0, Ya ya, short s2) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(ya, "$renderView");
        q0.a(ya, s2);
    }

    public void a(@NotNull HashMap<Object, Object> hashMap) {
        C8255OooO0o0.OooOOO0(hashMap, "params");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onAdInteraction ", this));
        }
        if (!this.o && t() != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", "Ad interaction. Params: " + hashMap);
            }
            E0 r2 = r();
            if (r2 != null) {
                r2.a((Map) hashMap);
            }
        }
    }

    public void a(@NotNull C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(rcVar, "telemetryOnAdImpression");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onImpressionFiredFromTemplate ", this));
        }
        rcVar.e = "imraid_impressionFired";
        if (this.o || t() == null) {
            rcVar.b();
            return;
        }
        C5810f5 f5Var2 = this.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).a("Q0", "onImpressionFiredFromTemplate");
        }
        Handler handler = this.l;
        if (handler != null) {
            handler.post(new C6530OooOO0o(1, (Object) this, (Object) rcVar));
        }
    }

    public static final void a(Q0 q0, C5995rc rcVar) {
        C8255OooO0o0.OooOOO0(q0, "this$0");
        C8255OooO0o0.OooOOO0(rcVar, "$telemetryOnAdImpression");
        q0.D.a(rcVar);
    }

    public void a() {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onUserLeaveApplication ", this));
        }
        if (!this.o && t() != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                ((C5825g5) f5Var2).a("Q0", "User left application");
            }
            E0 r2 = r();
            if (r2 != null) {
                r2.h();
            }
        }
    }

    public final void a(short s2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdLoadDroppedAtSDK ", this));
        }
        HashMap hashMap = new HashMap();
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Short.valueOf(s2));
        c(hashMap);
        c("AdLoadDroppedAtSDK", (Map<String, Object>) hashMap);
    }

    public final void a(int i2, long j2) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "submitAdGetSignalsFailed ", this));
        }
        this.r = false;
        HashMap hashMap = new HashMap();
        hashMap.put("adType", q());
        hashMap.put("latency", Long.valueOf(System.currentTimeMillis() - j2));
        hashMap.put("networkType", E3.q());
        hashMap.put(IronSourceConstants.EVENTS_ERROR_CODE, Integer.valueOf(i2));
        c("AdGetSignalsFailed", (Map<String, Object>) hashMap);
    }

    public void a(@NotNull String str, @NotNull Map<String, Object> map) {
        C8255OooO0o0.OooOOO0(str, "eventType");
        C8255OooO0o0.OooOOO0(map, "kv");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onRenderViewRequestedAction ", this));
        }
        c(str, map);
    }

    /* JADX WARNING: Code restructure failed: missing block: B:155:0x03c5, code lost:
        if (r8 == null) goto L_0x03c7;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:5:0x0024, code lost:
        r0 = r0.getViewability();
     */
    /* JADX WARNING: Code restructure failed: missing block: B:80:0x0220, code lost:
        if (r8 == null) goto L_0x0222;
     */
    /* JADX WARNING: Removed duplicated region for block: B:181:0x0430  */
    /* JADX WARNING: Removed duplicated region for block: B:182:0x0442  */
    /* JADX WARNING: Removed duplicated region for block: B:98:0x026b  */
    /* JADX WARNING: Removed duplicated region for block: B:99:0x027d  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(@org.jetbrains.annotations.NotNull com.inmobi.media.C5834h r42) {
        /*
            r41 = this;
            r1 = r41
            r2 = r42
            java.lang.String r0 = "ad"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOO0(r2, r0)
            com.inmobi.media.f5 r0 = r1.j
            java.lang.String r3 = "TAG"
            java.lang.String r4 = "Q0"
            if (r0 == 0) goto L_0x001c
            java.lang.String r5 = "initOmidForAd "
            java.lang.String r5 = com.inmobi.media.C0.a(r4, r3, r5, r1)
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0
            r0.c(r4, r5)
        L_0x001c:
            android.content.Context r5 = r41.t()
            com.inmobi.commons.core.configs.AdConfig r0 = r1.f4407b
            if (r0 == 0) goto L_0x002f
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r0 = r0.getViewability()
            if (r0 == 0) goto L_0x002f
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r0 = r0.getOmidConfig()
            goto L_0x0030
        L_0x002f:
            r0 = 0
        L_0x0030:
            if (r0 == 0) goto L_0x0039
            boolean r0 = r0.isOmidEnabled()
            if (r0 != 0) goto L_0x0039
            goto L_0x0044
        L_0x0039:
            com.inmobi.media.H9 r0 = com.inmobi.media.G9.a
            r0.getClass()
            boolean r0 = com.iab.omid.library.inmobi.Omid.isActive()
            if (r0 != 0) goto L_0x0045
        L_0x0044:
            return
        L_0x0045:
            boolean r7 = r2 instanceof com.inmobi.media.C6061w8
            r8 = 0
            java.util.Set r0 = r1.d((int) r8)
            if (r0 == 0) goto L_0x0457
            java.util.Iterator r9 = r0.iterator()
        L_0x0052:
            boolean r0 = r9.hasNext()
            if (r0 == 0) goto L_0x0457
            java.lang.Object r0 = r9.next()
            com.inmobi.media.Hc r0 = (com.inmobi.media.Hc) r0
            byte r10 = r0.a
            r11 = 3
            if (r11 != r10) goto L_0x025a
            java.util.HashMap r10 = r0.f4360b
            java.lang.String r11 = "creativeType"
            java.lang.Object r10 = r10.get(r11)
            java.lang.String r12 = "video"
            java.lang.String r13 = "event"
            java.lang.String r14 = "OMID video ad session created and JavaScript resources injected"
            java.lang.String r15 = "deferred"
            java.lang.String r6 = "createNativeAdSessionContext(...)"
            java.lang.String r16 = ";(function(omidGlobal) {\n  'use strict';var n;function aa(a){var b=0;return function(){return b<a.length?{done:!1,value:a[b++]}:{done:!0}}}function p(a){var b='undefined'!=typeof Symbol&&Symbol.iterator&&a[Symbol.iterator];return b?b.call(a):{next:aa(a)}}function q(a){if(!(a instanceof Array)){a=p(a);for(var b,c=[];!(b=a.next()).done;)c.push(b.value);a=c}return a}var ba='function'==typeof Object.create?Object.create:function(a){function b(){}b.prototype=a;return new b},ca;\nif('function'==typeof Object.setPrototypeOf)ca=Object.setPrototypeOf;else{var da;a:{var ea={S:!0},fa={};try{fa.__proto__=ea;da=fa.S;break a}catch(a){}da=!1}ca=da?function(a,b){a.__proto__=b;if(a.__proto__!==b)throw new TypeError(a+' is not extensible');return a}:null}var ha=ca;\nfunction r(a,b){a.prototype=ba(b.prototype);a.prototype.constructor=a;if(ha)ha(a,b);else for(var c in b)if('prototype'!=c)if(Object.defineProperties){var d=Object.getOwnPropertyDescriptor(b,c);d&&Object.defineProperty(a,c,d)}else a[c]=b[c]}function ia(a){a=['object'==typeof window&&window,'object'==typeof self&&self,'object'==typeof global&&global,a];for(var b=0;b<a.length;++b){var c=a[b];if(c&&c.Math==Math)return c}return globalThis}\nvar t=ia(this),v='function'==typeof Object.defineProperties?Object.defineProperty:function(a,b,c){a!=Array.prototype&&a!=Object.prototype&&(a[b]=c.value)};function x(a,b){if(b){var c=t;a=a.split('.');for(var d=0;d<a.length-1;d++){var e=a[d];e in c||(c[e]={});c=c[e]}a=a[a.length-1];d=c[a];b=b(d);b!=d&&null!=b&&v(c,a,{configurable:!0,writable:!0,value:b})}}x('globalThis',function(a){return a||t});function y(a,b){return Object.prototype.hasOwnProperty.call(a,b)}\nvar ja='function'==typeof Object.assign?Object.assign:function(a,b){for(var c=1;c<arguments.length;c++){var d=arguments[c];if(d)for(var e in d)y(d,e)&&(a[e]=d[e])}return a};x('Object.assign',function(a){return a||ja});function ka(){ka=function(){};t.Symbol||(t.Symbol=la)}function ma(a,b){this.a=a;v(this,'description',{configurable:!0,writable:!0,value:b})}ma.prototype.toString=function(){return this.a};\nvar la=function(){function a(c){if(this instanceof a)throw new TypeError('Symbol is not a constructor');return new ma('jscomp_symbol_'+(c||'')+'_'+b++,c)}var b=0;return a}();function z(){ka();var a=t.Symbol.iterator;a||(a=t.Symbol.iterator=t.Symbol('Symbol.iterator'));'function'!=typeof Array.prototype[a]&&v(Array.prototype,a,{configurable:!0,writable:!0,value:function(){return na(aa(this))}});z=function(){}}function na(a){z();a={next:a};a[t.Symbol.iterator]=function(){return this};return a}\nx('WeakMap',function(a){function b(h){this.a=(g+=Math.random()+1).toString();if(h){h=p(h);for(var k;!(k=h.next()).done;)k=k.value,this.set(k[0],k[1])}}function c(){}function d(h){var k=typeof h;return'object'===k&&null!==h||'function'===k}function e(h){if(!y(h,l)){var k=new c;v(h,l,{value:k})}}function f(h){var k=Object[h];k&&(Object[h]=function(m){if(m instanceof c)return m;e(m);return k(m)})}if(function(){if(!a||!Object.seal)return!1;try{var h=Object.seal({}),k=Object.seal({}),m=new a([[h,2],[k,\n3]]);if(2!=m.get(h)||3!=m.get(k))return!1;m.delete(h);m.set(k,4);return!m.has(h)&&4==m.get(k)}catch(u){return!1}}())return a;var l='$jscomp_hidden_'+Math.random();f('freeze');f('preventExtensions');f('seal');var g=0;b.prototype.set=function(h,k){if(!d(h))throw Error('Invalid WeakMap key');e(h);if(!y(h,l))throw Error('WeakMap key fail: '+h);h[l][this.a]=k;return this};b.prototype.get=function(h){return d(h)&&y(h,l)?h[l][this.a]:void 0};b.prototype.has=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)};\nb.prototype.delete=function(h){return d(h)&&y(h,l)&&y(h[l],this.a)?delete h[l][this.a]:!1};return b});\nx('Map',function(a){function b(){var g={};return g.A=g.next=g.head=g}function c(g,h){var k=g.a;return na(function(){if(k){for(;k.head!=g.a;)k=k.A;for(;k.next!=k.head;)return k=k.next,{done:!1,value:h(k)};k=null}return{done:!0,value:void 0}})}function d(g,h){var k=h&&typeof h;'object'==k||'function'==k?f.has(h)?k=f.get(h):(k=''+ ++l,f.set(h,k)):k='p_'+h;var m=g.b[k];if(m&&y(g.b,k))for(g=0;g<m.length;g++){var u=m[g];if(h!==h&&u.key!==u.key||h===u.key)return{id:k,list:m,index:g,s:u}}return{id:k,list:m,\nindex:-1,s:void 0}}function e(g){this.b={};this.a=b();this.size=0;if(g){g=p(g);for(var h;!(h=g.next()).done;)h=h.value,this.set(h[0],h[1])}}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var g=Object.seal({x:4}),h=new a(p([[g,'s']]));if('s'!=h.get(g)||1!=h.size||h.get({x:4})||h.set({x:4},'t')!=h||2!=h.size)return!1;var k=h.entries(),m=k.next();if(m.done||m.value[0]!=g||'s'!=m.value[1])return!1;m=k.next();return m.done||4!=m.value[0].x||\n't'!=m.value[1]||!k.next().done?!1:!0}catch(u){return!1}}())return a;z();var f=new WeakMap;e.prototype.set=function(g,h){g=0===g?0:g;var k=d(this,g);k.list||(k.list=this.b[k.id]=[]);k.s?k.s.value=h:(k.s={next:this.a,A:this.a.A,head:this.a,key:g,value:h},k.list.push(k.s),this.a.A.next=k.s,this.a.A=k.s,this.size++);return this};e.prototype.delete=function(g){g=d(this,g);return g.s&&g.list?(g.list.splice(g.index,1),g.list.length||delete this.b[g.id],g.s.A.next=g.s.next,g.s.next.A=g.s.A,g.s.head=null,\nthis.size--,!0):!1};e.prototype.clear=function(){this.b={};this.a=this.a.A=b();this.size=0};e.prototype.has=function(g){return!!d(this,g).s};e.prototype.get=function(g){return(g=d(this,g).s)&&g.value};e.prototype.entries=function(){return c(this,function(g){return[g.key,g.value]})};e.prototype.keys=function(){return c(this,function(g){return g.key})};e.prototype.values=function(){return c(this,function(g){return g.value})};e.prototype.forEach=function(g,h){for(var k=this.entries(),m;!(m=k.next()).done;)m=\nm.value,g.call(h,m[1],m[0],this)};e.prototype[Symbol.iterator]=e.prototype.entries;var l=0;return e});x('Object.values',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push(b[d]);return c}});\nx('Set',function(a){function b(c){this.a=new Map;if(c){c=p(c);for(var d;!(d=c.next()).done;)this.add(d.value)}this.size=this.a.size}if(function(){if(!a||'function'!=typeof a||!a.prototype.entries||'function'!=typeof Object.seal)return!1;try{var c=Object.seal({x:4}),d=new a(p([c]));if(!d.has(c)||1!=d.size||d.add(c)!=d||1!=d.size||d.add({x:4})!=d||2!=d.size)return!1;var e=d.entries(),f=e.next();if(f.done||f.value[0]!=c||f.value[1]!=c)return!1;f=e.next();return f.done||f.value[0]==c||4!=f.value[0].x||\nf.value[1]!=f.value[0]?!1:e.next().done}catch(l){return!1}}())return a;z();b.prototype.add=function(c){c=0===c?0:c;this.a.set(c,c);this.size=this.a.size;return this};b.prototype.delete=function(c){c=this.a.delete(c);this.size=this.a.size;return c};b.prototype.clear=function(){this.a.clear();this.size=0};b.prototype.has=function(c){return this.a.has(c)};b.prototype.entries=function(){return this.a.entries()};b.prototype.values=function(){return this.a.values()};b.prototype.keys=b.prototype.values;\nb.prototype[Symbol.iterator]=b.prototype.values;b.prototype.forEach=function(c,d){var e=this;this.a.forEach(function(f){return c.call(d,f,f,e)})};return b});x('Object.is',function(a){return a?a:function(b,c){return b===c?0!==b||1/b===1/c:b!==b&&c!==c}});x('Array.prototype.includes',function(a){return a?a:function(b,c){var d=this;d instanceof String&&(d=String(d));var e=d.length;c=c||0;for(0>c&&(c=Math.max(c+e,0));c<e;c++){var f=d[c];if(f===b||Object.is(f,b))return!0}return!1}});\nx('Object.entries',function(a){return a?a:function(b){var c=[],d;for(d in b)y(b,d)&&c.push([d,b[d]]);return c}});\nvar A={qa:'loaded',xa:'start',ka:'firstQuartile',sa:'midpoint',ya:'thirdQuartile',ia:'complete',ta:'pause',va:'resume',ha:'bufferStart',ga:'bufferFinish',wa:'skipped',Aa:'volumeChange',ua:'playerStateChange',da:'adUserInteraction'},oa={na:'generic',za:'video',ra:'media'},pa={R:'native',oa:'html',P:'javascript'},qa={R:'native',P:'javascript',NONE:'none'},sa={ma:'full',ja:'domain',pa:'limited'},ta={fa:'backgrounded',la:'foregrounded'},ua={ea:'app',Ba:'web'};function B(a,b){this.x=null!=a.x?a.x:a.left;this.y=null!=a.y?a.y:a.top;this.width=a.width;this.height=a.height;this.endX=this.x+this.width;this.endY=this.y+this.height;this.adSessionId=a.adSessionId||void 0;this.isFriendlyObstructionFor=a.isFriendlyObstructionFor||[];this.b=a.friendlyObstructionClass||void 0;this.c=a.friendlyObstructionPurpose||void 0;this.f=a.friendlyObstructionReason||void 0;this.clipsToBounds=void 0!==a.clipsToBounds?!0===a.clipsToBounds:!0;this.g=void 0!==a.hasWindowFocus?!0===\na.hasWindowFocus:!0;this.notVisibleReason=a.notVisibleReason||void 0;this.childViews=a.childViews||[];this.isCreative=a.isCreative||!1;this.a=b}function va(a){var b={};return b.width=a.width,b.height=a.height,b}function C(a){var b={};return Object.assign({},va(a),(b.x=a.x,b.y=a.y,b))}function wa(a){var b=C(a),c={};return Object.assign({},b,(c.endX=a.endX,c.endY=a.endY,c))}function xa(a,b,c){a.x+=b;a.y+=c;a.endX+=b;a.endY+=c}\nB.prototype.J=function(a){if(null==a)return!1;a=C(a);var b=a.y,c=a.width,d=a.height;return this.x===a.x&&this.y===b&&this.width===c&&this.height===d};function ya(a){return a.width*a.height}function za(a){return 0===a.width||0===a.height};function Aa(a,b){var c=0;if(0<b.length){var d=Ba(a,b);a=d.ba;d=d.ca;for(var e=0;e<a.length-1;e++)for(var f=(a[e]+(a[e]+1))/2,l=a[e+1]-a[e],g=0;g<d.length-1;g++){for(var h=(d[g]+(d[g]+1))/2,k=d[g+1]-d[g],m=!1,u=0;u<b.length;u++){var w=C(b[u]);if(w.x<f&&w.x+w.width>f&&w.y<h&&w.y+w.height>h){m=!0;break}}m&&(c+=Math.round(l)*Math.round(k))}}return c}\nfunction Ba(a,b){a=C(a);for(var c=[],d=[],e=0;e<b.length;e++){var f=C(b[e]);f=Ca(a,f);Da(c,f.x);Da(c,f.endX);Da(d,f.y);Da(d,f.endY)}c=c.sort(function(l,g){return l-g});d=d.sort(function(l,g){return l-g});return{ba:c,ca:d}}function Ca(a,b){return{x:Math.max(a.x,b.x),y:Math.max(a.y,b.y),endX:Math.min(a.x+a.width,b.x+b.width),endY:Math.min(a.y+a.height,b.y+b.height)}}function Da(a,b){-1===a.indexOf(b)&&a.push(b)};function Ea(){this.b=this.a=this.v=this.l=this.g=this.j=void 0;this.m=0;this.h=[];this.o=[];this.u=0;this.i=[];this.c=[];this.f=[]}Ea.prototype.J=function(a){return null==a?!1:JSON.stringify(Fa(this))===JSON.stringify(Fa(a))};\nfunction Fa(a){var b=[],c=[],d={viewport:a.j,adView:{percentageInView:a.m,pixelsInView:a.u,reasons:a.f},declaredFriendlyObstructions:a.h.length};if(void 0!==a.a){d.adView.geometry=C(a.a);d.adView.geometry.pixels=ya(a.a);d.adView.onScreenGeometry=C(a.b);d.adView.onScreenGeometry.pixels=Math.max(0,ya(a.b)-Aa(a.b,a.c));for(var e=0;e<a.c.length;e++)b.push(C(a.c[e]));for(e=0;e<a.o.length;e++){var f=a.o[e],l=f,g={};l.b&&(g.obstructionClass=l.b);l.c&&(g.obstructionPurpose=l.c);l.f&&(g.obstructionReason=\nl.f);f=Ca(a.a,f);c.push(Object.assign({},{x:f.x,y:f.y,width:f.endX-f.x,height:f.endY-f.y},g))}d.adView.onScreenGeometry.obstructions=b;d.adView.onScreenGeometry.friendlyObstructions=c;void 0!==a.l&&void 0!==a.v&&(d.adView.containerGeometry=C(a.l),d.adView.onScreenContainerGeometry=C(a.v),d.adView.measuringElement=!0)}return d}function Ga(a,b){b=va(b);a.j={};a.j.width=b.width;a.j.height=b.height;a.g={};a.g.x=0;a.g.y=0;a.g.width=b.width;a.g.height=b.height;a.g.endX=b.width;a.g.endY=b.height}\nfunction Ha(){return{x:0,y:0,endX:0,endY:0,width:0,height:0}}function Ia(a,b){var c={};c.x=Math.max(a.x,b.x);c.y=Math.max(a.y,b.y);c.endX=Math.min(a.endX,b.endX);c.endY=Math.min(a.endY,b.endY);c.width=Math.max(0,c.endX-c.x);c.height=Math.max(0,c.endY-c.y);return c}function Ja(a,b){return.01<b.width-a.width||.01<b.height-a.height}function Ka(a){if(-1!==a.f.indexOf('backgrounded'))a.m=0,a.u=0;else{var b=ya(a.a);if(0!==b){var c=Math.max(0,ya(a.b)-Aa(a.b,a.c));a.m=Math.round(c/b*100);a.u=c}}}\nfunction La(a,b){if(za(b)||!a.b)b=!1;else{var c=wa(a.b),d=c.y,e=c.endX;a=c.endY;var f=b.endX;c=c.x;(f=f<c||.01>Math.abs(f-c))||(f=b.x,f=f>e||.01>Math.abs(f-e));(e=f)||(e=b.endY,e=e<d||.01>Math.abs(e-d));(d=e)||(b=b.y,d=b>a||.01>Math.abs(b-a));b=!d}return b}function D(a,b){for(var c=!1,d=0;d<a.f.length;d++)a.f[d]===b&&(c=!0);c||a.f.push(b)};function Ma(a,b,c,d,e){var f=new Ea;b=new B(b,!1);Ga(f,b);Na(a,b,f,d);if(!e)return f.f=['unmeasurable'],f.j=void 0,f.m=0,f.c=[],f.a&&(a=f.a,c={},a=new B((c.x=0,c.y=0,c.width=a.width,c.height=a.height,c),a.a),f.a=a),f.b=Ha(),f;if('backgrounded'===c)D(f,'backgrounded');else if(void 0!==f.a){for(a=0;a<f.h.length;a++)La(f,f.h[a])&&f.o.push(f.h[a]);for(a=0;a<f.i.length;a++){if(c=La(f,f.i[a])){a:{c=f.i[a];for(d=0;d<f.c.length;d++)if(f.c[d].J(c)){c=!0;break a}c=!1}c=!c}c&&(D(f,'obstructed'),f.c.push(f.i[a]))}Ka(f)}else D(f,\n'notFound');return f}\nfunction Na(a,b,c,d){var e=b.isCreative?!0:b.adSessionId===d;if(e){c.a=b;var f=wa(c.a);a=Ia(c.g,f);var l=c.a;'notAttached'===l.notVisibleReason||'noWindowFocus'===l.notVisibleReason||'noAdView'===l.notVisibleReason?(D(c,'notFound'),c.b=new B(Ha(),!1)):(l=c.a,'viewInvisible'===l.notVisibleReason||'viewGone'===l.notVisibleReason||'viewNotVisible'===l.notVisibleReason||'viewAlphaZero'===l.notVisibleReason||'viewHidden'===l.notVisibleReason||void 0!==c.a.notVisibleReason||za(c.a)?(D(c,'hidden'),c.b=new B(Ha(),\n!1)):(c.a.g||(D(c,'backgrounded'),D(c,'noWindowFocus')),Ja(a,f)&&D(c,'clipped'),c.b=new B(a,!1)))}else if(f=!0,b.a&&(f=-1!==b.isFriendlyObstructionFor.indexOf(d)?!1:!1===b.clipsToBounds),f){l=b.childViews;for(var g=0;g<l.length;g++)f=void 0!==c.a,Na(a,new B(l[g],f),c,d)}e||void 0===c.a||(b.a?-1!==b.isFriendlyObstructionFor.indexOf(d)?c.h.push(b):c.i.push(b):(e=wa(b),d=wa(c.b),C(c.b),!za(c.b)&&b.clipsToBounds&&(b=Ia(d,e),Ja(b,d)&&(D(c,'clipped'),c.b=new B(b,!1)))))};function Oa(a,b){this.y=this.x=0;this.width=a;this.height=b};function Pa(){return{apiVersion:'1.0',accessMode:'limited',environment:'app',omidJsInfo:{omidImplementer:'omsdk',serviceVersion:'1.3.37-iab3566'}}}function Qa(){this.adSessionId=null;this.c=Pa();this.o=null;this.m='foregrounded';this.l=this.i='none';this.j=this.g=this.f=this.h=this.a=this.b=this.B=this.u=null;this.C=!0;this.v=new Map}var G;function H(){G||(G=new Qa);return G};var I=function(){if('undefined'!==typeof omidGlobal&&omidGlobal)return omidGlobal;if('undefined'!==typeof global&&global)return global;if('undefined'!==typeof window&&window)return window;if('undefined'!==typeof globalThis&&globalThis)return globalThis;var a=Function('return this')();if(a)return a;throw Error('Could not determine global object context.');}();function Ra(a,b){this.a=a;this.b=b}t.Object.defineProperties(Ra.prototype,{event:{configurable:!0,enumerable:!0,get:function(){return this.a}},origin:{configurable:!0,enumerable:!0,get:function(){return this.b}}});function J(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){throw new (Function.prototype.bind.apply(Error,[null,'Could not complete the test successfully - '].concat(q(b))));},function(){return console.error.apply(console,q(b))})}function Ta(a){for(var b=[],c=0;c<arguments.length;++c)b[c]=arguments[c];Sa(function(){},function(){return console.error.apply(console,q(b))})}\nfunction Sa(a,b){'undefined'!==typeof jasmine&&jasmine?a():'undefined'!==typeof console&&console&&console.error&&b()};function Ua(){this.f=[];this.b=[];this.c=[];this.g=[];this.i={};this.a=H()}function Va(a){a.f=[];a.b=[];a.c=[];a.g=[];a.i={};G.adSessionId=null;G.c=Pa();G.o=null;G.G=void 0;G.K=void 0;G.H=null;G.I=null;G.D=null;G.m='foregrounded';G.i='none';G.l='none';G.u=null;G.B=null;G.b=null;G.a=null;G.h=null;G.f=null;G.g=null;G.j=null;G.C=!0;G.v=new Map}\nfunction Wa(a,b){void 0!==a.a&&a.a.adSessionId&&!1!==Xa(a,b)&&a.c.filter(function(c){return c.type===b.event.type}).forEach(function(c){return a.h(c.F,b.event)})}function Ya(a,b){a.f.push(b);Wa(a,b)}function Za(a,b,c){void 0!==a.a&&a.a.adSessionId&&a.f.filter(function(d){return d.event.type===b&&Xa(a,d)}).map(function(d){return d.event}).forEach(c)}\nfunction Xa(a,b){var c=b.event.type,d=-1!==Object.values(A).indexOf(c)&&'volumeChange'!==c;return'impression'===c||'loaded'===c&&a.a.a?b.origin===H().l:d?b.origin===H().i:!0}function $a(a,b,c){'media'===b||'video'===b?ab(a,c):(a.c.push({type:b,F:c}),Za(a,b,c))}function ab(a,b){Object.keys(A).forEach(function(c){c=A[c];a.c.push({type:c,F:b});Za(a,c,b)})}function bb(a,b,c,d){var e={O:c,L:d,F:b};a.g.push(e);a.b.forEach(function(f){var l=cb(f);'sessionStart'===f.event.type&&db(a,l,e);a.h(b,l)})}\nfunction eb(a,b,c){var d=K(a,'sessionError','native',{errorType:b,message:c});a.b.push(d);a.g.forEach(function(e){a.h(e.F,d.event)})}function fb(a,b){a.i=Object.assign(a.i,b);b=a.a.c;if(void 0!==b){b=Object.assign({},gb(a,hb(a,{context:b}),!0),{supportsLoadedEvent:!!a.a.a||'video'==a.a.b});Object.assign(b,{pageUrl:null,contentUrl:a.a.o});var c=K(a,'sessionStart','native',b);a.b.push(c);a.g.forEach(function(d){var e=d.F,f=cb(c);db(a,f,d);a.h(e,f)},a);ib(a)}}\nfunction db(a,b,c){c.O&&(b.data.verificationParameters=a.i[c.O]);c.L&&(c=a.a.v.get(c.L))&&(b.data.verificationParameters=c.verificationParameters,b.data.context.accessMode=c.accessMode,'full'===c.accessMode&&(a.a.g&&(b.data.context.videoElement=a.a.g),a.a.f&&(b.data.context.slotElement=a.a.f)))}function jb(a){var b=a.g,c=K(a,'sessionFinish','native');a.b.push(c);var d=a.a.c;d&&'native'==d.adSessionType||Va(a);b.forEach(function(e){return a.h(e.F,c.event)})}\nUa.prototype.h=function(a,b){for(var c=[],d=1;d<arguments.length;++d)c[d-1]=arguments[d];try{a.apply(null,q(c))}catch(e){Ta(e)}};function kb(a,b){var c=(c=H().D)?Fa(c):void 0;c=gb(a,hb(a,c));Ya(a,K(a,'impression',b,c))}function lb(a,b,c){if(a.a.a||'display'!=a.a.b)b=K(a,'loaded',b,gb(a,hb(a,void 0===c?null:c))),Ya(a,b)}\nfunction mb(a,b,c,d){'start'!==b&&'volumeChange'!==b||null!=(d&&d.deviceVolume)||(d.deviceVolume=a.a.u);if(d&&('start'===b||'volumeChange'===b)){var e=d.videoPlayerVolume,f=d.mediaPlayerVolume;null!=e?(Object.assign(d,{mediaPlayerVolume:e}),a.a.B=e):null!=f&&(Object.assign(d,{videoPlayerVolume:f}),a.a.B=f)}Ya(a,K(a,b,c,d))}\nfunction ib(a){var b=a.f.filter(function(f){return Object.values(A).includes(f.event.type)&&'video'==a.a.b&&f.origin===a.a.i||'loaded'==f.event.type&&'display'==a.a.b&&f.origin===a.a.l?!0:!1}).map(function(f){return f.event}),c=a.a.adSessionId||'',d={};b=p(b);for(var e=b.next();!e.done;d={w:d.w},e=b.next()){d.w=e.value;d.w.adSessionId||(d.w.adSessionId=c);if('loaded'==d.w.type){if(!a.a.a&&'display'==a.a.b)continue;d.w.data=gb(a,hb(a,d.w.data))}a.c.filter(function(f){return function(l){return l.type===\nf.w.type}}(d)).forEach(function(f){return function(l){return l.F(f.w)}}(d))}}function nb(a,b,c){a:{c=new Set(c);a=p(a.f.concat(a.b));for(var d=a.next();!d.done;d=a.next())if(d=d.value,c.has(d.event.type)&&d.origin!=b){b=!0;break a}b=!1}return b?(J('Event owner cannot be registered after its events have already been published.'),!1):!0}function ob(a,b){nb(a,b,Object.values(A))&&L(a,b)&&(a.a.i=b)}function pb(a,b){nb(a,b,['impression'])&&qb(a,b)&&(a.a.l=b)}\nfunction qb(a,b){var c=a.a.l;return'none'!=c&&c!=b?(J('Impression event is owned by '+(a.a.l+', not ')+(b+'.')),!1):!0}function L(a,b){var c=a.a.i;return'none'!=c&&c!=b?(J('Media events are owned by '+(a.a.i+', not '+b+'.')),!1):!0}function gb(a,b,c){c=void 0===c?!1:c;b=Object.assign({},b);a.a.b&&Object.assign(b,{mediaType:a.a.b});a.a.a&&(c||'definedByJavaScript'!==a.a.a)&&Object.assign(b,{creativeType:a.a.a});return b}function hb(a,b){return a.a.h?Object.assign({},b,{impressionType:a.a.h}):b}\nfunction K(a,b,c,d){return new Ra({adSessionId:a.a.adSessionId||'',timestamp:(new Date).getTime(),type:b,data:d},c)}function cb(a){a=a.event;return{adSessionId:a.adSessionId,timestamp:a.timestamp,type:a.type,data:a.data}};function rb(a,b,c){'container'===b&&void 0!==a.a.G&&void 0!==a.a&&null!=a.a.adSessionId&&(a.a.H=Ma(a.c,a.a.G,a.a.m,a.a.adSessionId,!0));b=a.a;var d=b.H,e=b.I;if(d)if(e){b=new Ea;var f=d.j,l=d.a,g=d.b,h=e.a,k=e.b;f&&l&&g&&h&&k&&(Ga(b,f),b.l=new B(l,!1),b.v=new B(g,!1),b.i=Object.assign([],d.i),b.c=Object.assign([],d.c),b.h=Object.assign([],d.h),b.o=Object.assign([],d.o),b.f=Object.assign([],e.f,d.f),d=b.l.x,e=b.l.y,h=new B(h,!1),k=new B(k,!1),xa(h,d,e),xa(k,d,e),b.a=h,b.b=Ia(k,g),Ka(b))}else b=d;else b=\nnull;g=a.a.D;if(b&&!b.J(g)||c)g=Fa(b),c&&(g.adView.reasons=g.adView.reasons||[c]),c=a.b,'audio'!=c.a.a&&Ya(c,K(c,'geometryChange','native',g)),a.a.D=b};function M(a){return'object'===typeof a}function sb(a){return'number'===typeof a&&!isNaN(a)&&0<=a}function N(a){return'string'===typeof a}function O(a,b){return N(a)&&-1!==Object.values(b).indexOf(a)}function tb(a){return!(!a||!a.tagName||'iframe'!==a.tagName.toLowerCase())};function P(a,b,c){this.f=a;this.K=b;this.G=c;this.c=H();this.b=null;this.a=this.g=this.u=void 0;this.I=!0;this.B=void 0;Q(this)}function Q(a){if(!a.b){var b;a:{if((b=a.f.document)&&b.getElementsByClassName&&(b=b.getElementsByClassName('omid-element'))){if(1==b.length){b=b[0];break a}1<b.length&&a.I&&(eb(a.G,'generic',\"More than one element with 'omid-element' class name.\"),a.I=!1)}b=null}if(b&&b.tagName&&'video'===b.tagName.toLowerCase())a.c.g=b;else if(b&&b.tagName)a.c.f=b;else return;ub(a)}}\nfunction ub(a){a.c.g?(a.b=a.c.g,a.i()):a.c.f&&(a.b=a.c.f,tb(a.b)?a.c.j&&a.i():a.i())}function vb(a){a.a&&(tb(a.b)?a.c.j&&(a.D(),wb(a)):(a.D(),wb(a)))}P.prototype.m=function(){this.B&&(this.f.document.removeEventListener('visibilitychange',this.B),this.B=void 0)};P.prototype.i=function(){};function wb(a){a.u&&(a.c.I=a.u,rb(a.K,'creative'))}function xb(a){if(a.a&&a.c.j){var b=new B(a.c.j,!1);xa(b,a.a.x,a.a.y);b.clipsToBounds=!0;return b}};function yb(a,b,c){return zb(a,'setInterval')(b,c)}function Ab(a,b){zb(a,'clearInterval')(b)}function Bb(a,b){zb(a,'clearTimeout')(b)}function zb(a,b){return a.a&&a.a[b]?a.a[b]:Cb(a,b)}\nfunction Db(a,b,c,d){if(a.a.document&&a.a.document.body){var e=a.a.document.createElement('img');e.width=1;e.height=1;e.style.display='none';e.src=b;c&&e.addEventListener('load',function(){return c()});d&&e.addEventListener('error',function(){return d()});a.a.document.body.appendChild(e)}else Cb(a,'sendUrl')(b,c,d)}function Cb(a,b){if(a.a&&a.a.omidNative&&a.a.omidNative[b])return a.a.omidNative[b].bind(a.a.omidNative);throw Error('Native interface method \"'+b+'\" not found.');};function R(a,b,c,d,e){P.call(this,a,c,e);this.l=b;this.h=void 0;this.j=d}r(R,P);R.prototype.m=function(){void 0!==this.h&&(Ab(this.j,this.h),this.h=void 0);P.prototype.m.call(this)};R.prototype.i=function(){var a=this;P.prototype.i.call(this);null==this.b?this.h=void 0:void 0===this.h&&(this.h=yb(this.j,function(){return Eb(a)},200),Eb(this))};\nR.prototype.D=function(){if(this.g){var a=xb(this);if(a){this.a.isCreative=!1;a.isCreative=!0;for(var b=!1,c=0;c<this.a.childViews.length;c++)if(this.a.childViews[c].isCreative){this.a.childViews[c]=a;b=!0;break}b||this.a.childViews.push(a)}else this.a.isCreative=!0;this.u=Ma(this.l,this.g,this.c.m,this.c.adSessionId,this.C())}};R.prototype.C=function(){return!0};\nfunction Eb(a){if(void 0!==a.h){b:{try{var b=a.f.top;var c=0<=b.innerHeight&&0<=b.innerWidth;break b}catch(d){}c=!1}c?(c=a.f.top,c=new B(new Oa(c.innerWidth,c.innerHeight),!1)):c=new B(new Oa(0,0),!1);b=a.b.getBoundingClientRect();if(null==b.x||isNaN(b.x))b.x=b.left;if(null==b.y||isNaN(b.y))b.y=b.top;b=new B(b,!1);c.J(a.g)&&b.J(a.a)||(a.a=b,a.a.clipsToBounds=!0,a.g=c,a.g.childViews.push(a.a),vb(a))}};function S(a,b,c,d){P.call(this,a,c,d);this.o=this.j=this.l=this.h=void 0;this.H=!1;this.v=void 0}r(S,P);S.prototype.m=function(){this.h&&this.h.disconnect();Fb(this);P.prototype.m.call(this)};S.prototype.i=function(){P.prototype.i.call(this);this.b&&(this.h||(this.h=Gb(this)),Hb(this),Ib(this.b)&&Jb(this))};\nS.prototype.D=function(){if(this.a&&this.v){var a=xb(this);if(a){var b=a;var c=this.v;var d=Math.max(a.x,c.x);var e=Math.max(a.y,c.y),f=Math.min(a.endX,c.endX);a=Math.min(a.endY,c.endY);f<=d||a<=e?d=null:(c={},d=new B((c.x=d,c.y=e,c.width=Math.abs(f-d),c.height=Math.abs(a-e),c),!1));d||(d=new B({x:0,y:0,width:0,height:0},!1))}else b=this.a,d=this.v;e=new Ea;this.g&&Ga(e,this.g);e.a=b;e.b=d;Ka(e);this.H?za(e.a)?D(e,'hidden'):100===e.m||D(e,'clipped'):D(e,'viewport');this.u=e}};S.prototype.C=function(){return!0};\nfunction Fb(a){a.l&&(a.l.disconnect(),a.l=void 0);a.j&&(a.j.disconnect(),a.j=void 0);a.o&&((0,a.f.removeEventListener)('resize',a.o),a.o=void 0)}function Hb(a){a.h&&a.b&&(a.h.unobserve(a.b),a.h.observe(a.b))}function Ib(a){a=a.getBoundingClientRect();return 0==a.width||0==a.height}\nfunction Gb(a){return new a.f.IntersectionObserver(function(b){try{if(b.length){for(var c,d=b[0],e=1;e<b.length;e++)b[e].time>d.time&&(d=b[e]);c=d;a.g=Kb(c.rootBounds);a.a=Kb(c.boundingClientRect);a.v=Kb(c.intersectionRect);a.H=!!c.isIntersecting;vb(a)}}catch(f){a.m(),eb(a.G,'generic','Problem handling IntersectionObserver callback: '+f.message)}},{root:null,rootMargin:'0px',threshold:[0,.1,.2,.3,.4,.5,.6,.7,.8,.9,1]})}\nfunction Jb(a){a.f.ResizeObserver?a.l||(a.l=Lb(a,function(){return Mb(a)}),a.l.observe(a.b)):(a.o||(a.o=function(){return Mb(a)},(0,a.f.addEventListener)('resize',a.o)),a.j||(a.j=new MutationObserver(function(){return Mb(a)}),a.j.observe(a.b,{childList:!1,attributes:!0,subtree:!1})))}function Mb(a){a.b&&!Ib(a.b)&&(Hb(a),Fb(a))}function Lb(a,b){return new a.f.ResizeObserver(b)}function Kb(a){if(a&&null!==a.x&&null!==a.y&&null!==a.width&&null!==a.height)return new B(a,!1)};function Nb(a){return a&&M(a)?Object.entries(a).reduce(function(b,c){var d=p(c);c=d.next().value;d=d.next().value;return b&&N(c)&&null!=d&&M(d)&&N(d.resourceUrl)},!0):!1};function T(a,b,c,d){this.b=a;this.method=b;this.version=c;this.a=d}function Pb(a){return!!a&&void 0!==a.omid_message_guid&&void 0!==a.omid_message_method&&void 0!==a.omid_message_version&&'string'===typeof a.omid_message_guid&&'string'===typeof a.omid_message_method&&'string'===typeof a.omid_message_version&&(void 0===a.omid_message_args||void 0!==a.omid_message_args)}function Qb(a){return new T(a.omid_message_guid,a.omid_message_method,a.omid_message_version,a.omid_message_args)}\nfunction Rb(a){var b={};b=(b.omid_message_guid=a.b,b.omid_message_method=a.method,b.omid_message_version=a.version,b);void 0!==a.a&&(b.omid_message_args=a.a);return b};function Sb(a){this.c=a};function U(a){this.c=a;this.handleExportedMessage=U.prototype.f.bind(this)}r(U,Sb);U.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.handleExportedMessage(Rb(a),this)};U.prototype.f=function(a,b){Pb(a)&&this.a&&this.a(Qb(a),b)};function Tb(a){return Ub(a,'SessionService.')}function Ub(a,b){return(a=a.match(new RegExp('^'+b+'(.*)')))&&a[1]};function Vb(a,b){this.c=b=void 0===b?I:b;var c=this;a.addEventListener('message',function(d){if('object'===typeof d.data){var e=d.data;Pb(e)&&d.source&&c.a&&c.a(Qb(e),d.source)}})}r(Vb,Sb);Vb.prototype.b=function(a,b){b=void 0===b?this.c:b;if(!b)throw Error('Message destination must be defined at construction time or when sending the message.');b.postMessage(Rb(a),'*')};function Wb(){return'xxxxxxxx-xxxx-4xxx-yxxx-xxxxxxxxxxxx'.replace(/[xy]/g,function(a){var b=16*Math.random()|0;return'y'===a?(b&3|8).toString(16):b.toString(16)})};function Xb(a){if(!a.a||!a.a.document)throw Error('OMID Service Script is not running within a window.');var b=a.b;a.b=[];b.forEach(function(c){try{var d=a.c.C?'limited':'full',e=O(c.accessMode,sa)?c.accessMode:null;var f=e?'full'==e&&'limited'==d?d:'domain'==e?'limited':e:d;c.accessMode=f;a:{var l=c.resourceUrl,g=a.a.location.origin;try{var h=new URL(l,g);break a}catch(V){}try{h=new URL(l);break a}catch(V){}h=null}if(d=h){var k=Wb(),m=a.a.document,u=m.createElement('iframe');u.id='omid-verification-script-frame-'+\nk;u.style.display='none';['full','limited'].includes(f)?u.srcdoc=\"<html><head>\\n<script type=\\\"text/javascript\\\">window['omidVerificationProperties'] = {\\n'serviceWindow': window.parent,\\n'injectionSource': 'app',\\n'injectionId': '\"+(k+'\\',\\n};\\x3c/script>\\n<script type=\"text/javascript\" src=\"')+d.href+'\">\\x3c/script>\\n</head><body></body></html>':'domain'==f&&(u.src=Yb(a,k,d).href);['domain','limited'].includes(f)&&(u.sandbox='allow-scripts');m.body.appendChild(u);var w=c.vendorKey,E=c.verificationParameters;\nw=void 0===w?'':w;E=void 0===E?'':E;w&&'string'===typeof w&&''!==w&&E&&'string'===typeof E&&''!==E&&(a.f.i[w]=E);a.c.v.set(k,c)}}catch(V){Ta('OMID verification script '+c.resourceUrl+' failed to load: '+V)}})}\nfunction Yb(a,b,c){var d='/.well-known/omid/omloader-v1.html#';(new Map([['verificationScriptUrl',c.href],['injectionId',b]])).forEach(function(e,f){d+=encodeURIComponent(f)+'='+encodeURIComponent(e)+'&'});b=null;try{b=new URL(d,a.a.parent.location.origin)}catch(e){throw Error('OMID Service Script cannot access the parent window.');}return b};function Zb(){var a=$b,b=ac,c=this;this.c=X;this.b=a;this.a=H();this.g=b;this.f=!1;this.registerSessionObserver(function(d){return bc(c,d)})}n=Zb.prototype;n.registerSessionObserver=function(a){bb(this.c,a)};n.setSlotElement=function(a){a&&a.tagName?(this.a.f=a,this.b&&ub(this.b)):J('setSlotElement called with a non-HTMLElement.  It will be ignored.')};n.setElementBounds=function(a){this.a.j=a;this.b&&ub(this.b);this.b&&vb(this.b)};n.error=function(a,b){eb(this.c,a,b)};\nn.registerAdEvents=function(){pb(this.c,'javascript')};n.registerMediaEvents=function(){ob(this.c,'javascript')};function Y(a,b,c){'impression'==b?qb(a.c,'javascript')&&(kb(a.c,'javascript'),a.b&&Q(a.b)):('loaded'==b?(c=void 0===c?null:c,L(a.c,'javascript')&&lb(a.c,'javascript',c)):L(a.c,'javascript')&&mb(a.c,b,'javascript',c),['loaded','start'].includes(b)&&a.b&&Q(a.b))}n.injectVerificationScriptResources=function(a){var b=this.g;b.b.push.apply(b.b,q(a));if(this.f)try{Xb(this.g)}catch(c){J(c.message)}};\nn.setCreativeType=function(a,b){b=void 0===b?null:b;if(!this.a.b||this.a.a)this.a.a=a,'video'==a||'audio'==a?this.a.b='video':'htmlDisplay'==a||'nativeDisplay'==a?this.a.b='display':'definedByJavaScript'==a&&b&&(this.a.b='none'==b?'display':'video')};n.setImpressionType=function(a){if(!this.a.b||this.a.a)this.a.h=a};\nfunction bc(a,b){if('sessionStart'===b.type){a.f=!0;try{Xb(a.g)}catch(c){J(c.message)}}'sessionFinish'===b.type&&(a.f=!1,(b=H().c)&&'native'==b.adSessionType||a.registerSessionObserver(function(c){return bc(a,c)}))}n.setClientInfo=function(a,b,c){var d=this.a.c||{};d.omidJsInfo=Object.assign({},d.omidJsInfo,{sessionClientVersion:a,partnerName:b,partnerVersion:c});this.a.c=d;return this.a.c.omidJsInfo.serviceVersion};function cc(a){return/\\d+\\.\\d+\\.\\d+(-.*)?/.test(a)}function dc(a){a=a.split('-')[0].split('.');for(var b=['1','0','3'],c=0;3>c;c++){var d=parseInt(a[c],10),e=parseInt(b[c],10);if(d>e)break;else if(d<e)return!1}return!0};function ec(a,b){return cc(a)&&dc(a)?b?b:[]:b&&'string'===typeof b?JSON.parse(b):[]};var fc=new function(){};function gc(){var a=hc;var b=void 0===b?omidGlobal:b;this.a=a;this.g=b;this.b=new U;this.g.omid=this.g.omid||{};this.g.omid.v1_SessionServiceCommunication=this.b;this.f=b&&b.addEventListener&&b.postMessage?new Vb(b):null;this.c=null;this.b.a=this.h.bind(this);this.f&&(this.f.a=this.i.bind(this))}gc.prototype.h=function(a,b){null!=Tb(a.method)&&ic(this,fc)&&jc(this,a,b,this.b)};gc.prototype.i=function(a,b){null!=Tb(a.method)&&ic(this,b)&&jc(this,a,b,this.f)};\nfunction ic(a,b){a.c||(a.c=b);return a.c!=b?(J('The source of session client messages cannot be changed from the source of the first message.'),!1):!0}\nfunction jc(a,b,c,d){function e(h){for(var k=[],m=0;m<arguments.length;++m)k[m]=arguments[m];k=new T(f,'response',g,cc(g)&&dc(g)?k:JSON.stringify(k));d.b(k,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);try{kc(a,l,e,b)}catch(h){d.b(new T(f,'error',g,'\\n        name: '+h.name+'\\n        message: '+h.message+'\\n        filename: '+h.filename+'\\n        lineNumber: '+h.lineNumber+'\\n        columnNumber: '+h.columnNumber+'\\n        stack: '+h.stack+'\\n        toString(): '+h.toString()),c)}}\nfunction kc(a,b,c,d){if(null!=Tb(b))switch(Tb(b)){case 'registerAdEvents':a.a.registerAdEvents();break;case 'registerMediaEvents':a.a.registerMediaEvents();break;case 'registerSessionObserver':a.a.registerSessionObserver(c);break;case 'setSlotElement':c=p(d).next().value;a.a.setSlotElement(c);break;case 'setVideoElement':c=p(d).next().value;a=a.a;c&&c.tagName&&'video'===c.tagName.toLowerCase()?(a.a.g=c,a.b&&ub(a.b)):J('setVideoElement called with a non-HTMLVideoElement. It will be ignored.');break;\ncase 'setElementBounds':c=p(d).next().value;a.a.setElementBounds(c);break;case 'startSession':J('Session start from JS is not supported in mobile app.');break;case 'finishSession':J('Session finish from JS is not supported in mobile app.');break;case 'impressionOccurred':Y(a.a,'impression');break;case 'loaded':(c=p(d).next().value)?(b={skippable:c.isSkippable,autoPlay:c.isAutoPlay,position:c.position},c.isSkippable&&(b.skipOffset=c.skipOffset),Y(a.a,'loaded',b)):Y(a.a,'loaded');break;case 'start':b=\np(d);c=b.next().value;b=b.next().value;Y(a.a,'start',{duration:c,mediaPlayerVolume:b});break;case 'firstQuartile':Y(a.a,'firstQuartile');break;case 'midpoint':Y(a.a,'midpoint');break;case 'thirdQuartile':Y(a.a,'thirdQuartile');break;case 'complete':Y(a.a,'complete');break;case 'pause':Y(a.a,'pause');break;case 'resume':Y(a.a,'resume');break;case 'bufferStart':Y(a.a,'bufferStart');break;case 'bufferFinish':Y(a.a,'bufferFinish');break;case 'skipped':Y(a.a,'skipped');break;case 'volumeChange':c={mediaPlayerVolume:p(d).next().value};\nY(a.a,'volumeChange',c);break;case 'playerStateChange':c={state:p(d).next().value};Y(a.a,'playerStateChange',c);break;case 'adUserInteraction':c={interactionType:p(d).next().value};Y(a.a,'adUserInteraction',c);break;case 'setClientInfo':var e=p(d);b=e.next().value;d=e.next().value;e=e.next().value;a=a.a.setClientInfo(b,d,e);c(a);break;case 'injectVerificationScriptResources':c=p(d).next().value;a.a.injectVerificationScriptResources(c);break;case 'setCreativeType':c=p(d).next().value;a.a.setCreativeType(c);\nbreak;case 'setImpressionType':c=p(d).next().value;a.a.setImpressionType(c);break;case 'setContentUrl':c=p(d).next().value;a.a.a.o=c;break;case 'sessionError':b=p(d),c=b.next().value,b=b.next().value,a.a.error(c,b)}};function Z(){var a=X,b=lc,c=mc,d=$b;this.f=hc;this.a=a;this.c=b;this.h=c;this.g=d;this.b=H()}n=Z.prototype;\nn.T=function(a){if(!(!(a&&M(a)&&O(a.impressionOwner,qa))||'videoEventsOwner'in a&&null!=a.videoEventsOwner&&!O(a.videoEventsOwner,qa)||'mediaEventsOwner'in a&&null!=a.mediaEventsOwner&&!O(a.mediaEventsOwner,qa))){if(a.creativeType&&a.impressionType){var b=a.mediaEventsOwner;null==this.b.a&&this.f.setCreativeType(a.creativeType,b);null==this.b.h&&(this.b.h=a.impressionType);ob(this.a,b)}else b=a.videoEventsOwner,this.b.b=null==b||'none'===b?'display':'video',this.b.a=null,this.b.h=null,ob(this.a,b);\npb(this.a,a.impressionOwner);a&&null!=a.isolateVerificationScripts&&'boolean'===typeof a.isolateVerificationScripts&&(this.b.C=a.isolateVerificationScripts)}};\nn.W=function(a,b,c,d){var e;if(M(b)){if(e=O(b.environment,ua)&&O(b.adSessionType,pa))e=b.omidNativeInfo,e=M(e)?N(e.partnerName)&&N(e.partnerVersion):!1;e&&(e=b.app,e=M(e)?N(e.libraryVersion)&&N(e.appId):!1)}else e=!1;e&&(Nb(d)&&(this.b.v=new Map(Object.entries(d))),d=this.f,c=void 0===c?null:c,null==a&&(a=Wb()),b.canMeasureVisibility=d.b.C(),d.a.adSessionId=a,a=d.a,e=b,void 0!==e.contentUrl&&(a.o=e.contentUrl,e.contentUrl=void 0),e=a.c||{},b.omidJsInfo=Object.assign({},e.omidJsInfo||{},b.omidJsInfo||\n{}),e=b=Object.assign({},e,b),a.C||(null!=a.g?(e.videoElement=a.g,e.accessMode='full'):null!=a.f&&(e.slotElement=a.f,e.accessMode='full')),a.c=b,fb(d.c,c),d.b&&Q(d.b))};n.U=function(){var a=this.f;jb(a.c);a.b.m()};n.$=function(a){M(a)&&sb(a.x)&&sb(a.y)&&sb(a.width)&&sb(a.height)&&(this.b.G=a,rb(this.c,'container'))};n.aa=function(a){O(a,ta)&&(this.b.m=a,'backgrounded'===a?rb(this.c,'container','backgrounded'):rb(this.c,'container'))};n.X=function(a){'impression'===a&&(this.M(),this.g&&Q(this.g))};\nn.M=function(){qb(this.a,'native')&&kb(this.a,'native')};n.V=function(a){a=void 0===a?null:a;L(this.a,'native')&&lb(this.a,'native',a)};n.error=function(a,b){O(a,oa)&&eb(this.a,a,b)};n.Y=function(a,b){this.N(a,b)};n.N=function(a,b){L(this.a,'native')&&O(a,A)&&(void 0===b||M(b))&&('loaded'==a?lb(this.a,'native',b):mb(this.a,a,'native',b))};\nn.Z=function(a){if('none'!==this.a.a.i&&'number'===typeof a&&!isNaN(a)){this.b.u=a;a=this.h;var b=a.a.B;null!=b&&mb(a.b,'volumeChange','native',{mediaPlayerVolume:b,deviceVolume:a.a.u})}};Z.prototype.startSession=Z.prototype.W;Z.prototype.error=Z.prototype.error;Z.prototype.finishSession=Z.prototype.U;Z.prototype.publishAdEvent=Z.prototype.X;Z.prototype.publishImpressionEvent=Z.prototype.M;Z.prototype.publishVideoEvent=Z.prototype.Y;Z.prototype.publishMediaEvent=Z.prototype.N;\nZ.prototype.publishLoadedEvent=Z.prototype.V;Z.prototype.setNativeViewHierarchy=Z.prototype.$;Z.prototype.setState=Z.prototype.aa;Z.prototype.setDeviceVolume=Z.prototype.Z;Z.prototype.init=Z.prototype.T;function nc(){var a=X,b=oc;var c=void 0===c?I:c;this.g=a;this.a=b;this.h={};this.f={};this.c=new U;c.omid=c.omid||{};c.omid.v1_VerificationServiceCommunication=this.c;this.b=null;c&&c.addEventListener&&c.postMessage&&(this.b=new Vb(c));this.c.a=this.i.bind(this);this.b&&(this.b.a=this.j.bind(this))}function pc(a,b,c,d){Db(a.a,b,c,d)}function qc(a,b,c,d){Cb(a.a,'downloadJavaScriptResource')(b,c,d)}nc.prototype.j=function(a,b){this.b&&rc(this,a,b,this.b)};nc.prototype.i=function(a,b){rc(this,a,b,this.c)};\nfunction rc(a,b,c,d){function e(F){for(var W=[],ra=0;ra<arguments.length;++ra)W[ra]=arguments[ra];W=new T(f,'response',g,cc(g)&&dc(g)?W:JSON.stringify(W));d.b(W,c)}var f=b.b,l=b.method,g=b.version;b=ec(g,b.a);if(null!=Ub(l,'VerificationService.')){l=Ub(l,'VerificationService.');try{switch(l){case 'addEventListener':var h=p(b).next().value;$a(a.g,h,e);break;case 'addSessionListener':var k=p(b),m=k.next().value,u=k.next().value;bb(a.g,e,m,u);break;case 'sendUrl':var w=p(b).next().value;pc(a,w,function(){return e(!0)},\nfunction(){return e(!1)});break;case 'setTimeout':var E=p(b),V=E.next().value,wc=E.next().value;a.h[V]=zb(a.a,'setTimeout')(e,wc);break;case 'clearTimeout':var xc=p(b).next().value;Bb(a.a,a.h[xc]);break;case 'setInterval':var Ob=p(b),yc=Ob.next().value,zc=Ob.next().value;a.f[yc]=yb(a.a,e,zc);break;case 'clearInterval':var Ac=p(b).next().value;Ab(a.a,a.f[Ac]);break;case 'injectJavaScriptResource':var Bc=p(b).next().value;qc(a,Bc,function(F){return e(!0,F)},function(){return e(!1)});break;case 'getVersion':p(b).next();\nvar Cc=H().c.omidJsInfo;e(Cc.serviceVersion)}}catch(F){d.b(new T(f,'error',g,'\\n              name: '+F.name+'\\n              message: '+F.message+'\\n              filename: '+F.filename+'\\n              lineNumber: '+F.lineNumber+'\\n              columnNumber: '+F.columnNumber+'\\n              stack: '+F.stack+'\\n              toString(): '+F.toString()+'\\n          '),c)}}};function sc(){var a=I.document.createElement('iframe');a.id='omid_v1_present';a.name='omid_v1_present';a.style.display='none';I.document.body.appendChild(a)}function tc(){var a=new MutationObserver(function(b){b.forEach(function(c){'BODY'===c.addedNodes[0].nodeName&&(sc(),a.disconnect())})});a.observe(I.document.documentElement,{childList:!0})};var X=new Ua,oc=new function(){var a;this.a=a=void 0===a?omidGlobal:a};new nc;var uc=new function(){},vc=new function(){},lc=new function(){this.b=X;this.c=vc;this.a=H()},Dc;I?Dc=I.IntersectionObserver&&(I.MutationObserver||I.ResizeObserver)?new S(I,uc,lc,X):new R(I,vc,lc,oc,X):Dc=null;var $b=Dc,ac=new function(){var a=X;var b=void 0===b?I:b;this.f=a;this.a=b;this.c=H();this.b=[]},hc=new Zb,mc=new function(){var a=X,b=H();this.b=a;this.a=b};I.omidBridge=new Z;new gc;\nif(I.frames&&I.document&&!('omid_v1_present'in I.frames)){var Ec;if(Ec=null==I.document.body)Ec='MutationObserver'in I;Ec?tc():I.document.body?sc():I.document.write('<iframe style=\"display:none\" id=\"omid_v1_present\" name=\"omid_v1_present\"></iframe>')};\n}).call(this, this);"
            java.lang.String r8 = "omid_js_string"
            r17 = r9
            java.lang.String r9 = "omid_js_store"
            r18 = r13
            java.lang.String r13 = "omidAdSession"
            r19 = r14
            java.lang.Class<java.util.Map> r14 = java.util.Map.class
            r20 = r15
            java.lang.String r15 = "macros"
            r21 = r13
            java.lang.String r13 = "OMID_VIEWABILITY"
            if (r12 != r10) goto L_0x0293
            if (r7 == 0) goto L_0x0293
            r10 = r2
            com.inmobi.media.w8 r10 = (com.inmobi.media.C6061w8) r10
            com.inmobi.media.f5 r12 = r1.j
            if (r12 == 0) goto L_0x00a3
            java.lang.String r2 = "initOmidForNativeVideoAd "
            java.lang.String r2 = com.inmobi.media.C0.a(r4, r3, r2, r1)
            com.inmobi.media.g5 r12 = (com.inmobi.media.C5825g5) r12
            r12.b(r4, r2)
        L_0x00a3:
            com.inmobi.media.f5 r2 = r1.j     // Catch:{ Exception -> 0x00af }
            if (r2 == 0) goto L_0x00b7
            java.lang.String r12 = "Processing OMID meta data to bootstrap impression tracking for this ad response"
            com.inmobi.media.g5 r2 = (com.inmobi.media.C5825g5) r2     // Catch:{ Exception -> 0x00af }
            r2.a(r4, r12)     // Catch:{ Exception -> 0x00af }
            goto L_0x00b7
        L_0x00af:
            r0 = move-exception
            r32 = r3
            r2 = r4
            r31 = r7
            goto L_0x0267
        L_0x00b7:
            com.inmobi.media.jd r29 = new com.inmobi.media.jd     // Catch:{ Exception -> 0x00af }
            java.lang.String r2 = r10.a     // Catch:{ Exception -> 0x00af }
            java.lang.String r12 = r10.f4587b     // Catch:{ Exception -> 0x00af }
            r31 = r7
            java.lang.String r7 = r10.c     // Catch:{ Exception -> 0x0263 }
            r32 = r3
            java.util.ArrayList r3 = r10.d     // Catch:{ Exception -> 0x0260 }
            java.util.ArrayList r10 = r10.e     // Catch:{ Exception -> 0x0260 }
            r33 = r4
            com.inmobi.commons.core.configs.AdConfig r4 = r1.f4407b     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)     // Catch:{ Exception -> 0x018a }
            com.inmobi.commons.core.configs.AdConfig$VastVideoConfig r28 = r4.getVastVideo()     // Catch:{ Exception -> 0x018a }
            r22 = r29
            r23 = r2
            r24 = r12
            r25 = r7
            r26 = r3
            r27 = r10
            r22.<init>(r23, r24, r25, r26, r27, r28)     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.P7 r2 = new com.inmobi.media.P7     // Catch:{ Exception -> 0x018a }
            byte r23 = r41.J()     // Catch:{ Exception -> 0x018a }
            org.json.JSONObject r3 = new org.json.JSONObject     // Catch:{ Exception -> 0x018a }
            java.lang.String r4 = r41.L()     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)     // Catch:{ Exception -> 0x018a }
            r3.<init>(r4)     // Catch:{ Exception -> 0x018a }
            com.inmobi.commons.core.configs.AdConfig r4 = r1.f4407b     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r4)     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.x0 r7 = r1.u     // Catch:{ Exception -> 0x018a }
            if (r7 != 0) goto L_0x00ff
            r28 = 0
            goto L_0x010b
        L_0x00ff:
            boolean r10 = com.inmobi.media.C5964p9.a     // Catch:{ Exception -> 0x018a }
            org.json.JSONObject r7 = r7.h()     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r7 = com.inmobi.media.C5964p9.a((org.json.JSONObject) r7)     // Catch:{ Exception -> 0x018a }
            r28 = r7
        L_0x010b:
            com.inmobi.media.f5 r7 = r1.j     // Catch:{ Exception -> 0x018a }
            r25 = 0
            r26 = 0
            r22 = r2
            r24 = r3
            r27 = r4
            r30 = r7
            r22.<init>(r23, r24, r25, r26, r27, r28, r29, r30)     // Catch:{ Exception -> 0x018a }
            java.lang.String r3 = "VIDEO"
            java.util.List r3 = r2.n((java.lang.String) r3)     // Catch:{ Exception -> 0x018a }
            r4 = 0
            java.lang.Object r3 = r3.get(r4)     // Catch:{ Exception -> 0x018a }
            java.lang.String r4 = "null cannot be cast to non-null type com.inmobi.ads.modelsv2.NativeVideoAsset"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r4)     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.C8 r3 = (com.inmobi.media.C8) r3     // Catch:{ Exception -> 0x018a }
            if (r5 == 0) goto L_0x01a9
            java.util.ArrayList r4 = new java.util.ArrayList     // Catch:{ Exception -> 0x018a }
            r4.<init>()     // Catch:{ Exception -> 0x018a }
            java.util.ArrayList r7 = r3.s     // Catch:{ Exception -> 0x018a }
            java.util.Iterator r7 = r7.iterator()     // Catch:{ Exception -> 0x018a }
        L_0x013b:
            boolean r10 = r7.hasNext()     // Catch:{ Exception -> 0x018a }
            if (r10 == 0) goto L_0x01a3
            java.lang.Object r10 = r7.next()     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.u8 r10 = (com.inmobi.media.C6033u8) r10     // Catch:{ Exception -> 0x018a }
            java.lang.String r12 = r10.f4576b     // Catch:{ Exception -> 0x018a }
            boolean r12 = r13.equals(r12)     // Catch:{ Exception -> 0x018a }
            if (r12 == 0) goto L_0x013b
            boolean r12 = r10 instanceof com.inmobi.media.A9     // Catch:{ Exception -> 0x018a }
            if (r12 == 0) goto L_0x013b
            java.lang.Object r12 = r0.a(r15, r14)     // Catch:{ Exception -> 0x018a }
            java.util.Map r12 = (java.util.Map) r12     // Catch:{ Exception -> 0x018a }
            r22 = r7
            r7 = r10
            com.inmobi.media.A9 r7 = (com.inmobi.media.A9) r7     // Catch:{ Exception -> 0x018a }
            java.lang.String r7 = r7.g     // Catch:{ Exception -> 0x018a }
            java.lang.String r7 = com.inmobi.media.F0.a(r7, r12)     // Catch:{ Exception -> 0x018a }
            r23 = r14
            r14 = r10
            com.inmobi.media.A9 r14 = (com.inmobi.media.A9) r14     // Catch:{ Exception -> 0x018a }
            java.lang.String r14 = r14.h     // Catch:{ Exception -> 0x018a }
            java.lang.String r10 = r10.d     // Catch:{ Exception -> 0x018a }
            java.lang.String r10 = com.inmobi.media.F0.a(r10, r12)     // Catch:{ Exception -> 0x018a }
            boolean r12 = com.inmobi.media.C6083y2.a((java.lang.String) r7)     // Catch:{ Exception -> 0x018a }
            if (r12 == 0) goto L_0x018f
            boolean r12 = com.inmobi.media.C6083y2.a((java.lang.String) r14)     // Catch:{ Exception -> 0x018a }
            if (r12 == 0) goto L_0x018f
            java.net.URL r12 = new java.net.URL     // Catch:{ Exception -> 0x018a }
            r12.<init>(r10)     // Catch:{ Exception -> 0x018a }
            com.iab.omid.library.inmobi.adsession.VerificationScriptResource r7 = com.iab.omid.library.inmobi.adsession.VerificationScriptResource.createVerificationScriptResourceWithParameters(r14, r12, r7)     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x018a }
            goto L_0x019b
        L_0x018a:
            r0 = move-exception
            r2 = r33
            goto L_0x0267
        L_0x018f:
            java.net.URL r7 = new java.net.URL     // Catch:{ Exception -> 0x018a }
            r7.<init>(r10)     // Catch:{ Exception -> 0x018a }
            com.iab.omid.library.inmobi.adsession.VerificationScriptResource r7 = com.iab.omid.library.inmobi.adsession.VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r7)     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r7)     // Catch:{ Exception -> 0x018a }
        L_0x019b:
            r4.add(r7)     // Catch:{ Exception -> 0x018a }
            r7 = r22
            r14 = r23
            goto L_0x013b
        L_0x01a3:
            int r7 = r4.size()     // Catch:{ Exception -> 0x018a }
            if (r7 != 0) goto L_0x01b6
        L_0x01a9:
            r2 = r42
            r9 = r17
            r7 = r31
            r3 = r32
            r4 = r33
        L_0x01b3:
            r8 = 0
            goto L_0x0052
        L_0x01b6:
            com.inmobi.media.D7 r2 = r1.a((com.inmobi.media.P7) r2)     // Catch:{ Exception -> 0x018a }
            java.lang.String r7 = "videoSkipOffset"
            java.lang.String r10 = "videoSkippable"
            if (r2 == 0) goto L_0x01d3
            java.util.HashMap r12 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            java.lang.Boolean r13 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x018a }
            r12.put(r10, r13)     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r10 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            int r2 = r2.n     // Catch:{ Exception -> 0x018a }
            java.lang.Integer r2 = java.lang.Integer.valueOf(r2)     // Catch:{ Exception -> 0x018a }
            r10.put(r7, r2)     // Catch:{ Exception -> 0x018a }
            goto L_0x01e4
        L_0x01d3:
            java.util.HashMap r2 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            java.lang.Boolean r12 = java.lang.Boolean.FALSE     // Catch:{ Exception -> 0x018a }
            r2.put(r10, r12)     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r2 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            r10 = 0
            java.lang.Integer r12 = java.lang.Integer.valueOf(r10)     // Catch:{ Exception -> 0x018a }
            r2.put(r7, r12)     // Catch:{ Exception -> 0x018a }
        L_0x01e4:
            java.util.HashMap r2 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            java.lang.String r7 = "videoAutoPlay"
            java.util.HashMap r3 = r3.t     // Catch:{ Exception -> 0x018a }
            java.lang.String r10 = "shouldAutoPlay"
            java.lang.Object r3 = r3.get(r10)     // Catch:{ Exception -> 0x018a }
            java.lang.String r10 = "null cannot be cast to non-null type kotlin.Any"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0O(r3, r10)     // Catch:{ Exception -> 0x018a }
            r2.put(r7, r3)     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r2 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.Y r3 = r1.t     // Catch:{ Exception -> 0x018a }
            java.lang.String r3 = r3.e()     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r7 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            java.lang.Object r7 = r7.get(r11)     // Catch:{ Exception -> 0x018a }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.H9 r10 = com.inmobi.media.G9.a     // Catch:{ Exception -> 0x018a }
            r10.getClass()     // Catch:{ Exception -> 0x018a }
            android.content.Context r11 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x018a }
            if (r11 == 0) goto L_0x0222
            com.inmobi.media.U9 r12 = new com.inmobi.media.U9     // Catch:{ Exception -> 0x018a }
            r12.<init>(r11, r9)     // Catch:{ Exception -> 0x018a }
            java.lang.String r8 = r12.a((java.lang.String) r8)     // Catch:{ Exception -> 0x018a }
            if (r8 == 0) goto L_0x021f
            goto L_0x0220
        L_0x021f:
            r8 = 0
        L_0x0220:
            if (r8 != 0) goto L_0x0224
        L_0x0222:
            r8 = r16
        L_0x0224:
            com.iab.omid.library.inmobi.adsession.Partner r9 = r10.f4358b     // Catch:{ Exception -> 0x018a }
            com.iab.omid.library.inmobi.adsession.AdSessionContext r3 = com.iab.omid.library.inmobi.adsession.AdSessionContext.createNativeAdSessionContext(r9, r8, r4, r3, r7)     // Catch:{ Exception -> 0x018a }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r6)     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.z9 r4 = new com.inmobi.media.z9     // Catch:{ Exception -> 0x018a }
            java.lang.String r6 = "native_video_ad"
            com.iab.omid.library.inmobi.adsession.ImpressionType r7 = com.iab.omid.library.inmobi.adsession.ImpressionType.VIEWABLE     // Catch:{ Exception -> 0x018a }
            r8 = 0
            r4.<init>(r6, r7, r3, r8)     // Catch:{ Exception -> 0x018a }
            r3 = r21
            r2.put(r3, r4)     // Catch:{ Exception -> 0x018a }
            java.util.HashMap r0 = r0.f4360b     // Catch:{ Exception -> 0x018a }
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x018a }
            r4 = r20
            r0.put(r4, r2)     // Catch:{ Exception -> 0x018a }
            com.inmobi.media.f5 r0 = r1.j     // Catch:{ Exception -> 0x018a }
            if (r0 == 0) goto L_0x01a9
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x018a }
            r7 = r19
            r2 = r33
            r0.a(r2, r7)     // Catch:{ Exception -> 0x025e }
            r4 = r2
            r9 = r17
            r7 = r31
            r3 = r32
        L_0x0259:
            r8 = 0
        L_0x025a:
            r2 = r42
            goto L_0x0052
        L_0x025e:
            r0 = move-exception
            goto L_0x0267
        L_0x0260:
            r0 = move-exception
        L_0x0261:
            r2 = r4
            goto L_0x0267
        L_0x0263:
            r0 = move-exception
            r32 = r3
            goto L_0x0261
        L_0x0267:
            com.inmobi.media.f5 r3 = r1.j
            if (r3 == 0) goto L_0x027d
            java.lang.String r4 = "Setting up impression tracking for OMID Native Video encountered an unexpected error: "
            r10 = r32
            java.lang.StringBuilder r4 = com.inmobi.media.C5871j6.a(r2, r10, r4)
            java.lang.String r4 = com.inmobi.media.Ed.a(r0, r4)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.b(r2, r4)
            goto L_0x027f
        L_0x027d:
            r10 = r32
        L_0x027f:
            com.inmobi.media.w5 r3 = com.inmobi.media.C6058w5.a
            r12 = r18
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r12)
            com.inmobi.media.g6 r3 = com.inmobi.media.C6058w5.d
            r3.a((com.inmobi.media.C5777d2) r0)
            r4 = r2
            r3 = r10
            r9 = r17
            r7 = r31
            goto L_0x0259
        L_0x0293:
            r10 = r3
            r2 = r4
            r31 = r7
            r23 = r14
            r12 = r18
            r7 = r19
            r4 = r20
            r3 = r21
            com.inmobi.media.f5 r14 = r1.j
            r18 = r12
            if (r14 == 0) goto L_0x02b2
            java.lang.String r12 = "initOmidForNativeDisplayAd "
            java.lang.String r12 = com.inmobi.media.C0.a(r2, r10, r12, r1)
            com.inmobi.media.g5 r14 = (com.inmobi.media.C5825g5) r14
            r14.c(r2, r12)
        L_0x02b2:
            com.inmobi.media.P7 r12 = new com.inmobi.media.P7     // Catch:{ Exception -> 0x0425 }
            byte r33 = r41.J()     // Catch:{ Exception -> 0x0425 }
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ Exception -> 0x0425 }
            r19 = r10
            java.lang.String r10 = r41.L()     // Catch:{ Exception -> 0x0420 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)     // Catch:{ Exception -> 0x0420 }
            r14.<init>(r10)     // Catch:{ Exception -> 0x0420 }
            com.inmobi.commons.core.configs.AdConfig r10 = r1.f4407b     // Catch:{ Exception -> 0x0420 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r10)     // Catch:{ Exception -> 0x0420 }
            r20 = r2
            com.inmobi.media.x0 r2 = r1.u     // Catch:{ Exception -> 0x0380 }
            if (r2 != 0) goto L_0x02d4
            r38 = 0
            goto L_0x02e0
        L_0x02d4:
            boolean r21 = com.inmobi.media.C5964p9.a     // Catch:{ Exception -> 0x0380 }
            org.json.JSONObject r2 = r2.h()     // Catch:{ Exception -> 0x0380 }
            java.util.HashMap r2 = com.inmobi.media.C5964p9.a((org.json.JSONObject) r2)     // Catch:{ Exception -> 0x0380 }
            r38 = r2
        L_0x02e0:
            com.inmobi.media.f5 r2 = r1.j     // Catch:{ Exception -> 0x0380 }
            r35 = 0
            r36 = 0
            r39 = 0
            r32 = r12
            r34 = r14
            r37 = r10
            r40 = r2
            r32.<init>(r33, r34, r35, r36, r37, r38, r39, r40)     // Catch:{ Exception -> 0x0380 }
            java.lang.String r2 = "CONTAINER"
            java.util.List r2 = r12.n((java.lang.String) r2)     // Catch:{ Exception -> 0x0380 }
            r10 = 0
            java.lang.Object r2 = r2.get(r10)     // Catch:{ Exception -> 0x041c }
            com.inmobi.media.D7 r2 = (com.inmobi.media.D7) r2     // Catch:{ Exception -> 0x0380 }
            if (r5 == 0) goto L_0x0412
            java.util.ArrayList r10 = new java.util.ArrayList     // Catch:{ Exception -> 0x0380 }
            r10.<init>()     // Catch:{ Exception -> 0x0380 }
            java.util.ArrayList r2 = r2.s     // Catch:{ Exception -> 0x0380 }
            java.util.Iterator r2 = r2.iterator()     // Catch:{ Exception -> 0x0380 }
        L_0x030d:
            boolean r12 = r2.hasNext()     // Catch:{ Exception -> 0x0380 }
            if (r12 == 0) goto L_0x0387
            java.lang.Object r12 = r2.next()     // Catch:{ Exception -> 0x0380 }
            com.inmobi.media.u8 r12 = (com.inmobi.media.C6033u8) r12     // Catch:{ Exception -> 0x0380 }
            java.lang.String r14 = r12.f4576b     // Catch:{ Exception -> 0x0380 }
            boolean r14 = r13.equals(r14)     // Catch:{ Exception -> 0x0380 }
            if (r14 == 0) goto L_0x0384
            boolean r14 = r12 instanceof com.inmobi.media.A9     // Catch:{ Exception -> 0x0380 }
            if (r14 == 0) goto L_0x0384
            r14 = r23
            java.lang.Object r21 = r0.a(r15, r14)     // Catch:{ Exception -> 0x0380 }
            r22 = r2
            r2 = r21
            java.util.Map r2 = (java.util.Map) r2     // Catch:{ Exception -> 0x0380 }
            r21 = r5
            r5 = r12
            com.inmobi.media.A9 r5 = (com.inmobi.media.A9) r5     // Catch:{ Exception -> 0x0362 }
            java.lang.String r5 = r5.g     // Catch:{ Exception -> 0x0362 }
            java.lang.String r5 = com.inmobi.media.F0.a(r5, r2)     // Catch:{ Exception -> 0x0362 }
            r23 = r13
            r13 = r12
            com.inmobi.media.A9 r13 = (com.inmobi.media.A9) r13     // Catch:{ Exception -> 0x0362 }
            java.lang.String r13 = r13.h     // Catch:{ Exception -> 0x0362 }
            java.lang.String r12 = r12.d     // Catch:{ Exception -> 0x0362 }
            java.lang.String r2 = com.inmobi.media.F0.a(r12, r2)     // Catch:{ Exception -> 0x0362 }
            boolean r12 = com.inmobi.media.C6083y2.a((java.lang.String) r5)     // Catch:{ Exception -> 0x0362 }
            if (r12 == 0) goto L_0x0368
            boolean r12 = com.inmobi.media.C6083y2.a((java.lang.String) r13)     // Catch:{ Exception -> 0x0362 }
            if (r12 == 0) goto L_0x0368
            java.net.URL r12 = new java.net.URL     // Catch:{ Exception -> 0x0362 }
            r12.<init>(r2)     // Catch:{ Exception -> 0x0362 }
            com.iab.omid.library.inmobi.adsession.VerificationScriptResource r2 = com.iab.omid.library.inmobi.adsession.VerificationScriptResource.createVerificationScriptResourceWithParameters(r13, r12, r5)     // Catch:{ Exception -> 0x0362 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ Exception -> 0x0362 }
            goto L_0x0374
        L_0x0362:
            r0 = move-exception
        L_0x0363:
            r2 = r20
        L_0x0365:
            r10 = 0
            goto L_0x042c
        L_0x0368:
            java.net.URL r5 = new java.net.URL     // Catch:{ Exception -> 0x0362 }
            r5.<init>(r2)     // Catch:{ Exception -> 0x0362 }
            com.iab.omid.library.inmobi.adsession.VerificationScriptResource r2 = com.iab.omid.library.inmobi.adsession.VerificationScriptResource.createVerificationScriptResourceWithoutParameters(r5)     // Catch:{ Exception -> 0x0362 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0(r2)     // Catch:{ Exception -> 0x0362 }
        L_0x0374:
            r10.add(r2)     // Catch:{ Exception -> 0x0362 }
            r5 = r21
            r2 = r22
            r13 = r23
            r23 = r14
            goto L_0x030d
        L_0x0380:
            r0 = move-exception
            r21 = r5
            goto L_0x0363
        L_0x0384:
            r14 = r23
            goto L_0x030d
        L_0x0387:
            r21 = r5
            int r2 = r10.size()     // Catch:{ Exception -> 0x0362 }
            if (r2 != 0) goto L_0x039d
            r2 = r42
            r9 = r17
            r3 = r19
            r4 = r20
            r5 = r21
        L_0x0399:
            r7 = r31
            goto L_0x01b3
        L_0x039d:
            java.util.HashMap r2 = r0.f4360b     // Catch:{ Exception -> 0x0362 }
            com.inmobi.media.Y r5 = r1.t     // Catch:{ Exception -> 0x0362 }
            java.lang.String r5 = r5.e()     // Catch:{ Exception -> 0x0362 }
            java.util.HashMap r12 = r0.f4360b     // Catch:{ Exception -> 0x0362 }
            java.lang.Object r11 = r12.get(r11)     // Catch:{ Exception -> 0x0362 }
            java.lang.String r11 = (java.lang.String) r11     // Catch:{ Exception -> 0x0362 }
            com.inmobi.media.H9 r12 = com.inmobi.media.G9.a     // Catch:{ Exception -> 0x0362 }
            r12.getClass()     // Catch:{ Exception -> 0x0362 }
            android.content.Context r13 = com.inmobi.media.Kb.d()     // Catch:{ Exception -> 0x0362 }
            if (r13 == 0) goto L_0x03c7
            com.inmobi.media.U9 r14 = new com.inmobi.media.U9     // Catch:{ Exception -> 0x0362 }
            r14.<init>(r13, r9)     // Catch:{ Exception -> 0x0362 }
            java.lang.String r8 = r14.a((java.lang.String) r8)     // Catch:{ Exception -> 0x0362 }
            if (r8 == 0) goto L_0x03c4
            goto L_0x03c5
        L_0x03c4:
            r8 = 0
        L_0x03c5:
            if (r8 != 0) goto L_0x03c9
        L_0x03c7:
            r8 = r16
        L_0x03c9:
            com.iab.omid.library.inmobi.adsession.Partner r9 = r12.f4358b     // Catch:{ Exception -> 0x0362 }
            com.iab.omid.library.inmobi.adsession.AdSessionContext r5 = com.iab.omid.library.inmobi.adsession.AdSessionContext.createNativeAdSessionContext(r9, r8, r10, r5, r11)     // Catch:{ Exception -> 0x0362 }
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r5, r6)     // Catch:{ Exception -> 0x0362 }
            com.inmobi.media.z9 r6 = new com.inmobi.media.z9     // Catch:{ Exception -> 0x0362 }
            java.lang.String r8 = "native_display_ad"
            com.iab.omid.library.inmobi.adsession.ImpressionType r9 = com.iab.omid.library.inmobi.adsession.ImpressionType.VIEWABLE     // Catch:{ Exception -> 0x0362 }
            r10 = 0
            r6.<init>(r8, r9, r5, r10)     // Catch:{ Exception -> 0x03ff }
            r2.put(r3, r6)     // Catch:{ Exception -> 0x03ff }
            java.util.HashMap r0 = r0.f4360b     // Catch:{ Exception -> 0x03ff }
            java.lang.Boolean r2 = java.lang.Boolean.TRUE     // Catch:{ Exception -> 0x03ff }
            r0.put(r4, r2)     // Catch:{ Exception -> 0x03ff }
            com.inmobi.media.f5 r0 = r1.j     // Catch:{ Exception -> 0x03ff }
            if (r0 == 0) goto L_0x0403
            com.inmobi.media.g5 r0 = (com.inmobi.media.C5825g5) r0     // Catch:{ Exception -> 0x03ff }
            r2 = r20
            r0.a(r2, r7)     // Catch:{ Exception -> 0x03fd }
            r4 = r2
            r8 = r10
            r9 = r17
            r3 = r19
        L_0x03f7:
            r5 = r21
            r7 = r31
            goto L_0x025a
        L_0x03fd:
            r0 = move-exception
            goto L_0x042c
        L_0x03ff:
            r0 = move-exception
        L_0x0400:
            r2 = r20
            goto L_0x042c
        L_0x0403:
            r2 = r42
            r8 = r10
            r9 = r17
            r3 = r19
            r4 = r20
            r5 = r21
            r7 = r31
            goto L_0x0052
        L_0x0412:
            r2 = r42
            r9 = r17
            r3 = r19
            r4 = r20
            goto L_0x0399
        L_0x041c:
            r0 = move-exception
            r21 = r5
            goto L_0x0400
        L_0x0420:
            r0 = move-exception
            r21 = r5
            goto L_0x0365
        L_0x0425:
            r0 = move-exception
            r21 = r5
            r19 = r10
            goto L_0x0365
        L_0x042c:
            com.inmobi.media.f5 r3 = r1.j
            if (r3 == 0) goto L_0x0442
            java.lang.String r4 = "Setting up impression tracking for OMID Native Display encountered an unexpected error: "
            r5 = r19
            java.lang.StringBuilder r4 = com.inmobi.media.C5871j6.a(r2, r5, r4)
            java.lang.String r4 = com.inmobi.media.Ed.a(r0, r4)
            com.inmobi.media.g5 r3 = (com.inmobi.media.C5825g5) r3
            r3.b(r2, r4)
            goto L_0x0444
        L_0x0442:
            r5 = r19
        L_0x0444:
            com.inmobi.media.w5 r3 = com.inmobi.media.C6058w5.a
            r3 = r18
            com.inmobi.media.d2 r0 = com.inmobi.media.C5765c5.a(r0, r3)
            com.inmobi.media.g6 r3 = com.inmobi.media.C6058w5.d
            r3.a((com.inmobi.media.C5777d2) r0)
            r4 = r2
            r3 = r5
            r8 = r10
            r9 = r17
            goto L_0x03f7
        L_0x0457:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(com.inmobi.media.h):void");
    }

    public final D7 a(P7 p7) {
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "isSkippableVideo ", this));
        }
        Iterator it2 = p7.c().iterator();
        while (it2.hasNext()) {
            D7 d7 = (D7) p7.n((String) it2.next()).get(0);
            if (2 == d7.k) {
                return d7;
            }
        }
        return null;
    }

    /* JADX WARNING: Code restructure failed: missing block: B:5:0x001a, code lost:
        r1 = r1.getViewability();
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final void a(boolean r14, @org.jetbrains.annotations.Nullable com.inmobi.media.Ya r15) {
        /*
            r13 = this;
            java.lang.Class<java.lang.String> r0 = java.lang.String.class
            com.inmobi.media.f5 r1 = r13.j
            java.lang.String r2 = "TAG"
            java.lang.String r3 = "Q0"
            if (r1 == 0) goto L_0x0015
            java.lang.String r4 = "omidSessionForHtmlMarkup "
            java.lang.String r4 = com.inmobi.media.C0.a(r3, r2, r4, r13)
            com.inmobi.media.g5 r1 = (com.inmobi.media.C5825g5) r1
            r1.a(r3, r4)
        L_0x0015:
            com.inmobi.commons.core.configs.AdConfig r1 = r13.f4407b
            r4 = 0
            if (r1 == 0) goto L_0x0025
            com.inmobi.commons.core.configs.AdConfig$ViewabilityConfig r1 = r1.getViewability()
            if (r1 == 0) goto L_0x0025
            com.inmobi.commons.core.configs.AdConfig$OmidConfig r1 = r1.getOmidConfig()
            goto L_0x0026
        L_0x0025:
            r1 = r4
        L_0x0026:
            if (r1 == 0) goto L_0x002f
            boolean r1 = r1.isOmidEnabled()
            if (r1 != 0) goto L_0x002f
            goto L_0x003a
        L_0x002f:
            com.inmobi.media.H9 r1 = com.inmobi.media.G9.a
            r1.getClass()
            boolean r1 = com.iab.omid.library.inmobi.Omid.isActive()
            if (r1 != 0) goto L_0x003b
        L_0x003a:
            return
        L_0x003b:
            java.util.ArrayList r1 = r13.g
            int r1 = r1.indexOf(r15)
            java.util.Set r1 = r13.d((int) r1)
            if (r1 == 0) goto L_0x00ed
            java.util.Iterator r1 = r1.iterator()
        L_0x004b:
            boolean r5 = r1.hasNext()
            if (r5 == 0) goto L_0x00ed
            java.lang.Object r5 = r1.next()
            com.inmobi.media.Hc r5 = (com.inmobi.media.Hc) r5
            byte r6 = r5.a
            r7 = 3
            if (r7 != r6) goto L_0x004b
            java.lang.String r6 = "creativeType"
            java.lang.Object r6 = r5.a(r6, r0)     // Catch:{ Exception -> 0x009c }
            r7 = r6
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x009c }
            java.lang.String r6 = "customReferenceData"
            java.lang.Object r6 = r5.a(r6, r0)     // Catch:{ Exception -> 0x009c }
            r12 = r6
            java.lang.String r12 = (java.lang.String) r12     // Catch:{ Exception -> 0x009c }
            java.lang.String r6 = "isolateVerificationScripts"
            java.lang.Class<java.lang.Boolean> r8 = java.lang.Boolean.class
            java.lang.Object r6 = r5.a(r6, r8)     // Catch:{ Exception -> 0x009c }
            java.lang.Boolean r6 = (java.lang.Boolean) r6     // Catch:{ Exception -> 0x009c }
            java.lang.String r8 = "impressionType"
            java.lang.Class<java.lang.Byte> r9 = java.lang.Byte.class
            java.lang.Object r8 = r5.a(r8, r9)     // Catch:{ Exception -> 0x009c }
            java.lang.Byte r8 = (java.lang.Byte) r8     // Catch:{ Exception -> 0x009c }
            if (r7 == 0) goto L_0x009e
            if (r6 == 0) goto L_0x009e
            if (r8 == 0) goto L_0x009e
            boolean r9 = r6.booleanValue()     // Catch:{ Exception -> 0x009c }
            com.inmobi.media.Y r6 = r13.t     // Catch:{ Exception -> 0x009c }
            java.lang.String r10 = r6.e()     // Catch:{ Exception -> 0x009c }
            byte r11 = r8.byteValue()     // Catch:{ Exception -> 0x009c }
            r8 = r15
            com.inmobi.media.z9 r6 = com.inmobi.media.C9.a(r7, r8, r9, r10, r11, r12)     // Catch:{ Exception -> 0x009c }
            goto L_0x009f
        L_0x009c:
            r5 = move-exception
            goto L_0x00cb
        L_0x009e:
            r6 = r4
        L_0x009f:
            if (r6 == 0) goto L_0x00bf
            java.util.HashMap r7 = r5.f4360b     // Catch:{ Exception -> 0x009c }
            java.lang.String r8 = "omidAdSession"
            r7.put(r8, r6)     // Catch:{ Exception -> 0x009c }
            java.lang.Boolean r6 = java.lang.Boolean.valueOf(r14)     // Catch:{ Exception -> 0x009c }
            java.util.HashMap r5 = r5.f4360b     // Catch:{ Exception -> 0x009c }
            java.lang.String r7 = "deferred"
            r5.put(r7, r6)     // Catch:{ Exception -> 0x009c }
            com.inmobi.media.f5 r5 = r13.j     // Catch:{ Exception -> 0x009c }
            if (r5 == 0) goto L_0x004b
            java.lang.String r6 = "OMID ad session created and WebView container registered with OMID"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ Exception -> 0x009c }
            r5.a(r3, r6)     // Catch:{ Exception -> 0x009c }
            goto L_0x004b
        L_0x00bf:
            com.inmobi.media.f5 r5 = r13.j     // Catch:{ Exception -> 0x009c }
            if (r5 == 0) goto L_0x004b
            java.lang.String r6 = "Ignoring IAB meta data for this ad markup"
            com.inmobi.media.g5 r5 = (com.inmobi.media.C5825g5) r5     // Catch:{ Exception -> 0x009c }
            r5.a(r3, r6)     // Catch:{ Exception -> 0x009c }
            goto L_0x004b
        L_0x00cb:
            com.inmobi.media.f5 r6 = r13.j
            if (r6 == 0) goto L_0x00de
            java.lang.String r7 = "Setting up impression tracking for IAB encountered an unexpected error: "
            java.lang.StringBuilder r7 = com.inmobi.media.C5871j6.a(r3, r2, r7)
            java.lang.String r7 = com.inmobi.media.Ed.a(r5, r7)
            com.inmobi.media.g5 r6 = (com.inmobi.media.C5825g5) r6
            r6.b(r3, r7)
        L_0x00de:
            com.inmobi.media.w5 r6 = com.inmobi.media.C6058w5.a
            java.lang.String r6 = "event"
            com.inmobi.media.d2 r5 = com.inmobi.media.C5765c5.a(r5, r6)
            com.inmobi.media.g6 r6 = com.inmobi.media.C6058w5.d
            r6.a((com.inmobi.media.C5777d2) r5)
            goto L_0x004b
        L_0x00ed:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.inmobi.media.Q0.a(boolean, com.inmobi.media.Ya):void");
    }

    public static final void a(Q0 q0, C5834h hVar, String str) {
        C5810f5 f5Var = q0.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "updateAdForBlob ", q0));
        }
        hVar.e(str);
        C5810f5 f5Var2 = q0.j;
        if (f5Var2 != null) {
            ((C5825g5) f5Var2).c("Q0", C0.a("Q0", "TAG", "updateAd ", q0));
        }
        C6067x0 x0Var = q0.u;
        if (x0Var != null) {
            x0Var.a(hVar);
        }
    }

    public void a(@NotNull String str, @Nullable String str2) {
        C8255OooO0o0.OooOOO0(str, "blob");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "saveBlob ", this));
        }
        A a2 = this.C;
        int hashCode = hashCode();
        P0 p0 = new P0(this, str2, str);
        a2.getClass();
        A.a(hashCode, p0);
    }

    public void a(@NotNull String str, @NotNull String str2, @NotNull C5732a2 a2Var, @Nullable String str3) {
        C8255OooO0o0.OooOOO0(str, "jsCallbackNamespace");
        C8255OooO0o0.OooOOO0(str2, "callback");
        C8255OooO0o0.OooOOO0(a2Var, "receiver");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "getBlob ", this));
        }
        A a2 = this.C;
        int hashCode = hashCode();
        H0 h0 = new H0(this, str3, a2Var, str, str2);
        a2.getClass();
        A.a(hashCode, h0);
    }

    public void a(@NotNull C5834h hVar, boolean z2, short s2) {
        C6067x0 x0Var;
        C8255OooO0o0.OooOOO0(hVar, "ad");
        C5810f5 f5Var = this.j;
        if (f5Var != null) {
            ((C5825g5) f5Var).c("Q0", C0.a("Q0", "TAG", "onVastProcessCompleted ", this));
        }
        C5834h m2 = m();
        if (m2 == null || W()) {
            m2 = null;
        }
        if (m2 != null) {
            C5810f5 f5Var2 = this.j;
            if (f5Var2 != null) {
                StringBuilder a2 = C5871j6.a("Q0", "TAG", "Vast processing completed for ad with impressionId : ");
                a2.append(m2.s());
                ((C5825g5) f5Var2).c("Q0", a2.toString());
            }
            String u2 = m2.u();
            int hashCode = u2.hashCode();
            if (hashCode != -1084172778) {
                if (hashCode != 3213227) {
                    if (hashCode == 1236050372 && u2.equals("htmlUrl")) {
                        return;
                    }
                } else if (u2.equals("html")) {
                    return;
                }
            } else if (u2.equals("inmobiJson")) {
                if (this.a != 2 || (x0Var = this.u) == null) {
                    C5810f5 f5Var3 = this.j;
                    if (f5Var3 != null) {
                        ((C5825g5) f5Var3).b("Q0", "Found inconsistent state after vast processing");
                        return;
                    }
                    return;
                }
                x0Var.a(hVar);
                A0 p2 = p();
                String k2 = x0Var.k();
                p2.getClass();
                C8255OooO0o0.OooOOO0(k2, "clientReqId");
                Set<C6105za> y2 = hVar.y();
                if (y2.isEmpty()) {
                    p2.a.a(p2.c, true, 0);
                    return;
                }
                C5879k kVar = new C5879k(OooOOO0.cWbN6pumKk("toString(...)"), y2, p2.g, (String) null, 16);
                String f2 = hVar.f();
                if (f2 != null) {
                    C5984r1.a(kVar, f2);
                    return;
                }
                return;
            }
            C5810f5 f5Var4 = this.j;
            if (f5Var4 != null) {
                StringBuilder a3 = C5871j6.a("Q0", "TAG", "Can not handle fallback for");
                a3.append(m2.u());
                ((C5825g5) f5Var4).b("Q0", a3.toString());
            }
            throw new IllegalStateException("Can not handle fallback for markup type: " + m2.u());
        }
    }
}
