package com.iab.omid.library.applovin.internal;

import android.view.View;
import com.iab.omid.library.applovin.adsession.a;

public class b extends d {
    private static b d = new b();

    private b() {
    }

    public static b g() {
        return d;
    }

    public void b(boolean z) {
        for (a d2 : c.c().b()) {
            d2.d().a(z);
        }
    }

    public boolean d() {
        for (a e : c.c().a()) {
            View e2 = e.e();
            if (e2 != null && e2.hasWindowFocus()) {
                return true;
            }
        }
        return false;
    }
}
