package com.bytedance.sdk.openadsdk.VH;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import com.bytedance.sdk.openadsdk.core.Bm;
import com.bytedance.sdk.openadsdk.core.model.feP;
import com.bytedance.sdk.openadsdk.utils.jT;
import java.lang.ref.WeakReference;

public class Eq implements YWK {
    private YWK Eq;
    private final WeakReference<ImageView> Is;
    private final String vDE = "ImageLoaderToViewWrapper";

    private Eq(ImageView imageView, YWK ywk) {
        this.Is = new WeakReference<>(imageView);
        this.Eq = ywk;
    }

    public static YWK Is(feP fep, String str, ImageView imageView) {
        return new vDE(fep, str, new Eq(imageView));
    }

    public static YWK Is(feP fep, String str, ImageView imageView, YWK ywk) {
        return new vDE(fep, str, new Eq(imageView, ywk));
    }

    private Eq(ImageView imageView) {
        this.Is = new WeakReference<>(imageView);
    }

    public void Is(PLq pLq) {
        final ImageView imageView = this.Is.get();
        if (imageView != null) {
            final Object vDE2 = pLq.vDE();
            if (vDE2 instanceof Bitmap) {
                if (jT.rJU()) {
                    imageView.setImageBitmap((Bitmap) vDE2);
                } else {
                    Bm.Eq().post(new Runnable() {
                        public void run() {
                            imageView.setImageBitmap((Bitmap) vDE2);
                        }
                    });
                }
                YWK ywk = this.Eq;
                if (ywk != null) {
                    ywk.Is(pLq);
                }
            } else if (!(vDE2 instanceof Drawable)) {
            } else {
                if (jT.rJU()) {
                    Is(vDE2, imageView);
                } else {
                    Bm.Eq().post(new Runnable() {
                        public void run() {
                            Eq.this.Is(vDE2, imageView);
                        }
                    });
                }
            }
        }
    }

    /* access modifiers changed from: private */
    public void Is(Object obj, ImageView imageView) {
        if (obj instanceof AnimatedImageDrawable) {
            ((AnimatedImageDrawable) obj).start();
        }
        imageView.setImageDrawable((Drawable) obj);
    }

    public void Is(int i, String str, @Nullable Throwable th) {
        YWK ywk = this.Eq;
        if (ywk != null) {
            ywk.Is(i, str, th);
        }
    }
}
