package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.net.NetworkInfo;
import com.squareup.picasso.Picasso;
import java.io.IOException;
import java.io.InputStream;

public abstract class y {

    public static final class a {
        private final Picasso.d a;

        /* renamed from: b  reason: collision with root package name */
        private final Bitmap f6880b;
        private final InputStream c;
        private final int d;

        public a(Bitmap bitmap, Picasso.d dVar) {
            this((Bitmap) ag.a(bitmap, "bitmap == null"), (InputStream) null, dVar, 0);
        }

        public Bitmap a() {
            return this.f6880b;
        }

        public InputStream b() {
            return this.c;
        }

        public Picasso.d c() {
            return this.a;
        }

        public int d() {
            return this.d;
        }

        public a(Bitmap bitmap, InputStream inputStream, Picasso.d dVar, int i) {
            boolean z = true;
            if ((inputStream == null ? false : z) ^ (bitmap != null)) {
                this.f6880b = bitmap;
                this.c = inputStream;
                this.a = (Picasso.d) ag.a(dVar, "loadedFrom == null");
                this.d = i;
                return;
            }
            throw new AssertionError();
        }

        public a(InputStream inputStream, Picasso.d dVar) {
            this((Bitmap) null, (InputStream) ag.a(inputStream, "stream == null"), dVar, 0);
        }
    }

    public static BitmapFactory.Options c(w wVar) {
        boolean d = wVar.d();
        boolean z = wVar.q != null;
        if (!d && !z) {
            return null;
        }
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inJustDecodeBounds = d;
        if (z) {
            options.inPreferredConfig = wVar.q;
        }
        return options;
    }

    public int a() {
        return 0;
    }

    public abstract a a(w wVar, int i) throws IOException;

    public abstract boolean a(w wVar);

    public boolean b() {
        return false;
    }

    public static void a(int i, int i2, int i3, int i4, BitmapFactory.Options options, w wVar) {
        int i5;
        double d;
        if (i4 > i2 || i3 > i) {
            if (i2 == 0) {
                d = (double) (((float) i3) / ((float) i));
            } else if (i == 0) {
                d = (double) (((float) i4) / ((float) i2));
            } else {
                int floor = (int) Math.floor((double) (((float) i4) / ((float) i2)));
                int floor2 = (int) Math.floor((double) (((float) i3) / ((float) i)));
                i5 = wVar.k ? Math.max(floor, floor2) : Math.min(floor, floor2);
            }
            i5 = (int) Math.floor(d);
        } else {
            i5 = 1;
        }
        options.inSampleSize = i5;
        options.inJustDecodeBounds = false;
    }

    public static void a(int i, int i2, BitmapFactory.Options options, w wVar) {
        a(i, i2, options.outWidth, options.outHeight, options, wVar);
    }

    public static boolean a(BitmapFactory.Options options) {
        return options != null && options.inJustDecodeBounds;
    }

    public boolean a(boolean z, NetworkInfo networkInfo) {
        return false;
    }
}
