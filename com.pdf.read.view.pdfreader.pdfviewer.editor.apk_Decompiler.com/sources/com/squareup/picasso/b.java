package com.squareup.picasso;

import android.content.Context;
import android.content.res.AssetManager;
import android.net.Uri;
import com.squareup.picasso.Picasso;
import com.squareup.picasso.y;
import java.io.IOException;

class b extends y {
    private static final int a = 22;

    /* renamed from: b  reason: collision with root package name */
    private final AssetManager f6859b;

    public b(Context context) {
        this.f6859b = context.getAssets();
    }

    public static String b(w wVar) {
        return wVar.d.toString().substring(a);
    }

    public y.a a(w wVar, int i) throws IOException {
        return new y.a(this.f6859b.open(b(wVar)), Picasso.d.DISK);
    }

    public boolean a(w wVar) {
        Uri uri = wVar.d;
        return "file".equals(uri.getScheme()) && !uri.getPathSegments().isEmpty() && "android_asset".equals(uri.getPathSegments().get(0));
    }
}
