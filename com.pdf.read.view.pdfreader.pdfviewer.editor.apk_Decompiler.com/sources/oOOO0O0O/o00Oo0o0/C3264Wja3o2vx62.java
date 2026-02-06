package oOOO0O0O.o00oo0O0;

import android.app.Application;
import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.Map;
import oOOO0O0O.o00oOoo0.C3189OooOOO0;
import oOOO0O0O.o00oOoo0.C3202Wja3o2vx62;
import oOOO0O0O.o00ooO00.C3316DxDJysLV5r;
import oOOO0O0O.o00ooO00.C3320OooO0OO;

/* renamed from: oOOO0O0O.o00oo0O0.Wja3o2vx62  reason: case insensitive filesystem */
public final class C3264Wja3o2vx62 {
    private static final Object bitmapHashLock = new Object();
    private final Context context;
    private C3202Wja3o2vx62 delegate;
    private final Map<String, C3189OooOOO0> imageAssets;
    private final String imagesFolder;

    public C3264Wja3o2vx62(Drawable.Callback callback, String str, Map map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.imagesFolder = str;
        } else {
            this.imagesFolder = str.concat(RemoteSettings.FORWARD_SLASH_STRING);
        }
        this.imageAssets = map;
        if (!(callback instanceof View)) {
            this.context = null;
        } else {
            this.context = ((View) callback).getContext().getApplicationContext();
        }
    }

    public final Bitmap HISPj7KHQ7(String str) {
        C3189OooOOO0 oooOOO0 = this.imageAssets.get(str);
        if (oooOOO0 == null) {
            return null;
        }
        Bitmap Wja3o2vx62 = oooOOO0.Wja3o2vx62();
        if (Wja3o2vx62 != null) {
            return Wja3o2vx62;
        }
        Context context2 = this.context;
        if (context2 == null) {
            return null;
        }
        String eyd3OXAZgV = oooOOO0.eyd3OXAZgV();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!eyd3OXAZgV.startsWith("data:") || eyd3OXAZgV.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.imagesFolder)) {
                    AssetManager assets = context2.getAssets();
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(this.imagesFolder + eyd3OXAZgV), (Rect) null, options);
                        if (decodeStream == null) {
                            C3316DxDJysLV5r.eyd3OXAZgV("Decoded image `" + str + "` is null.");
                            return null;
                        }
                        Bitmap R7N8DF4OVS = C3320OooO0OO.R7N8DF4OVS(decodeStream, oooOOO0.R7N8DF4OVS(), oooOOO0.DxDJysLV5r());
                        eyd3OXAZgV(str, R7N8DF4OVS);
                        return R7N8DF4OVS;
                    } catch (IllegalArgumentException e) {
                        C3316DxDJysLV5r.DxDJysLV5r("Unable to decode image `" + str + "`.", e);
                        return null;
                    }
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException e2) {
                C3316DxDJysLV5r.DxDJysLV5r("Unable to open asset.", e2);
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(eyd3OXAZgV.substring(eyd3OXAZgV.indexOf(44) + 1), 0);
                try {
                    Bitmap decodeByteArray = BitmapFactory.decodeByteArray(decode, 0, decode.length, options);
                    if (decodeByteArray == null) {
                        C3316DxDJysLV5r.eyd3OXAZgV("Decoded image `" + str + "` is null.");
                        return null;
                    }
                    Bitmap R7N8DF4OVS2 = C3320OooO0OO.R7N8DF4OVS(decodeByteArray, oooOOO0.R7N8DF4OVS(), oooOOO0.DxDJysLV5r());
                    eyd3OXAZgV(str, R7N8DF4OVS2);
                    return R7N8DF4OVS2;
                } catch (IllegalArgumentException e3) {
                    C3316DxDJysLV5r.DxDJysLV5r("Unable to decode image `" + str + "`.", e3);
                    return null;
                }
            } catch (IllegalArgumentException e4) {
                C3316DxDJysLV5r.DxDJysLV5r("data URL did not have correct base64 format.", e4);
                return null;
            }
        }
    }

    public final boolean Wja3o2vx62(Context context2) {
        if (context2 == null) {
            return this.context == null;
        }
        if (this.context instanceof Application) {
            context2 = context2.getApplicationContext();
        }
        return context2 == this.context;
    }

    public final void eyd3OXAZgV(String str, Bitmap bitmap) {
        synchronized (bitmapHashLock) {
            this.imageAssets.get(str).cWbN6pumKk(bitmap);
        }
    }
}
