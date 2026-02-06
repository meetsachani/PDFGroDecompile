package com.applovin.impl;

import android.app.Activity;
import android.os.Bundle;
import android.view.View;
import android.widget.FrameLayout;
import android.widget.ListView;
import android.widget.TextView;
import com.applovin.creative.MaxCreativeDebuggerDisplayedAdActivity;
import com.applovin.impl.d;
import com.applovin.impl.k2;
import com.applovin.impl.sdk.k;
import com.applovin.impl.y0;
import com.applovin.sdk.R;

public abstract class x0 extends Activity {
    /* access modifiers changed from: private */
    public y0 a;

    /* renamed from: b  reason: collision with root package name */
    private FrameLayout f3573b;
    private ListView c;

    public class a implements k2.a {
        final /* synthetic */ c a;

        /* renamed from: com.applovin.impl.x0$a$a  reason: collision with other inner class name */
        public class C0024a implements d.b {
            final /* synthetic */ d2 a;

            public C0024a(d2 d2Var) {
                this.a = d2Var;
            }

            public void a(MaxCreativeDebuggerDisplayedAdActivity maxCreativeDebuggerDisplayedAdActivity) {
                maxCreativeDebuggerDisplayedAdActivity.a((l1) x0.this.a.d().get(this.a.a()), x0.this.a.e());
            }
        }

        public a(c cVar) {
            this.a = cVar;
        }

        public void a(d2 d2Var, j2 j2Var) {
            if (d2Var.b() == y0.a.RECENT_ADS.ordinal()) {
                d.a(x0.this, MaxCreativeDebuggerDisplayedAdActivity.class, this.a, new C0024a(d2Var));
            }
        }
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setTitle("MAX Creative Debugger");
        setContentView(R.layout.mediation_debugger_list_view);
        this.f3573b = (FrameLayout) findViewById(16908290);
        this.c = (ListView) findViewById(R.id.listView);
        r7.a((View) this.f3573b, k.C0);
    }

    public void onDestroy() {
        super.onDestroy();
        y0 y0Var = this.a;
        if (y0Var != null) {
            y0Var.a((k2.a) null);
            this.a.g();
        }
    }

    public void onStart() {
        super.onStart();
        y0 y0Var = this.a;
        if (y0Var == null) {
            finish();
            return;
        }
        this.c.setAdapter(y0Var);
        y0 y0Var2 = this.a;
        if (y0Var2 == null || y0Var2.e().z().g()) {
            y0 y0Var3 = this.a;
            if (y0Var3 != null && y0Var3.f()) {
                a(R.string.applovin_creative_debugger_no_ads_text);
                return;
            }
            return;
        }
        a(R.string.applovin_creative_debugger_disabled_text);
    }

    public void a(y0 y0Var, c cVar) {
        this.a = y0Var;
        y0Var.a((k2.a) new a(cVar));
    }

    private void a(int i) {
        TextView textView = new TextView(this);
        textView.setGravity(17);
        textView.setTextSize(18.0f);
        textView.setText(i);
        this.f3573b.addView(textView, new FrameLayout.LayoutParams(-1, -1, 17));
        this.f3573b.bringChildToFront(textView);
    }
}
