package com.iab.omid.library.mmadbridge;

import android.content.Context;
import com.iab.omid.library.mmadbridge.internal.a;
import com.iab.omid.library.mmadbridge.internal.i;
import com.iab.omid.library.mmadbridge.internal.j;
import com.iab.omid.library.mmadbridge.utils.c;
import com.iab.omid.library.mmadbridge.utils.e;
import com.iab.omid.library.mmadbridge.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object) context, "Application Context cannot be null");
    }

    public String a() {
        return "1.4.13-Mmadbridge";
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
            com.iab.omid.library.mmadbridge.internal.b.g().a(context);
            com.iab.omid.library.mmadbridge.utils.a.a(context);
            c.a(context);
            e.a(context);
            com.iab.omid.library.mmadbridge.internal.g.b().a(context);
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
