package com.squareup.picasso;

import android.graphics.Bitmap;
import android.net.Uri;
import java.io.IOException;
import java.io.InputStream;

public interface j {

    public static class a {
        final InputStream a;

        /* renamed from: b  reason: collision with root package name */
        final Bitmap f6866b;
        final boolean c;
        final long d;

        public a(InputStream inputStream, boolean z, long j) {
            if (inputStream != null) {
                this.a = inputStream;
                this.f6866b = null;
                this.c = z;
                this.d = j;
                return;
            }
            throw new IllegalArgumentException("Stream may not be null.");
        }

        public InputStream a() {
            return this.a;
        }

        @Deprecated
        public Bitmap b() {
            return this.f6866b;
        }

        public long c() {
            return this.d;
        }
    }

    public static class b extends IOException {
        final boolean a;

        /* renamed from: b  reason: collision with root package name */
        final int f6867b;

        public b(String str, int i, int i2) {
            super(str);
            this.a = q.c(i);
            this.f6867b = i2;
        }
    }

    a a(Uri uri, int i) throws IOException;

    void a();
}
