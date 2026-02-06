package com.bytedance.sdk.openadsdk.utils;

import android.graphics.Bitmap;
import android.graphics.drawable.AnimatedImageDrawable;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.bytedance.sdk.component.eV.PLq;
import com.bytedance.sdk.component.eV.YWK;
import java.lang.ref.WeakReference;

public class hi implements YWK {
    private final WeakReference<ImageView> Is;

    public hi(ImageView imageView) {
        this.Is = new WeakReference<>(imageView);
    }

    public void Is(PLq pLq) {
        ImageView imageView = this.Is.get();
        if (imageView != null) {
            try {
                Object vDE = pLq.vDE();
                if (vDE instanceof Bitmap) {
                    imageView.setImageBitmap((Bitmap) vDE);
                } else if (vDE instanceof Drawable) {
                    if (vDE instanceof AnimatedImageDrawable) {
                        ((AnimatedImageDrawable) vDE).start();
                    }
                    imageView.setImageDrawable((Drawable) vDE);
                } else {
                    imageView.setVisibility(8);
                }
            } catch (Throwable unused) {
                imageView.setVisibility(8);
            }
        }
    }

    public void Is(int i, String str, @Nullable Throwable th) {
        ImageView imageView = this.Is.get();
        if (imageView != null) {
            imageView.setVisibility(8);
        }
    }
}
