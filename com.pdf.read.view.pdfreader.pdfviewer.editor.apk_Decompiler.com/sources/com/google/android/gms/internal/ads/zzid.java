package com.google.android.gms.internal.ads;

import java.util.Locale;
import oOOO0O0O.o000ooo0.OooOOO0;
import oOOO0O0O.oOO000oo.C8900eyd3OXAZgV;

public final class zzid {
    public int zza;
    public int zzb;
    public int zzc;
    public int zzd;
    public int zze;
    public int zzf;
    public int zzg;
    public int zzh;
    public int zzi;
    public int zzj;
    public long zzk;
    public int zzl;

    public final String toString() {
        int i = this.zza;
        int i2 = this.zzb;
        int i3 = this.zzc;
        int i4 = this.zzd;
        int i5 = this.zze;
        int i6 = this.zzf;
        int i7 = this.zzg;
        int i8 = this.zzh;
        int i9 = this.zzi;
        int i10 = this.zzj;
        long j = this.zzk;
        int i11 = this.zzl;
        String str = zzex.zza;
        Locale locale = Locale.US;
        StringBuilder BsUTWEAMAI = C8900eyd3OXAZgV.BsUTWEAMAI(i, i2, "DecoderCounters {\n decoderInits=", ",\n decoderReleases=", "\n queuedInputBuffers=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i3, "\n skippedInputBuffers=", i4, "\n renderedOutputBuffers=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i5, "\n skippedOutputBuffers=", i6, "\n droppedBuffers=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i7, "\n droppedInputBuffers=", i8, "\n maxConsecutiveDroppedBuffers=");
        OooOOO0.OooOOOo(BsUTWEAMAI, i9, "\n droppedToKeyframeEvents=", i10, "\n totalVideoFrameProcessingOffsetUs=");
        BsUTWEAMAI.append(j);
        BsUTWEAMAI.append("\n videoFrameProcessingOffsetCount=");
        BsUTWEAMAI.append(i11);
        BsUTWEAMAI.append("\n}");
        return BsUTWEAMAI.toString();
    }

    public final synchronized void zza() {
    }
}
