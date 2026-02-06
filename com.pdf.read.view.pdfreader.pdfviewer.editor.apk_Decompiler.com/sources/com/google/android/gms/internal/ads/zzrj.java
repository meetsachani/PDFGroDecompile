package com.google.android.gms.internal.ads;

import android.os.SystemClock;
import java.util.Objects;
import oOOO0O0O.OoooOoo.C0810OooO0o;
import oOOO0O0O.o000ooo0.OooOOO0;

final class zzrj implements zzqr {
    final /* synthetic */ zzro zza;

    public /* synthetic */ zzrj(zzro zzro, zzrn zzrn) {
        Objects.requireNonNull(zzro);
        this.zza = zzro;
    }

    public final void zza(long j) {
        zzea.zzf("DefaultAudioSink", "Ignoring impossibly large audio latency: " + j);
    }

    public final void zzb(long j) {
        zzro zzro = this.zza;
        if (zzro.zzq != null) {
            ((zzrs) zzro.zzq).zza.zzc.zzx(j);
        }
    }

    public final void zzc(long j, long j2, long j3, long j4) {
        zzro zzro = this.zza;
        long zzD = zzro.zzN();
        long zzE = zzro.zzO();
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Spurious audio timestamp (frame position mismatch): ", ", ", j);
        OooOO0o.append(j2);
        OooOOO0.OooOOo(OooOO0o, ", ", j3, ", ");
        OooOO0o.append(j4);
        OooOOO0.OooOOo(OooOO0o, ", ", zzD, ", ");
        OooOO0o.append(zzE);
        zzea.zzf("DefaultAudioSink", OooOO0o.toString());
    }

    public final void zzd(long j, long j2, long j3, long j4) {
        zzro zzro = this.zza;
        long zzD = zzro.zzN();
        long zzE = zzro.zzO();
        StringBuilder OooOO0o = C0810OooO0o.OooOO0o("Spurious audio timestamp (system clock mismatch): ", ", ", j);
        OooOO0o.append(j2);
        OooOOO0.OooOOo(OooOO0o, ", ", j3, ", ");
        OooOO0o.append(j4);
        OooOOO0.OooOOo(OooOO0o, ", ", zzD, ", ");
        OooOO0o.append(zzE);
        zzea.zzf("DefaultAudioSink", OooOO0o.toString());
    }

    public final void zze(int i, long j) {
        zzro zzro = this.zza;
        if (zzro.zzq != null) {
            ((zzrs) zzro.zzq).zza.zzc.zzz(i, j, SystemClock.elapsedRealtime() - zzro.zzW);
        }
    }
}
