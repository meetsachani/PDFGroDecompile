package com.applovin.impl.sdk.nativeAd;

import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.net.Uri;
import android.text.TextUtils;
import com.applovin.impl.a2;
import com.applovin.impl.l4;
import com.applovin.impl.sdk.k;
import com.applovin.impl.sdk.o;
import com.applovin.impl.w4;
import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.util.Collections;

public class a extends w4 {
    private final AppLovinNativeAdImpl g;
    private final C0019a h;

    /* renamed from: com.applovin.impl.sdk.nativeAd.a$a  reason: collision with other inner class name */
    public interface C0019a {
        void a(AppLovinNativeAdImpl appLovinNativeAdImpl);
    }

    public a(AppLovinNativeAdImpl appLovinNativeAdImpl, k kVar, C0019a aVar) {
        super("TaskCacheNativeAd", kVar);
        this.g = appLovinNativeAdImpl;
        this.h = aVar;
    }

    private float a(Uri uri) {
        FileInputStream fileInputStream;
        File file = new File(uri.getPath());
        if (!file.exists()) {
            return -1.0f;
        }
        try {
            fileInputStream = new FileInputStream(file);
            BitmapFactory.Options options = new BitmapFactory.Options();
            options.inJustDecodeBounds = true;
            BitmapFactory.decodeStream(fileInputStream, (Rect) null, options);
            int i = options.outWidth;
            int i2 = options.outHeight;
            if (i <= 0 || i2 <= 0) {
                fileInputStream.close();
                return -1.0f;
            }
            float f = ((float) i) / ((float) i2);
            fileInputStream.close();
            return f;
        } catch (IOException e) {
            if (o.a()) {
                this.c.a(this.f3570b, "Failed to calculate aspect ratio", e);
            }
        } catch (Throwable th) {
            th.addSuppressed(th);
        }
        throw th;
    }

    private Uri b(Uri uri) {
        if (uri == null) {
            return null;
        }
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Attempting to cache resource: " + uri);
        }
        String a = this.a.H().a(a(), uri.toString(), this.g.getCachePrefix(), Collections.emptyList(), false, false, 1, (String) this.a.a(l4.k4), a2.a(this.g));
        if (TextUtils.isEmpty(a)) {
            if (o.a()) {
                o oVar2 = this.c;
                String str2 = this.f3570b;
                oVar2.b(str2, "Unable to cache resource for uri: " + uri);
            }
            return null;
        }
        File a2 = this.a.H().a(a, a());
        if (a2 == null) {
            if (o.a()) {
                o oVar3 = this.c;
                String str3 = this.f3570b;
                oVar3.b(str3, "Unable to retrieve File from cached image filename = " + a);
            }
            return null;
        }
        Uri fromFile = Uri.fromFile(a2);
        if (fromFile != null) {
            return fromFile;
        }
        if (o.a()) {
            this.c.b(this.f3570b, "Unable to extract Uri from image file");
        }
        return null;
    }

    public void run() {
        if (o.a()) {
            o oVar = this.c;
            String str = this.f3570b;
            oVar.a(str, "Begin caching ad #" + this.g.getAdIdNumber() + "...");
        }
        Uri b2 = b(this.g.getIconUri());
        if (b2 != null) {
            this.g.setIconUri(b2);
        }
        Uri b3 = b(this.g.getMainImageUri());
        if (b3 != null) {
            this.g.setMainImageUri(b3);
            float a = a(b3);
            if (a > 0.0f) {
                this.g.setMainImageAspectRatio(a);
            }
        }
        Uri b4 = b(this.g.getPrivacyIconUri());
        if (b4 != null) {
            this.g.setPrivacyIconUri(b4);
        }
        if (o.a()) {
            o oVar2 = this.c;
            String str2 = this.f3570b;
            oVar2.a(str2, "Finished caching ad #" + this.g.getAdIdNumber());
        }
        this.h.a(this.g);
    }
}
