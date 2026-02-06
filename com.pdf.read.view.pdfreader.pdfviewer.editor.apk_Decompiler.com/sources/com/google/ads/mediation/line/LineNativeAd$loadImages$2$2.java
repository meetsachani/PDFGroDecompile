package com.google.ads.mediation.line;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.five_corp.ad.FiveAdNative$LoadImageCallback;
import kotlin.Result;
import oOOO0O0O.oO0oOoO0.C8346OooO00o;

public final class LineNativeAd$loadImages$2$2 implements FiveAdNative$LoadImageCallback {
    final /* synthetic */ C8346OooO00o $continuation;
    final /* synthetic */ LineNativeAd this$0;

    public LineNativeAd$loadImages$2$2(LineNativeAd lineNativeAd, C8346OooO00o oooO00o) {
        this.this$0 = lineNativeAd;
        this.$continuation = oooO00o;
    }

    public final void onImageLoad(Bitmap bitmap) {
        if (bitmap != null) {
            ImageView imageView = new ImageView(this.this$0.context);
            imageView.setImageBitmap(bitmap);
            this.this$0.setAdChoicesContent(imageView);
            this.$continuation.resumeWith(Result.m4391constructorimpl(Boolean.TRUE));
            return;
        }
        this.$continuation.resumeWith(Result.m4391constructorimpl(Boolean.FALSE));
    }
}
