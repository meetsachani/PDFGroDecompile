package com.mbridge.msdk.widget;

import android.content.Context;
import android.graphics.Bitmap;
import android.graphics.Canvas;
import android.util.AttributeSet;
import android.widget.ImageView;
import androidx.annotation.Nullable;
import com.mbridge.msdk.foundation.same.image.b;
import com.mbridge.msdk.foundation.same.image.c;
import com.mbridge.msdk.foundation.tools.o0;

public class MBImageView extends ImageView {
    private Bitmap a = null;

    /* renamed from: b  reason: collision with root package name */
    private String f6259b;

    public class a implements c {
        public a() {
        }

        public void onFailedLoad(String str, String str2) {
            o0.b("mb-widget-imageview", str2 + " load failed:" + str);
        }

        public void onSuccessLoad(Bitmap bitmap, String str) {
            MBImageView.this.setImageBitmap(bitmap);
        }
    }

    public MBImageView(Context context) {
        super(context);
    }

    private void a() {
        if (getContext() != null) {
            b.a(getContext()).a(this.f6259b, new a());
        }
    }

    public void onDraw(Canvas canvas) {
        Bitmap bitmap = this.a;
        if (bitmap == null || !bitmap.isRecycled()) {
            super.onDraw(canvas);
            return;
        }
        o0.b("mb-widget-imageview", "onDraw bitmap recycled");
        a();
    }

    public void setImageBitmap(Bitmap bitmap) {
        this.a = bitmap;
        if (bitmap == null) {
            super.setImageBitmap(bitmap);
        } else if (!bitmap.isRecycled()) {
            super.setImageBitmap(bitmap);
        } else {
            this.a = null;
            super.setImageBitmap((Bitmap) null);
            o0.b("mb-widget-imageview", "setImageBitmap recycled");
        }
    }

    public void setImageUrl(String str) {
        this.f6259b = str;
    }

    public MBImageView(Context context, @Nullable AttributeSet attributeSet) {
        super(context, attributeSet);
    }

    public MBImageView(Context context, @Nullable AttributeSet attributeSet, int i) {
        super(context, attributeSet, i);
    }
}
