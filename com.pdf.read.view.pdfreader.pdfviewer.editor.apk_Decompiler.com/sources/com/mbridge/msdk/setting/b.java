package com.mbridge.msdk.setting;

import android.content.Context;
import android.net.Uri;
import android.text.TextUtils;
import com.artifex.sonui.editor.R;
import com.facebook.share.internal.ShareConstants;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.controller.c;
import com.mbridge.msdk.foundation.same.net.utils.d;
import com.mbridge.msdk.foundation.tools.b0;
import com.mbridge.msdk.foundation.tools.f;
import com.mbridge.msdk.foundation.tools.g0;
import com.mbridge.msdk.foundation.tools.i0;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import org.json.JSONArray;
import org.json.JSONException;
import org.json.JSONObject;

public class b {
    public static int c1 = 1500;
    private String A = "";
    private int A0 = 0;
    private String B = "";
    private int B0 = 10;
    private int C = R.styleable.AppCompatTheme_windowNoTitle;
    private int C0 = 600;
    private String D = d.h().i;
    private boolean D0;
    private String E = d.h().m;
    private int E0 = 0;
    private long F;
    private JSONArray F0;
    private int G = c1;
    private JSONObject G0;
    private ArrayList<Integer> H;
    private String H0 = "";
    private d I;
    private long I0;
    private C0222b J;
    private int J0 = 8000;
    private int K = 0;
    private int K0 = 1;
    private long L = 86400;
    private long L0 = 10;
    private int M = 0;
    private int M0 = 3;
    private int N = 3;
    private long N0;
    private HashMap<String, String> O;
    private boolean O0;
    private String P;
    private int P0 = 1;
    private boolean Q = true;
    private int Q0 = 1;
    private int R = 0;
    private int R0 = 1;
    private boolean S = false;
    private int S0 = 1;
    private boolean T = false;
    private String T0 = "";
    private int U;
    private String U0;
    private int V = 0;
    private int V0 = 1300;
    private int W = 0;
    private int W0 = 0;
    private String X;
    private int X0 = 0;
    private Map<String, String> Y;
    private long Y0 = 3600;
    private String Z = "1.0";
    private String Z0 = "";
    private boolean a = false;
    private int a0 = 30;
    private int a1;

    /* renamed from: b  reason: collision with root package name */
    private JSONArray f5832b = new JSONArray();
    private int b0 = 9377;
    private String b1;
    private JSONArray c = new JSONArray();
    private int c0 = 0;
    private String d = "";
    private int d0 = 5;
    private int e = 0;
    private int e0 = 1;
    private int f = 0;
    private int f0 = 8000;
    private int g = 2;
    private String g0 = "";
    private int h = 0;
    private int h0;
    private String i = "";
    private int i0 = 10;
    private String j = "";
    private int j0 = R.styleable.AppCompatTheme_windowNoTitle;
    private String k = "";
    private String k0;
    private int l;
    private String l0;
    private int m = 0;
    private String m0 = "";
    private List<com.mbridge.msdk.foundation.entity.a> n;
    private String n0 = "";
    private int o = 0;
    private int o0;
    private long p;
    private int p0;
    private a q;
    private int q0;
    private String r;
    private int r0;
    private Map<String, a> s;
    private String s0 = "";
    private boolean t;
    private String t0 = "";
    private int u;
    private long u0;
    private int v = 1;
    private long v0;
    private boolean w = false;
    private List<Integer> w0 = new ArrayList();
    private String x = "";
    private int x0 = 3;
    private String y = "";
    private int y0 = 0;
    private String z = "";
    private int z0 = 3;

    public static class a {
        private List<String> a;

        /* renamed from: b  reason: collision with root package name */
        private List<String> f5833b;
        private List<String> c;
        private List<String> d;

        public List<String> a() {
            return this.a;
        }

        public List<String> b() {
            return this.f5833b;
        }

        public List<String> c() {
            return this.c;
        }

        public List<String> d() {
            return this.d;
        }

        public void a(JSONObject jSONObject) {
            try {
                JSONArray optJSONArray = jSONObject.optJSONArray("x");
                if (optJSONArray != null) {
                    this.c = b0.a(optJSONArray);
                }
                JSONArray optJSONArray2 = jSONObject.optJSONArray("y");
                if (optJSONArray2 != null) {
                    this.d = b0.a(optJSONArray2);
                }
                JSONArray optJSONArray3 = jSONObject.optJSONArray("width");
                if (optJSONArray3 != null) {
                    this.f5833b = b0.a(optJSONArray3);
                }
                JSONArray optJSONArray4 = jSONObject.optJSONArray("height");
                if (optJSONArray4 != null) {
                    this.a = b0.a(optJSONArray4);
                }
            } catch (Exception e) {
                if (MBridgeConstans.DEBUG) {
                    e.printStackTrace();
                }
            }
        }
    }

    public static String a(Context context, String str) {
        try {
            g d2 = h.b().d(c.m().b());
            if (d2 == null) {
                return "";
            }
            if (d2.G() == null) {
                return "";
            }
            String host = Uri.parse(str).getHost();
            for (Map.Entry<String, String> key : d2.G().entrySet()) {
                String str2 = (String) key.getKey();
                if (!TextUtils.isEmpty(host) && host.contains(str2)) {
                    String str3 = d2.G().get(str2);
                    if (TextUtils.isEmpty(str3)) {
                        return "";
                    }
                    return str3.replace("{gaid}", f.d());
                }
            }
            return "";
        } catch (Throwable unused) {
            return "";
        }
    }

    public long A() {
        return this.L;
    }

    public boolean A0() {
        return this.Q;
    }

    public int B() {
        return this.N;
    }

    public boolean B0() {
        return this.t;
    }

    public HashMap<String, String> C() {
        return this.O;
    }

    public boolean C0() {
        return this.w;
    }

    public void D(int i2) {
        this.a1 = i2;
    }

    public boolean D0() {
        return this.S;
    }

    public int E() {
        return this.U;
    }

    public boolean E0() {
        return this.a;
    }

    public int F() {
        return this.V;
    }

    public boolean F0() {
        return !TextUtils.isEmpty(this.B) && !TextUtils.isEmpty(this.z) && !TextUtils.isEmpty(this.A) && !TextUtils.isEmpty(this.x);
    }

    public Map<String, String> G() {
        return this.Y;
    }

    public boolean G0() {
        return !TextUtils.isEmpty(this.B) && !TextUtils.isEmpty(this.z) && !TextUtils.isEmpty(this.A) && !TextUtils.isEmpty(this.y);
    }

    public JSONArray H() {
        return this.f5832b;
    }

    public boolean H0() {
        return this.T;
    }

    public JSONArray I() {
        return this.c;
    }

    public boolean I0() {
        return this.D0;
    }

    public String J() {
        return this.Z;
    }

    public boolean J0() {
        return this.O0;
    }

    public int K() {
        return this.e0;
    }

