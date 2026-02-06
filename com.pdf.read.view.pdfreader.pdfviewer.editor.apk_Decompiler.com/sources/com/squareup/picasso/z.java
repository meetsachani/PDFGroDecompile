package com.squareup.picasso;

import android.content.Context;
import android.content.res.Resources;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.y;
import java.io.IOException;

class z extends y {
    private final Context a;

    public z(Context context) {
        this.a = context;
    }

    private static Bitmap a(Resources resources, int i, w wVar) {
        BitmapFactory.Options c = y.c(wVar);
        if (y.a(c)) {
            BitmapFactory.decodeResource(resources, i, c);
            y.a(wVar.h, wVar.i, c, wVar);
        }
        return BitmapFactory.decodeResource(resources, i, c);
    }

    public y.a a(w wVar, int i) throws IOException {
        Resources a2 = ag.a(this.a, wVar);
        return new y.a(a(a2, ag.a(a2, wVar), wVar), Picasso.d.DISK);
    }

    public boolean a(w wVar) {
        if (wVar.e != 0) {
            return true;
        }
        return "android.resource".equals(wVar.d.getScheme());
    }
}
