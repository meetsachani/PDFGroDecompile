package com.iab.omid.library.applovin.internal;

import android.content.Context;
import androidx.annotation.NonNull;
import com.iab.omid.library.applovin.internal.d;
import com.iab.omid.library.applovin.utils.f;
import java.util.Date;

public class a implements d.a {
    private static a f = new a(new d());
    protected f a = new f();

    /* renamed from: b  reason: collision with root package name */
    private Date f4163b;
    private boolean c;
    private d d;
    private boolean e;

    private a(d dVar) {
        this.d = dVar;
    }

    public static a a() {
        return f;
    }

    private void c() {
        if (this.c && this.f4163b != null) {
            for (com.iab.omid.library.applovin.adsession.a d2 : c.c().a()) {
                d2.d().a(b());
            }
        }
    }

    public Date b() {
        Date date = this.f4163b;
        if (date != null) {
            return (Date) date.clone();
        }
        return null;
    }

    public void d() {
        Date a2 = this.a.a();
        Date date = this.f4163b;
        if (date == null || a2.after(date)) {
            this.f4163b = a2;
            c();
        }
    }

    public void a(@NonNull Context context) {
        if (!this.c) {
            this.d.a(context);
            this.d.a((d.a) this);
            this.d.e();
            this.e = this.d.c();
            this.c = true;
        }
    }

    public void a(boolean z) {
        if (!this.e && z) {
            d();
        }
        this.e = z;
    }
}
