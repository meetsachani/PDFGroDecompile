package com.mbridge.msdk.videocommon.setting;

import android.text.TextUtils;
import com.ironsource.d9;
import com.ironsource.e4;
import com.mbridge.msdk.foundation.controller.a;
import com.mbridge.msdk.foundation.db.g;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.entity.RewardPlus;
import com.mbridge.msdk.foundation.tools.i0;
import com.mbridge.msdk.videocommon.entity.b;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import org.json.JSONArray;
import org.json.JSONObject;

public class c {
    private static g W;
    public static String X;
    private int A = 0;
    private int B = -1;
    private int C = -1;
    private int D = -1;
    private int E;
    private int F = 20;
    private int G;
    private int H = 0;
    private int I = 1;
    private String J = "";
    private int K = 1;
    private String L = "";
    private int M = 1;
    private String N = "Virtual Item";
    private String O = "";
    private String P = "";
    private int Q = 0;
    private int R = 1;
    private int S = 60;
    private String T = "";
    private JSONArray U;
    private JSONObject V;
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private String f6258b;
    private List<b> c;
    private long d;
    private int e = -1;
    private int f = 0;
    private int g = 0;
    private int h = 1;
    private int i = 1;
    private int j = 1;
    private int k = 1;
    private int l = 5;
    private int m = 1;
    private int n = 3;
    private int o = 80;
    private int p = 100;
    private int q = 0;
    private double r = 1.0d;
    private int s = -1;
    private ArrayList<Integer> t;
    private int u = 3;
    private int v = 1;
    private int w = 100;
    private int x = 60;
    private int y = 0;
    private int z = 70;

    public void A(int i2) {
        this.y = i2;
    }

    public void B(int i2) {
        this.v = i2;
    }

    public void C(int i2) {
        this.o = i2;
    }

    public int D() {
        return this.D;
    }

    public int E() {
        return this.C;
    }

    public int F() {
        return this.B;
    }

    public void G(int i2) {
        this.D = i2;
    }

    public void H(int i2) {
        this.C = i2;
    }

    public void I(int i2) {
        this.B = i2;
    }

    public void a(ArrayList<Integer> arrayList) {
        this.t = arrayList;
    }

    public void b(String str) {
        this.O = str;
        a.r.put(this.a, str);
    }

    public void c(int i2) {
        if (i2 <= 0) {
            this.K = 1;
        } else {
            this.K = i2;
        }
    }

    public void d(int i2) {
        this.H = i2;
    }

    public void e(String str) {
        if (TextUtils.isEmpty(str)) {
            this.N = this.J;
        } else {
            this.N = str;
        }
    }

    public void f(String str) {
        this.f6258b = str;
    }

    public void g(String str) {
        this.P = str;
    }

    public int h() {
        return this.g;
    }

    public void i(String str) {
        this.J = str;
    }

    public void j(int i2) {
        this.g = i2;
    }

    public int k() {
        return this.A;
    }

    public void l(int i2) {
        this.M = i2;
    }

    public void m(int i2) {
        this.A = i2;
    }

    public void n(int i2) {
        this.m = i2;
    }

    public void o(int i2) {
        this.G = i2;
    }

    public int p() {
        return this.w;
    }

    public int q() {
        return this.x;
    }

    public int r() {
        return this.l;
    }

    public void s(int i2) {
        this.w = i2;
    }

    public void t(int i2) {
        this.x = i2;
    }

    public int u() {
        return this.e;
    }

    public void v(int i2) {
        this.f = i2;
    }

    public void w(int i2) {
        this.e = i2;
    }

    public String x() {
        return this.P;
    }

    public int y() {
        return this.y;
    }

    public void z(int i2) {
        this.s = i2;
    }

    public int A() {
        return this.v;
    }

    public JSONArray B() {
        return this.U;
    }

    public int C() {
        return this.R;
    }

    public void D(int i2) {
        this.n = i2;
    }

    public void E(int i2) {
        this.k = i2;
    }

    public void F(int i2) {
        this.R = i2;
    }

    public String G() {
        return this.T;
    }

