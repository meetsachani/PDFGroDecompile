package com.artifex.sonui.a;

import android.content.SharedPreferences;
import android.util.Log;
import android.view.View;
import com.artifex.solib.ConfigOptions;
import com.artifex.sonui.ExplorerActivity;
import com.b.a.a.a.g;
import oOOO0O0O.o0O0000o.C3578HISPj7KHQ7;
import oOOO0O0O.o0ooO00o.C6676OooO0o;

public class a {
    private ExplorerActivity a;

    /* renamed from: b  reason: collision with root package name */
    private C3578HISPj7KHQ7 f3770b;
    private boolean c;
    private boolean d;

    private void b(boolean z) {
        this.c = z;
        this.d = z;
        a(this.a, z);
    }

    public void a(int i, Throwable th) {
        Log.d("Billing", "Error");
    }

    public void onClickRestorePurchase(View view) {
        throw null;
    }

    public void onClickSubscribeMonth(View view) {
        throw null;
    }

    public void onClickSubscribeYear(View view) {
        throw null;
    }

    public static void a(ExplorerActivity explorerActivity, boolean z) {
        int ooOO = C6676OooO0o.ooOO("buyProTitle");
        if (explorerActivity.findViewById(ooOO) != null) {
            explorerActivity.findViewById(ooOO).setVisibility(8);
            explorerActivity.findViewById(C6676OooO0o.ooOO("buyProSubtitle")).setVisibility(8);
        }
        int ooOO2 = C6676OooO0o.ooOO("buyProLayout");
        if (explorerActivity.findViewById(ooOO2) != null) {
            explorerActivity.findViewById(ooOO2).setClickable(!z);
        }
        ConfigOptions.a().t(false);
        ConfigOptions.a().u(false);
        ConfigOptions.a().v(false);
        ConfigOptions.a().w(false);
        ConfigOptions.a().x(true);
    }

    private void a(g gVar) {
        boolean z = a(gVar, "test_pro_monthly") || a(gVar, "test_pro_monthly");
        if (this.c != z || this.d != z) {
            a(z);
        }
    }

    public void a(String str, g gVar) {
        if (str.equals("test_pro_monthly") || str.equals("test_pro_monthly")) {
            a(gVar);
        }
    }

    private void a(boolean z) {
        SharedPreferences.Editor edit = this.a.getSharedPreferences("PRO_SETTINGS", 0).edit();
        edit.putBoolean("PRO", z);
        edit.apply();
        b(z);
    }

    private boolean a(g gVar, String str) {
        gVar.getClass();
        return gVar.o0000Oo0.o0000OOO.o0000o0;
    }
}