    public void K0() {
        String language = Locale.getDefault().getLanguage();
        if (!G0()) {
            if (TextUtils.isEmpty(language) || !language.equals("zh")) {
                this.B = "Confirm to close? ";
                this.z = "You will not be rewarded after closing the window";
                this.A = "Close it";
                this.y = "Continue";
            } else {
                this.B = "确认关闭？";
                this.z = "关闭后您将不会获得任何奖励噢~ ";
                this.A = "确认关闭";
                this.y = "继续观看";
            }
        }
        if (F0()) {
            return;
        }
        if (TextUtils.isEmpty(language) || !language.equals("zh")) {
            this.B = "Confirm to close? ";
            this.z = "You will not be rewarded after closing the window";
            this.A = "Close it";
            this.x = "Continue";
            return;
        }
        this.B = "确认关闭？";
        this.z = "关闭后您将不会获得任何奖励噢~ ";
        this.A = "确认关闭";
        this.x = "继续试玩";
    }

    public int L() {
        return this.f0;
    }

    public int M() {
        return this.h0;
    }

    public int N() {
        return this.j0;
    }

    public String O() {
        return this.k0;
    }

    public String P() {
        return this.l0;
    }

    public String Q() {
        return this.Z0;
    }

    public long R() {
        return this.Y0;
    }

    public int S() {
        return this.a1;
    }

    public String T() {
        return this.m0;
    }

    public String U() {
        return this.n0;
    }

    public int V() {
        return this.o0;
    }

    public int W() {
        return this.p0;
    }

    public int X() {
        return this.q0;
    }

    public int Y() {
        return this.r0;
    }

    public long Z() {
        return this.u0;
    }

    public long a0() {
        if (this.v0 <= 0) {
            this.v0 = 7200;
        }
        return this.v0;
    }

    public void b(Map<String, String> map) {
        this.Y = map;
    }

    public int b0() {
        return this.x0;
    }

    public void c(int i2) {
        this.e = i2;
    }

    public int c0() {
        return this.y0;
    }

    public void d(long j2) {
        this.Y0 = j2;
    }

    public int d0() {
        return this.z0;
    }

    public void e(int i2) {
        this.g = i2;
    }

    public int e0() {
        return this.A0;
    }

    public void f(int i2) {
        this.h = i2;
    }

    public int f0() {
        return this.B0;
    }

    public void g(int i2) {
        this.l = i2;
    }

    public int g0() {
        return this.C0;
    }

    public void h(int i2) {
        this.m = i2;
    }

    public int h0() {
        return this.E0;
    }

    public void i(int i2) {
        this.o = i2;
    }

    public JSONArray i0() {
        return this.F0;
    }

    public a j() {
        return this.q;
    }

    public JSONObject j0() {
        return this.G0;
    }

    public String k() {
        return this.r;
    }

    public String k0() {
        return this.H0;
    }

    public Map<String, a> l() {
        return this.s;
    }

    public long l0() {
        return this.I0;
    }

    public int m() {
        return this.u;
    }

    public int m0() {
        return this.J0;
    }

    public int n() {
        return this.v;
    }

    public int n0() {
        return this.K0;
    }

    public String o() {
        return this.x;
    }

    public long o0() {
        return this.L0 * 1000;
    }

    public String p() {
        return this.y;
    }

    public int p0() {
        return this.M0;
    }

    public String q() {
        return this.z;
    }

    public long q0() {
        return this.N0;
    }

    public String r() {
        return this.A;
    }

    public int r0() {
        return this.P0;
    }

    public String s() {
        return this.B;
    }

    public int s0() {
        return this.Q0;
    }

    public void t(String str) {
        this.Z0 = str;
    }

    public int t0() {
        return this.R0;
    }

    public String toString() {
        return " cfc=" + this.u + " getpf=" + this.L + " rurl=" + this.D0;
    }

    public String u() {
        return this.D;
    }

    public int u0() {
        return this.S0;
    }

    public String v() {
        return this.E;
    }

    public String v0() {
        return this.T0;
    }

    public long w() {
        return this.F;
    }

    public String w0() {
        return this.U0;
    }

    public ArrayList<Integer> x() {
        return this.H;
    }

    public int x0() {
        return this.V0;
    }

    public d y() {
        return this.I;
    }

    public int y0() {
        return this.W0;
    }

    public C0222b z() {
        return this.J;
    }

    public int z0() {
        return this.X0;
    }

