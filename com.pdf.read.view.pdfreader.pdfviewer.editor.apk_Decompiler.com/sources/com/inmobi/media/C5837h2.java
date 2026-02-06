package com.inmobi.media;

import android.app.Activity;
import android.app.Application;
import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.BitmapDrawable;
import android.graphics.drawable.Drawable;
import android.os.Bundle;
import com.inmobi.ads.R;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o000oOoO.C1653OooO0O0;
import oOOO0O0O.o000oOoO.C1656OooO0o;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

/* renamed from: com.inmobi.media.h2  reason: case insensitive filesystem */
public final class C5837h2 implements Application.ActivityLifecycleCallbacks {
    public final String a;

    /* renamed from: b  reason: collision with root package name */
    public final C5822g2 f4505b;
    public final C5762c2 c;
    public final Aa d;
    public final C6017t6 e;
    public final String f;
    public final C5973q3 g;
    public final Context h;
    public final C5986r3 i;

    public C5837h2(String str, C5822g2 g2Var, Context context, C5762c2 c2Var, Aa aa, C6017t6 t6Var, String str2) {
        C8255OooO0o0.OooOOO0(str, "urlToLoad");
        C8255OooO0o0.OooOOO0(context, "context");
        C8255OooO0o0.OooOOO0(aa, "redirectionValidator");
        C8255OooO0o0.OooOOO0(str2, "api");
        this.a = str;
        this.f4505b = g2Var;
        this.c = c2Var;
        this.d = aa;
        this.e = t6Var;
        this.f = str2;
        C5973q3 q3Var = new C5973q3();
        this.g = q3Var;
        this.i = new C5986r3(c2Var, t6Var);
        q3Var.c = this;
        Context applicationContext = context.getApplicationContext();
        C8255OooO0o0.OooOO0o(applicationContext, "getApplicationContext(...)");
        this.h = applicationContext;
        Kb.a(context, (Application.ActivityLifecycleCallbacks) this);
    }

    public final void a() {
        String a2;
        C5973q3 q3Var = this.g;
        Context context = this.h;
        if (q3Var.a == null && context != null && (a2 = C6000s3.a(context)) != null) {
            C5943o3 o3Var = new C5943o3(q3Var);
            q3Var.f4556b = o3Var;
            C1653OooO0O0.HISPj7KHQ7(context, a2, o3Var);
        }
    }

    public final void onActivityCreated(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityDestroyed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C5973q3 q3Var = this.g;
        Context context = this.h;
        q3Var.getClass();
        C8255OooO0o0.OooOOO0(context, "context");
        C5943o3 o3Var = q3Var.f4556b;
        if (o3Var != null) {
            context.unbindService(o3Var);
            q3Var.a = null;
        }
        q3Var.f4556b = null;
        activity.getApplication().unregisterActivityLifecycleCallbacks(this);
    }

    public final void onActivityPaused(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityResumed(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivitySaveInstanceState(Activity activity, Bundle bundle) {
        C8255OooO0o0.OooOOO0(activity, "activity");
        C8255OooO0o0.OooOOO0(bundle, "outState");
    }

    public final void onActivityStarted(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final void onActivityStopped(Activity activity) {
        C8255OooO0o0.OooOOO0(activity, "activity");
    }

    public final C1656OooO0o a(C5822g2 g2Var) {
        Bitmap bitmap;
        C5973q3 q3Var = this.g;
        C1653OooO0O0 oooO0O0 = q3Var.a;
        C1656OooO0o oooO0o = new C1656OooO0o(oooO0O0 != null ? oooO0O0.eyd3OXAZgV(new C5958p3(q3Var)) : null);
        oooO0o.BsUTWEAMAI();
        try {
            oooO0o.OooO0o(2);
            oooO0o.OooO0oO(false);
            oooO0o.SJowARcXwM();
            oooO0o.eyd3OXAZgV();
        } catch (Error unused) {
        }
        if (g2Var.f4495b) {
            Context context = this.h;
            int i2 = R.drawable.im_close_transparent;
            C8255OooO0o0.OooOOO0(context, "<this>");
            Drawable drawable = Wja3o2vx62.getDrawable(context, i2);
            if (drawable instanceof BitmapDrawable) {
                bitmap = ((BitmapDrawable) drawable).getBitmap();
                C8255OooO0o0.OooOO0o(bitmap, "getBitmap(...)");
            } else {
                int i3 = 24;
                int intrinsicWidth = drawable != null ? drawable.getIntrinsicWidth() : 24;
                if (drawable != null) {
                    i3 = drawable.getIntrinsicHeight();
                }
                Bitmap createBitmap = Bitmap.createBitmap(intrinsicWidth, i3, Bitmap.Config.ARGB_8888);
                C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
                Canvas canvas = new Canvas(createBitmap);
                if (drawable != null) {
                    drawable.setBounds(0, 0, canvas.getWidth(), canvas.getHeight());
                }
                if (drawable != null) {
                    drawable.draw(canvas);
                }
                bitmap = createBitmap;
            }
            oooO0o.DxDJysLV5r(bitmap);
        }
        O3 h2 = N3.h();
        I9 a2 = J9.a(N3.g());
        if (a2 == I9.LANDSCAPE || a2 == I9.REVERSE_LANDSCAPE) {
            int i4 = (int) (((float) h2.a) * g2Var.a);
            oooO0o.OooO0OO((int) (((float) i4) * h2.c));
            oooO0o.Wja3o2vx62(i4);
        } else {
            oooO0o.OooO0O0((int) (((float) ((int) (((float) h2.f4397b) * g2Var.a))) * h2.c), 2);
        }
        oooO0o.OooO(true);
        return oooO0o;
    }
}
