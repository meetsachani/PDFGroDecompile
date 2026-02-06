package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannedString;
import android.widget.ListView;
import com.applovin.communicator.AppLovinCommunicatorMessage;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.sdk.R;
import com.facebook.login.BsUTWEAMAI;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class q6 extends d3 {
    /* access modifiers changed from: private */
    public k a;

    /* renamed from: b  reason: collision with root package name */
    private List f3451b;
    private List c;
    private k2 d;
    /* access modifiers changed from: private */
    public List e;
    /* access modifiers changed from: private */
    public List f;
    private ListView g;

    public class a extends k2 {
        public a(Context context) {
            super(context);
        }

        public j2 a() {
            return new j2.b(j2.c.SECTION_CENTERED).d("Select a network to load ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        public int b() {
            return c.COUNT.ordinal();
        }

        public List c(int i) {
            return i == c.BIDDERS.ordinal() ? q6.this.e : q6.this.f;
        }

        public int d(int i) {
            return i == c.BIDDERS.ordinal() ? q6.this.e.size() : q6.this.f.size();
        }

        public j2 e(int i) {
            return i == c.BIDDERS.ordinal() ? new j4("BIDDERS") : new j4("WATERFALL");
        }
    }

    public class b extends o3 {
        final /* synthetic */ m2 p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public b(v2 v2Var, Context context, m2 m2Var) {
            super(v2Var, context);
            this.p = m2Var;
        }

        public int d() {
            if (q6.this.a.s0().b() == null || !q6.this.a.s0().b().equals(this.p.b())) {
                return 0;
            }
            return R.drawable.applovin_ic_check_mark_borderless;
        }

        public int e() {
            if (q6.this.a.s0().b() == null || !q6.this.a.s0().b().equals(this.p.b())) {
                return super.e();
            }
            return -16776961;
        }

        public SpannedString k() {
            return StringUtils.createSpannedString(this.p.a(), o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public enum c {
        BIDDERS,
        WATERFALL,
        COUNT
    }

    public q6() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<m2> list, List<m2> list2, k kVar) {
        this.a = kVar;
        this.f3451b = list;
        this.c = list2;
        this.e = a((List) list);
        this.f = a((List) list2);
        a aVar = new a(this);
        this.d = aVar;
        aVar.a((k2.a) new BsUTWEAMAI(11, this, kVar));
        this.d.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Live Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.g = listView;
        listView.setAdapter(this.d);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.e = a(this.f3451b);
        this.f = a(this.c);
        this.d.c();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(k kVar, d2 d2Var, j2 j2Var) {
        List b2 = a(d2Var).b();
        if (b2.equals(kVar.s0().b())) {
            kVar.s0().a((List) null);
        } else {
            kVar.s0().a(b2);
        }
        this.d.notifyDataSetChanged();
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            m2 m2Var = (m2) it2.next();
            arrayList.add(new b(m2Var.d(), this, m2Var));
        }
        return arrayList;
    }

    private m2 a(d2 d2Var) {
        if (d2Var.b() == c.BIDDERS.ordinal()) {
            return (m2) this.f3451b.get(d2Var.a());
        }
        return (m2) this.c.get(d2Var.a());
    }
}
