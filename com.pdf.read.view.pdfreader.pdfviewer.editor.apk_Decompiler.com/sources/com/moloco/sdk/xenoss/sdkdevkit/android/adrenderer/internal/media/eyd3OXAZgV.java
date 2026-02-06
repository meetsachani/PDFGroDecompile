package com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media;

import android.content.Context;
import android.net.ConnectivityManager;
import android.os.Build;
import android.util.DisplayMetrics;
import android.view.WindowManager;
import com.google.android.gms.ads.identifier.AdvertisingIdClient;
import com.moloco.sdk.common_adapter_internal.HISPj7KHQ7;
import com.moloco.sdk.internal.C6858OooO0o0;
import com.moloco.sdk.internal.C6861OooOO0o;
import com.moloco.sdk.internal.MolocoLogger;
import com.moloco.sdk.internal.OooOO0O;
import com.moloco.sdk.internal.OooOOO0;
import java.io.File;
import java.io.IOException;
import oOOO0O0O.o000OOo0.Wja3o2vx62;
import oOOO0O0O.o00OoOO0.C2483OooOoo0;
import oOOO0O0O.o0O0OO0O.SJowARcXwM;
import oOOO0O0O.oO0oOO0O.C8255OooO0o0;

public final class eyd3OXAZgV implements SJowARcXwM {
    public final Context HISPj7KHQ7;

    public /* synthetic */ eyd3OXAZgV(Context context, boolean z) {
        this.HISPj7KHQ7 = context;
    }

    public HISPj7KHQ7 BsUTWEAMAI() {
        DisplayMetrics displayMetrics;
        Context context = this.HISPj7KHQ7;
        WindowManager windowManager = (WindowManager) Wja3o2vx62.getSystemService(context, WindowManager.class);
        if (windowManager == null) {
            return new HISPj7KHQ7(0, 0, 0.0f, 0.0f, 0, 0.0f);
        }
        if (Build.VERSION.SDK_INT >= 30) {
            displayMetrics = new DisplayMetrics();
            displayMetrics.density = context.getResources().getDisplayMetrics().density;
            displayMetrics.densityDpi = context.getResources().getDisplayMetrics().densityDpi;
            displayMetrics.widthPixels = windowManager.getCurrentWindowMetrics().getBounds().width();
            displayMetrics.heightPixels = windowManager.getCurrentWindowMetrics().getBounds().height();
        } else {
            displayMetrics = new DisplayMetrics();
            windowManager.getDefaultDisplay().getRealMetrics(displayMetrics);
        }
        int i = displayMetrics.widthPixels;
        int i2 = displayMetrics.heightPixels;
        float f = displayMetrics.density;
        return new HISPj7KHQ7(i, i2, ((float) i) / f, ((float) i2) / f, displayMetrics.densityDpi, f);
    }

    public OooOOO0 DxDJysLV5r() {
        Context context = this.HISPj7KHQ7;
        try {
            if (context.getCacheDir() != null) {
                File file = new File(context.getCacheDir(), "com.moloco.sdk.xenoss.sdkdevkit.android.cache");
                file.mkdir();
                if (file.exists()) {
                    MolocoLogger.debug$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Able to write to internal storage cache directory", false, 4, (Object) null);
                    return new C6861OooOO0o(file);
                }
            }
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in internal storage", (Throwable) null, false, 12, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in internal storage", 102));
        } catch (IOException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in internal storage", 101));
        } catch (SecurityException e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e2, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in internal storage", 100));
        } catch (Exception e3) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e3, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in internal storage", 200));
        }
    }

    public OooOOO0 HISPj7KHQ7() {
        try {
            File externalCacheDir = this.HISPj7KHQ7.getExternalCacheDir();
            if (externalCacheDir != null) {
                File file = new File(externalCacheDir, "com.moloco.sdk.xenoss.sdkdevkit.android.cache");
                file.mkdir();
                if (file.exists()) {
                    return new C6861OooOO0o(file);
                }
            }
            MolocoLogger.warn$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", (Throwable) null, false, 12, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in external storage", 102));
        } catch (IOException e) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in external storage", 101));
        } catch (SecurityException e2) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e2, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in external storage", 100));
        } catch (Exception e3) {
            MolocoLogger.error$default(MolocoLogger.INSTANCE, "MediaCacheLocationProviderImpl", "Failed to create cache directory in external storage", e3, false, 8, (Object) null);
            return new OooOO0O(new C6858OooO0o0("Failed to create cache directory in external storage", 200));
        }
    }

    /* JADX WARNING: Code restructure failed: missing block: B:10:0x002c, code lost:
        throw r1;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:8:0x0028, code lost:
        r1 = move-exception;
     */
    /* JADX WARNING: Code restructure failed: missing block: B:9:0x0029, code lost:
        oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r0);
     */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public java.lang.String Wja3o2vx62(java.lang.String r3) {
        /*
            r2 = this;
            android.content.Context r0 = r2.HISPj7KHQ7
            android.content.res.AssetManager r0 = r0.getAssets()
            java.io.InputStream r3 = r0.open(r3)
            java.lang.String r0 = "context.assets.open(fileName)"
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOO0o(r3, r0)
            java.nio.charset.Charset r0 = oOOO0O0O.oO0oOo00.eyd3OXAZgV.HISPj7KHQ7
            java.io.InputStreamReader r1 = new java.io.InputStreamReader
            r1.<init>(r3, r0)
            java.io.BufferedReader r3 = new java.io.BufferedReader
            r0 = 8192(0x2000, float:1.14794E-41)
            r3.<init>(r1, r0)
            java.lang.String r0 = oOOO0O0O.oO0oOO0O.C8259OooOO0O.Ooooooo(r3)     // Catch:{ all -> 0x0026 }
            r1 = 0
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r1)
            return r0
        L_0x0026:
            r0 = move-exception
            throw r0     // Catch:{ all -> 0x0028 }
        L_0x0028:
            r1 = move-exception
            oOOO0O0O.oO0oOO0O.C8255OooO0o0.OooOOo0(r3, r0)
            throw r1
        */
        throw new UnsupportedOperationException("Method not decompiled: com.moloco.sdk.xenoss.sdkdevkit.android.adrenderer.internal.media.eyd3OXAZgV.Wja3o2vx62(java.lang.String):java.lang.String");
    }

    public C2483OooOoo0 eyd3OXAZgV() {
        try {
            AdvertisingIdClient.Info advertisingIdInfo = AdvertisingIdClient.getAdvertisingIdInfo(this.HISPj7KHQ7);
            return new C2483OooOoo0(advertisingIdInfo.getId(), advertisingIdInfo.isLimitAdTrackingEnabled());
        } catch (Throwable unused) {
            return new C2483OooOoo0((String) null, true);
        }
    }

    public Object get() {
        return (ConnectivityManager) this.HISPj7KHQ7.getSystemService("connectivity");
    }

    public eyd3OXAZgV(Context context) {
        C8255OooO0o0.OooOOO0(context, "context");
        this.HISPj7KHQ7 = context;
    }
}
