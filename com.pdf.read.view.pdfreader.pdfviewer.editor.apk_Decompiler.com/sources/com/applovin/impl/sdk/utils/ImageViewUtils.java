package com.applovin.impl.sdk.utils;

import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Point;
import android.graphics.drawable.BitmapDrawable;
import android.net.Uri;
import android.os.StrictMode;
import android.webkit.URLUtil;
import android.widget.ImageView;
import com.applovin.impl.k0;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.sdk.AppLovinSdkUtils;
import java.io.InputStream;
import java.net.URL;
import oOOO0O0O.o00ooOO.C3377HISPj7KHQ7;
import oOOO0O0O.o00ooOoO.C3419BsUTWEAMAI;
import oOOO0O0O.o00ooo0.C3429HISPj7KHQ7;
import oOOO0O0O.o00oooOO.C3440HISPj7KHQ7;

public class ImageViewUtils {
    /* access modifiers changed from: private */
    public static /* synthetic */ void a(String str, k kVar, ImageView imageView, Uri uri) {
        InputStream openStream;
        try {
            openStream = new URL(str).openStream();
            AppLovinSdkUtils.runOnUiThread(new C3429HISPj7KHQ7(kVar, 6, BitmapFactory.decodeStream(openStream), imageView));
            if (openStream != null) {
                openStream.close();
                return;
            }
            return;
        } catch (Throwable th) {
            kVar.O();
            if (o.a()) {
                o O = kVar.O();
                O.a("ImageViewUtils", "Failed to fetch image: " + uri, th);
            }
            kVar.O().a("ImageViewUtils", th);
            kVar.E().a("ImageViewUtils", "setImageUri", th);
            return;
        }
        throw th;
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void b(ImageView imageView, Uri uri) {
        StrictMode.ThreadPolicy allowThreadDiskReads = StrictMode.allowThreadDiskReads();
        imageView.setImageURI(uri);
        StrictMode.setThreadPolicy(allowThreadDiskReads);
    }

    public static void setAndDownscaleBitmap(ImageView imageView, Uri uri) {
        if (uri != null && imageView != null) {
            k kVar = k.C0;
            if (kVar == null) {
                o.h("ImageViewUtils", "SDK has not been initialized");
            } else {
                kVar.q0().b().execute(new C3440HISPj7KHQ7(uri, imageView));
            }
        }
    }

    public static void setAndDownscaleImageUri(ImageView imageView, Uri uri) {
        if (uri != null && imageView != null) {
            if (imageView.getHeight() <= 0 || imageView.getWidth() <= 0) {
                imageView.post(new C3440HISPj7KHQ7(imageView, uri, 2));
            } else {
                setAndDownscaleBitmap(imageView, uri);
            }
        }
    }

    public static void setImageUri(ImageView imageView, Uri uri, k kVar) {
        if (imageView != null && uri != null) {
            String uri2 = uri.toString();
            if (URLUtil.isFileUrl(uri2) || URLUtil.isContentUrl(uri2)) {
                AppLovinSdkUtils.runOnUiThread(new C3440HISPj7KHQ7(imageView, uri, 0));
            } else if (kVar != null) {
                kVar.O();
                if (o.a()) {
                    o O = kVar.O();
                    O.a("ImageViewUtils", "Fetching image: " + uri);
                }
                kVar.q0().b().execute(new C3377HISPj7KHQ7(uri2, (Object) kVar, (Object) imageView, (Comparable) uri, 13));
            }
        }
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(k kVar, Bitmap bitmap, ImageView imageView) {
        kVar.O();
        if (o.a()) {
            kVar.O().a("ImageViewUtils", "Image fetched");
        }
        imageView.setImageDrawable(new BitmapDrawable(k.o().getResources(), bitmap));
    }

    /* access modifiers changed from: private */
    public static /* synthetic */ void a(Uri uri, ImageView imageView) {
        BitmapFactory.Options options = new BitmapFactory.Options();
        int i = 1;
        options.inJustDecodeBounds = true;
        BitmapFactory.decodeFile(uri.getPath(), options);
        int height = imageView.getHeight();
        int width = imageView.getWidth();
        if (height <= 0 || width <= 0) {
            Point b2 = k0.b(imageView.getContext());
            height = Math.min(b2.x, b2.y);
            width = height;
        }
        int i2 = options.outHeight;
        int i3 = options.outWidth;
        if (i2 > height || i3 > width) {
            while (true) {
                int i4 = i * 2;
                if (i2 / i4 < height && i3 / i4 < width) {
                    break;
                }
                i = i4;
            }
        }
        options.inSampleSize = i;
        options.inJustDecodeBounds = false;
        k.C0.O();
        if (o.a()) {
            o O = k.C0.O();
            O.a("ImageViewUtils", "Loading image: " + uri.getLastPathSegment() + "...");
        }
        AppLovinSdkUtils.runOnUiThread(new C3419BsUTWEAMAI(9, imageView, BitmapFactory.decodeFile(uri.getPath(), options)));
    }
}
