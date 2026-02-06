package com.inmobi.media;

import android.graphics.Bitmap;
import android.graphics.Paint;
import android.graphics.Rect;
import android.os.Handler;
import android.os.Looper;
import android.util.Log;
import android.view.PixelCopy;
import android.view.Window;
import com.inmobi.commons.core.configs.AdConfig;
import java.util.concurrent.atomic.AtomicBoolean;
import kotlin.jvm.internal.Ref$BooleanRef;
import oOOO0O0O.o0oo0OOO.C6541OooOo0O;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class S9 extends T1 {

    /* renamed from: b  reason: collision with root package name */
    public final Window f4423b;
    public final AtomicBoolean c = new AtomicBoolean(false);

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public S9(Window window, AdConfig.AdQualityConfig adQualityConfig) {
        super(adQualityConfig);
        C8255OooO0o0.OooOOO0(window, "window");
        C8255OooO0o0.OooOOO0(adQualityConfig, "config");
        this.f4423b = window;
    }

    /* renamed from: b */
    public final Bitmap a() {
        long currentTimeMillis = System.currentTimeMillis();
        int width = this.f4423b.getDecorView().getWidth();
        int height = this.f4423b.getDecorView().getHeight();
        Bitmap createBitmap = Bitmap.createBitmap(width, height, Bitmap.Config.ARGB_8888);
        C8255OooO0o0.OooOO0o(createBitmap, "createBitmap(...)");
        Rect rect = new Rect(0, 0, width, height);
        Ref$BooleanRef ref$BooleanRef = new Ref$BooleanRef();
        int layerType = this.f4423b.getDecorView().getLayerType();
        this.f4423b.getDecorView().setLayerType(0, (Paint) null);
        PixelCopy.request(this.f4423b, rect, createBitmap, new C6541OooOo0O(ref$BooleanRef, this), new Handler(Looper.getMainLooper()));
        while (!this.c.get()) {
            Thread.sleep(500);
        }
        String str = "success - " + ref$BooleanRef.element + " - time - " + (System.currentTimeMillis() - currentTimeMillis);
        C8255OooO0o0.OooOOO0(str, "message");
        Log.i("PixelCopyScreenShotProcess", str);
        this.f4423b.getDecorView().setLayerType(layerType, (Paint) null);
        if (!ref$BooleanRef.element) {
            return null;
        }
        Log.i("PixelCopyScreenShotProcess", "success");
        return a(createBitmap);
    }

    public static final void a(Ref$BooleanRef ref$BooleanRef, S9 s9, int i) {
        C8255OooO0o0.OooOOO0(ref$BooleanRef, "$isSuccess");
        C8255OooO0o0.OooOOO0(s9, "this$0");
        if (i == 0) {
            ref$BooleanRef.element = true;
        }
        String str = "capture result - success - " + ref$BooleanRef.element;
        C8255OooO0o0.OooOOO0(str, "message");
        Log.i("PixelCopyScreenShotProcess", str);
        s9.c.set(true);
    }
}