    public JSONObject H() {
        JSONObject jSONObject = new JSONObject();
        try {
            jSONObject.put("unitId", this.a);
            jSONObject.put("callbackType", this.h);
            List<b> list = this.c;
            if (list != null && list.size() > 0) {
                JSONArray jSONArray = new JSONArray();
                for (b next : this.c) {
                    JSONObject jSONObject2 = new JSONObject();
                    jSONObject2.put("id", next.a());
                    jSONObject2.put(e4.f, next.b());
                    jSONArray.put(jSONObject2);
                }
                jSONObject.put("adSourceList", jSONArray);
            }
            jSONObject.put("aqn", this.i);
            jSONObject.put("acn", this.j);
            jSONObject.put("vcn", this.k);
            jSONObject.put("offset", this.l);
            jSONObject.put("dlnet", this.m);
            jSONObject.put("tv_start", this.n);
            jSONObject.put("tv_end", this.o);
            jSONObject.put(CampaignEx.JSON_KEY_READY_RATE, this.p);
            jSONObject.put("endscreen_type", this.G);
            jSONObject.put("daily_play_cap", this.A);
            jSONObject.put("video_skip_time", this.B);
            jSONObject.put("video_skip_result", this.C);
            jSONObject.put("video_interactive_type", this.D);
            jSONObject.put(d9.h.n, this.y);
            jSONObject.put("close_button_delay", this.E);
            jSONObject.put("playclosebtn_tm", this.e);
            jSONObject.put("play_ctdown", this.f);
            jSONObject.put("close_alert", this.g);
            jSONObject.put("rfpv", this.s);
            jSONObject.put("vdcmp", this.r);
            JSONArray jSONArray2 = new JSONArray();
            ArrayList<Integer> arrayList = this.t;
            if (arrayList != null) {
                if (arrayList.size() > 0) {
                    Iterator<Integer> it2 = this.t.iterator();
                    while (it2.hasNext()) {
                        jSONArray2.put(it2.next());
                    }
                }
                jSONObject.put("atl_type", jSONArray2);
            }
            jSONObject.put("atl_dyt", this.u);
            jSONObject.put("tmorl", this.v);
            jSONObject.put("placementid", this.f6258b);
            jSONObject.put("ltafemty", this.w);
            jSONObject.put("ltorwc", this.x);
            jSONObject.put(RewardPlus.AMOUNT_MAX, this.H);
            jSONObject.put(RewardPlus.CALLBACK_RULE, this.I);
            jSONObject.put(RewardPlus.VIRTUAL_CURRENCY, this.J);
            jSONObject.put("amount", this.K);
            jSONObject.put("icon", this.L);
            jSONObject.put(RewardPlus.CURRENCY_ID, this.M);
            jSONObject.put("name", this.N);
            jSONObject.put("isDefault", this.Q);
            jSONObject.put("video_error_rule", this.R);
            jSONObject.put("loadtmo", this.S);
            jSONObject.put("vtag", this.T);
        } catch (Exception e2) {
            e2.printStackTrace();
        }
        return jSONObject;
    }

    public String a() {
        return this.O;
    }

    public int d() {
        return this.K;
    }

    public int f() {
        return this.u;
    }

    public void g(int i2) {
        this.I = i2;
    }

    public void h(int i2) {
        this.h = i2;
    }

    public int i() {
        return this.E;
    }

    public void j(String str) {
        this.T = str;
    }

    public void k(int i2) {
        this.E = i2;
    }

    public int l() {
        return this.m;
    }

    public int m() {
        return this.G;
    }

    public int n() {
        return this.z;
    }

    public int o() {
        return this.S;
    }

    public void p(int i2) {
        this.z = i2;
    }

    public void q(int i2) {
        this.Q = i2;
    }

    public void r(int i2) {
        this.S = i2;
    }

    public String s() {
        return this.N;
    }

    public String t() {
        return this.f6258b;
    }

    public void u(int i2) {
        this.l = i2;
    }

    public int v() {
        return this.F;
    }

    public int w() {
        return this.p;
    }

    public void x(int i2) {
        this.F = i2;
    }

    public void y(int i2) {
        this.p = i2;
    }

