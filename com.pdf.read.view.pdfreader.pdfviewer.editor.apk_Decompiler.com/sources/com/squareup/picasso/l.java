package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import android.widget.ImageView;
import com.squareup.picasso.Picasso;

class l extends a<ImageView> {
    e m;

    public l(Picasso picasso, ImageView imageView, w wVar, int i, int i2, int i3, Drawable drawable, String str, Object obj, e eVar, boolean z) {
        super(picasso, imageView, wVar, i, i2, i3, drawable, str, obj, z);
        this.m = eVar;
    }

    public void a() {
        ImageView imageView = (ImageView) this.c.get();
        if (imageView != null) {
            int i = this.g;
            if (i != 0) {
                imageView.setImageResource(i);
            } else {
                Drawable drawable = this.h;
                if (drawable != null) {
                    imageView.setImageDrawable(drawable);
                }
            }
            e eVar = this.m;
            if (eVar != null) {
                eVar.b();
            }
        }
    }

    public void b() {
        super.b();
        if (this.m != null) {
            this.m = null;
        }
    }

    public void a(Bitmap bitmap, Picasso.d dVar) {
        if (bitmap != null) {
            ImageView imageView = (ImageView) this.c.get();
            if (imageView != null) {
                Picasso picasso = this.a;
                Bitmap bitmap2 = bitmap;
                Picasso.d dVar2 = dVar;
                t.a(imageView, picasso.context, bitmap2, dVar2, this.d, picasso.indicatorsEnabled);
                e eVar = this.m;
                if (eVar != null) {
                    eVar.a();
                    return;
                }
                return;
            }
            return;
        }
        throw new AssertionError(String.format("Attempted to complete action with no result!\n%s", new Object[]{this}));
    }
}
