package com.applovin.impl;

import android.content.Context;
import android.content.Intent;
import android.database.DataSetObserver;
import android.os.Bundle;
import android.text.TextUtils;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.FrameLayout;
import android.widget.ListView;
import com.applovin.impl.d;
import com.applovin.impl.e3;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.utils.StringUtils;
import com.applovin.mediation.MaxDebuggerAdUnitsListActivity;
import com.applovin.mediation.MaxDebuggerDetailActivity;
import com.applovin.mediation.MaxDebuggerTcfConsentStatusesListActivity;
import com.applovin.mediation.MaxDebuggerTcfInfoListActivity;
import com.applovin.mediation.MaxDebuggerTestLiveNetworkActivity;
import com.applovin.mediation.MaxDebuggerTestModeNetworkActivity;
import com.applovin.mediation.MaxDebuggerUnifiedFlowActivity;
import com.applovin.sdk.R;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;

public abstract class c3 extends d3 {
    /* access modifiers changed from: private */
    public e3 a;

    /* renamed from: b  reason: collision with root package name */
    private DataSetObserver f3286b;
    private FrameLayout c;
    private ListView d;
    private a e;

    public class a extends DataSetObserver {
        public a() {
        }

        public void onChanged() {
            c3.this.a();
            c3 c3Var = c3.this;
            c3Var.b((Context) c3Var);
        }
    }

    public class b implements k2.a {
        final /* synthetic */ c a;

        public class a implements d.b {
            public a() {
            }

            public void a(MaxDebuggerUnifiedFlowActivity maxDebuggerUnifiedFlowActivity) {
                maxDebuggerUnifiedFlowActivity.initialize(c3.this.a.t());
            }
        }

        /* renamed from: com.applovin.impl.c3$b$b  reason: collision with other inner class name */
        public class C0008b implements d.b {
            public C0008b() {
            }

            public void a(MaxDebuggerTcfInfoListActivity maxDebuggerTcfInfoListActivity) {
                maxDebuggerTcfInfoListActivity.initialize(c3.this.a.d(), c3.this.a.t());
            }
        }

        public class c implements d.b {
            public c() {
            }

            public void a(MaxDebuggerTcfConsentStatusesListActivity maxDebuggerTcfConsentStatusesListActivity) {
                maxDebuggerTcfConsentStatusesListActivity.initialize(c3.this.a.d(), c3.this.a.t());
            }
        }