    public Queue<Integer> z() {
        LinkedList linkedList;
        Exception e2;
        try {
            List<b> list = this.c;
            if (list == null || list.size() <= 0) {
                return null;
            }
            linkedList = new LinkedList();
            int i2 = 0;
            while (i2 < this.c.size()) {
                try {
                    linkedList.add(Integer.valueOf(this.c.get(i2).b()));
                    i2++;
                } catch (Exception e3) {
                    e2 = e3;
                    e2.printStackTrace();
                    return linkedList;
                }
            }
            return linkedList;
        } catch (Exception e4) {
            Exception exc = e4;
            linkedList = null;
            e2 = exc;
            e2.printStackTrace();
            return linkedList;
        }
    }

    public void a(long j2) {
        this.d = j2;
    }

    public int b() {
        return this.j;
    }

    public String c() {
        return X;
    }

    public void d(String str) {
        this.L = str;
    }

    public void f(int i2) {
        this.u = i2;
    }

    public int g() {
        return this.q;
    }

    public void h(String str) {
        this.a = str;
    }

    public void i(int i2) {
        this.q = i2;
    }

    public long j() {
        return this.d;
    }

    public void a(List<b> list) {
        this.c = list;
    }

    public void b(int i2) {
        this.j = i2;
    }

    public void c(String str) {
        X = str;
    }

    public int e() {
        return this.i;
    }

    public void a(double d2) {
        this.r = d2;
    }

    public void b(JSONObject jSONObject) {
        this.V = jSONObject;
    }

    public void e(int i2) {
        this.i = i2;
    }

    public boolean a(int i2) {
        ArrayList<Integer> arrayList = this.t;
        if (arrayList == null || arrayList.size() <= 0) {
            return false;
        }
        return this.t.contains(Integer.valueOf(i2));
    }

