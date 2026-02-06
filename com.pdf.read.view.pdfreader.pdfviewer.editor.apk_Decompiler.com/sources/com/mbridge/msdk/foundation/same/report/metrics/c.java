package com.mbridge.msdk.foundation.same.report.metrics;

import android.text.TextUtils;
import androidx.annotation.NonNull;
import com.google.firebase.analytics.FirebaseAnalytics;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.entity.CampaignEx;
import com.mbridge.msdk.foundation.error.b;
import com.mbridge.msdk.foundation.same.net.d;
import com.mbridge.msdk.setting.e;
import java.io.Serializable;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.concurrent.CopyOnWriteArrayList;

public class c implements Serializable, Cloneable {
    private int A;
    private CampaignEx B;
    private CopyOnWriteArrayList<CampaignEx> C = new CopyOnWriteArrayList<>();
    private boolean a = false;

    /* renamed from: b  reason: collision with root package name */
    private Map<String, Map<String, String>> f5608b = new HashMap();
    private Map<String, Map<String, String>> c = new HashMap();
    private Map<String, Long> d = new HashMap();
    private b e;
    private String f = "";
    private CopyOnWriteArrayList<CampaignEx> g = new CopyOnWriteArrayList<>();
    private String h;
    private int i;
    private String j;
    private String k;
    private String l;
    private String m;
    private String n;
    private String o;
    private String p;
    private String q;
    private int r = -1;
    private int s;
    private boolean t = false;
    private boolean u;
    private boolean v = false;
    private boolean w;
    private int x;
    private int y;
    private int z;

    public c() {
    }

    public boolean A() {
        return this.u;
    }

    public boolean B() {
        return this.a;
    }

    public void a(boolean z2) {
        this.t = z2;
    }

