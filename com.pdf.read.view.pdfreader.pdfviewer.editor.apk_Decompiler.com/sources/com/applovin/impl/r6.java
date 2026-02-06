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
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class r6 extends d3 {
    /* access modifiers changed from: private */
    public k a;

    /* renamed from: b  reason: collision with root package name */
    private List f3462b;
    /* access modifiers changed from: private */
    public k2 c;
    /* access modifiers changed from: private */
    public List d;
    private ListView e;

    public class a extends k2 {
        final /* synthetic */ List e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.e = list;
        }

        public j2 a() {
            return new j2.b(j2.c.SECTION_CENTERED).d("Select a network to load test ads using your MAX ad unit configuration. Once enabled, this functionality will reset on the next app session.").a();
        }

        public int b() {
            return 1;
        }

        public List c(int i) {
            return r6.this.d;
        }

        public int d(int i) {
            return this.e.size();
        }

        public j2 e(int i) {
            return new j4("TEST MODE NETWORKS");
        }
    }

    public class b implements k2.a {
        final /* synthetic */ List a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ k f3463b;

        public b(List list, k kVar) {
            this.a = list;
            this.f3463b = kVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            List u = ((v2) this.a.get(d2Var.a())).u();
            if (u.equals(this.f3463b.s0().b())) {
                this.f3463b.s0().a((List) null);
            } else {
                this.f3463b.s0().a(u);
            }
            r6.this.c.notifyDataSetChanged();
        }
    }

    public class c extends o3 {
        final /* synthetic */ v2 p;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public c(v2 v2Var, Context context, v2 v2Var2) {
            super(v2Var, context);
            this.p = v2Var2;
        }

        public int d() {
            if (this.p.u().equals(r6.this.a.s0().b())) {
                return R.drawable.applovin_ic_check_mark_borderless;
            }
            return 0;
        }

        public int e() {
            if (this.p.u().equals(r6.this.a.s0().b())) {
                return -16776961;
            }
            return super.e();
        }

        public SpannedString k() {
            return StringUtils.createSpannedString(this.p.g(), o() ? -16777216 : -7829368, 18, 1);
        }
    }

    public r6() {
        this.communicatorTopics.add("network_sdk_version_updated");
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<v2> list, k kVar) {
        this.a = kVar;
        this.f3462b = list;
        this.d = a((List) list);
        a aVar = new a(this, list);
        this.c = aVar;
        aVar.a((k2.a) new b(list, kVar));
        this.c.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("Select Test Mode Network");
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.e = listView;
        listView.setAdapter(this.c);
    }

    public void onMessageReceived(AppLovinCommunicatorMessage appLovinCommunicatorMessage) {
        this.d = a(this.f3462b);
        this.c.notifyDataSetChanged();
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            v2 v2Var = (v2) it2.next();
            arrayList.add(new c(v2Var, this, v2Var));
        }
        return arrayList;
    }
}
