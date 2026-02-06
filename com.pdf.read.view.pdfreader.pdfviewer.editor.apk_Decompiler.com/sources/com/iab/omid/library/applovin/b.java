package com.iab.omid.library.applovin;

import android.content.Context;
import com.iab.omid.library.applovin.internal.a;
import com.iab.omid.library.applovin.internal.i;
import com.iab.omid.library.applovin.internal.j;
import com.iab.omid.library.applovin.utils.c;
import com.iab.omid.library.applovin.utils.e;
import com.iab.omid.library.applovin.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object) context, "Application Context cannot be null");
    }

    public String a() {
        return "1.5.3-Applovin";
    }

    public void c() {
        g.a();
        a.a().d();
    }

    public void a(Context context) {
        b(context);
        if (!b()) {
            a(true);
            i.c().a(context);
            com.iab.omid.library.applovin.internal.b.g().a(context);
            com.iab.omid.library.applovin.utils.a.a(context);
            c.a(context);
            e.a(context);
            com.iab.omid.library.applovin.internal.g.b().a(context);
            a.a().a(context);
            j.b().a(context);
        }
    }

    public boolean b() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