    public void b(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (list.size() > 0) {
                    if (!this.C.isEmpty()) {
                        this.C.clear();
                    }
                    this.C.addAll(list);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public String c() {
        return this.p;
    }

    @NonNull
    public Object clone() throws CloneNotSupportedException {
        return super.clone();
    }

    public void d(String str) {
        if (!TextUtils.isEmpty(str)) {
            try {
                String str2 = this.f + str;
                Map<String, Map<String, String>> map = this.f5608b;
                if (map != null && map.containsKey(str2)) {
                    this.f5608b.remove(str2);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void e(int i2) {
        this.r = i2;
    }

    public String f() {
        return this.j;
    }

    public List<CampaignEx> g() {
        return this.g;
    }

    public void h(String str) {
        this.f = str;
    }

    public void i(String str) {
        this.q = str;
    }

    public List<CampaignEx> j() {
        return this.C;
    }

    public void k(String str) {
        this.n = str;
    }

    public int l() {
        return this.r;
    }

    public void m(String str) {
        this.h = str;
    }

    public String n() {
        return this.o;
    }

    public String o() {
        return this.f;
    }

    public b p() {
        return this.e;
    }

    public Map<String, Map<String, String>> q() {
        return this.c;
    }

    public Map<String, Map<String, String>> r() {
        return this.f5608b;
    }

    public String s() {
        return this.k;
    }

    public String t() {
        return this.n;
    }

    public String u() {
        return this.l;
    }

    public int v() {
        return this.A;
    }

    public String w() {
        Map map;
        if (!TextUtils.isEmpty(this.h)) {
            return this.h;
        }
        try {
            if (TextUtils.isEmpty(this.h)) {
                String str = this.f + this.q;
                Map<String, Map<String, String>> map2 = this.f5608b;
                if (map2 != null && map2.containsKey(str) && (map = this.f5608b.get(str)) != null && map.containsKey(MBridgeConstans.PROPERTIES_UNIT_ID)) {
                    this.h = (String) map.get(MBridgeConstans.PROPERTIES_UNIT_ID);
                }
            }
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return this.h;
    }

    public String x() {
        return this.m;
    }

    public boolean y() {
        return this.t;
    }

    public boolean z() {
        return this.v;
    }

    public void a(List<CampaignEx> list) {
        if (list != null) {
            try {
                if (!list.isEmpty()) {
                    if (!this.g.isEmpty()) {
                        this.g.clear();
                    }
                    this.g.addAll(list);
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void c(String str) {
        if (this.d != null && !TextUtils.isEmpty(str)) {
            this.d.put(str, Long.valueOf(System.currentTimeMillis()));
        }
    }

    public void e(String str) {
        this.p = str;
    }

    public void f(String str) {
        this.j = str;
    }

    public void g(String str) {
        this.o = str;
    }

    public CampaignEx i() {
        return this.B;
    }

    public void j(String str) {
        this.k = str;
    }

    public int k() {
        return this.z;
    }

    public void l(String str) {
        this.l = str;
    }

    public int m() {
        return this.s;
    }

    public void n(String str) {
        this.m = str;
    }

    public int e() {
        return this.y;
    }

    public void f(int i2) {
        this.s = i2;
    }

    public void g(int i2) {
        this.A = i2;
    }

    public void c(boolean z2) {
        this.u = z2;
    }

    public void c(int i2) {
        this.y = i2;
    }

    public Map<String, String> b(String str) {
        b p2;
        if (TextUtils.isEmpty(str)) {
            return null;
        }
        e eVar = new e();
        try {
            this.q = str;
            eVar.a("ts", Long.valueOf(System.currentTimeMillis()));
            if (!TextUtils.isEmpty(w())) {
                eVar.a(MBridgeConstans.PROPERTIES_UNIT_ID, w());
            }
            if (this.i != 0) {
                eVar.a("adtp", Integer.valueOf(a()));
            }
            if (!TextUtils.isEmpty(n())) {
                eVar.a(CampaignEx.JSON_KEY_HB, n());
            }
            if (!TextUtils.isEmpty(f())) {
                eVar.a("bid_tk", f());
            }
            if (!TextUtils.isEmpty(str)) {
                eVar.a("key", str);
            }
            if (Arrays.asList(b.a).contains(str)) {
                eVar.a("from_cache", y() ? "1" : "2");
            }
            if ("2000047".contains(str)) {
                b p3 = p();
                if (p3 != null) {
                    eVar.a("type", Integer.valueOf(p3.c()));
                    eVar.a("reason", p3.g());
                    if (!TextUtils.isEmpty(p3.h())) {
                        eVar.a("reason_d", p3.h());
                        eVar.a("type_d", Integer.valueOf(p3.i()));
                    }
                }
            }
            if ("2000048".contains(str) && (p2 = p()) != null && !TextUtils.isEmpty(p2.h())) {
                eVar.a("type", Integer.valueOf(p2.i()));
                eVar.a("reason", p2.h());
            }
            if (this.i == 296) {
                eVar.a("auto_load", c());
                eVar.a("auto_refresh", Integer.valueOf(b()));
                eVar.a("auto_refresh_interval", Integer.valueOf(e()));
                eVar.a(FirebaseAnalytics.Param.CONTENT_TYPE, Integer.valueOf(k()));
                eVar.a("temp_display_type", Integer.valueOf(v()));
            }
            a(eVar);
        } catch (Exception e2) {
            if (MBridgeConstans.DEBUG) {
                e2.printStackTrace();
            }
        }
        return eVar.a();
    }

    public void a(CampaignEx campaignEx) {
        this.B = campaignEx;
        if (campaignEx != null) {
            try {
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList = this.C;
                int i2 = 0;
                if (copyOnWriteArrayList != null && !copyOnWriteArrayList.isEmpty()) {
                    int i3 = 0;
                    while (true) {
                        if (i3 < this.C.size()) {
                            if (this.C.get(i3) != null && this.C.get(i3).getId().equals(campaignEx.getId())) {
                                this.C.set(i3, campaignEx);
                                break;
                            }
                            i3++;
                        } else {
                            break;
                        }
                    }
                }
                CopyOnWriteArrayList<CampaignEx> copyOnWriteArrayList2 = this.g;
                if (copyOnWriteArrayList2 != null && !copyOnWriteArrayList2.isEmpty()) {
                    while (i2 < this.g.size()) {
                        if (this.g.get(i2) == null || !this.g.get(i2).getId().equals(campaignEx.getId())) {
                            i2++;
                        } else {
                            this.g.set(i2, campaignEx);
                            return;
                        }
                    }
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    public void d(boolean z2) {
        this.w = z2;
    }

    public void d(int i2) {
        this.z = i2;
    }

    public c(boolean z2) {
        this.a = z2;
    }

    public int a() {
        return this.i;
    }

    public void a(int i2) {
        this.i = i2;
    }

    public void a(String str, e eVar) {
        Map map;
        if (!TextUtils.isEmpty(str) && eVar != null) {
            try {
                String str2 = this.f + str;
                Map<String, Map<String, String>> map2 = this.f5608b;
                if (map2 == null) {
                    return;
                }
                if (!map2.containsKey(str2) || (map = this.f5608b.get(str2)) == null) {
                    this.f5608b.put(str2, eVar.a());
                } else {
                    map.putAll(eVar.a());
                }
            } catch (Exception e2) {
                if (MBridgeConstans.DEBUG) {
                    e2.printStackTrace();
                }
            }
        }
    }

    private void a(e eVar) {
        if ("2000126".equals(this.q)) {
            String a2 = d.a(f());
            if (eVar != null) {
                eVar.a("dns_ty", Integer.valueOf(e.a().a(a2)));
                eVar.a("dns_hs", a2);
            }
        }
    }

    public long a(String str) {
        Map<String, Long> map;
        try {
            if (TextUtils.isEmpty(str) || (map = this.d) == null || !map.containsKey(str)) {
                return 0;
            }
            Long l2 = this.d.get(str);
            return System.currentTimeMillis() - (l2 != null ? l2.longValue() : 0);
        } catch (Exception e2) {
            if (!MBridgeConstans.DEBUG) {
                return 0;
            }
            e2.printStackTrace();
            return 0;
        }
    }

    public void a(b bVar) {
        this.e = bVar;
    }

    public void b(boolean z2) {
        this.v = z2;
    }

    public int b() {
        return this.x;
    }

    public void b(int i2) {
        this.x = i2;
    }
}
