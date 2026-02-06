package com.applovin.impl;

import android.content.Intent;
import android.os.Bundle;
import android.view.Menu;
import android.view.MenuItem;
import android.widget.TextView;
import com.applovin.impl.sdk.k;
import com.applovin.sdk.R;

public abstract class o6 extends d3 {
    private k a;

    /* renamed from: b  reason: collision with root package name */
    private String f3419b;
    private String c;

    private void a() {
        Intent intent = new Intent("android.intent.action.SEND");
        intent.setType("text/plain");
        intent.putExtra("android.intent.extra.TEXT", this.c);
        intent.putExtra("android.intent.extra.TITLE", this.f3419b);
        intent.putExtra("android.intent.extra.SUBJECT", this.f3419b);
        startActivity(Intent.createChooser(intent, (CharSequence) null));
    }

    public k getSdk() {
        return this.a;
    }

    public void initialize(String str, String str2, k kVar) {
        this.a = kVar;
        this.f3419b = str;
        this.c = str2;
    }

    public void onCreate(Bundle bundle) {
        super.onCreate(bundle);
        setContentView(R.layout.mediation_debugger_text_view_activity);
        setTitle(this.f3419b);
        ((TextView) findViewById(R.id.textView)).setText(this.c);
    }

    public boolean onCreateOptionsMenu(Menu menu) {
        getMenuInflater().inflate(R.menu.mediation_debugger_activity_menu, menu);
        return true;
    }

    public boolean onOptionsItemSelected(MenuItem menuItem) {
        if (R.id.action_share != menuItem.getItemId()) {
            return super.onOptionsItemSelected(menuItem);
        }
        a();
        return true;
    }
}
