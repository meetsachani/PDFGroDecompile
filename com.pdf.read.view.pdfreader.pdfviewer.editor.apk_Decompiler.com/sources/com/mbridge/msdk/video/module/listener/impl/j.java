package com.mbridge.msdk.video.module.listener.impl;

import android.graphics.Bitmap;
import android.widget.ImageView;
import com.mbridge.msdk.MBridgeConstans;
import com.mbridge.msdk.foundation.tools.n0;

public class j extends e {
    private int d;

    public j(ImageView imageView, int i) {
        super(imageView);
        this.d = i;
    }

    public void onSuccessLoad(Bitmap bitmap, String str) {
        Bitmap a;
        if (bitmap != null) {
            try {
                if (this.a != null && !bitmap.isRecycled() && (a = n0.a(bitmap, 1, this.d)) != null) {
                    this.a.setImageBitmap(a);
                }
            } catch (Throwable th) {
                if (MBridgeConstans.DEBUG) {
                    th.printStackTrace();
                }
            }
        }
    }
}
