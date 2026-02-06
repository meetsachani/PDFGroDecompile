package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.text.SpannableStringBuilder;
import android.text.SpannedString;
import android.widget.ListView;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerAdUnitWaterfallsListActivity;
import com.applovin.sdk.R;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOO.OooOOO0;

public abstract class p extends d3 {
    private k a;

    /* renamed from: b  reason: collision with root package name */
    private k2 f3421b;
    /* access modifiers changed from: private */
    public List c;
    private boolean d;
    private ListView e;

    public class a extends k2 {
        final /* synthetic */ List e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, List list) {
            super(context);
            this.e = list;
        }

        public int b() {
            return 1;
        }

        public List c(int i) {
            return p.this.c;
        }

        public int d(int i) {
            return this.e.size();
        }

        public j2 e(int i) {
            return new j4("");
        }
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(List<m> list, boolean z, k kVar) {
        this.d = z;
        this.a = kVar;
        this.c = a((List) list);
        a aVar = new a(this, list);
        this.f3421b = aVar;
        aVar.a((k2.a) new OyIbF7L6XB(this, 2, list, kVar));
        this.f3421b.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle((this.d ? "Selective Init " : "").concat("Ad Units"));
        setContentView(R.layout.mediation_debugger_list_view);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.e = listView;
        listView.setAdapter(this.f3421b);
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(List list, k kVar, d2 d2Var, j2 j2Var) {
        m mVar = (m) list.get(d2Var.a());
        if (mVar.g().size() == 1) {
            d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new OooOOO0(mVar, kVar, 0));
            return;
        }
        d.a(this, MaxDebuggerAdUnitWaterfallsListActivity.class, kVar.e(), new OooOOO0(mVar, kVar, 1));
    }

    private List a(List list) {
        ArrayList arrayList = new ArrayList(list.size());
        Iterator it2 = list.iterator();
        while (it2.hasNext()) {
            m mVar = (m) it2.next();
            SpannableStringBuilder spannableStringBuilder = new SpannableStringBuilder(StringUtils.createListItemDetailSubSpannedString("ID\t\t\t\t\t\t", -7829368));
            spannableStringBuilder.append(StringUtils.createListItemDetailSpannedString(mVar.c(), -16777216));
            spannableStringBuilder.append(new SpannedString("\n"));
            spannableStringBuilder.append(StringUtils.createListItemDetailSubSpannedString("FORMAT  ", -7829368));
            spannableStringBuilder.append(StringUtils.createListItemDetailSpannedString(mVar.b(), -16777216));
            arrayList.add(j2.a(j2.c.DETAIL).b(StringUtils.createSpannedString(mVar.d(), -16777216, 18, 1)).a(new SpannedString(spannableStringBuilder)).a((Context) this).a(true).a());
        }
        return arrayList;
    }
}
