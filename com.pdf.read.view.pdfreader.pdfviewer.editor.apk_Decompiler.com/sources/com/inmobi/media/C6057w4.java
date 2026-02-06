package com.inmobi.media;

import android.graphics.Canvas;
import android.graphics.Movie;
import android.os.Handler;
import android.os.Looper;
import android.os.SystemClock;
import com.ironsource.vc;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import oOOO0O0O.o0oo0OOO.C6573cWbN6pumKk;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.w4  reason: case insensitive filesystem */
public final class C6057w4 implements C6043v4 {
    public final Movie a;

    /* renamed from: b  reason: collision with root package name */
    public int f4585b;
    public long c;
    public volatile boolean d;
    public C6071x4 e;

    /* JADX INFO: finally extract failed */
    public C6057w4(String str) {
        C8255OooO0o0.OooOOO0(str, vc.c.c);
        File file = new File(str);
        byte[] bArr = new byte[((int) file.length())];
        FileInputStream fileInputStream = new FileInputStream(file);
        try {
            int read = fileInputStream.read(bArr);
            C5964p9.a((Closeable) fileInputStream);
            Movie decodeByteArray = Movie.decodeByteArray(bArr, 0, read);
            this.a = decodeByteArray;
            if (decodeByteArray == null) {
                throw new IllegalStateException("Cannot decode gif byte array");
            }
        } catch (Throwable th) {
            C5964p9.a((Closeable) fileInputStream);
            throw th;
        }
    }

    public final void a(boolean z) {
        this.d = z;
        if (!this.d) {
            this.c = SystemClock.uptimeMillis() - ((long) this.f4585b);
        }
        C6071x4 x4Var = this.e;
        if (x4Var != null) {
            x4Var.invalidate();
        }
    }

    public final void b() {
        long uptimeMillis = SystemClock.uptimeMillis();
        if (this.c == 0) {
            this.c = uptimeMillis;
        }
        Movie movie = this.a;
        int duration = movie != null ? movie.duration() : 0;
        if (duration == 0) {
            duration = 1000;
        }
        int i = (int) ((uptimeMillis - this.c) % ((long) duration));
        this.f4585b = i;
        Movie movie2 = this.a;
        if (movie2 != null) {
            movie2.setTime(i);
        }
    }

    public final boolean c() {
        return !this.d;
    }

    public final int d() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.width();
        }
        return 0;
    }

    public final void e() {
        new Handler(Looper.getMainLooper()).post(new C6573cWbN6pumKk(this, 14));
    }

    public final void start() {
    }

    public final int a() {
        Movie movie = this.a;
        if (movie != null) {
            return movie.height();
        }
        return 0;
    }

    public final void a(Canvas canvas, float f, float f2) {
        Movie movie = this.a;
        if (movie != null) {
            movie.draw(canvas, f, f2);
        }
        Movie movie2 = this.a;
        if (this.f4585b + 20 >= (movie2 != null ? movie2.duration() : 0)) {
            e();
        }
    }

    public static final void a(C6057w4 w4Var) {
        C8255OooO0o0.OooOOO0(w4Var, "this$0");
        w4Var.f4585b = 0;
        w4Var.a(false);
    }

    public final void a(C6071x4 x4Var) {
        this.e = x4Var;
    }
}
