package com.applovin.impl;

import android.app.Activity;
import android.app.ActivityManager;
import android.graphics.Bitmap;
import android.graphics.Color;
import android.graphics.Rect;
import android.os.Handler;
import android.os.HandlerThread;
import android.view.PixelCopy;
import android.view.View;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import java.lang.ref.WeakReference;
import oOOO0O0O.o00ooOO.C3404OyIbF7L6XB;
import oOOO0O0O.o00ooOO.C3406SJowARcXwM;
import oOOO0O0O.o0OooOoo.C5436HISPj7KHQ7;

public class d0 {
    /* access modifiers changed from: private */
    public final k a;
    /* access modifiers changed from: private */

    /* renamed from: b  reason: collision with root package name */
    public final o f3294b;
    private final long c;
    private final long d;
    /* access modifiers changed from: private */
    public final int e;
    private final int f;
    private final int g;
    private WeakReference h = new WeakReference((Object) null);
    private int i = 0;
    /* access modifiers changed from: private */
    public Integer j = null;
    private Handler k;
    private HandlerThread l;
    private final Runnable m = new C3404OyIbF7L6XB(this, 0);
    private c n;

    public class b implements PixelCopy.OnPixelCopyFinishedListener {
        final /* synthetic */ d a;

        /* renamed from: b  reason: collision with root package name */
        final /* synthetic */ Bitmap f3295b;

        public b(d dVar, Bitmap bitmap) {
            this.a = dVar;
            this.f3295b = bitmap;
        }

        public void onPixelCopyFinished(int i) {
            if (i == 0) {
                this.a.a(this.f3295b);
                return;
            }
            o unused = d0.this.f3294b;
            if (o.a()) {
                o h = d0.this.f3294b;
                h.b("BlackViewDetector", "Failed to capture screenshot with error code: " + i);
            }
            this.a.a(true);
        }
    }

    public interface c {
        void a(View view);
    }

    public interface d {
        void a(Bitmap bitmap);

        void a(boolean z);
    }

    public d0(k kVar) {
        this.a = kVar;
        this.f3294b = kVar.O();
        this.c = ((Long) kVar.a(l4.H5)).longValue();
        this.d = ((Long) kVar.a(l4.G5)).longValue();
        this.e = ((Integer) kVar.a(l4.I5)).intValue();
        this.f = ((Integer) kVar.a(l4.J5)).intValue();
        this.g = ((Integer) kVar.a(l4.K5)).intValue();
    }

