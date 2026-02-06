package com.google.android.gms.internal.ads;

import android.content.Context;
import androidx.annotation.Nullable;

public final class zzsx implements zztd {
    @Nullable
    private final Context zza;

    @Deprecated
    public zzsx() {
        this.zza = null;
    }

    /* JADX WARNING: Removed duplicated region for block: B:29:0x0089  */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public final com.google.android.gms.internal.ads.zztf zzd(com.google.android.gms.internal.ads.zztc r7) throws java.io.IOException {
        /*
            r6 = this;
            int r0 = android.os.Build.VERSION.SDK_INT
            r1 = 31
            if (r0 < r1) goto L_0x0007
            goto L_0x0018
        L_0x0007:
            android.content.Context r1 = r6.zza
            if (r1 == 0) goto L_0x0039
            android.content.pm.PackageManager r1 = r1.getPackageManager()
            java.lang.String r2 = "com.amazon.hardware.tv_screen"
            boolean r1 = r1.hasSystemFeature(r2)
            if (r1 != 0) goto L_0x0018
            goto L_0x0039
        L_0x0018:
            com.google.android.gms.internal.ads.zzz r0 = r7.zzc
            java.lang.String r0 = r0.zzo
            int r0 = com.google.android.gms.internal.ads.zzay.zzb(r0)
            java.lang.String r1 = com.google.android.gms.internal.ads.zzex.zzD(r0)
            java.lang.String r2 = "DMCodecAdapterFactory"
            java.lang.String r3 = "Creating an asynchronous MediaCodec adapter for track type "
            java.lang.String r1 = r3.concat(r1)
            com.google.android.gms.internal.ads.zzea.zze(r2, r1)
            com.google.android.gms.internal.ads.zzsn r1 = new com.google.android.gms.internal.ads.zzsn
            r1.<init>(r0)
            com.google.android.gms.internal.ads.zzsp r7 = r1.zzc(r7)
            return r7
        L_0x0039:
            r1 = 0
            com.google.android.gms.internal.ads.zzti r2 = r7.zza     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            java.lang.String r3 = r2.zza     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            java.lang.String r4 = "createCodec:"
            java.lang.String r4 = r4.concat(r3)     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            android.os.Trace.beginSection(r4)     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            android.media.MediaCodec r3 = android.media.MediaCodec.createByCodecName(r3)     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x0086, RuntimeException -> 0x0084 }
            java.lang.String r4 = "configureCodec"
            android.os.Trace.beginSection(r4)     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            android.view.Surface r4 = r7.zzd     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            r5 = 0
            if (r4 != 0) goto L_0x0067
            boolean r2 = r2.zzh     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            if (r2 == 0) goto L_0x0067
            r2 = 35
            if (r0 < r2) goto L_0x0067
            r5 = 8
            goto L_0x0067
        L_0x0063:
            r7 = move-exception
            goto L_0x0082
        L_0x0065:
            r7 = move-exception
            goto L_0x0082
        L_0x0067:
            android.media.MediaFormat r0 = r7.zzb     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            r3.configure(r0, r4, r1, r5)     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            java.lang.String r0 = "startCodec"
            android.os.Trace.beginSection(r0)     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            r3.start()     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            android.os.Trace.endSection()     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            com.google.android.gms.internal.ads.zzue r0 = new com.google.android.gms.internal.ads.zzue     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            com.google.android.gms.internal.ads.zztb r7 = r7.zzf     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            r0.<init>(r3, r7, r1)     // Catch:{ IOException -> 0x0065, RuntimeException -> 0x0063 }
            return r0
        L_0x0082:
            r1 = r3
            goto L_0x0087
        L_0x0084:
            r7 = move-exception
            goto L_0x0087
        L_0x0086:
            r7 = move-exception
        L_0x0087:
            if (r1 == 0) goto L_0x008c
            r1.release()
        L_0x008c:
            throw r7
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zzsx.zzd(com.google.android.gms.internal.ads.zztc):com.google.android.gms.internal.ads.zztf");
    }

    public zzsx(Context context, @Nullable zzfwh zzfwh, @Nullable zzfwh zzfwh2) {
        this.zza = context;
    }
}
