package com.applovin.impl;

import android.app.Activity;
import android.content.Context;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.view.View;
import android.widget.Button;
import android.widget.TextView;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.R;
import com.facebook.cWbN6pumKk;

public abstract class j1 extends Activity {
    private l1 a;

    /* renamed from: b  reason: collision with root package name */
    private k f3329b;
    private TextView c;
    private Button d;

    private void b() {
        n2 n2Var = new n2();
        n2Var.a(this.f3329b.z().a(this.a));
        String b2 = this.f3329b.z().b(this.a.a());
        if (b2 != null) {
            n2Var.a("\nBid Response Preview:\n");
            n2Var.a(b2);
        }
        TextView textView = (TextView) findViewById(R.id.email_report_tv);
        this.c = textView;
        textView.setText(n2Var.toString());
        this.c.setTextColor(-16777216);
    }

    public void a(l1 l1Var, k kVar) {
        this.a = l1Var;
        this.f3329b = kVar;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        if (!a()) {
            finish();
            return;
        }
        setTitle(this.a.c() + " - " + this.a.d());
        setContentView(R.layout.creative_debugger_displayed_ad_detail_activity);
        b();
        r7.a(findViewById(16908290), this.f3329b);
        Button button = (Button) findViewById(R.id.report_ad_button);
        this.d = button;
        button.setOnClickListener(new cWbN6pumKk(this, 5));
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.creative_debugger_displayed_ad_activity_menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (!a()) {
            finish();
            return false;
        } else if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        } else {
            this.f3329b.z().a(this.a, (Context) this, false);
            return true;
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        this.f3329b.z().a(this.a, (Context) this, true);
    }

    private boolean a() {
        return (this.a == null || this.f3329b == null) ? false : true;
    }
}
