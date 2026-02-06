package com.bytedance.adsdk.vDE.vDE;

import android.content.Context;
import android.content.res.AssetManager;
import android.graphics.Bitmap;
import android.graphics.BitmapFactory;
import android.graphics.Rect;
import android.graphics.drawable.Drawable;
import android.text.TextUtils;
import android.util.Base64;
import android.view.View;
import com.bytedance.adsdk.vDE.EM;
import com.bytedance.adsdk.vDE.nO;
import com.bytedance.adsdk.vDE.rJU.rJU;
import com.google.firebase.sessions.settings.RemoteSettings;
import java.io.IOException;
import java.util.Map;

public class vDE {
    private static final Object Is = new Object();
    private EM EM;
    private final String Eq;
    private final Map<String, nO> eV;
    private final Context vDE;

    public vDE(Drawable.Callback callback, String str, EM em, Map<String, nO> map) {
        if (TextUtils.isEmpty(str) || str.charAt(str.length() - 1) == '/') {
            this.Eq = str;
        } else {
            this.Eq = str.concat(RemoteSettings.FORWARD_SLASH_STRING);
        }
        this.eV = map;
        Is(em);
        if (!(callback instanceof View)) {
            this.vDE = null;
        } else {
            this.vDE = ((View) callback).getContext().getApplicationContext();
        }
    }

    private Bitmap vDE(String str, Bitmap bitmap) {
        synchronized (Is) {
            this.eV.get(str).Is(bitmap);
        }
        return bitmap;
    }

    public void Is(EM em) {
        this.EM = em;
    }

    public Bitmap Is(String str, Bitmap bitmap) {
        if (bitmap == null) {
            nO nOVar = this.eV.get(str);
            Bitmap PLq = nOVar.PLq();
            nOVar.Is((Bitmap) null);
            return PLq;
        }
        Bitmap PLq2 = this.eV.get(str).PLq();
        vDE(str, bitmap);
        return PLq2;
    }

    public Bitmap Is(String str) {
        nO nOVar = this.eV.get(str);
        if (nOVar == null) {
            return null;
        }
        Bitmap PLq = nOVar.PLq();
        if (PLq != null) {
            return PLq;
        }
        EM em = this.EM;
        if (em != null) {
            return em.Is(nOVar);
        }
        Context context = this.vDE;
        if (context == null) {
            return null;
        }
        String VH = nOVar.VH();
        BitmapFactory.Options options = new BitmapFactory.Options();
        options.inScaled = true;
        options.inDensity = 160;
        if (!VH.startsWith("data:") || VH.indexOf("base64,") <= 0) {
            try {
                if (!TextUtils.isEmpty(this.Eq)) {
                    AssetManager assets = context.getAssets();
                    try {
                        Bitmap decodeStream = BitmapFactory.decodeStream(assets.open(this.Eq + VH), (Rect) null, options);
                        if (decodeStream == null) {
                            return null;
                        }
                        return vDE(str, rJU.Is(decodeStream, nOVar.Is(), nOVar.vDE()));
                    } catch (IllegalArgumentException unused) {
                        return null;
                    }
                } else {
                    throw new IllegalStateException("You must set an images folder before loading an image. Set it with LottieComposition#setImagesFolder or LottieDrawable#setImagesFolder");
                }
            } catch (IOException unused2) {
                return null;
            }
        } else {
            try {
                byte[] decode = Base64.decode(VH.substring(VH.indexOf(44) + 1), 0);
                return vDE(str, BitmapFactory.decodeByteArray(decode, 0, decode.length, options));
            } catch (IllegalArgumentException unused3) {
                return null;
            }
        }
    }

    public boolean Is(Context context) {
        return (context == null && this.vDE == null) || this.vDE.equals(context);
    }
}
