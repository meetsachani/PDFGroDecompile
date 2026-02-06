package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.n6;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.List;

public abstract class j6 extends d3 {
    private k a;

    /* renamed from: b  reason: collision with root package name */
    private k2 f3334b;

    public class a extends k2 {
        final /* synthetic */ ArrayList e;
        final /* synthetic */ ArrayList f;
        final /* synthetic */ boolean g;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, ArrayList arrayList, ArrayList arrayList2, boolean z) {
            super(context);
            this.e = arrayList;
            this.f = arrayList2;
            this.g = z;
        }

        public int b() {
            return b.values().length;
        }

        public List c(int i) {
            return i == b.TC_NETWORKS.ordinal() ? this.e : this.f;
        }

        public int d(int i) {
            return i == b.TC_NETWORKS.ordinal() ? this.e.size() : this.f.size();
        }

        public j2 e(int i) {
            if (i == b.TC_NETWORKS.ordinal()) {
                return new j4("TCF VENDORS (TC STRING)");
            }
            return new j4(this.g ? "ATP NETWORKS (AC STRING)" : "APPLOVIN PRIVACY SETTING");
        }
    }

    public enum b {
        TC_NETWORKS,
        AC_NETWORKS
    }

    private j2 a(String str, String str2) {
        return j2.a().d(str).c(str2).a();
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<n6> list, k kVar) {
        this.a = kVar;
        ArrayList arrayList = new ArrayList();
        ArrayList arrayList2 = new ArrayList();
        String a2 = l0.b().a((Context) this);
        boolean b2 = kVar.r0().b();
        if (!b2) {
            arrayList2.add(a("Has User Consent", a2));
        }
        for (n6 next : list) {
            Boolean a3 = next.a();
            if (a3 != null) {
                if (next.f() == n6.a.TCF_VENDOR) {
                    arrayList.add(a(next.b(), String.valueOf(a3)));
                } else if (next.f() == n6.a.ATP_NETWORK) {
                    arrayList2.add(a(next.b(), String.valueOf(a3)));
                }
            } else if (b2 && next.f() == n6.a.ATP_NETWORK) {
                arrayList2.add(a(next.b(), a2));
            }
        }
        a aVar = new a(this, arrayList, arrayList2, b2);
        this.f3334b = aVar;
        aVar.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle("Network Consent Statuses");
        ((ListView) findViewById(R.id.listView)).setAdapter(this.f3334b);
    }
}