    public static c a(String str) {
        JSONObject optJSONObject;
        if (W == null) {
            W = g.a(com.mbridge.msdk.foundation.controller.c.m().d());
        }
        c cVar = null;
        if (!TextUtils.isEmpty(str)) {
            try {
                JSONObject jSONObject = new JSONObject(str);
                String optString = jSONObject.optString("vtag", "");
                String optString2 = jSONObject.optString("rid", "");
                JSONArray optJSONArray = jSONObject.optJSONArray("unitSetting");
                if (optJSONArray == null || (optJSONObject = optJSONArray.optJSONObject(0)) == null) {
                    return null;
                }
                String optString3 = optJSONObject.optString("unitId");
                if (TextUtils.isEmpty(optString3)) {
                    return null;
                }
                c cVar2 = new c();
                try {
                    cVar2.j(optString);
                    cVar2.g(optString2);
                    List<b> a2 = b.a(optJSONObject.optJSONArray("adSourceList"));
                    cVar2.h(optString3);
                    cVar2.a(a2);
                    cVar2.h(optJSONObject.optInt("callbackType"));
                    int optInt = optJSONObject.optInt("aqn", 1);
                    if (optInt <= 0) {
                        optInt = 1;
                    }
                    cVar2.e(optInt);
                    int optInt2 = optJSONObject.optInt("acn", 1);
                    if (optInt2 < 0) {
                        optInt2 = 1;
                    }
                    cVar2.b(optInt2);
                    cVar2.E(optJSONObject.optInt("vcn", 5));
                    cVar2.u(optJSONObject.optInt("offset", 5));
                    cVar2.n(optJSONObject.optInt("dlnet", 1));
                    cVar2.o(optJSONObject.optInt("endscreen_type", 2));
                    int i2 = 3;
                    cVar2.D(optJSONObject.optInt("tv_start", 3));
                    cVar2.C(optJSONObject.optInt("tv_end", 80));
                    cVar2.y(optJSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));
                    cVar2.i(optJSONObject.optInt("cd_rate", 0));
                    cVar2.a(jSONObject.optLong("current_time"));
                    cVar2.A(optJSONObject.optInt(d9.h.n, 0));
                    cVar2.m(optJSONObject.optInt("daily_play_cap", 0));
                    cVar2.I(optJSONObject.optInt("video_skip_time", -1));
                    cVar2.H(optJSONObject.optInt("video_skip_result", 2));
                    cVar2.G(optJSONObject.optInt("video_interactive_type", -1));
                    cVar2.k(optJSONObject.optInt("close_button_delay", 1));
                    cVar2.w(optJSONObject.optInt("playclosebtn_tm", -1));
                    cVar2.v(optJSONObject.optInt("play_ctdown", 0));
                    cVar2.j(optJSONObject.optInt("close_alert", 0));
                    cVar2.x(optJSONObject.optInt("rdrct", 20));
                    cVar2.p(optJSONObject.optInt("load_global_timeout", 70));
                    cVar2.z(optJSONObject.optInt("rfpv", -1));
                    cVar2.a(optJSONObject.optDouble("vdcmp", 1.0d));
                    cVar2.c(optJSONObject.optString("atzu"));
                    JSONArray optJSONArray2 = optJSONObject.optJSONArray("atl_type");
                    ArrayList arrayList = new ArrayList();
                    if (optJSONArray2 != null) {
                        int i3 = 0;
                        while (i3 < optJSONArray2.length()) {
                            try {
                                arrayList.add(Integer.valueOf(optJSONArray2.getInt(i3)));
                                i3++;
                            } catch (Exception e2) {
                                e2.printStackTrace();
                            }
                        }
                    } else {
                        arrayList.add(4);
                        arrayList.add(6);
                    }
                    cVar2.a((ArrayList<Integer>) arrayList);
                    int optInt3 = optJSONObject.optInt("atl_dyt", 0);
                    if (optInt3 > 0) {
                        i2 = optInt3;
                    }
                    cVar2.f(i2);
                    int optInt4 = optJSONObject.optInt("tmorl", 1);
                    if (optInt4 > 2 || optInt4 <= 0) {
                        optInt4 = 1;
                    }
                    cVar2.B(optInt4);
                    cVar2.f(optJSONObject.optString("placementid"));
                    cVar2.s(optJSONObject.optInt("ltafemty", 10));
                    cVar2.t(optJSONObject.optInt("ltorwc", 60));
                    cVar2.b(optJSONObject.optString("ab_id"));
                    cVar2.d(optJSONObject.optInt(RewardPlus.AMOUNT_MAX, 0));
                    cVar2.g(optJSONObject.optInt(RewardPlus.CALLBACK_RULE, 1));
                    cVar2.i(optJSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, ""));
                    cVar2.c(optJSONObject.optInt("amount", 1));
                    cVar2.d(optJSONObject.optString("icon", ""));
                    cVar2.l(optJSONObject.optInt(RewardPlus.CURRENCY_ID, 1));
                    cVar2.e(optJSONObject.optString("name", "Virtual Item"));
                    cVar2.F(optJSONObject.optInt("video_error_rule", 1));
                    cVar2.r(optJSONObject.optInt("loadtmo", 60));
                    cVar2.a(optJSONObject.optJSONArray("local_cache_info"));
                    try {
                        String optString4 = optJSONObject.optString("retry_strategy");
                        if (!TextUtils.isEmpty(optString4)) {
                            String a3 = i0.a(optString4);
                            if (!TextUtils.isEmpty(a3)) {
                                cVar2.b(new JSONObject(a3));
                            }
                        }
                    } catch (Exception unused) {
                    }
                    return cVar2;
                } catch (Exception e3) {
                    e = e3;
                    cVar = cVar2;
                    e.printStackTrace();
                    return cVar;
                }
            } catch (Exception e4) {
                e = e4;
                e.printStackTrace();
                return cVar;
            }
        }
        return cVar;
    }

    public static c a(JSONObject jSONObject) {
        c cVar = null;
        if (jSONObject == null) {
            return null;
        }
        try {
            c cVar2 = new c();
            try {
                cVar2.a(b.a(jSONObject.optJSONArray("adSourceList")));
                cVar2.h(jSONObject.optInt("callbackType"));
                int optInt = jSONObject.optInt("aqn", 1);
                if (optInt <= 0) {
                    optInt = 1;
                }
                cVar2.e(optInt);
                int optInt2 = jSONObject.optInt("acn", 1);
                if (optInt2 < 0) {
                    optInt2 = 1;
                }
                cVar2.b(optInt2);
                cVar2.E(jSONObject.optInt("vcn", 5));
                cVar2.u(jSONObject.optInt("offset", 5));
                cVar2.n(jSONObject.optInt("dlnet", 1));
                cVar2.o(jSONObject.optInt("endscreen_type", 2));
                cVar2.D(jSONObject.optInt("tv_start", 3));
                cVar2.C(jSONObject.optInt("tv_end", 80));
                cVar2.y(jSONObject.optInt(CampaignEx.JSON_KEY_READY_RATE, 100));
                cVar2.a(jSONObject.optLong("current_time"));
                cVar2.A(jSONObject.optInt(d9.h.n, 0));
                cVar2.m(jSONObject.optInt("daily_play_cap", 0));
                cVar2.I(jSONObject.optInt("video_skip_time", -1));
                cVar2.H(jSONObject.optInt("video_skip_result", 2));
                cVar2.G(jSONObject.optInt("video_interactive_type", -1));
                cVar2.k(jSONObject.optInt("close_button_delay", 1));
                cVar2.w(jSONObject.optInt("playclosebtn_tm", -1));
                cVar2.v(jSONObject.optInt("play_ctdown", 0));
                cVar2.j(jSONObject.optInt("close_alert", 0));
                cVar2.x(jSONObject.optInt("rdrct", 20));
                cVar2.z(jSONObject.optInt("rfpv", -1));
                cVar2.a(jSONObject.optDouble("vdcmp", 1.0d));
                cVar2.p(jSONObject.optInt("load_global_timeout", 70));
                JSONArray optJSONArray = jSONObject.optJSONArray("atl_type");
                ArrayList arrayList = new ArrayList();
                if (optJSONArray != null) {
                    int i2 = 0;
                    while (i2 < optJSONArray.length()) {
                        try {
                            arrayList.add(Integer.valueOf(optJSONArray.getInt(i2)));
                            i2++;
                        } catch (Exception e2) {
                            e2.printStackTrace();
                        }
                    }
                } else {
                    arrayList.add(4);
                    arrayList.add(6);
                }
                cVar2.a((ArrayList<Integer>) arrayList);
                cVar2.f(jSONObject.optInt("atl_dyt", 3));
                int optInt3 = jSONObject.optInt("tmorl", 1);
                if (optInt3 > 2 || optInt3 <= 0) {
                    optInt3 = 1;
                }
                cVar2.B(optInt3);
                cVar2.f(jSONObject.optString("placementid"));
                cVar2.s(jSONObject.optInt("ltafemty", 10));
                cVar2.t(jSONObject.optInt("ltorwc", 60));
                cVar2.b(jSONObject.optString("ab_id"));
                cVar2.g(jSONObject.optString("rid", ""));
                cVar2.d(jSONObject.optInt(RewardPlus.AMOUNT_MAX, 0));
                cVar2.g(jSONObject.optInt(RewardPlus.CALLBACK_RULE, 1));
                cVar2.i(jSONObject.optString(RewardPlus.VIRTUAL_CURRENCY, ""));
                cVar2.c(jSONObject.optInt("amount", 1));
                cVar2.d(jSONObject.optString("icon", ""));
                cVar2.l(jSONObject.optInt(RewardPlus.CURRENCY_ID, 1));
                cVar2.e(jSONObject.optString("name", "Virtual Item"));
                cVar2.F(jSONObject.optInt("video_error_rule", 1));
                cVar2.r(jSONObject.optInt("loadtmo", 60));
                cVar2.j(jSONObject.optString("vtag", ""));
                cVar2.a(jSONObject.optJSONArray("local_cache_info"));
                try {
                    String optString = jSONObject.optString("retry_strategy");
                    if (!TextUtils.isEmpty(optString)) {
                        String a2 = i0.a(optString);
                        if (!TextUtils.isEmpty(a2)) {
                            cVar2.b(new JSONObject(a2));
                        }
                    }
                } catch (Exception unused) {
                }
                return cVar2;
            } catch (Exception e3) {
                e = e3;
                cVar = cVar2;
                e.printStackTrace();
                return cVar;
            }
        } catch (Exception e4) {
            e = e4;
            e.printStackTrace();
            return cVar;
        }
    }

    public void a(JSONArray jSONArray) {
        this.U = jSONArray;
    }
}
