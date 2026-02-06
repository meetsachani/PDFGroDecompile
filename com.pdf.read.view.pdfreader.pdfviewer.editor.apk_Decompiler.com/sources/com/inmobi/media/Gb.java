package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.graphics.drawable.Drawable;
import android.util.Log;
import android.view.View;
import com.inmobi.commons.core.configs.AdConfig;
import java.lang.ref.WeakReference;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class Gb extends T1 {

    /* renamed from: b  reason: collision with root package name */
    public final WeakReference f4357b;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public Gb(View view, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        C8255OooO0o0.OooOOO0(view, "adView");
        C8255OooO0o0.OooOOO0(adQualityConfig, "adQualityConfig");
        this.f4357b = new WeakReference(view);
    }

    public final Object a() {
        long currentTimeMillis = System.currentTimeMillis();
        View view = (View) this.f4357b.get();
        if (view != null) {
            Bitmap createBitmap = Bitmap.createBitmap(view.getMeasuredWidth(), view.getMeasuredHeight(), Bitmap.Config.ARGB_8888);
            C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
            Canvas canvas = new Canvas(createBitmap);
            Drawable background = view.getBackground();
            if (background != null) {
                background.draw(canvas);
            } else {
                canvas.drawColor(-1);
            }
            view.draw(canvas);
            String str = "success - time taken - " + (System.currentTimeMillis() - currentTimeMillis);
            C8255OooO0o0.OooOOO0(str, "message");
            Log.i("ScreenShotProcess", str);
            return a(createBitmap);
        }
        Log.i("ScreenShotProcess", "view reference lost. aborting...");
        String str2 = "fail - time taken - " + (System.currentTimeMillis() - currentTimeMillis);
        C8255OooO0o0.OooOOO0(str2, "message");
        Log.i("ScreenShotProcess", str2);
        return null;
    }
}
