package com.google.ads.mediation.line;

import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.drawable.BitmapDrawable;
import com.five_corp.ad.FiveAdNative$LoadImageCallback;
import com.google.ads.mediation.line.LineNativeAd;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class LineNativeAd$loadImages$2$1 implements FiveAdNative$LoadImageCallback {
    final /* synthetic */ LineNativeAd this$0;

    public LineNativeAd$loadImages$2$1(LineNativeAd lineNativeAd) {
        this.this$0 = lineNativeAd;
    }

    public final void onImageLoad(Bitmap bitmap) {
        if (bitmap != null) {
            LineNativeAd lineNativeAd = this.this$0;
            Resources resources = lineNativeAd.context.getResources();
            C8255OooO0o0.OooOO0o(resources, "getResources(...)");
            lineNativeAd.setIcon(new LineNativeAd.LineNativeImage(new BitmapDrawable(resources, bitmap)));
        }
    }
}