        public class d implements d.b {
            public d() {
            }

            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.a.f(), false, c3.this.a.t());
            }
        }

        public class e implements d.b {
            public e() {
            }

            public void a(MaxDebuggerTestLiveNetworkActivity maxDebuggerTestLiveNetworkActivity) {
                maxDebuggerTestLiveNetworkActivity.initialize(c3.this.a.k(), c3.this.a.w(), c3.this.a.t());
            }
        }

        public class f implements d.b {
            public f() {
            }

            public void a(MaxDebuggerTestModeNetworkActivity maxDebuggerTestModeNetworkActivity) {
                maxDebuggerTestModeNetworkActivity.initialize(c3.this.a.v(), c3.this.a.t());
            }
        }

        public class g implements d.b {
            public g() {
            }

            public void a(MaxDebuggerAdUnitsListActivity maxDebuggerAdUnitsListActivity) {
                maxDebuggerAdUnitsListActivity.initialize(c3.this.a.o(), true, c3.this.a.t());
            }
        }

        public class h implements d.b {
            final /* synthetic */ j2 a;

            public h(j2 j2Var) {
                this.a = j2Var;
            }

            public void a(MaxDebuggerDetailActivity maxDebuggerDetailActivity) {
                maxDebuggerDetailActivity.initialize(((o3) this.a).r());
            }
        }

        public b(c cVar) {
            this.a = cVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            int b2 = d2Var.b();
            if (b2 == e3.e.APP_INFO.ordinal()) {
                a7.a(j2Var.c(), j2Var.b(), (Context) c3.this);
            } else if (b2 == e3.e.MAX.ordinal()) {
                if (c3.this.a.a(j2Var)) {
                    d.a(c3.this, MaxDebuggerUnifiedFlowActivity.class, this.a, new a());
                    return;
                }
                a7.a(j2Var.c(), j2Var.b(), (Context) c3.this);
            } else if (b2 == e3.e.PRIVACY.ordinal()) {
                if (d2Var.a() == e3.d.CMP.ordinal()) {
                    if (StringUtils.isValidString(c3.this.a.t().r0().j())) {
                        d.a(c3.this, MaxDebuggerTcfInfoListActivity.class, this.a, new C0008b());
                        return;
                    }
                    a7.a(j2Var.c(), j2Var.b(), (Context) c3.this);
                } else if (d2Var.a() == e3.d.NETWORK_CONSENT_STATUSES.ordinal()) {
                    d.a(c3.this, MaxDebuggerTcfConsentStatusesListActivity.class, this.a, new c());
                }
            } else if (b2 == e3.e.ADS.ordinal()) {
                Class<MaxDebuggerAdUnitsListActivity> cls = MaxDebuggerAdUnitsListActivity.class;
                if (d2Var.a() == e3.b.AD_UNITS.ordinal()) {
                    if (c3.this.a.f().size() > 0) {
                        d.a(c3.this, cls, this.a, new d());
                    } else {
                        a7.a("No live ad units", "Please setup or enable your MAX ad units on https://applovin.com.", (Context) c3.this);
                    }
                } else if (d2Var.a() == e3.b.SELECT_LIVE_NETWORKS.ordinal()) {
                    if (c3.this.a.k().size() <= 0 && c3.this.a.w().size() <= 0) {
                        a7.a("Complete Integrations", "Please complete integrations in order to access this.", (Context) c3.this);
                    } else if (c3.this.a.t().s0().c()) {
                        a7.a("Restart Required", j2Var.b(), (Context) c3.this);
                    } else {
                        d.a(c3.this, MaxDebuggerTestLiveNetworkActivity.class, this.a, new e());
                    }
                } else if (d2Var.a() == e3.b.SELECT_TEST_MODE_NETWORKS.ordinal()) {
                    if (!c3.this.a.t().s0().c()) {
                        c3.this.getSdk().s0().a();
                        a7.a("Restart Required", j2Var.b(), (Context) c3.this);
                    } else if (c3.this.a.v().size() > 0) {
                        d.a(c3.this, MaxDebuggerTestModeNetworkActivity.class, this.a, new f());
                    } else {
                        a7.a("Complete Integrations", "Please complete integrations in order to access this.", (Context) c3.this);
                    }
                } else if (d2Var.a() == e3.b.INITIALIZATION_AD_UNITS.ordinal()) {
                    d.a(c3.this, cls, this.a, new g());
                }
            } else if ((b2 == e3.e.MICRO_SDK_PARTNER_NETWORKS.ordinal() || b2 == e3.e.INCOMPLETE_NETWORKS.ordinal() || b2 == e3.e.COMPLETED_NETWORKS.ordinal()) && (j2Var instanceof o3)) {
                d.a(c3.this, MaxDebuggerDetailActivity.class, this.a, new h(j2Var));
            }
        }
    }

    private void c() {
        a();
        a aVar = new a(this, 50, 16842874);
        this.e = aVar;
        aVar.setColor(-3355444);
        this.c.addView(this.e, new FrameLayout.LayoutParams(-1, -1, 17));
        this.c.bringChildToFront(this.e);
        this.e.a();
    }

    public k getSdk() {
        e3 e3Var = this.a;
        if (e3Var != null) {
            return e3Var.t();
        }
        return null;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Mediation Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.c = (FrameLayout) findViewById(16908290);
        ListView listView = (ListView) findViewById(R.id.listView);
        this.d = listView;
        listView.setAdapter(this.a);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    public void onDestroy() {
        super.onDestroy();
        e3 e3Var = this.a;
        if (e3Var != null) {
            e3Var.unregisterDataSetObserver(this.f3286b);
            this.a.a((k2.a) null);
        }
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        b();
        return true;
    }

    public void onStart() {
        super.onStart();
        e3 e3Var = this.a;
        if (e3Var != null && !e3Var.y()) {
            c();
        }
    }

    public void setListAdapter(e3 e3Var, c cVar) {
        DataSetObserver dataSetObserver;
        e3 e3Var2 = this.a;
        if (!(e3Var2 == null || (dataSetObserver = this.f3286b) == null)) {
            e3Var2.unregisterDataSetObserver(dataSetObserver);
        }
        this.a = e3Var;
        this.f3286b = new a();
        b((Context) this);
        this.a.registerDataSetObserver(this.f3286b);
        this.a.a((k2.a) new b(cVar));
    }

    private void b() {
        e3 e3Var = this.a;
        if (e3Var != null) {
            String p = e3Var.p();
            if (!TextUtils.isEmpty(p)) {
                Intent intent = new Intent("android.intent.action.SEND");
                intent.setType("text/plain");
                intent.putExtra("android.intent.extra.TEXT", p);
                intent.putExtra("android.intent.extra.TITLE", "Mediation Debugger logs");
                intent.putExtra("android.intent.extra.SUBJECT", "MAX Mediation Debugger logs");
                startActivity(Intent.createChooser(intent, (CharSequence) null));
            }
        }
    }

    /* access modifiers changed from: private */
    public void a() {
        a aVar = this.e;
        if (aVar != null) {
            aVar.b();
            this.c.removeView(this.e);
            this.e = null;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(Context context) {
        a7.a(this.a.i(), this.a.h(), context);
    }

    /* access modifiers changed from: private */
    public void b(Context context) {
        if (StringUtils.isValidString(this.a.h()) && !this.a.x()) {
            this.a.b(true);
            runOnUiThread(new C3406SJowARcXwM(0, this, context));
        }
    }
}
