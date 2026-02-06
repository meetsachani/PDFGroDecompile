package com.squareup.picasso;

import android.graphics.Bitmap;
import android.widget.RemoteViews;
import com.squareup.picasso.Picasso;

abstract class v extends a<a> {
    final RemoteViews m;
    final int n;
    private a o;

    public static class a {
        final RemoteViews a;

        /* renamed from: b  reason: collision with root package name */
        final int f6876b;

        public a(RemoteViews remoteViews, int i) {
            this.a = remoteViews;
            this.f6876b = i;
        }

        public boolean equals(Object obj) {
            if (this == obj) {
                return true;
            }
            if (obj == null || getClass() != obj.getClass()) {
                return false;
            }
            a aVar = (a) obj;
            return this.f6876b == aVar.f6876b && this.a.equals(aVar.a);
        }

        public int hashCode() {
            return (this.a.hashCode() * 31) + this.f6876b;
        }
    }

    public void a() {
        int i = this.g;
        if (i != 0) {
            a(i);
        }
    }

    /* renamed from: m */
    public a d() {
        if (this.o == null) {
            this.o = new a(this.m, this.n);
        }
        return this.o;
    }

    public abstract void n();

    public void a(int i) {
        this.m.setImageViewResource(this.n, i);
        n();
    }

    public void a(Bitmap bitmap, Picasso.d dVar) {
        this.m.setImageViewBitmap(this.n, bitmap);
        n();
    }
}
