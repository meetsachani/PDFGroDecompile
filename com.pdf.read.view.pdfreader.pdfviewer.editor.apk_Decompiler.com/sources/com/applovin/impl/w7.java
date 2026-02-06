package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.j2;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;

public abstract class w7 extends d3 {
    private String a;

    /* renamed from: b  reason: collision with root package name */
    private k f3571b;
    private k2 c;

    public class a extends k2 {
        final /* synthetic */ List e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.e = list;
        }

        public j2 a() {
            return new j2.b(j2.c.SECTION_CENTERED).d("A plus in front of each segment indicates inclusion and a minus indicates exclusion. The comma in comma-separated values functions as an ∨ (or) operator, and a new row functions as an ∧ (and) operator.").a();
        }

        public int b() {
            return 1;
        }

        public List c(int i) {
            return this.e;
        }

        public int d(int i) {
            return this.e.size();
        }

        public j2 e(int i) {
            return new j4("SEGMENT TARGETING");
        }
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            arrayList.add(j2.a(j2.c.DETAIL).d((String) it2.next()).a());
        }
        return arrayList;
    }

    public k getSdk() {
        return this.f3571b;
    }

    public void initialize(String str, List<String> list, k kVar) {
        this.a = str;
        this.f3571b = kVar;
        a aVar = new a(this, a(list));
        this.c = aVar;
        aVar.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle(this.a);
        ((ListView) findViewById(R.id.listView)).setAdapter(this.c);
    }
}