    public static /* synthetic */ int e(d0 d0Var) {
        int i2 = d0Var.i;
        d0Var.i = i2 + 1;
        return i2;
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void c() {
        this.n = null;
    }

    /* access modifiers changed from: private */
    public void d() {
        long j2 = this.c;
        if (j2 <= 0) {
            if (this.i == 1) {
                e();
            }
            g();
        } else if (this.i > 1) {
            e();
            g();
        } else {
            Handler handler = this.k;
            if (handler != null) {
                handler.postDelayed(this.m, j2);
                return;
            }
            if (o.a()) {
                this.f3294b.k("BlackViewDetector", "Monitoring handler was unexpectedly null");
            }
            g();
        }
    }

    private void e() {
        View view = (View) this.h.get();
        if (o.a()) {
            o oVar = this.f3294b;
            oVar.k("BlackViewDetector", "Detected black view: " + view);
        }
        AppLovinSdkUtils.runOnUiThread(new C3406SJowARcXwM(1, this, view));
    }

    /* access modifiers changed from: private */
    public void f() {
        this.i = 0;
        this.j = null;
    }

    /* access modifiers changed from: private */
    public void g() {
        if (this.h.get() != null) {
            if (o.a()) {
                o oVar = this.f3294b;
                oVar.a("BlackViewDetector", "Stopped monitoring view: " + this.h.get());
            }
            this.h.clear();
        }
        Handler handler = this.k;
        if (handler != null) {
            handler.removeCallbacks(this.m);
            this.k = null;
        }
        if (this.n != null) {
            AppLovinSdkUtils.runOnUiThread(new C3404OyIbF7L6XB(this, 1));
        }
    }

    public void b() {
        g();
        HandlerThread handlerThread = this.l;
        if (handlerThread != null) {
            handlerThread.quit();
            this.l = null;
        }
    }

    public void a(View view, c cVar) {
        if (((Boolean) this.a.a(l4.F5)).booleanValue()) {
            View view2 = (View) this.h.get();
            if (view2 == null) {
                if (o.a()) {
                    o oVar = this.f3294b;
                    oVar.a("BlackViewDetector", "Started monitoring view: " + view);
                }
                try {
                    if (this.l == null) {
                        HandlerThread handlerThread = new HandlerThread("AppLovinSdk:black_view_detector");
                        this.l = handlerThread;
                        handlerThread.start();
                    } else {
                        this.a.E().a(y1.q0, "BlackViewDetector:maybeStartMonitoring() unexpectedly called multiple times");
                        g();
                    }
                    this.n = cVar;
                    this.h = new WeakReference(view);
                    f();
                    Handler handler = new Handler(this.l.getLooper());
                    this.k = handler;
                    handler.postDelayed(this.m, this.d);
                } catch (Throwable th) {
                    g();
                    this.a.E().a("BlackViewDetector", "maybeStartMonitoring", th);
                }
            } else if (o.a()) {
                o oVar2 = this.f3294b;
                oVar2.k("BlackViewDetector", "Monitoring is already in progress for a view: " + view2);
            }
        }
    }

    public class a implements d {
        public a() {
        }

        public void a(Bitmap bitmap) {
            try {
                int width = bitmap.getWidth();
                int height = bitmap.getHeight();
                int a2 = width / d0.this.e;
                int a3 = height / d0.this.e;
                int i = a2 / 2;
                for (int i2 = a3 / 2; i2 < height; i2 += a3) {
                    for (int i3 = i; i3 < width; i3 += a2) {
                        int pixel = bitmap.getPixel(i3, i2);
                        if (d0.this.a(pixel)) {
                            bitmap.recycle();
                            d0.this.f();
                            d0.this.d();
                            return;
                        }
                        if (d0.this.j == null) {
                            Integer unused = d0.this.j = Integer.valueOf(pixel);
                        }
                    }
                }
                d0.e(d0.this);
                bitmap.recycle();
                d0.this.d();
            } catch (Exception e) {
                d0.this.a.E().a("BlackViewDetector", "onScreenshotCaptured", (Throwable) e);
                d0.this.g();
            }
        }

        public void a(boolean z) {
            if (z) {
                d0.this.g();
            } else {
                d0.this.d();
            }
        }
    }

    /* access modifiers changed from: private */
    public void a() {
        ActivityManager.MemoryInfo a2;
        View view = (View) this.h.get();
        if (view == null) {
            if (o.a()) {
                this.f3294b.k("BlackViewDetector", "Monitored view no longer exists.");
            }
            g();
            return;
        }
        Long l2 = (Long) this.a.a(l4.O5);
        if (l2.longValue() <= 0 || (a2 = a7.a((ActivityManager) k.o().getSystemService("activity"))) == null || a2.availMem >= l2.longValue()) {
            if (o.a()) {
                o oVar = this.f3294b;
                oVar.a("BlackViewDetector", "Checking for black view: " + view);
            }
            int measuredWidth = view.getMeasuredWidth();
            int measuredHeight = view.getMeasuredHeight();
            if (measuredWidth == 0 || measuredHeight == 0) {
                if (o.a()) {
                    this.f3294b.k("BlackViewDetector", C5436HISPj7KHQ7.BsUTWEAMAI(measuredWidth, measuredHeight, "Monitored view is not visible due to dimensions (width = ", ", height = ", ")"));
                }
                f();
                d();
                return;
            }
            a(view, (d) new a());
        } else if (o.a()) {
            this.f3294b.k("BlackViewDetector", "Cancelling black view detection due to low memory");
        }
    }

    /* access modifiers changed from: private */
    public /* synthetic */ void a(View view) {
        c cVar = this.n;
        if (cVar != null) {
            cVar.a(view);
        }
    }

    /* access modifiers changed from: private */
    public boolean a(int i2) {
        boolean z;
        int i3;
        int red = Color.red(i2);
        int green = Color.green(i2);
        int blue = Color.blue(i2);
        Integer num = this.j;
        if (num != null) {
            int red2 = Color.red(num.intValue());
            int green2 = Color.green(this.j.intValue());
            int blue2 = Color.blue(this.j.intValue());
            if (Math.abs(red - red2) > this.g || Math.abs(green - green2) > this.g || Math.abs(blue - blue2) > this.g) {
                z = true;
                i3 = this.f;
                if (red <= i3 || green > i3 || blue > i3 || z) {
                    return true;
                }
                return false;
            }
        }
        z = false;
        i3 = this.f;
        return red <= i3 ? true : true;
    }

    private void a(View view, d dVar) {
        Activity a2 = this.a.e().a();
        if (a2 == null) {
            if (o.a()) {
                this.f3294b.b("BlackViewDetector", "Failed to capture screenshot due to no active activity");
            }
            dVar.a(false);
            return;
        }
        int measuredWidth = view.getMeasuredWidth();
        int measuredHeight = view.getMeasuredHeight();
        int[] iArr = new int[2];
        view.getLocationInWindow(iArr);
        int i2 = iArr[0];
        int i3 = iArr[1];
        Rect rect = new Rect(i2, i3, i2 + measuredWidth, i3 + measuredHeight);
        try {
            Bitmap createBitmap = Bitmap.createBitmap(measuredWidth, measuredHeight, Bitmap.Config.ARGB_8888);
            PixelCopy.request(a2.getWindow(), rect, createBitmap, new b(dVar, createBitmap), new Handler());
        } catch (Throwable th) {
            if (o.a()) {
                o oVar = this.f3294b;
                oVar.b("BlackViewDetector", "Failed to capture screenshot due to exception: " + th);
            }
            dVar.a(true);
        }
    }
}
