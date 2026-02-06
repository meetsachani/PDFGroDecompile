package com.iab.omid.library.bytedance2;

import android.content.Context;
import com.iab.omid.library.bytedance2.internal.a;
import com.iab.omid.library.bytedance2.internal.i;
import com.iab.omid.library.bytedance2.utils.c;
import com.iab.omid.library.bytedance2.utils.e;
import com.iab.omid.library.bytedance2.utils.g;

public class b {
    private boolean a;

    private void b(Context context) {
        g.a((Object) context, "Application Context cannot be null");
    }

    public String a() {
        return "1.4.12-Bytedance2";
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
            com.iab.omid.library.bytedance2.internal.b.g().a(context);
            com.iab.omid.library.bytedance2.utils.a.a(context);
            c.a(context);
            e.a(context);
            com.iab.omid.library.bytedance2.internal.g.b().a(context);
            a.a().a(context);
        }
    }

    public boolean b() {
        return this.a;
    }

    public void a(boolean z) {
        this.a = z;
    }
}
