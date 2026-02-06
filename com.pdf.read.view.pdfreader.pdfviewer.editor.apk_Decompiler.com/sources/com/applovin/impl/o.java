package com.applovin.impl;

import android.content.Context;
import android.os.Bundle;
import android.widget.ListView;
import com.applovin.impl.j2;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitDetailActivity;
import com.applovin.mediation.MaxDebuggerWaterfallSegmentsActivity;
import com.applovin.sdk.R;
import com.grow.pdfpro.photopick.internal.entity.Album;
import java.util.ArrayList;
import java.util.List;
import oOOO0O0O.o00o0000.OyIbF7L6XB;
import oOOO0O0O.o00ooOO.C3386OooOO0o;

public abstract class o extends d3 {
    private m a;

    /* renamed from: b  reason: collision with root package name */
    private k f3414b;
    private k2 c;

    public class a extends k2 {
        final /* synthetic */ m e;

        /* JADX INFO: super call moved to the top of the method (can break code semantics) */
        public a(Context context, m mVar) {
            super(context);
            this.e = mVar;
        }

        public int b() {
            return this.e.g().size();
        }

        public List c(int i) {
            ArrayList arrayList = new ArrayList();
            n nVar = (n) this.e.g().get(i);
            arrayList.add(o.this.c(nVar.c()));
            if (nVar.b() != null) {
                arrayList.add(o.this.a("AB Test Experiment Name", nVar.b()));
            }
            x7 d = nVar.d();
            o oVar = o.this;
            arrayList.add(oVar.a("Device ID Targeting", oVar.a(d.a())));
            o oVar2 = o.this;
            arrayList.add(oVar2.a("Device Type Targeting", oVar2.b(d.b())));
            if (d.c() != null) {
                arrayList.add(o.this.a(d.c()));
            }
            return arrayList;
        }

        public int d(int i) {
            n nVar = (n) this.e.g().get(i);
            int i2 = 0;
            int i3 = nVar.b() != null ? 1 : 0;
            if (nVar.d().c() != null) {
                i2 = 1;
            }
            return i3 + 3 + i2;
        }

        public j2 e(int i) {
            return i == b.TARGETED_WATERFALL.ordinal() ? new j4("TARGETED WATERFALL FOR CURRENT DEVICE") : i == b.OTHER_WATERFALLS.ordinal() ? new j4("OTHER WATERFALLS") : new j4("");
        }
    }

    public enum b {
        TARGETED_WATERFALL,
        OTHER_WATERFALLS
    }

    public k getSdk() {
        return this.f3414b;
    }

    public void initialize(m mVar, k kVar) {
        this.a = mVar;
        this.f3414b = kVar;
        a aVar = new a(this, mVar);
        this.c = aVar;
        aVar.a((k2.a) new OyIbF7L6XB(this, 1, kVar, mVar));
        this.c.notifyDataSetChanged();
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_list_view);
        setTitle(this.a.d());
        ListView listView = (ListView) findViewById(R.id.listView);
        listView.setAdapter(this.c);
        listView.setDividerHeight(0);
    }

    public void onDestroy() {
        super.onDestroy();
        k2 k2Var = this.c;
        if (k2Var != null) {
            k2Var.a((k2.a) null);
        }
    }

    /* access modifiers changed from: private */
    public String b(String str) {
        if (str.equals("phone")) {
            return "Phones";
        }
        if (str.equals("tablet")) {
            return "Tablets";
        }
        return Album.ALBUM_NAME_ALL;
    }

    /* access modifiers changed from: private */
    public j2 c(String str) {
        return j2.a(j2.c.RIGHT_DETAIL).b(StringUtils.createSpannedString(str, -16777216, 18, 1)).a((Context) this).a(true).a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(k kVar, m mVar, d2 d2Var, j2 j2Var) {
        if (d2Var.a() == 0) {
            d.a(this, MaxDebuggerAdUnitDetailActivity.class, kVar.e(), new C3386OooOO0o(mVar, d2Var, kVar, 0));
            return;
        }
        d.a(this, MaxDebuggerWaterfallSegmentsActivity.class, kVar.e(), new C3386OooOO0o(mVar, d2Var, kVar, 1));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(m mVar, d2 d2Var, k kVar, MaxDebuggerWaterfallSegmentsActivity maxDebuggerWaterfallSegmentsActivity) {
        n nVar = (n) mVar.g().get(d2Var.b());
        maxDebuggerWaterfallSegmentsActivity.initialize(nVar.c(), nVar.d().c(), kVar);
    }

    /* access modifiers changed from: private */
    public j2 a(String str, String str2) {
        return j2.a(j2.c.RIGHT_DETAIL).d(str).c(str2).a();
    }

    /* access modifiers changed from: private */
    public j2 a(List list) {
        j2.b d = j2.a(j2.c.DETAIL).d("Segment Targeting");
        return d.a(StringUtils.createSpannedString(list.size() + " segment group(s)", -7829368, 14)).a((Context) this).a(true).a();
    }

    /* access modifiers changed from: private */
    public String a(String str) {
        if (str.equals("idfa")) {
            return "IDFA Only";
        }
        if (str.equals("dnt")) {
            return "No IDFA Only";
        }
        return Album.ALBUM_NAME_ALL;
    }
}
