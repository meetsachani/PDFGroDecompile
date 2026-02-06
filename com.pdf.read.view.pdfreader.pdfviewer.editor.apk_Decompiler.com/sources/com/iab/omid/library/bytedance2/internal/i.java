package com.iab.omid.library.bytedance2.internal;

import android.content.Context;
import android.os.Handler;
import com.iab.omid.library.bytedance2.adsession.a;
import com.iab.omid.library.bytedance2.devicevolume.b;
import com.iab.omid.library.bytedance2.devicevolume.c;
import com.iab.omid.library.bytedance2.devicevolume.e;
import com.iab.omid.library.bytedance2.internal.d;
import com.iab.omid.library.bytedance2.walking.TreeWalker;

public class i implements c, d.a {
    private static i f;
    private float a = 0.0f;

    /* renamed from: b  reason: collision with root package name */
    private final e f4196b;
    private final b c;
    private com.iab.omid.library.bytedance2.devicevolume.d d;
    private c e;

    public i(e eVar, b bVar) {
        this.f4196b = eVar;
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
        this.d = this.f4196b.a(new Handler(), context, this.c.a(), this);
    }

    public void a(boolean z) {
        if (z) {
            TreeWalker.getInstance().h();
        } else {
            TreeWalker.getInstance().g();
        }
    }
}
