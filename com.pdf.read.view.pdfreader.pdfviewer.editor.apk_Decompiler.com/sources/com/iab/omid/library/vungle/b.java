package com.iab.omid.library.vungle;

import android.content.Context;
import com.iab.omid.library.vungle.internal.a;
import com.iab.omid.library.vungle.internal.i;
import com.iab.omid.library.vungle.internal.j;
import com.iab.omid.library.vungle.utils.c;
import com.iab.omid.library.vungle.utils.e;
import com.iab.omid.library.vungle.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object) context, "Application Context cannot be null");
    }

    public String a() {
        return "1.5.3-Vungle";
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
            com.iab.omid.library.vungle.internal.b.g().a(context);
            com.iab.omid.library.vungle.utils.a.a(context);
            c.a(context);
            e.a(context);
            com.iab.omid.library.vungle.internal.g.b().a(context);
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
