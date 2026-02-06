package com.inmobi.media;

import android.content.Context;
import android.graphics.Bitmap;
import android.util.AttributeSet;
import android.widget.ImageView;
import android.widget.ProgressBar;
import android.widget.RelativeLayout;
import oOOO0O0O.o00oO0o.C3038OoooO;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public final class M8 extends RelativeLayout {
    public final String a = "M8";

    /* renamed from: b  reason: collision with root package name */
    public L8 f4385b;
    public ImageView c;
    public ProgressBar d;

    /* JADX INFO: super call moved to the top of the method (can break code semantics) */
    public M8(Context context) {
        super(context);
        C8255OooO0o0.OooOOO0(context, "context");
        Context context2 = getContext();
        C8255OooO0o0.OooOO0o(context2, "getContext(...)");
        setVideoView(new L8(context2));
        RelativeLayout.LayoutParams layoutParams = new RelativeLayout.LayoutParams(-1, -1);
        layoutParams.addRule(13);
        addView(getVideoView(), layoutParams);
        ImageView imageView = new ImageView(getContext());
        imageView.setScaleType(ImageView.ScaleType.FIT_XY);
        imageView.setVisibility(8);
        setPosterImage(imageView);
        addView(getPosterImage(), layoutParams);
        ProgressBar progressBar = new ProgressBar(getContext());
        progressBar.setVisibility(8);
        setProgressBar(progressBar);
        addView(getProgressBar(), C3038OoooO.BsUTWEAMAI(-2, -2, 13));
        Context context3 = getContext();
        C8255OooO0o0.OooOO0o(context3, "getContext(...)");
        E8 e8 = new E8(context3, (AttributeSet) null, 0);
        RelativeLayout.LayoutParams BsUTWEAMAI = C3038OoooO.BsUTWEAMAI(-1, -1, 13);
        getVideoView().setMediaController(e8);
        addView(e8, BsUTWEAMAI);
    }

    @NotNull
    public final ImageView getPosterImage() {
        ImageView imageView = this.c;
        if (imageView != null) {
            return imageView;
        }
        C8255OooO0o0.Ooooo00("posterImage");
        throw null;
    }

    @NotNull
    public final ProgressBar getProgressBar() {
        ProgressBar progressBar = this.d;
        if (progressBar != null) {
            return progressBar;
        }
        C8255OooO0o0.Ooooo00("progressBar");
        throw null;
    }

    @NotNull
    public final L8 getVideoView() {
        L8 l8 = this.f4385b;
        if (l8 != null) {
            return l8;
        }
        C8255OooO0o0.Ooooo00("videoView");
        throw null;
    }

    public final void setPosterImage(@NotNull ImageView imageView) {
        C8255OooO0o0.OooOOO0(imageView, "<set-?>");
        this.c = imageView;
    }

    public final void setProgressBar(@NotNull ProgressBar progressBar) {
        C8255OooO0o0.OooOOO0(progressBar, "<set-?>");
        this.d = progressBar;
    }

    public final void setVideoView(@NotNull L8 l8) {
        C8255OooO0o0.OooOOO0(l8, "<set-?>");
        this.f4385b = l8;
    }

    public final void setPosterImage(@Nullable Bitmap bitmap) {
        getPosterImage().setImageBitmap(bitmap);
    }
}
