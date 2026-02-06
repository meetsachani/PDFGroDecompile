package com.applovin.impl;

import android.app.Activity;
import android.app.AlertDialog;
import android.content.DialogInterface;
import com.applovin.impl.sdk.k;
import oOOO0O0O.o00ooOO.C3405R7N8DF4OVS;
import oOOO0O0O.o00ooOO.C3408cWbN6pumKk;

public class c2 {
    private final k a;

    /* renamed from: b  reason: collision with root package name */
    private final Activity f3285b;
    private AlertDialog c;
    private a d;

    public interface a {
        void a();

        void b();
    }

    public c2(Activity activity, k kVar) {
        this.a = kVar;
        this.f3285b = activity;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void b(DialogInterface dialogInterface, int i) {
        this.d.a();
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            alertDialog.dismiss();
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void d() {
        this.c = new AlertDialog.Builder(this.f3285b).setTitle((CharSequence) this.a.a(l4.c1)).setMessage((CharSequence) this.a.a(l4.d1)).setCancelable(false).setPositiveButton((CharSequence) this.a.a(l4.f1), new C3405R7N8DF4OVS(this, 0)).setNegativeButton((CharSequence) this.a.a(l4.e1), new C3405R7N8DF4OVS(this, 1)).show();
    }

    public void a(a aVar) {
        this.d = aVar;
    }

    public void e() {
        this.f3285b.runOnUiThread(new C3408cWbN6pumKk(this, 1));
    }

    public void a() {
        this.f3285b.runOnUiThread(new C3408cWbN6pumKk(this, 0));
    }

    public boolean b() {
        AlertDialog alertDialog = this.c;
        if (alertDialog != null) {
            return alertDialog.isShowing();
        }
        return false;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(DialogInterface dialogInterface, int i) {
        this.d.b();
    }
}
