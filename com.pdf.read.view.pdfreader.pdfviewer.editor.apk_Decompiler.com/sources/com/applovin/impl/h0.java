package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.n6;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7;

public abstract class h0 extends d3 {
    private k a;

    /* renamed from: b  reason: collision with root package name */
    private k2 f3313b;

    public class a extends k2 {
        final /* synthetic */ List e;
        final /* synthetic */ List f;
        final /* synthetic */ List g;
        final /* synthetic */ List h;
        final /* synthetic */ List i;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, List list, List list2, List list3, List list4, List list5) {
            super(context);
            this.e = list;
            this.f = list2;
            this.g = list3;
            this.h = list4;
            this.i = list5;
        }

        public int b() {
            return c.values().length;
        }

        public List c(int i2) {
            List<n6> list;
            boolean z = true;
            if (i2 == c.MISSING_TC_NETWORKS.ordinal()) {
                list = this.e;
            } else if (i2 == c.MISSING_AC_NETWORKS.ordinal()) {
                list = this.f;
            } else {
                z = false;
                list = i2 == c.LISTED_TC_NETWORKS.ordinal() ? this.g : i2 == c.LISTED_AC_NETWORKS.ordinal() ? this.h : this.i;
            }
            ArrayList arrayList = new ArrayList(list.size());
            for (n6 a : list) {
                arrayList.add(h0.this.a(a, z));
            }
            return arrayList;
        }

        public int d(int i2) {
            return i2 == c.MISSING_TC_NETWORKS.ordinal() ? this.e.size() : i2 == c.MISSING_AC_NETWORKS.ordinal() ? this.f.size() : i2 == c.LISTED_TC_NETWORKS.ordinal() ? this.g.size() : i2 == c.LISTED_AC_NETWORKS.ordinal() ? this.h.size() : this.i.size();
        }

        public j2 e(int i2) {
            return i2 == c.MISSING_TC_NETWORKS.ordinal() ? new j4("MISSING TCF VENDORS (TC STRING)") : i2 == c.MISSING_AC_NETWORKS.ordinal() ? new j4("MISSING ATP NETWORKS (AC STRING)") : i2 == c.LISTED_TC_NETWORKS.ordinal() ? new j4("LISTED TCF VENDORS (TC STRING)") : i2 == c.LISTED_AC_NETWORKS.ordinal() ? new j4("LISTED ATP NETWORKS (AC STRING)") : new j4("NON-CONFIGURABLE NETWORKS");
        }
    }

    public class b implements k2.a {
        public b() {
        }

        public void a(d2 d2Var, j2 j2Var) {
            a7.a(j2Var.c(), j2Var.b(), (Context) h0.this);
        }
    }

    public enum c {
        MISSING_TC_NETWORKS,
        MISSING_AC_NETWORKS,
        LISTED_TC_NETWORKS,
        LISTED_AC_NETWORKS,
        OTHER_NETWORKS
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<n6> list, List<n6> list2, List<n6> list3, List<n6> list4, List<n6> list5, k kVar) {
        this.a = kVar;
        a aVar = new a(this, list, list2, list3, list4, list5);
        this.f3313b = aVar;
        aVar.a((k2.a) new b());
        this.f3313b.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Configured CMP Networks");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.f3313b);
    }

    /* access modifiers changed from: private */
    public j2 a(n6 n6Var, boolean z) {
        j2.b a2 = j2.a();
        boolean b2 = this.a.r0().b();
        n6.a f = n6Var.f();
        n6.a aVar = n6.a.TCF_VENDOR;
        if (f == aVar || (n6Var.f() == n6.a.ATP_NETWORK && b2)) {
            String c2 = n6Var.c();
            String str = n6Var.f() == aVar ? "IAB Vendor ID: " : "Google ATP ID: ";
            j2.b b3 = a2.d(c2).d(z ? -65536 : -16777216).b(c2);
            StringBuilder OooOO0O = C2371HISPj7KHQ7.OooOO0O(str);
            OooOO0O.append(n6Var.d());
            b3.a(OooOO0O.toString()).a(true);
        } else {
            a2.d(n6Var.b());
        }
        return a2.a();
    }
}
