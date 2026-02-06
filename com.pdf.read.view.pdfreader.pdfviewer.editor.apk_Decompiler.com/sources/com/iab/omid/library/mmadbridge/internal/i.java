package com.iab.omid.library.mmadbridge.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.mmadbridge.adsession.a;
import com.iab.omid.library.mmadbridge.devicevolume.b;
import com.iab.omid.library.mmadbridge.devicevolume.c;
import com.iab.omid.library.mmadbridge.devicevolume.e;
import com.iab.omid.library.mmadbridge.internal.d;
import com.iab.omid.library.mmadbridge.walking.TreeWalker;

public class i implements d.a, c {
    private static i f;
    private float a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final e f4273b;
    private final b c;
    private com.iab.omid.library.mmadbridge.devicevolume.d d;
    private c e;

    public i(e eVar, b bVar) {
        this.f4273b = eVar;
        this.c = bVar;
    }

    private c a() {
        if (this.e == null) {
            this.e = c.c();
        }
        return this.e;
    }

    public static i c() {
        if (f == null) {
            f = new i(new e(), new b());
        }
        return f;
    }

    public float b() {
        return this.a;
    }

    public void d() {
        b.g().a((d.a) this);
        b.g().e();
        TreeWalker.getInstance().h();
        this.d.c();
    }

    public void e() {
        TreeWalker.getInstance().j();
        b.g().f();
        this.d.d();
    }

    public void a(float f2) {
        this.a = f2;
        for (a adSessionStatePublisher : a().a()) {
            adSessionStatePublisher.getAdSessionStatePublisher().a(f2);
        }
    }

    public void a(Context context) {
        this.d = this.f4273b.a(new Handler(), context, this.c.a(), this);
    }

    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
