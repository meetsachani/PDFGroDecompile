package com.google.android.gms.internal.ads;

import android.media.MediaCodec;
import androidx.annotation.Nullable;
import oOOO0O0O.o000ooo0.OooOOO0;

public final class zztl extends Exception {
    @Nullable
    public final String zza;
    public final boolean zzb;
    @Nullable
    public final zzti zzc;
    @Nullable
    public final String zzd;

    /* JADX WARNING: Illegal instructions before constructor call */
    /* Code decompiled incorrectly, please refer to instructions dump. */
    public zztl(com.google.android.gms.internal.ads.zzz r11, @androidx.annotation.Nullable java.lang.Throwable r12, boolean r13, int r14) {
        /*
            r10 = this;
            java.lang.String r13 = r11.toString()
            java.lang.StringBuilder r0 = new java.lang.StringBuilder
            java.lang.String r1 = "Decoder init failed: ["
            r0.<init>(r1)
            r0.append(r14)
            java.lang.String r1 = "], "
            r0.append(r1)
            r0.append(r13)
            java.lang.String r3 = r0.toString()
            java.lang.String r5 = r11.zzo
            int r11 = java.lang.Math.abs(r14)
            java.lang.String r13 = "androidx.media3.exoplayer.mediacodec.MediaCodecRenderer_neg_"
            java.lang.String r8 = oOOO0O0O.o00Oo0o.C2371HISPj7KHQ7.cWbN6pumKk(r11, r13)
            r9 = 0
            r6 = 0
            r7 = 0
            r2 = r10
            r4 = r12
            r2.<init>(r3, r4, r5, r6, r7, r8, r9)
            return
        */
        throw new UnsupportedOperationException("Method not decompiled: com.google.android.gms.internal.ads.zztl.<init>(com.google.android.gms.internal.ads.zzz, java.lang.Throwable, boolean, int):void");
    }

    public static /* bridge */ /* synthetic */ zztl zza(zztl zztl, zztl zztl2) {
        return new zztl(zztl.getMessage(), zztl.getCause(), zztl.zza, false, zztl.zzc, zztl.zzd, zztl2);
    }

    /* JADX INFO: this call moved to the top of the method (can break code semantics) */
    public zztl(zzz zzz, @Nullable Throwable th, boolean z, zzti zzti) {
        this(OooOOO0.OooO0O0("Decoder init failed: ", zzti.zza, ", ", zzz.toString()), th, zzz.zzo, false, zzti, th instanceof MediaCodec.CodecException ? ((MediaCodec.CodecException) th).getDiagnosticInfo() : null, (zztl) null);
    }

    private zztl(@Nullable String str, @Nullable Throwable th, @Nullable String str2, boolean z, @Nullable zzti zzti, @Nullable String str3, @Nullable zztl zztl) {
        super(str, th);
        this.zza = str2;
        this.zzb = false;
        this.zzc = zzti;
        this.zzd = str3;
    }
}
