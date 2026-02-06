package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.d;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.n6;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerCmpNetworksListActivity;
import com.applovin.mediation.MaxDebuggerTcfStringActivity;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o000ooo0.OooOOO0;

public abstract class l6 extends d3 {
    private k a;

    /* renamed from: b  reason: collision with root package name */
    private k2 f3351b;
    /* access modifiers changed from: private */
    public final List c = new ArrayList();
    /* access modifiers changed from: private */
    public final List d = new ArrayList();
    /* access modifiers changed from: private */
    public final List e = new ArrayList();
    /* access modifiers changed from: private */
    public final List f = new ArrayList();
    /* access modifiers changed from: private */
    public final List g = new ArrayList();

    public class a extends k2 {
        public a(Context context) {
            super(context);
        }

        public int b() {
            return e.values().length;
        }

        public List c(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? l6.this.c() : l6.this.a();
        }

        public int d(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? d.values().length : c.values().length;
        }

        public j2 e(int i) {
            return i == e.IAB_TCF_PARAMETERS.ordinal() ? new j4("IAB TCF Parameters") : new j4("CMP CONFIGURATION");
        }
    }

    public class b implements k2.a {
        final /* synthetic */ m6 a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f3352b;

        public class a implements d.b {
            final /* synthetic */ String a;

            /* renamed from: b  reason: collision with root package name */
            final /* synthetic */ String f3353b;

            public a(String str, String str2) {
                this.a = str;
                this.f3353b = str2;
            }

            public void a(MaxDebuggerTcfStringActivity maxDebuggerTcfStringActivity) {
                maxDebuggerTcfStringActivity.initialize(this.a, this.f3353b, b.this.f3352b);
            }
        }

        /* renamed from: com.applovin.impl.l6$b$b  reason: collision with other inner class name */
        public class C0010b implements d.b {
            public C0010b() {
            }

            public void a(MaxDebuggerCmpNetworksListActivity maxDebuggerCmpNetworksListActivity) {
                maxDebuggerCmpNetworksListActivity.initialize(l6.this.e, l6.this.f, l6.this.c, l6.this.d, l6.this.g, b.this.f3352b);
            }
        }

        public b(m6 m6Var, k kVar) {
            this.a = m6Var;
            this.f3352b = kVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            String str;
            String str2;
            if (d2Var.b() == e.IAB_TCF_PARAMETERS.ordinal()) {
                if (d2Var.a() == d.TC_STRING.ordinal()) {
                    str2 = n4.v.a();
                    str = this.a.j();
                } else {
                    str2 = n4.w.a();
                    str = this.a.c();
                }
                d.a(l6.this, MaxDebuggerTcfStringActivity.class, this.f3352b.e(), new a(str2, str));
            } else if (d2Var.a() == c.CONFIGURED_NETWORKS.ordinal()) {
                d.a(l6.this, MaxDebuggerCmpNetworksListActivity.class, this.f3352b.e(), new C0010b());
            } else {
                a7.a(j2Var.c(), j2Var.b(), (Context) l6.this);
            }
        }
    }

    public enum c {
        CMP_SDK_ID,
        CMP_SDK_VERSION,
        INSTRUCTIONS,
        CONFIGURED_NETWORKS
    }

    public enum d {
        GDPR_APPLIES,
        TC_STRING,
        AC_STRING
    }

