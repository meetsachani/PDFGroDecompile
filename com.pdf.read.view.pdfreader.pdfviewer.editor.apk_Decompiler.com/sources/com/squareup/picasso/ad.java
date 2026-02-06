package com.squareup.picasso;

import android.graphics.Bitmap;
import android.graphics.drawable.Drawable;
import com.squareup.picasso.Picasso;

final class ad extends a<ac> {
    public ad(Picasso picasso, ac acVar, w wVar, int i, int i2, Drawable drawable, String str, Object obj, int i3) {
        super(picasso, acVar, wVar, i, i2, i3, drawable, str, obj, false);
    }

    public void a() {
        ac acVar = (ac) d();
        if (acVar != null) {
            acVar.a(this.g != 0 ? this.a.context.getResources().getDrawable(this.g) : this.h);
        }
    }

    public void a(Bitmap bitmap, Picasso.d dVar) {
        if (bitmap != null) {
            ac acVar = (ac) d();
            if (acVar != null) {
                acVar.a(bitmap, dVar);
                if (bitmap.isRecycled()) {
                    throw new IllegalStateException("Target callback must not recycle bitmap!");
                }
                return;
            }
            return;
        }
        throw new AssertionError("Attempted to complete action with no result!\n" + this);
    }
}