    /* JADX DEBUG: Multi-variable search result rejected for TypeSearchVarInfo{r7v1, resolved type: com.mbridge.msdk.setting.g} */
    /* JADX WARNING: type inference failed for: r7v0 */
    /* JADX WARNING: type inference failed for: r7v2 */
    /* JADX WARNING: type inference failed for: r7v25, types: [java.util.List] */
    /* JADX WARNING: type inference failed for: r7v27 */
    /* JADX WARNING: Can't wrap try/catch for region: R(2:163|164) */
    /* JADX WARNING: Code restructure failed: missing block: B:164:?, code lost:
        r8.c(false);
     */
    /* JADX WARNING: Code restructure failed: missing block: B:178:?, code lost:
        r8.d(true);
     */
    /* JADX WARNING: Exception block dominator not found, dom blocks: [] */
    /* JADX WARNING: Missing exception handler attribute for start block: B:163:0x0565 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:169:0x0586 */
    /* JADX WARNING: Missing exception handler attribute for start block: B:177:0x0596 */
    /* JADX WARNING: Multi-variable type inference failed */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public static com.mbridge.msdk.setting.g b(org.json.JSONObject r17) {
        /*
            r1 = r17
            java.lang.String r2 = "omsdkjs_h5_url"
            java.lang.String r3 = "omsdkjs_url"
            java.lang.String r0 = "plctb"
            java.lang.String r4 = "pcrn"
            java.lang.String r5 = "plct"
            java.lang.String r6 = ""
            r7 = 0
            if (r1 == 0) goto L_0x05d8
            com.mbridge.msdk.setting.g r8 = new com.mbridge.msdk.setting.g     // Catch:{ Exception -> 0x05d4 }
            r8.<init>()     // Catch:{ Exception -> 0x05d4 }
            r8.c((org.json.JSONObject) r1)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "cc"
            java.lang.String r9 = r1.optString(r9)     // Catch:{ Exception -> 0x027f }
            r8.f((java.lang.String) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "mv_wildcard"
            java.lang.String r10 = "<mvpackage>mbridge</mvpackage>"
            java.lang.String r9 = r1.optString(r9, r10)     // Catch:{ Exception -> 0x027f }
            r8.s((java.lang.String) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "cfc"
            int r9 = r1.optInt(r9)     // Catch:{ Exception -> 0x027f }
            r8.j((int) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "getpf"
            long r9 = r1.optLong(r9)     // Catch:{ Exception -> 0x027f }
            r8.c((long) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "current_time"
            long r9 = r1.optLong(r9)     // Catch:{ Exception -> 0x027f }
            r8.b((long) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "cfb"
            boolean r9 = r1.optBoolean(r9)     // Catch:{ Exception -> 0x027f }
            r8.b((boolean) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r9 = "awct"
            long r9 = r1.optLong(r9)     // Catch:{ Exception -> 0x027f }
            r8.a((long) r9)     // Catch:{ Exception -> 0x027f }
            long r9 = r1.optLong(r5)     // Catch:{ Exception -> 0x027f }
            r11 = 0
            int r9 = (r9 > r11 ? 1 : (r9 == r11 ? 0 : -1))
            if (r9 != 0) goto L_0x0067
            r9 = 3600(0xe10, double:1.7786E-320)
            goto L_0x006b
        L_0x0067:
            long r9 = r1.optLong(r5)     // Catch:{ Exception -> 0x027f }
        L_0x006b:
            r8.e((long) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "rurl"
            boolean r5 = r1.optBoolean(r5)     // Catch:{ Exception -> 0x027f }
            r8.g((boolean) r5)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "uct"
            long r9 = r1.optLong(r5)     // Catch:{ Exception -> 0x027f }
            r8.i((long) r9)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "ujds"
            boolean r5 = r1.optBoolean(r5)     // Catch:{ Exception -> 0x027f }
            r8.h((boolean) r5)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "n2"
            int r5 = r1.optInt(r5)     // Catch:{ Exception -> 0x027f }
            r8.G(r5)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "n3"
            int r5 = r1.optInt(r5)     // Catch:{ Exception -> 0x027f }
            r8.H(r5)     // Catch:{ Exception -> 0x027f }
            java.lang.String r5 = "is_startup_crashsystem"
            r9 = 1
            int r5 = r1.optInt(r5, r9)     // Catch:{ Exception -> 0x027f }
            r8.r((int) r5)     // Catch:{ Exception -> 0x027f }
            int r5 = r1.optInt(r4)     // Catch:{ Exception -> 0x027f }
            r8.F(r5)     // Catch:{ Exception -> 0x027f }
            long r15 = r1.optLong(r0)     // Catch:{ Exception -> 0x027f }
            int r5 = (r15 > r11 ? 1 : (r15 == r11 ? 0 : -1))
            if (r5 != 0) goto L_0x00b8
            r15 = 7200(0x1c20, double:3.5573E-320)
        L_0x00b6:
            r13 = r15
            goto L_0x00bd
        L_0x00b8:
            long r15 = r1.optLong(r0)     // Catch:{ Exception -> 0x027f }
            goto L_0x00b6
        L_0x00bd:
            r8.f((long) r13)     // Catch:{ Exception -> 0x027f }
            r0 = 100
            int r0 = r1.optInt(r4, r0)     // Catch:{ Exception -> 0x027f }
            r8.F(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "opent"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.E(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "sfct"
            r4 = 1800(0x708, double:8.893E-321)
            long r4 = r1.optLong(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.g((long) r4)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "upgd"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.U(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "upsrl"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.V(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "updevid"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.T(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "sc"
            r4 = 0
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.O(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "up_tips"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.S(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "iseu"
            r5 = -1
            int r0 = r1.optInt(r0, r5)     // Catch:{ Exception -> 0x027f }
            r8.s((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "jm_unit"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            r8.p((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "atf"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x015c }
            if (r0 == 0) goto L_0x0162
            int r10 = r0.length()     // Catch:{ Exception -> 0x015c }
            if (r10 <= 0) goto L_0x0162
            java.util.ArrayList r7 = new java.util.ArrayList     // Catch:{ Exception -> 0x015c }
            r7.<init>()     // Catch:{ Exception -> 0x015c }
            r10 = r4
        L_0x0132:
            int r13 = r0.length()     // Catch:{ Exception -> 0x015c }
            if (r10 >= r13) goto L_0x0162
            java.lang.String r13 = r0.optString(r10)     // Catch:{ Exception -> 0x015c }
            boolean r14 = com.mbridge.msdk.foundation.tools.y0.b(r13)     // Catch:{ Exception -> 0x015c }
            if (r14 == 0) goto L_0x015e
            org.json.JSONObject r14 = new org.json.JSONObject     // Catch:{ Exception -> 0x015c }
            r14.<init>(r13)     // Catch:{ Exception -> 0x015c }
            com.mbridge.msdk.foundation.entity.a r13 = new com.mbridge.msdk.foundation.entity.a     // Catch:{ Exception -> 0x015c }
            java.lang.String r15 = "adtype"
            int r15 = r14.optInt(r15)     // Catch:{ Exception -> 0x015c }
            java.lang.String r9 = "unitid"
            java.lang.String r9 = r14.optString(r9)     // Catch:{ Exception -> 0x015c }
            r13.<init>(r15, r9)     // Catch:{ Exception -> 0x015c }
            r7.add(r13)     // Catch:{ Exception -> 0x015c }
            goto L_0x015e
        L_0x015c:
            r0 = move-exception
            goto L_0x0168
        L_0x015e:
            int r10 = r10 + 1
            r9 = 1
            goto L_0x0132
        L_0x0162:
            if (r7 == 0) goto L_0x016b
            r8.a((java.util.List<com.mbridge.msdk.foundation.entity.a>) r7)     // Catch:{ Exception -> 0x015c }
            goto L_0x016b
        L_0x0168:
            r0.printStackTrace()     // Catch:{ Exception -> 0x027f }
        L_0x016b:
            java.lang.String r0 = "adct"
            r7 = 259200(0x3f480, float:3.63217E-40)
            int r0 = r1.optInt(r0, r7)     // Catch:{ Exception -> 0x027f }
            r8.g((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "confirm_title"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.k((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "confirm_description"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.i((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "confirm_t"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.j((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "confirm_c_rv"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.h((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "confirm_c_play"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.g((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "adchoice_icon"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.c((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "adchoice_link"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.d((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "adchoice_size"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.e((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "platform_logo"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.w((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "platform_name"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.x((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "cdnate_cfg"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            java.util.Map r0 = a((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            r8.a((java.util.Map<java.lang.String, com.mbridge.msdk.setting.b.a>) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "atrqt"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.i((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "iupdid"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.t((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "mcs"
            r7 = 120(0x78, float:1.68E-43)
            int r0 = r1.optInt(r0, r7)     // Catch:{ Exception -> 0x027f }
            r8.C(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "ab_id"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.b((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rid"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.y((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "log_rate"
            java.lang.String r9 = "-1"
            java.lang.String r0 = r1.optString(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.q((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = r1.optString(r3, r6)     // Catch:{ Exception -> 0x027f }
            r8.v((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = r1.optString(r2, r6)     // Catch:{ Exception -> 0x027f }
            r8.u((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rty_tk_clk"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.J(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rty_tk_imp"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.L(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rty_cnt"
            r9 = 3
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x027f }
            r8.K(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rty_to"
            r10 = 600(0x258, float:8.41E-43)
            int r0 = r1.optInt(r0, r10)     // Catch:{ Exception -> 0x027f }
            r8.N(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "rty_inr"
            r10 = 10
            int r0 = r1.optInt(r0, r10)     // Catch:{ Exception -> 0x027f }
            r8.M(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "dns"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            r8.n((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = r1.optString(r3, r6)     // Catch:{ Exception -> 0x027f }
            r8.v((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = r1.optString(r2, r6)     // Catch:{ Exception -> 0x027f }
            r8.u((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "tcto"
            long r2 = r1.optLong(r0)     // Catch:{ Exception -> 0x027f }
            int r0 = (r2 > r11 ? 1 : (r2 == r11 ? 0 : -1))
            if (r0 != 0) goto L_0x0282
            r2 = 10
            r8.h((long) r2)     // Catch:{ Exception -> 0x027f }
            goto L_0x02b8
        L_0x027f:
            r0 = move-exception
            goto L_0x05d2
        L_0x0282:
            r8.h((long) r2)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "jt"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x027f }
            if (r0 == 0) goto L_0x02b8
            int r2 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r2 <= 0) goto L_0x02b8
            java.util.HashMap r2 = new java.util.HashMap     // Catch:{ Exception -> 0x027f }
            r2.<init>()     // Catch:{ Exception -> 0x027f }
            r3 = r4
        L_0x0299:
            int r11 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r3 >= r11) goto L_0x02b5
            org.json.JSONObject r11 = r0.optJSONObject(r3)     // Catch:{ Exception -> 0x027f }
            java.lang.String r12 = "domain"
            java.lang.String r12 = r11.optString(r12)     // Catch:{ Exception -> 0x027f }
            java.lang.String r13 = "format"
            java.lang.String r11 = r11.optString(r13)     // Catch:{ Exception -> 0x027f }
            r2.put(r12, r11)     // Catch:{ Exception -> 0x027f }
            int r3 = r3 + 1
            goto L_0x0299
        L_0x02b5:
            r8.b((java.util.Map<java.lang.String, java.lang.String>) r2)     // Catch:{ Exception -> 0x027f }
        L_0x02b8:
            java.lang.String r0 = "mraid_js"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            r8.r((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "web_env_url"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            r8.B((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "alrbs"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r2 = 2
            if (r0 > r2) goto L_0x02d5
            if (r0 >= 0) goto L_0x02d6
        L_0x02d5:
            r0 = r4
        L_0x02d6:
            r8.h((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "GDPR_area"
            boolean r0 = r1.optBoolean(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.e((boolean) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "ct"
            int r0 = r1.optInt(r0, r7)     // Catch:{ Exception -> 0x027f }
            r8.l((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "ercd"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x027f }
            if (r0 == 0) goto L_0x0325
            int r2 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r2 <= 0) goto L_0x0325
            java.util.ArrayList r2 = new java.util.ArrayList     // Catch:{ Exception -> 0x027f }
            r2.<init>()     // Catch:{ Exception -> 0x027f }
            r3 = r4
        L_0x02ff:
            int r7 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r3 >= r7) goto L_0x0315
            int r7 = r0.optInt(r3)     // Catch:{ Exception -> 0x027f }
            if (r7 == 0) goto L_0x0312
            java.lang.Integer r7 = java.lang.Integer.valueOf(r7)     // Catch:{ Exception -> 0x027f }
            r2.add(r7)     // Catch:{ Exception -> 0x027f }
        L_0x0312:
            int r3 = r3 + 1
            goto L_0x02ff
        L_0x0315:
            int r0 = r2.size()     // Catch:{ Exception -> 0x027f }
            if (r0 <= 0) goto L_0x0325
            java.lang.Integer r0 = java.lang.Integer.valueOf(r5)     // Catch:{ Exception -> 0x027f }
            r2.add(r0)     // Catch:{ Exception -> 0x027f }
            r8.a((java.util.ArrayList<java.lang.Integer>) r2)     // Catch:{ Exception -> 0x027f }
        L_0x0325:
            java.lang.String r0 = "hst"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x038a
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x0375 }
            org.json.JSONObject r2 = new org.json.JSONObject     // Catch:{ Exception -> 0x0375 }
            r2.<init>(r0)     // Catch:{ Exception -> 0x0375 }
            java.util.Iterator r0 = r2.keys()     // Catch:{ Exception -> 0x0375 }
            java.util.HashMap r3 = new java.util.HashMap     // Catch:{ Exception -> 0x0375 }
            r3.<init>()     // Catch:{ Exception -> 0x0375 }
        L_0x0343:
            boolean r5 = r0.hasNext()     // Catch:{ Exception -> 0x0375 }
            if (r5 == 0) goto L_0x0377
            java.lang.Object r5 = r0.next()     // Catch:{ Exception -> 0x0375 }
            java.lang.String r5 = (java.lang.String) r5     // Catch:{ Exception -> 0x0375 }
            boolean r7 = android.text.TextUtils.isEmpty(r5)     // Catch:{ Exception -> 0x0375 }
            if (r7 != 0) goto L_0x0343
            java.lang.String r7 = r2.optString(r5)     // Catch:{ Exception -> 0x0375 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x0375 }
            if (r7 != 0) goto L_0x0343
            java.lang.String r7 = r2.optString(r5)     // Catch:{ Exception -> 0x0375 }
            java.lang.String r7 = com.mbridge.msdk.foundation.tools.i0.a(r7)     // Catch:{ Exception -> 0x0375 }
            boolean r7 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x0375 }
            if (r7 != 0) goto L_0x0343
            java.lang.String r7 = r2.optString(r5)     // Catch:{ Exception -> 0x0375 }
            r3.put(r5, r7)     // Catch:{ Exception -> 0x0375 }
            goto L_0x0343
        L_0x0375:
            r0 = move-exception
            goto L_0x0381
        L_0x0377:
            int r0 = r3.size()     // Catch:{ Exception -> 0x0375 }
            if (r0 <= 0) goto L_0x038a
            r8.a((java.util.HashMap<java.lang.String, java.lang.String>) r3)     // Catch:{ Exception -> 0x0375 }
            goto L_0x038a
        L_0x0381:
            java.lang.String r2 = "SETTING"
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x027f }
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ Exception -> 0x027f }
        L_0x038a:
            java.lang.String r0 = "refactor_switch"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x027f }
            if (r0 == 0) goto L_0x03ca
            int r2 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r2 <= 0) goto L_0x03ca
            r2 = r4
        L_0x0399:
            int r3 = r0.length()     // Catch:{ Exception -> 0x027f }
            if (r2 >= r3) goto L_0x03ca
            org.json.JSONObject r3 = r0.getJSONObject(r2)     // Catch:{ Exception -> 0x027f }
            java.util.Iterator r5 = r3.keys()     // Catch:{ Exception -> 0x027f }
        L_0x03a7:
            boolean r7 = r5.hasNext()     // Catch:{ Exception -> 0x027f }
            if (r7 == 0) goto L_0x03c7
            java.lang.Object r7 = r5.next()     // Catch:{ Exception -> 0x027f }
            java.lang.String r7 = (java.lang.String) r7     // Catch:{ Exception -> 0x027f }
            boolean r11 = android.text.TextUtils.isEmpty(r7)     // Catch:{ Exception -> 0x027f }
            if (r11 != 0) goto L_0x03a7
            boolean r11 = r3.getBoolean(r7)     // Catch:{ Exception -> 0x027f }
            if (r11 == 0) goto L_0x03a7
            int r7 = java.lang.Integer.parseInt(r7)     // Catch:{ Exception -> 0x027f }
            r8.a((int) r7)     // Catch:{ Exception -> 0x027f }
            goto L_0x03a7
        L_0x03c7:
            int r2 = r2 + 1
            goto L_0x0399
        L_0x03ca:
            java.lang.String r0 = "lqcnt"
            r2 = 30
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x044f }
            java.lang.String r2 = "lqto"
            r3 = 5
            int r2 = r1.optInt(r2, r3)     // Catch:{ Exception -> 0x044f }
            java.lang.String r3 = "lqswt"
            int r3 = r1.optInt(r3, r4)     // Catch:{ Exception -> 0x044f }
            java.lang.String r5 = "lqtype"
            r7 = 1
            int r5 = r1.optInt(r5, r7)     // Catch:{ Exception -> 0x044f }
            r8.x((int) r2)     // Catch:{ Exception -> 0x044f }
            r8.u((int) r0)     // Catch:{ Exception -> 0x044f }
            r8.w((int) r3)     // Catch:{ Exception -> 0x044f }
            r8.y((int) r5)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "lg_bl"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x044f }
            r8.a((org.json.JSONArray) r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "lg_wl"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x044f }
            r8.b((org.json.JSONArray) r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "lg_wl_rt"
            int r0 = r1.optInt(r0)     // Catch:{ Exception -> 0x044f }
            r8.X(r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "srml"
            r2 = 8000(0x1f40, float:1.121E-41)
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x044f }
            r8.P(r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "lrml"
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x044f }
            r8.z((int) r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "wgl_d_ms"
            r2 = 1300(0x514, float:1.822E-42)
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x044f }
            r8.W(r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "dp_ct"
            int r2 = c1     // Catch:{ Exception -> 0x044f }
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x044f }
            r8.m((int) r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = "lqpt"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x044f }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x044f }
            int r0 = java.lang.Integer.parseInt(r0)     // Catch:{ Exception -> 0x044f }
            if (r0 <= 0) goto L_0x044f
            r2 = 65535(0xffff, float:9.1834E-41)
            if (r0 >= r2) goto L_0x044f
            r8.v((int) r0)     // Catch:{ Exception -> 0x044f }
        L_0x044f:
            java.lang.String r0 = "wvddt"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.Y(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "hst_st"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.l((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "hst_st_t"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.m((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "l"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x0491 }
            java.lang.String r2 = "k"
            int r2 = r1.optInt(r2, r4)     // Catch:{ Exception -> 0x0491 }
            r3 = 1
            if (r2 != r3) goto L_0x047b
            r2 = r3
            goto L_0x047c
        L_0x047b:
            r2 = r4
        L_0x047c:
            java.lang.String r5 = "m"
            int r5 = r1.optInt(r5, r3)     // Catch:{ Exception -> 0x0491 }
            if (r5 != r3) goto L_0x0486
            r3 = 1
            goto L_0x0487
        L_0x0486:
            r3 = r4
        L_0x0487:
            r8.I(r0)     // Catch:{ Exception -> 0x0491 }
            r8.f((boolean) r2)     // Catch:{ Exception -> 0x0491 }
            r8.a((boolean) r3)     // Catch:{ Exception -> 0x0491 }
            goto L_0x049b
        L_0x0491:
            r0 = move-exception
            java.lang.String r2 = "Setting"
            java.lang.String r0 = r0.getMessage()     // Catch:{ Exception -> 0x027f }
            com.mbridge.msdk.foundation.tools.o0.b(r2, r0)     // Catch:{ Exception -> 0x027f }
        L_0x049b:
            java.lang.String r0 = "fbk_swt"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x027f }
            r8.n((int) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "fbk"
            org.json.JSONObject r0 = r1.optJSONObject(r0)     // Catch:{ Exception -> 0x027f }
            com.mbridge.msdk.setting.b$b r0 = com.mbridge.msdk.setting.b.C0222b.a(r0)     // Catch:{ Exception -> 0x027f }
            r8.a((com.mbridge.msdk.setting.b.C0222b) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "ad_connection_timeout"
            int r2 = com.mbridge.msdk.foundation.same.a.o     // Catch:{ Exception -> 0x053a }
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x053a }
            java.lang.String r2 = "ad_read_timeout"
            int r3 = com.mbridge.msdk.foundation.same.a.q     // Catch:{ Exception -> 0x053a }
            int r2 = r1.optInt(r2, r3)     // Catch:{ Exception -> 0x053a }
            java.lang.String r3 = "ad_write_timeout"
            int r5 = com.mbridge.msdk.foundation.same.a.s     // Catch:{ Exception -> 0x053a }
            int r3 = r1.optInt(r3, r5)     // Catch:{ Exception -> 0x053a }
            java.lang.String r5 = "ad_retry_count"
            int r7 = com.mbridge.msdk.foundation.same.a.r     // Catch:{ Exception -> 0x053a }
            int r5 = r1.optInt(r5, r7)     // Catch:{ Exception -> 0x053a }
            if (r0 > 0) goto L_0x04d5
            int r0 = com.mbridge.msdk.foundation.same.a.o     // Catch:{ Exception -> 0x053a }
        L_0x04d5:
            r8.c((int) r0)     // Catch:{ Exception -> 0x053a }
            if (r2 > 0) goto L_0x04dc
            int r2 = com.mbridge.msdk.foundation.same.a.q     // Catch:{ Exception -> 0x053a }
        L_0x04dc:
            r8.d((int) r2)     // Catch:{ Exception -> 0x053a }
            if (r3 > 0) goto L_0x04e3
            int r3 = com.mbridge.msdk.foundation.same.a.s     // Catch:{ Exception -> 0x053a }
        L_0x04e3:
            r8.f((int) r3)     // Catch:{ Exception -> 0x053a }
            if (r5 >= 0) goto L_0x04ea
            int r5 = com.mbridge.msdk.foundation.same.a.r     // Catch:{ Exception -> 0x053a }
        L_0x04ea:
            r8.e((int) r5)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "max_download_task_size"
            int r0 = r1.optInt(r0, r10)     // Catch:{ Exception -> 0x053a }
            if (r0 > 0) goto L_0x04f6
            r0 = r10
        L_0x04f6:
            r8.B((int) r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "max_bitmap_cache_size"
            int r0 = r1.optInt(r0, r10)     // Catch:{ Exception -> 0x053a }
            r8.A((int) r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "t_t"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x053a }
            r8.R(r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "h_t"
            int r0 = r1.optInt(r0, r9)     // Catch:{ Exception -> 0x053a }
            r8.p((int) r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "gtp"
            int r0 = r1.optInt(r0)     // Catch:{ Exception -> 0x053a }
            r8.o((int) r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "i_i_t"
            r2 = 3600(0xe10, double:1.7786E-320)
            long r2 = r1.optLong(r0, r2)     // Catch:{ Exception -> 0x053a }
            r8.d((long) r2)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "c_i"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x053a }
            r8.t((java.lang.String) r0)     // Catch:{ Exception -> 0x053a }
            java.lang.String r0 = "n_c_u_p"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x053a }
            r8.D(r0)     // Catch:{ Exception -> 0x053a }
        L_0x053a:
            java.lang.String r0 = "http_track_url"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x0543 }
            r8.o((java.lang.String) r0)     // Catch:{ Exception -> 0x0543 }
        L_0x0543:
            java.lang.String r0 = "st_net"
            r2 = 1
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x027f }
            r8.Q(r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "vtag"
            java.lang.String r0 = r1.optString(r0, r6)     // Catch:{ Exception -> 0x027f }
            r8.A((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "check_webview"
            int r0 = r1.optInt(r0, r4)     // Catch:{ Exception -> 0x0565 }
            if (r0 != 0) goto L_0x0560
            r7 = r4
            goto L_0x0561
        L_0x0560:
            r7 = 1
        L_0x0561:
            r8.c((boolean) r7)     // Catch:{ Exception -> 0x0565 }
            goto L_0x0568
        L_0x0565:
            r8.c((boolean) r4)     // Catch:{ Exception -> 0x027f }
        L_0x0568:
            java.lang.String r0 = "swxid"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            r8.z((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "sdk_filters"
            org.json.JSONArray r0 = r1.optJSONArray(r0)     // Catch:{ Exception -> 0x027f }
            r8.c((org.json.JSONArray) r0)     // Catch:{ Exception -> 0x027f }
            java.lang.String r0 = "ch_nv_im_cb"
            r2 = 1
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x0586 }
            r8.k((int) r0)     // Catch:{ Exception -> 0x0586 }
            goto L_0x0589
        L_0x0585:
            r2 = 1
        L_0x0586:
            r8.k((int) r2)     // Catch:{ Exception -> 0x027f }
        L_0x0589:
            java.lang.String r0 = "do_us_fi_re"
            int r0 = r1.optInt(r0, r2)     // Catch:{ Exception -> 0x0596 }
            if (r0 == 0) goto L_0x0592
            r4 = r2
        L_0x0592:
            r8.d((boolean) r4)     // Catch:{ Exception -> 0x0596 }
            goto L_0x0599
        L_0x0596:
            r8.d((boolean) r2)     // Catch:{ Exception -> 0x027f }
        L_0x0599:
            a((org.json.JSONObject) r17)     // Catch:{ Exception -> 0x059d }
            goto L_0x05a2
        L_0x059d:
            r0 = move-exception
            r2 = r0
            r2.printStackTrace()     // Catch:{ Exception -> 0x027f }
        L_0x05a2:
            java.lang.String r0 = "bcp"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            boolean r2 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x027f }
            if (r2 != 0) goto L_0x05b9
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x027f }
            com.mbridge.msdk.setting.a r0 = com.mbridge.msdk.setting.a.a((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            r8.a((com.mbridge.msdk.setting.a) r0)     // Catch:{ Exception -> 0x027f }
        L_0x05b9:
            java.lang.String r0 = "monitor"
            java.lang.String r0 = r1.optString(r0)     // Catch:{ Exception -> 0x027f }
            boolean r1 = android.text.TextUtils.isEmpty(r0)     // Catch:{ Exception -> 0x027f }
            if (r1 != 0) goto L_0x05d0
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x027f }
            com.mbridge.msdk.setting.d r0 = com.mbridge.msdk.setting.d.a((java.lang.String) r0)     // Catch:{ Exception -> 0x027f }
            r8.a((com.mbridge.msdk.setting.d) r0)     // Catch:{ Exception -> 0x027f }
        L_0x05d0:
            r7 = r8
            goto L_0x05d8
        L_0x05d2:
            r7 = r8
            goto L_0x05d5
        L_0x05d4:
            r0 = move-exception
        L_0x05d5:
            r0.printStackTrace()
        L_0x05d8:
            return r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.setting.b.b(org.json.JSONObject):com.mbridge.msdk.setting.g");
    }

    public void A(int i2) {
        if (i2 > 0) {
            this.i0 = i2;
        }
    }

    public void B(int i2) {
        this.h0 = i2;
    }

    public void C(int i2) {
        this.j0 = i2;
    }

    public int D() {
        return this.R;
    }

    public void E(int i2) {
        this.o0 = i2;
    }

    public void F(int i2) {
        this.p0 = i2;
    }

    public void G(int i2) {
        this.q0 = i2;
    }

    public void H(int i2) {
        this.r0 = i2;
    }

    public void I(int i2) {
        this.x0 = i2;
    }

    public void J(int i2) {
        this.y0 = i2;
    }

    public void K(int i2) {
        this.z0 = i2;
    }

    public void L(int i2) {
        this.A0 = i2;
    }

    public void M(int i2) {
        this.B0 = i2;
    }

    public void N(int i2) {
        this.C0 = i2;
    }

    public void O(int i2) {
        this.E0 = i2;
    }

    public void P(int i2) {
        this.J0 = i2;
    }

    public void Q(int i2) {
        this.K0 = i2;
    }

    public void R(int i2) {
        this.M0 = i2;
    }

    public void S(int i2) {
        this.P0 = i2;
    }

    public void T(int i2) {
        this.Q0 = i2;
    }

    public void U(int i2) {
        this.R0 = i2;
    }

    public void V(int i2) {
        this.S0 = i2;
    }

    public void W(int i2) {
        this.V0 = i2;
    }

    public void X(int i2) {
        this.W0 = i2;
    }

    public void Y(int i2) {
        this.X0 = i2;
    }

    public void c(String str) {
        this.i = str;
    }

    public void d(int i2) {
        this.f = i2;
    }

    public void e(String str) {
        this.k = str;
    }

    public int f() {
        return this.m;
    }

    public List<com.mbridge.msdk.foundation.entity.a> g() {
        return this.n;
    }

    public int h() {
        return this.o;
    }

    public long i() {
        return this.p;
    }

    public void j(int i2) {
        this.u = i2;
    }

    public void k(int i2) {
        this.v = i2;
    }

    public void l(int i2) {
        this.C = i2;
    }

    public void m(String str) {
        this.E = str;
    }

    public void n(int i2) {
        this.K = i2;
    }

    public void o(int i2) {
        this.M = i2;
        d.h().d(i2);
    }

    public void p(int i2) {
        this.N = i2;
    }

    public void q(int i2) {
        this.R = i2;
    }

    public void r(int i2) {
        this.U = i2;
    }

    public void s(int i2) {
        this.V = i2;
    }

    public int t() {
        return this.C;
    }

    public void u(int i2) {
        this.a0 = i2;
    }

    public void v(int i2) {
        this.b0 = i2;
        d.h().b(i2);
        d.h().c(i2);
    }

    public void w(int i2) {
        this.c0 = i2;
    }

    public void x(int i2) {
        this.d0 = i2;
    }

    public void y(int i2) {
        this.e0 = i2;
    }

    public void z(int i2) {
        this.f0 = i2;
    }

    public void A(String str) {
        this.T0 = str;
    }

    public void B(String str) {
        this.U0 = str;
    }

    public String c() {
        return this.j;
    }

    public void d(String str) {
        this.j = str;
    }

    public int e() {
        return this.l;
    }

    public void f(String str) {
        this.r = str;
    }

    public void g(String str) {
        this.x = str;
    }

    public void h(String str) {
        this.y = str;
    }

    public void i(String str) {
        this.z = str;
    }

    public void j(String str) {
        this.A = str;
    }

    public void k(String str) {
        this.B = str;
    }

    public void l(String str) {
        this.D = str;
    }

    public void m(int i2) {
        this.G = i2;
        com.mbridge.msdk.click.utils.a.c = i2;
    }

    public void n(String str) {
        this.b1 = str;
        if (!TextUtils.isEmpty(str)) {
            e.a().b(i0.a(str));
        }
    }

    public void p(String str) {
        this.X = str;
    }

    public void q(String str) {
        this.Z = str;
    }

    public void r(String str) {
        this.k0 = str;
    }

    public void s(String str) {
        this.l0 = str;
    }

    public void t(int i2) {
        this.W = i2;
    }

    public void u(String str) {
        this.m0 = str;
    }

    public void w(String str) {
        this.s0 = str;
    }

    public void x(String str) {
        this.t0 = str;
    }

    public void y(String str) {
        this.H0 = str;
    }

    public void z(String str) {
        if (!TextUtils.isEmpty(this.g0)) {
            this.g0 = str;
            if (TextUtils.isEmpty(c.m().i())) {
                c.m().d(this.g0);
            }
        }
    }

    public void c(long j2) {
        this.L = j2;
    }

    public String d() {
        return this.k;
    }

    public void e(long j2) {
        this.u0 = j2;
    }

    public void f(long j2) {
        this.v0 = j2;
    }

    public void g(long j2) {
        this.I0 = j2;
    }

    public void h(long j2) {
        this.L0 = j2;
    }

    public void i(long j2) {
        this.N0 = j2;
    }

    public void o(String str) {
        this.P = str;
    }

    public void c(JSONArray jSONArray) {
        this.F0 = jSONArray;
    }

    public void d(boolean z2) {
        this.S = z2;
    }

    public void e(boolean z2) {
        this.a = z2;
    }

    public void f(boolean z2) {
        this.T = z2;
    }

    public void g(boolean z2) {
        this.D0 = z2;
    }

    public void h(boolean z2) {
        this.O0 = z2;
    }

    public void v(String str) {
        this.n0 = str;
    }

    public void c(JSONObject jSONObject) {
        this.G0 = jSONObject;
    }

    public void c(boolean z2) {
        this.w = z2;
    }

    public static Map<String, a> a(String str) {
        try {
            if (TextUtils.isEmpty(str)) {
                return null;
            }
            HashMap hashMap = new HashMap();
            JSONObject jSONObject = new JSONObject(str);
            Iterator<String> keys = jSONObject.keys();
            while (keys.hasNext()) {
                String next = keys.next();
                a aVar = new a();
                JSONObject optJSONObject = jSONObject.optJSONObject(next);
                if (optJSONObject != null) {
                    aVar.a(optJSONObject);
                }
                hashMap.put(next, aVar);
            }
            return hashMap;
        } catch (JSONException e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
            return null;
        } catch (Exception e3) {
            if (MBridgeConstans.DEBUG) {
                e3.printStackTrace();
            }
            return null;
        }
    }

    /* renamed from: com.mbridge.msdk.setting.b$b  reason: collision with other inner class name */
    public static class C0222b {
        private String a;

        /* renamed from: b  reason: collision with root package name */
        private JSONArray f5834b;
        private String c;
        private String d;
        private String e;
        private String f;

        public static C0222b a(JSONObject jSONObject) {
            if (jSONObject == null) {
                jSONObject = new JSONObject();
            }
            C0222b bVar = new C0222b();
            Context d2 = c.m().d();
            bVar.f = jSONObject.optString("title", d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_title", "string")));
            bVar.a = jSONObject.optString("cancel", d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_close_close", "string")));
            bVar.d = jSONObject.optString("submit", d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_close_submit", "string")));
            bVar.e = jSONObject.optString("submit_notice", d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_submit_notice", "string")));
            bVar.c = jSONObject.optString(ShareConstants.WEB_DIALOG_PARAM_PRIVACY, d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_privacy_des", "string")));
            JSONArray optJSONArray = jSONObject.optJSONArray("content");
            bVar.f5834b = optJSONArray;
            if (optJSONArray == null) {
                JSONArray jSONArray = new JSONArray();
                bVar.f5834b = jSONArray;
                jSONArray.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_not_play", "string")));
                bVar.f5834b.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_sound_problems", "string")));
                bVar.f5834b.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_misleading", "string")));
                bVar.f5834b.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_fraud", "string")));
                bVar.f5834b.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_por_violence", "string")));
                bVar.f5834b.put(d2.getString(g0.a(d2, "mbridge_cm_feedback_dialog_content_other", "string")));
            }
            return bVar;
        }

        public JSONArray b() {
            return this.f5834b;
        }

        public String c() {
            return this.c;
        }

        public String d() {
            return this.d;
        }

        public String e() {
            return this.e;
        }

        public String f() {
            return this.f;
        }

        public String a() {
            return this.a;
        }
    }

    public void a(int i2) {
        this.w0.add(Integer.valueOf(i2));
    }

    /* JADX WARNING: Can't wrap try/catch for region: R(5:11|(3:15|16|17)|19|20|(1:55)(4:24|25|26|62)) */
    /* JADX WARNING: Missing exception handler attribute for start block: B:19:0x005f */
    /* JADX WARNING: Removed duplicated region for block: B:24:0x0071 A[Catch:{ Exception -> 0x005d }] */
    /* JADX WARNING: Removed duplicated region for block: B:55:? A[RETURN, SYNTHETIC] */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    private static void a(org.json.JSONObject r9) {
        /*
            com.mbridge.msdk.foundation.controller.d r0 = com.mbridge.msdk.foundation.controller.d.a()
            boolean r0 = r0.e()
            java.lang.String r1 = "H+tU+FeXHM=="
            r2 = 0
            if (r0 == 0) goto L_0x0020
            com.mbridge.msdk.foundation.tools.FastKV$Builder r0 = new com.mbridge.msdk.foundation.tools.FastKV$Builder     // Catch:{ Exception -> 0x0020 }
            com.mbridge.msdk.foundation.same.directory.c r3 = com.mbridge.msdk.foundation.same.directory.c.MBRIDGE_700_CONFIG     // Catch:{ Exception -> 0x0020 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.directory.e.b(r3)     // Catch:{ Exception -> 0x0020 }
            java.lang.String r4 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x0020 }
            r0.<init>(r3, r4)     // Catch:{ Exception -> 0x0020 }
            com.mbridge.msdk.foundation.tools.FastKV r2 = r0.build()     // Catch:{ Exception -> 0x0020 }
        L_0x0020:
            java.lang.String r0 = "H+tU+Fz8"
            java.lang.String r3 = "H+tU+bfPhM=="
            java.lang.String r4 = "c"
            java.lang.String r5 = "b"
            if (r2 == 0) goto L_0x008c
            com.mbridge.msdk.foundation.controller.c r1 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x005d }
            android.content.Context r1 = r1.d()     // Catch:{ Exception -> 0x005d }
            if (r9 == 0) goto L_0x010e
            if (r1 == 0) goto L_0x010e
            java.lang.String r1 = r9.optString(r5)     // Catch:{ Exception -> 0x005d }
            boolean r6 = android.text.TextUtils.isEmpty(r1)     // Catch:{ Exception -> 0x005d }
            if (r6 != 0) goto L_0x005f
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005d }
            boolean r6 = android.text.TextUtils.equals(r6, r1)     // Catch:{ Exception -> 0x005d }
            if (r6 != 0) goto L_0x005f
            com.mbridge.msdk.foundation.same.a.V = r1     // Catch:{ Exception -> 0x005d }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r1 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x005d }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005d }
            r1.a((java.lang.String) r5, (java.lang.String) r6)     // Catch:{ Exception -> 0x005d }
            java.lang.String r1 = com.mbridge.msdk.foundation.tools.i0.a(r3)     // Catch:{ Exception -> 0x005f }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x005f }
            r2.putString(r1, r3)     // Catch:{ Exception -> 0x005f }
            goto L_0x005f
        L_0x005d:
            r9 = move-exception
            goto L_0x0087
        L_0x005f:
            java.lang.String r9 = r9.optString(r4)     // Catch:{ Exception -> 0x005d }
            boolean r1 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x005d }
            if (r1 != 0) goto L_0x010e
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x005d }
            boolean r1 = android.text.TextUtils.equals(r1, r9)     // Catch:{ Exception -> 0x005d }
            if (r1 != 0) goto L_0x010e
            com.mbridge.msdk.foundation.same.a.g = r9     // Catch:{ Exception -> 0x005d }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r9 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x005d }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x005d }
            r9.a((java.lang.String) r4, (java.lang.String) r1)     // Catch:{ Exception -> 0x005d }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x010e }
            java.lang.String r0 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x010e }
            r2.putString(r9, r0)     // Catch:{ Exception -> 0x010e }
            goto L_0x010e
        L_0x0087:
            r9.printStackTrace()
            goto L_0x010e
        L_0x008c:
            com.mbridge.msdk.foundation.controller.c r2 = com.mbridge.msdk.foundation.controller.c.m()     // Catch:{ Exception -> 0x00d1 }
            android.content.Context r2 = r2.d()     // Catch:{ Exception -> 0x00d1 }
            if (r9 == 0) goto L_0x010e
            if (r2 == 0) goto L_0x010e
            java.lang.String r6 = r9.optString(r5)     // Catch:{ Exception -> 0x00d1 }
            boolean r7 = android.text.TextUtils.isEmpty(r6)     // Catch:{ Exception -> 0x00d1 }
            r8 = 0
            if (r7 != 0) goto L_0x00d3
            java.lang.String r7 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            boolean r7 = android.text.TextUtils.equals(r7, r6)     // Catch:{ Exception -> 0x00d1 }
            if (r7 != 0) goto L_0x00d3
            com.mbridge.msdk.foundation.same.a.V = r6     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r6 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r7 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            r6.a((java.lang.String) r5, (java.lang.String) r7)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r5 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x00d1 }
            android.content.SharedPreferences r5 = r2.getSharedPreferences(r5, r8)     // Catch:{ Exception -> 0x00d1 }
            if (r5 == 0) goto L_0x00d3
            android.content.SharedPreferences$Editor r5 = r5.edit()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = com.mbridge.msdk.foundation.tools.i0.a(r3)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r6 = com.mbridge.msdk.foundation.same.a.V     // Catch:{ Exception -> 0x00d1 }
            r5.putString(r3, r6)     // Catch:{ Exception -> 0x00d1 }
            r5.apply()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x00d3
        L_0x00d1:
            r9 = move-exception
            goto L_0x010b
        L_0x00d3:
            java.lang.String r9 = r9.optString(r4)     // Catch:{ Exception -> 0x00d1 }
            boolean r3 = android.text.TextUtils.isEmpty(r9)     // Catch:{ Exception -> 0x00d1 }
            if (r3 != 0) goto L_0x010e
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            boolean r3 = android.text.TextUtils.equals(r3, r9)     // Catch:{ Exception -> 0x00d1 }
            if (r3 != 0) goto L_0x010e
            com.mbridge.msdk.foundation.same.a.g = r9     // Catch:{ Exception -> 0x00d1 }
            com.mbridge.msdk.foundation.buffer.sharedperference.a r9 = com.mbridge.msdk.foundation.buffer.sharedperference.a.b()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r3 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            r9.a((java.lang.String) r4, (java.lang.String) r3)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r9 = com.mbridge.msdk.foundation.tools.i0.a(r1)     // Catch:{ Exception -> 0x00d1 }
            android.content.SharedPreferences r9 = r2.getSharedPreferences(r9, r8)     // Catch:{ Exception -> 0x00d1 }
            if (r9 == 0) goto L_0x010e
            android.content.SharedPreferences$Editor r9 = r9.edit()     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r0 = com.mbridge.msdk.foundation.tools.i0.a(r0)     // Catch:{ Exception -> 0x00d1 }
            java.lang.String r1 = com.mbridge.msdk.foundation.same.a.g     // Catch:{ Exception -> 0x00d1 }
            r9.putString(r0, r1)     // Catch:{ Exception -> 0x00d1 }
            r9.apply()     // Catch:{ Exception -> 0x00d1 }
            goto L_0x010e
        L_0x010b:
            r9.printStackTrace()
        L_0x010e:
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.mbridge.msdk.setting.b.a(org.json.JSONObject):void");
    }

    public String a() {
        return this.d;
    }

    public void a(List<com.mbridge.msdk.foundation.entity.a> list) {
        this.n = list;
    }

    public void a(long j2) {
        this.p = j2;
    }

    public void a(a aVar) {
        this.q = aVar;
    }

    public void a(Map<String, a> map) {
        this.s = map;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.H = arrayList;
    }

    public void a(d dVar) {
        this.I = dVar;
    }

    public void a(C0222b bVar) {
        this.J = bVar;
    }

    public void a(HashMap<String, String> hashMap) {
        this.O = hashMap;
    }

    public void a(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000088");
        }
        this.f5832b = jSONArray;
    }

    public void a(boolean z2) {
        this.Q = z2;
    }

    public void b(String str) {
        this.d = str;
    }

    public String b() {
        return this.i;
    }

    public void b(long j2) {
        this.F = j2;
    }

    public void b(JSONArray jSONArray) {
        if (jSONArray == null) {
            jSONArray = new JSONArray();
            jSONArray.put("2000041");
            jSONArray.put("2000042");
            jSONArray.put("2000032");
            jSONArray.put("2000079");
        }
        this.c = jSONArray;
    }

    public void b(boolean z2) {
        this.t = z2;
    }

    public boolean b(int i2) {
        return this.w0.contains(Integer.valueOf(i2));
    }
}