    public enum e {
        IAB_TCF_PARAMETERS,
        CMP_CONFIGURATION
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<n6> list, k kVar) {
        this.a = kVar;
        m6 r0 = kVar.r0();
        a((List) list);
        a aVar = new a(this);
        this.f3351b = aVar;
        aVar.a((k2.a) new b(r0, kVar));
        this.f3351b.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("CMP (Consent Management Platform)");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.f3351b);
    }

    public void onDestroy() {
        super.onDestroy();
        k2 k2Var = this.f3351b;
        if (k2Var != null) {
            k2Var.a((k2.a) null);
        }
    }

    private void a(List list) {
        boolean b2 = this.a.r0().b();
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            n6 n6Var = (n6) it2.next();
            if (n6Var.f() == n6.a.TCF_VENDOR) {
                if (Boolean.TRUE.equals(n6Var.a())) {
                    a(n6Var, this.c);
                } else {
                    a(n6Var, this.e);
                }
            } else if (n6Var.f() != n6.a.ATP_NETWORK) {
                this.g.add(n6Var);
            } else if (!b2) {
                this.g.add(n6Var);
            } else if (Boolean.TRUE.equals(n6Var.a())) {
                a(n6Var, this.d);
            } else {
                a(n6Var, this.f);
            }
        }
    }

    private j2 b() {
        j2.b bVar;
        String a2 = n4.s.a();
        Integer e2 = this.a.r0().e();
        if (StringUtils.isValidString(this.a.r0().d())) {
            bVar = j2.a(j2.c.RIGHT_DETAIL);
        } else {
            j2.b b2 = j2.a(j2.c.DETAIL).b("Unknown CMP SDK ID");
            bVar = b2.a("Your integrated CMP might not be Google-certified. " + ("SharedPreferences value for key " + a2 + " is " + e2 + ".") + "\n\nIf you use Google AdMob or Google Ad Manager, make sure that the integrated CMP is included in the list of Google-certified CMPs at: https://support.google.com/admob/answer/13554116").a(R.drawable.applovin_ic_warning).b(i0.a(R.color.applovin_sdk_warningColor, this)).a(true);
        }
        bVar.d(a2);
        bVar.c(e2 != null ? e2.toString() : "No value set");
        bVar.c(e2 != null ? -16777216 : -65536);
        return bVar.a();
    }

    /* access modifiers changed from: private */
    public List c() {
        ArrayList arrayList = new ArrayList(d.values().length);
        Integer g2 = this.a.r0().g();
        String j = this.a.r0().j();
        String c2 = this.a.r0().c();
        arrayList.add(a(n4.u.a(), g2));
        arrayList.add(a(n4.v.a(), j, !p6.b(j)));
        arrayList.add(a(n4.w.a(), c2, false));
        return arrayList;
    }

    private void a(n6 n6Var, List list) {
        if (n6Var.d() != null) {
            Iterator it2 = list.iterator();
            while (it2.hasNext()) {
                if (n6Var.d().equals(((n6) it2.next()).d())) {
                    return;
                }
            }
        }
        list.add(n6Var);
    }

    /* access modifiers changed from: private */
    public List a() {
        String str;
        ArrayList arrayList = new ArrayList(c.values().length);
        int size = this.f.size() + this.e.size();
        arrayList.add(b());
        arrayList.add(a(n4.t.a(), this.a.r0().f()));
        arrayList.add(j2.a(j2.c.DETAIL).d("To check which networks are missing from your CMP, first make sure that you have granted consent to all networks through your CMP flow. Then add the following networks to your CMP network list.").a());
        j2.b d2 = j2.a(j2.c.RIGHT_DETAIL).d("Configured CMP Networks");
        if (size > 0) {
            str = OooOOO0.SJowARcXwM("Missing ", size, " network(s)");
        } else {
            str = "";
        }
        arrayList.add(d2.c(str).c(size > 0 ? -65536 : -16777216).a((Context) this).a(true).a());
        return arrayList;
    }

    private j2 a(String str, Integer num) {
        return j2.a(j2.c.RIGHT_DETAIL).d(str).c(num != null ? num.toString() : "No value set").c(num != null ? -16777216 : -65536).a();
    }

    private j2 a(String str, String str2, boolean z) {
        boolean isValidString = StringUtils.isValidString(str2);
        if (isValidString && str2.length() > 35) {
            str2 = str2.substring(0, 35) + "...";
        }
        j2.b d2 = j2.a(j2.c.DETAIL).d(str);
        if (!isValidString) {
            str2 = "No value set";
        }
        j2.b a2 = d2.c(str2).c(z ? -65536 : -16777216).a(isValidString);
        if (isValidString) {
            a2.a((Context) this);
        }
        return a2.a();
    }
}
